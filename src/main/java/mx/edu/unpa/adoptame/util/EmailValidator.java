package mx.edu.unpa.adoptame.util;

import java.util.regex.Pattern;

public final class EmailValidator {

	private static final Pattern GMAIL_PATTERN = Pattern.compile(
		"^[a-zA-Z0-9._%+-]+@gmail\\.com$",
		Pattern.CASE_INSENSITIVE
	);

	private EmailValidator() {
	}

	public static void requireGmail(String email) {
		if (email == null || !GMAIL_PATTERN.matcher(email.trim()).matches()) {
			throw new IllegalArgumentException("Solo se permiten correos de Gmail (@gmail.com)");
		}
	}

	public static String normalize(String email) {
		requireGmail(email);
		return email.trim().toLowerCase();
	}
}
