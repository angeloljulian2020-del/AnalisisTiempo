import models.Results;

public class BenchMarking {
    public Results medirTiempo(Callabe<void>funcion, String name, int sample) {
        
        try {
            long inicio=System.nanoTime();
            funcion.call();
            long fin=System.nanoTime();
            double duracion=fin-inicio;
            Results resultados = new Results(duracion, name, sample);
            
        } catch (Exception e) {
            throw new RuntimeException("Error en la funcion");
            
        }
    
    }
    
}
