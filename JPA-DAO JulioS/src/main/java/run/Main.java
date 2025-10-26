package run;

import java.time.LocalDate;
import java.util.List;
import services.interfaces.ICRUD;
import services.dao.MyDao;
import entities.Autor;
import entities.Categoria;
import entities.Libro;
import util.JPAConexion;

public class Main {

    public static final ICRUD dao = new MyDao();

    /* ========== AUTORES ========== */
    public static void insertarAutores() {
        System.out.println("\n--- Insertando Autores ---");
        Autor a = new Autor();
        a.setNombre("Gabriel Garcia Marquez");
        a.setNacionalidad("Colombiana");
        a.setFechaNac(LocalDate.of(1927, 3, 6));
        dao.insert(a);

        Autor r = new Autor();
        r.setNombre("Ruben Dario");
        r.setNacionalidad("Nicaraguense");
        r.setFechaNac(LocalDate.of(1867, 1, 18));
        dao.insert(r);
    }

    public static void listarAutores() {
        System.out.println("\n--- Listado de Autores ---");
        List<Autor> autores = dao.getAll("autores.All", Autor.class);
        if (autores != null && !autores.isEmpty()) {
            autores.forEach(autor -> System.out.println("ID: " + autor.getId() + ", Nombre: " + autor.getNombre() + ", Nacionalidad: " + autor.getNacionalidad()));
        } else {
            System.out.println("No se encontraron autores.");
        }
    }

    public static void editarAutor(Long id, String nuevaNac) {
        System.out.println("\n--- Editando Autor ID " + id + " ---");
        Autor a = (Autor) dao.findById(id, Autor.class);
        if (a != null) {
            a.setNacionalidad(nuevaNac);
            dao.update(a);
        } else {
            System.out.println("Autor no encontrado.");
        }
    }

    public static void eliminarAutor(Long id) {
        System.out.println("\n--- Eliminando Autor ID " + id + " ---");
        Autor a = (Autor) dao.findById(id, Autor.class);
        if (a != null) {
            dao.delete(a);
        } else {
            System.out.println("Autor no encontrado para eliminar.");
        }
    }

    /* ========== CATEGORIAS ========== */
    public static void insertarCategorias() {
        System.out.println("\n--- Insertando Categorías ---");
        Categoria c1 = new Categoria();
        c1.setNombre("Realismo Mágico");
        dao.insert(c1);

        Categoria c2 = new Categoria();
        c2.setNombre("Poesía Modernista");
        dao.insert(c2);
    }

    public static void listarCategorias() {
        System.out.println("\n--- Listado de Categorías ---");
        List<Categoria> cats = dao.getAll("categorias.All", Categoria.class);
        if (cats != null && !cats.isEmpty()) {
            cats.forEach(cat -> System.out.println("ID: " + cat.getId() + ", Nombre: " + cat.getNombre()));
        } else {
            System.out.println("No se encontraron categorías.");
        }
    }

    public static void editarCategoria(Long id, String nuevoNombre) {
        System.out.println("\n--- Editando Categoría ID " + id + " ---");
        Categoria c = (Categoria) dao.findById(id, Categoria.class);
        if (c != null) {
            c.setNombre(nuevoNombre);
            dao.update(c);
        } else {
            System.out.println("Categoría no encontrada.");
        }
    }

    public static void eliminarCategoria(Long id) {
        System.out.println("\n--- Eliminando Categoría ID " + id + " ---");
        Categoria c = (Categoria) dao.findById(id, Categoria.class);
        if (c != null) {
            dao.delete(c);
        } else {
            System.out.println("Categoría no encontrada para eliminar.");
        }
    }

    /* ========== LIBROS ========== */
    public static void insertarLibros() {
        System.out.println("\n--- Insertando Libros ---");
        Autor autor = (Autor) dao.findById(1L, Autor.class);
        Categoria cat = (Categoria) dao.findById(1L, Categoria.class);

        if (autor == null || cat == null) {
            System.out.println("Falta autor o categoría (inserta primero).");
            return;
        }

        Libro l = new Libro();
        l.setTitulo("Cien años de soledad");
        l.setAnioPub(1967);
        l.setAutor(autor);
        l.setCategoria(cat);
        dao.insert(l);
    }

    public static void listarLibros() {
        System.out.println("\n--- Listado de Libros ---");
        List<Libro> libros = dao.getAll("libros.All", Libro.class);
        if (libros != null && !libros.isEmpty()) {
            libros.forEach(lib -> System.out.println("ID: " + lib.getId() + ", Título: " + lib.getTitulo() + ", Año: " + lib.getAnioPub() + ", Autor: " + (lib.getAutor()!=null?lib.getAutor().getNombre():"-") + ", Categoria: " + (lib.getCategoria()!=null?lib.getCategoria().getNombre():"-")));
        } else {
            System.out.println("No se encontraron libros.");
        }
    }

    public static void editarLibro(Long id, String nuevoTitulo) {
        System.out.println("\n--- Editando Libro ID " + id + " ---");
        Libro l = (Libro) dao.findById(id, Libro.class);
        if (l != null) {
            l.setTitulo(nuevoTitulo);
            dao.update(l);
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    public static void eliminarLibro(Long id) {
        System.out.println("\n--- Eliminando Libro ID " + id + " ---");
        Libro l = (Libro) dao.findById(id, Libro.class);
        if (l != null) {
            dao.delete(l);
        } else {
            System.out.println("Libro no encontrado para eliminar.");
        }
    }

    /* ========== MAIN ========== */
    public static void main(String[] args) {
        try {
            insertarAutores();
            listarAutores();

            insertarCategorias();
            listarCategorias();

            insertarLibros();
            listarLibros();

            // Edit examples
            editarAutor(1L, "Mexicana");
            editarCategoria(1L, "Narrativa Universal");
            editarLibro(1L, "Cien años de soledad (Edición Revisada)");

            System.out.println("\n--- Después de editar ---");
            listarAutores();
            listarCategorias();
            listarLibros();

            // Delete examples
            eliminarLibro(1L);
            eliminarCategoria(2L);
            eliminarAutor(2L);

            System.out.println("\n--- Después de eliminar ---");
            listarAutores();
            listarCategorias();
            listarLibros();
        } finally {
            JPAConexion.close();
        }
    }
}
