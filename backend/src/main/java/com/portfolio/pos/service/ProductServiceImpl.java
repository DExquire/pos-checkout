package com.portfolio.pos.service;

import com.portfolio.pos.dto.ProductResponse;
import com.portfolio.pos.mapper.PosMapper;
import com.portfolio.pos.repo.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<ProductResponse> list() {
        return repo.findAll().stream().map(PosMapper::toResponse).toList();
    }
}
