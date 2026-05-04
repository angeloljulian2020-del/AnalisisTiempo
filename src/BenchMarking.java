import java.util.concurrent.Callable;

import javax.management.RuntimeErrorException;

import models.Results;

public class BenchMarking {
    
    public Results medirTiempo(Callable<Void> funcion, String name, int sample) {
        try {
            long inicio = System.nanoTime();
            funcion.call();
            long fin = System.nanoTime();
            double duracion = fin - inicio;
            Results resultados = new Results(duracion, name, sample);
            return resultados;
        } catch (Exception e) {
            throw new RuntimeErrorException(null, "Error en la funcion");
        }
   }
}

