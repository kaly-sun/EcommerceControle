package br.unitins.tp1.service;

import java.util.List;

import br.unitins.tp1.dto.CategoriaDTO;
import br.unitins.tp1.dto.CategoriaDTOResponse;

public interface CategoriaService {
    List<CategoriaDTOResponse> getAll();

    List<CategoriaDTOResponse> getAll(int page, int pageSize, String nome);

    long count(String nome);

    CategoriaDTOResponse findById(Long id);
    List<CategoriaDTOResponse> findByNome(String nome);
    CategoriaDTOResponse create(CategoriaDTO dto);
    CategoriaDTOResponse update(Long id, CategoriaDTO dto);
    void delete(Long id);
}
