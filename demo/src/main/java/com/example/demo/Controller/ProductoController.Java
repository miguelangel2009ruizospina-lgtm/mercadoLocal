@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    @Autowired
    private ProductoService productoService;

    //Endpoint POST /api/productos  
    @Operation(summary = "Crear un nuevo producto")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Producto creado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos")
    })
    @PostMapping
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody Producto producto){
        Producto nuevoProducto = productoService.guardarProducto(producto);
        return new ResponseEntity<>(nuevoProducto, HttpStatus.CREATED);
    }

    //Endpoint GET /api/productos/
    @Operation(summary = "Listar o buscar productos de forma paginada")
    @ApiResponse(responseCode = "200", description = "Lista de productos encontrada")
    @GetMapping
    public Page<Producto> listarProductos(
            @Parameter(description = "Nombre del producto a buscar (búsqueda parcial)") @RequestParam(required = false) String nombre,
            Pageable pageable){
        if (nombre != null && !nombre.isEmpty()) {
            return productoService.buscarPorNombre(nombre, pageable);
        }
        return productoService.listarTodos(pageable);
    }

    //Endpoint GET /api/productos/{id}
    @Operation(summary = "Obtener un producto por su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto encontrado"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProductoPorId(@PathVariable Long id){
        return productoService.obtenerPorId(id)
                .map(producto -> new ResponseEntity<>(producto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    //Endpoint PUT /api/productos/{id}
    @Operation(summary = "Actualizar un producto existente")
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @Valid @RequestBody Producto detallesProducto){
        return productoService.obtenerPorId(id)
                .map(producto -> {
                    producto.setNombre(detallesProducto.getNombre());
                    producto.setPrecio(detallesProducto.getPrecio());
                    producto.setStock(detallesProducto.getStock());
                    Producto productoActualizado = productoService.guardarProducto(producto);
                    return new ResponseEntity<>(productoActualizado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    //Endpoint PATCH /api/productos/{id}/stock
    @Operation(summary = "Ajustar el stock de un producto (añadir o quitar unidades)")
    @PatchMapping("/{id}/stock")
    public ResponseEntity<Producto> ajustarStock(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        Integer cantidad = body.get("cantidad");
        if (cantidad == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // Si el cuerpo del request es incorrecto
        }
        return productoService.ajustarStock(id, cantidad)
                .map(producto -> new ResponseEntity<>(producto, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    //Endpoint DELETE /api/productos/{id}
    @Operation(summary = "Eliminar un producto por su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Producto eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id){
        if(productoService.obtenerPorId(id).isPresent()){
            productoService.eliminarProducto(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); //mostrará un 204
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);//mostrará un 404
    }
    
}