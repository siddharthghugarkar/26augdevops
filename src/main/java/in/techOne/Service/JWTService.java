package in.techOne.Service;

import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

public class JWTService {

	private static final String SECRET = "mysecretkeymysecretkeymysecretkeymysecretkey";

	private static final long EXPIRATION = 1000 * 60 * 60; // 1 hour

	private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

	// Generate Token
	public String generateToken(String username) {

		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
				.signWith(key, SignatureAlgorithm.HS256).compact();
	}

	// Extract Username
	public String extractUsername(String token) {

		return getClaims(token).getSubject();
	}

	// Validate Token
	public boolean validateToken(String token, String username) {

		String extractedUsername = extractUsername(token);

		return extractedUsername.equals(username) && !isTokenExpired(token);
	}

	private boolean isTokenExpired(String token) {

		return getClaims(token).getExpiration().before(new Date());
	}

	private Claims getClaims(String token) {

		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
	}

}
