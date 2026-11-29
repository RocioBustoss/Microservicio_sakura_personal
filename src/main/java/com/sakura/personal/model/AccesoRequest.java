package com.sakura.personal.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccesoRequest {

	@NotNull(message = "El usuario es obligatorio")
	private Long usuarioId;

}
