import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class RegistroActividades {
    //Atributo estático privado que almacena la única instancia
    private static RegistroActividades instanciaUnica;
    //Estructura privada para almacenar los eventos
    private List<String> historial;
    //Constructor privado para evitar que usen 'new RegistroActividades()' afuera
    private RegistroActividades(){
        this.historial = new ArrayList();
        System.out.println("\nRegistro Centralizado de Actividades inicializado.");
    }
    //Metodo estático de acceso público
    public static RegistroActividades getInstance(){
        //Si la instancia es nula nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new RegistroActividades();
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes.
        return instanciaUnica;
    }
    //Metodo para registrar actividad con fecha, hora, sector y descripción
    public void registrarActividad(String sector, String descripcion){
        //La fecha y hora actual se crea automáticamente
        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String evento = "[" +fechaHora+ "] [Sector: " +sector+ "] " +descripcion;
        historial.add(evento);
        System.out.println("Actividad registrada correctamente.");
    }
    //Metodo para consultar el historial completo (Devolvemos una copia para proteger la lista original)
    public List<String> getHistorialCompleto(){
        return new ArrayList<>(historial);
    }
    //Metodo para filtrar las actividades por sector
    public List<String>  filtrarPorSector(String sectorBuscado) {
        List<String> listaFiltrada = new ArrayList<>();
        for (String evento : historial) {
            //Verificamos si el evento pertenece al sector buscado
            if (evento.contains("[Sector: " + sectorBuscado+ "]")){
                listaFiltrada.add(evento);
            }
        }
        return listaFiltrada;
    }
    //Metodo para mostrar la cantidad total de eventos registrados
    public int obtenerCantidadTotal(){
        return historial.size();
    }
}
