package com.alura.literalura.util;


public class NameUtils {
/**
* Muestra "Apellido, Nombre" a partir de un nombre completo sencillo.
* Heurística básica: último token como "apellido".
*/
public static String formatLastCommaFirst(String fullName) {
if (fullName == null || fullName.isBlank()) return "Desconocido";
String[] parts = fullName.trim().split("\\s+");
if (parts.length == 1) return parts[0];
String last = parts[parts.length - 1];
StringBuilder first = new StringBuilder();
for (int i = 0; i < parts.length - 1; i++) {
if (i > 0) first.append(' ');
first.append(parts[i]);
}
return last + ", " + first;
}
}