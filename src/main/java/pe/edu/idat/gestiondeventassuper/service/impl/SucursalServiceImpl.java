package pe.edu.idat.gestiondeventassuper.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.idat.gestiondeventassuper.dto.sucursal.SucursalRequest;
import pe.edu.idat.gestiondeventassuper.dto.sucursal.SucursalResponse;
import pe.edu.idat.gestiondeventassuper.entity.Sucursal;
import pe.edu.idat.gestiondeventassuper.exception.NotFoundException;
import pe.edu.idat.gestiondeventassuper.mapper.SucursalMapper;
import pe.edu.idat.gestiondeventassuper.repository.SucursalRepository;
import pe.edu.idat.gestiondeventassuper.service.SucursalService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SucursalServiceImpl implements SucursalService {

    private final SucursalRepository sucursalRepository;
    private final SucursalMapper sucursalMapper;

    @Override
    public List<SucursalResponse> traerSucursales() {
        return sucursalRepository
                .findAll()
                .stream()
                .map(sucursalMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SucursalResponse crearSucursal(SucursalRequest sucursalRequest) {
        Sucursal sucursal=sucursalMapper.toEntity(sucursalRequest);

        return sucursalMapper.toResponse(sucursalRepository.save(sucursal));
    }

    @Override
    public SucursalResponse actualizarSucursal(Long id, SucursalRequest sucursalRequest) {
        Sucursal sucursal=sucursalRepository.findById(id)
                .orElseThrow(()->new NotFoundException("no se encontro la sucursal: "+id));

        sucursalMapper.updateEntityFromRequest(sucursalRequest,sucursal);

        return sucursalMapper.toResponse(sucursalRepository.save(sucursal));
    }

    @Override
    public void eliminarSucursal(Long id) {
        Sucursal sucursal=sucursalRepository.findById(id)
                .orElseThrow(()->new NotFoundException("no se encontro la sucursal: "+id));
        sucursalRepository.delete(sucursal);
    }
}
