package com.getItdone.security;

public class JwtUtils {
	private final String jwtSecret = "yourSecretKey";
    private final int jwtExpirationMs = 86400000;

//    public String generateToken(UserDetails userDetails) {
//        return Jwts.builder()
//            .setSubject(userDetails.getUsername())
//            .setIssuedAt(new Date())
//            .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
//            .signWith(SignatureAlgorithm.HS512, jwtSecret)
//            .compact();
//    }
//
//    public String getEmailFromToken(String token) {
//        return Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token).getBody().getSubject();
//    }
//
//    public boolean validateToken(String token, UserDetails userDetails) {
//        return getEmailFromToken(token).equals(userDetails.getUsername());
//    }

}
