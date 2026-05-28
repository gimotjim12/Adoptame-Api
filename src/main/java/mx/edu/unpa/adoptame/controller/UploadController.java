package mx.edu.unpa.adoptame.controller;

import java.io.File;
import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import mx.edu.unpa.adoptame.model.UploadFile;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UploadController {

	@PostMapping("/upload")
	public ResponseEntity<UploadFile> upload(@RequestParam(name = "file") MultipartFile file)
			throws IllegalStateException, IOException {
		String ruta = System.getProperty("user.dir") + "/uploads/";

		File directorio = new File(ruta);
		if (!directorio.exists()) {
			directorio.mkdirs();
		}

		String nombreOriginal = file.getOriginalFilename();
		String extension = nombreOriginal != null && nombreOriginal.contains(".")
			? nombreOriginal.substring(nombreOriginal.lastIndexOf("."))
			: "";
		String nombreFoto = "Foto-" + System.currentTimeMillis() + extension;

		File archivo = new File(ruta + nombreFoto);
		file.transferTo(archivo);

		return ResponseEntity.ok(
			new UploadFile(
				nombreFoto,
				"uploads/" + nombreFoto,
				file.getContentType(),
				file.getSize()
			)
		);
	}
}
