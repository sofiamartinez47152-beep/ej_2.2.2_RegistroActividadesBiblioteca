public class Main {
    public static void main(String[] args){
        //Módulo de préstamos registra una acción
        RegistroActividades sectorPrestamos = RegistroActividades.getInstance();
        sectorPrestamos.registrarActividad("Préstamos", "Se prestó el libro 'Cien años de soledad' al socio Juan Pérez");
        //Módulo de Devoluciones registra otra acción
        RegistroActividades sectorDevoluciones = RegistroActividades.getInstance();
        sectorDevoluciones.registrarActividad("Devoluciones", "Se recibió el libro 'La Odisea' al socio Marcos Torres");
        //Módulo de atención a socios registra otra acción
        RegistroActividades sectorSocios = RegistroActividades.getInstance();
        sectorSocios.registrarActividad("Socios", "Se actualizó el domicilio del socio Carlos Ruiz");
        //Consultamos la cantidad total
        System.out.println("\nTotal de eventos en la biblioteca: " +sectorPrestamos.obtenerCantidadTotal());
        //Consultamos filtrando solo lo del sector Préstamos
        System.out.println("\nFiltrando por Sector: Préstamos.");
        for(String evento : sectorPrestamos.filtrarPorSector("Préstamos")){
            System.out.println(evento);
        }
    }
}
