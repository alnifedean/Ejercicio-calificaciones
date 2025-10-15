public class App {

	public static int[] crearCali(){
    int[] y = new int[101];
    for(int x=0; x<=100;x++){
      y[x]=x;
    }
    return y;
  }
	public static void main(String[] args) throws Exception {

		Calificacion calificacion = new Calificacion();
		int[] arregloCalif = App.crearCali();

		double promedioCalificaciones = calificacion.calcularPromedio(arregloCalif);
		System.out.println("Promedio: "+promedioCalificaciones);

		int[] minAndMax = calificacion.maxAndMin(arregloCalif);
		System.out.println("Min: "+minAndMax[0]+"  Max: "+minAndMax[1]);
	}
}
