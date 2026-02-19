package ProblemasArray;
import java.util.Arrays;
import java.util.List;

public class EjercicioArrays {
    
    public static void main(String[] args) {
        int numAlumnos = 40;
        Integer[] control = new Integer[numAlumnos];

        for(int i=0; i < control.length; i++){
            control[i] = (int)(Math.random()*11);
        }

        int[] extremos = obtenerExtremos(control);
        int[] listaClase = generarListaClase(numAlumnos);

        List notas = Arrays.asList(control);
        System.out.println("Mínimo es: " + extremos[0]);
        System.out.println("Máximo es: " + extremos[1]);
        System.out.println("Indice del mínimo es : " + (notas.indexOf(extremos[0]) + 1));
        System.out.println("Indice del máximo es : " + (notas.indexOf(extremos[1]) + 1));
        System.out.println("Lista de clase :" + Arrays.toString(listaClase));
        
        float[] calificaciones = calcularCalificaciones(control, numAlumnos);
        
        mostrarEstadisticas(calificaciones, numAlumnos);

        gestionarAprobadosSuspensos(calificaciones, numAlumnos);

        ejecutarInsercionManual();
    }

    public static int[] obtenerExtremos(Integer[] control) {
        int minNota = 0;
        int maxNota = 0;
        int postEval;
        postEval = 11;
        for(int i=0; i<control.length; i++){
            int preEval = control[i];
            if (preEval < postEval){
                minNota = preEval;
                postEval = control[i];
            }
        }
        postEval = 0;
        for(int i=0; i<control.length; i++){
            int preEval = control[i];
            if (preEval > postEval){
                maxNota = preEval;
                postEval = control[i];
            }
        }
        return new int[]{minNota, maxNota};
    }

    public static int[] generarListaClase(int numAlumnos) {
        int[] lista = new int[numAlumnos];
        for (int i = 0; i < numAlumnos; i++){
            lista[i] = i+1;
        }
        return lista;
    }

    public static float[] calcularCalificaciones(Integer[] control, int numAlumnos) {
        int[] practicas = new int[numAlumnos];
        float[] calificaciones = new float[numAlumnos];
        for(int i=0; i < practicas.length; i++){
            practicas[i] = (int)(Math.random()*11);
        }
        for(int i = 0; i<control.length; i++){
            calificaciones[i] = (((float) control[i] + (float) practicas[i]) / 2);
        }
        System.out.println("Prácticas      :" + Arrays.toString(practicas));
        System.out.println("Calificaciones :" + Arrays.toString(calificaciones));
        return calificaciones;
    }

    public static void mostrarEstadisticas(float[] calificaciones, int numAlumnos) {
        float[] estadistica = new float[10];
        for (int i=0; i<10; i++){
            float count = 0;
            for (int j=0; j<calificaciones.length; j++){
                if ((i < calificaciones[j]) && ((i+1) >= calificaciones[j] )) {
                    count += 1;
                }
            }
            if (count != 0){
                estadistica[i] = ( (float)count / numAlumnos);
            }else{ estadistica[i] = 0;}
            double sol = (Math.round(estadistica[i] * 10000.0)) / 100.0;
            System.out.println("Estadística nota tramo <=" + (i+1) + " = " + sol + "%");
        }
    }

    public static void gestionarAprobadosSuspensos(float[] calificaciones, int numAlumnos) {
        int[] aprobados = new int[numAlumnos];
        int[] suspensos = new int[numAlumnos];
        int countAprobados = 0;
        int countSuspensos = 0;
        for (int i=0; i<numAlumnos; i++){
            if (calificaciones[i] < 5){
                aprobados[i] = i;
                countAprobados += 1;
            }else{ 
                suspensos[i] = i;
                countSuspensos += 1;
            }
        }        
        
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
        System.out.println("Resumen aprobados: " + Arrays.toString(a));
        System.out.println("Resumen suspensos: " + Arrays.toString(s));
    }

    public static void ejecutarInsercionManual() {
        double[] calif = new double[40];
        for (int j=0; j<31; j++){
            calif[j] = (int)(Math.random()*11);
        }
        System.out.println("Nota antigua alumno nº4: " + calif[3]); 
        calif[3] = 6;
        System.out.println("Nota nueva   alumno nº4: " + calif[3]);
    }
}
