package com.example.demo.Repository;
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Nuevo método para buscar productos por nombre (ignorando mayúsculas y minúsculas)
    Page<Producto> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
}