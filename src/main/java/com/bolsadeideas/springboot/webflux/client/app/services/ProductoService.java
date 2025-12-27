package com.bolsadeideas.springboot.webflux.client.app.services;

import org.springframework.http.codec.multipart.FilePart;

import com.bolsadeideas.springboot.webflux.client.app.models.ProductoEntity;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductoService {

    public Flux<ProductoEntity> findAll();

    public Mono<ProductoEntity> findById(String id);

    public Mono<ProductoEntity> save(ProductoEntity producto);

    public Mono<ProductoEntity> update(ProductoEntity producto, String id);

    public Mono<Void> delete(String id);

    public Mono<ProductoEntity> upload(FilePart file, String id);
}
