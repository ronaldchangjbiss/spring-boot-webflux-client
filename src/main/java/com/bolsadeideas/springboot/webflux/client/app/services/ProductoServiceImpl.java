package com.bolsadeideas.springboot.webflux.client.app.services;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.http.MediaType.MULTIPART_FORM_DATA;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
// import static org.springframework.web.reactive.function.BodyInserters.*;
import org.springframework.web.reactive.function.client.WebClient;

import com.bolsadeideas.springboot.webflux.client.app.models.ProductoEntity;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductoServiceImpl implements ProductoService {

	private WebClient client = WebClient.create("http://localhost:8080/api/v2/productos");

	@Override
	public Flux<ProductoEntity> findAll() {
		return client.get().accept(APPLICATION_JSON)
				.retrieve()
				.bodyToFlux(ProductoEntity.class);
	}

	@Override
	public Mono<ProductoEntity> findById(String id) {
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("id", id);
		return client.get().uri("/{id}", params)
				.accept(APPLICATION_JSON)
				.retrieve()
				.bodyToMono(ProductoEntity.class);
		// .exchange()
		// .flatMap(response -> response.bodyToMono(Producto.class));
	}

	@SuppressWarnings("null")
	@Override
	public Mono<ProductoEntity> save(ProductoEntity producto) {
		return client.post()
				.accept(APPLICATION_JSON)
				.contentType(APPLICATION_JSON)
				// .body(fromObject(producto))
				.bodyValue(producto)
				.retrieve()
				.bodyToMono(ProductoEntity.class);
	}

	@SuppressWarnings("null")
	@Override
	public Mono<ProductoEntity> update(ProductoEntity producto, String id) {

		return client.put()
				.uri("/{id}", Collections.singletonMap("id", id))
				.accept(APPLICATION_JSON)
				.contentType(APPLICATION_JSON)
				.bodyValue(producto)
				.retrieve()
				.bodyToMono(ProductoEntity.class);
	}

	@SuppressWarnings("null")
	@Override
	public Mono<Void> delete(String id) {
		return client.delete().uri("/{id}", Collections.singletonMap("id", id))
				.retrieve()
				.bodyToMono(Void.class);
	}

	@SuppressWarnings("null")
	@Override
	public Mono<ProductoEntity> upload(FilePart file, String id) {
		MultipartBodyBuilder parts = new MultipartBodyBuilder();
		parts.asyncPart("file", file.content(), DataBuffer.class).headers(h -> {
			h.setContentDispositionFormData("file", file.filename());
		});

		return client.post()
				.uri("/upload/{id}", Collections.singletonMap("id", id))
				.contentType(MULTIPART_FORM_DATA)
				.bodyValue(parts.build())
				.retrieve()
				.bodyToMono(ProductoEntity.class);
	}

}
