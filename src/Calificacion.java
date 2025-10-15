public class Calificacion {

  public double calcularPromedio(int[] x){
    int y=0;
    for(int i=0;i<x.length;i++){
      y+=x[i];
    }
    return y/x.length;
  }

  public int[] maxAndMin(int[] a){
    int min=0;
    int max=0;
    int[] z=new int[2];

    for(int i=0;i<a.length;i++){
      if (a[i]<min) {
        min=a[i];
      } else if (a[i]>max){
        max=a[i];
      }
    }
    z[0]=min;
    z[1]=max;
    return z;
  }
}
