package ProblemaArray;
import java.util.Arrays;
import java.util.List;

public class EjercicioArrays {
    
    public static void main(String[] args) {
        int numAlumnos = 40;
        Integer[] control = new Integer[numAlumnos];
        int[] listaClase;
        int maxNota = 0;
        int minNota = 0;
        int indMaxNota, indMinNota;
        int postEval;

        // Genera notas random entre 1 y 10
        for(int i=0; i < control.length; i++){
            control[i] = (int)(Math.random()*11);
        }

        // Buscamos al mayor (mantiene la lógica original de minNota)
        postEval = 11;
        for(int i=0; i<control.length; i++){
            int preEval = control[i];
            if (preEval < postEval){
                minNota = preEval;
                postEval = control[i];
            }
        }

        // Buscamos al menor (mantiene la lógica original de maxNota)
        postEval = 0;
        for(int i=0; i<control.length; i++){
            int preEval = control[i];
            if (preEval > postEval){
                maxNota = preEval;
                postEval = control[i];
            }
        }

        listaClase = new int[numAlumnos];
        for (int i = 0; i < numAlumnos; i++){
            listaClase[i] = i+1;
        }

        List notas = Arrays.asList(control);
        indMinNota = notas.indexOf(minNota) + 1;
        indMaxNota = notas.indexOf(maxNota) + 1;

        System.out.println("Mínimo es: " + minNota);
        System.out.println("Máximo es: " + maxNota);
        System.out.println("Indice del mínimo es : " + indMinNota);
        System.out.println("Indice del máximo es : " + indMaxNota);
        System.out.println("Lista de clase :" + Arrays.toString(listaClase));
        System.out.println("Array de Notas :" + notas);
        
        // Llamada al segundo método para procesar el resto de la lógica
        procesarEstadisticas(control, numAlumnos);

        // Bloque final de inserción manual
        double[] calif = new double[40];
        for (int j=0; j<31; j++){
            calif[j] = (int)(Math.random()*11);
        }
        System.out.println("Nota antigua alumno nº4: " + calif[3]); 
        calif[3] = 6;
        System.out.println("Nota nueva   alumno nº4: " + calif[3]);
    }

    // Segundo método para simplificar el main
    public static void procesarEstadisticas(Integer[] control, int numAlumnos) {
        int[] practicas = new int[numAlumnos];
        float[] calificaciones = new float[numAlumnos];
        float[] estadistica = new float[10];

        for(int i=0; i < practicas.length; i++){
            practicas[i] = (int)(Math.random()*11);
        }

        for(int i = 0; i<control.length; i++){
            calificaciones[i] = (((float) control[i] + (float) practicas[i]) / 2);
        }

        System.out.println("Prácticas      :" + Arrays.toString(practicas));
        System.out.println("Calificaciones :" + Arrays.toString(calificaciones));
        
        for (int i=0; i<10; i++){
            float count = 0;
            for (int j=0; j<control.length; j++){
                if ((i < calificaciones[j]) && ((i+1) >= calificaciones[j] )) {
                    count += 1;
                }
            }
            if (count != 0){
                estadistica[i] = ( (float)count / numAlumnos);
            } else { 
                estadistica[i] = 0;
            }
            double sol = (Math.round(estadistica[i] * 10000.0)) / 100.0;
            System.out.println("Estadística nota tramo <=" + (i+1) + " = " + sol + "%");
        }

        int[] aprobados = new int[numAlumnos];
        int[] suspensos = new int[numAlumnos];
        int countAprobados = 0;
        int countSuspensos = 0;

        for (int i=0; i<numAlumnos; i++){
            if (calificaciones[i] < 5){
                aprobados[i] = i;
                countAprobados += 1;
            } else { 
                suspensos[i] = i;
                countSuspensos += 1;
            }
        }        

        System.out.println("Relación de aprobados por nº de lista: " + Arrays.toString(aprobados));
        System.out.println("Relación de suspensos por nº de lista: " + Arrays.toString(suspensos));

        int i = 0, x = 0;
        int[] a = new int[countAprobados];
        int[] s = new int[countSuspensos];

        while(i < aprobados.length){
            if(aprobados[i] != 0){
                a[x] = aprobados[i];
                x++;
            }
            i++;
        }
        
        i = x = 0;
        while(i < suspensos.length){
            if(suspensos[i] != 0){
                s[x] = suspensos[i];
                x++;
            }
            i++;
        }

        System.out.println("Resumen  de aprobados por nº de lista: " + Arrays.toString(a));
        System.out.println("Resumen  de aprobados por nº de lista: " + Arrays.toString(s));
    }
}