package com.example.demo.Service;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    //Crear y actualizar (JpaRepository tiene el método save que sirve para ambos)
    public Producto guardarProducto(Producto producto){
        return productoRepository.save(producto);
    }

    public Page<Producto> listarTodos(Pageable pageable){
        return productoRepository.findAll(pageable);
    }

    public Page<Producto> buscarPorNombre(String nombre, Pageable pageable) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre, pageable);
    }

    //Leer por id
    public Optional<Producto> obtenerPorId(Long id){
        return productoRepository.findById(id);
    }

    public void eliminarProducto(Long id){
        productoRepository.deleteById(id);
    }

    // Método de negocio específico para ajustar el stock
    public Optional<Producto> ajustarStock(Long id, int cantidad) {
        return productoRepository.findById(id).map(producto -> {
            int nuevoStock = producto.getStock() + cantidad;
            // Lógica de negocio: no permitir stock negativo
            producto.setStock(Math.max(0, nuevoStock));
            return productoRepository.save(producto);
        });
    }
    
}