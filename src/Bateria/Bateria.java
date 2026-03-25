package Bateria;

public class Bateria {
    private int bateria;

    public Bateria(int bateria) {
        if ( this.bateria < 0 || this.bateria > 100 ){
            System.out.println("Bateria inválida, digite uma bateria entre 0 e 100");
        }else{
            this.bateria = bateria;
        }
    }

    public void exibeBateria(){
        if( this.bateria <= 20 ) {
            System.out.println("Bateria fraca");
        } else if( this.bateria <= 79 && this.bateria >= 21 ){
            System.out.println("Bateria ok");
        } else {
            System.out.println("Bateria cheia");
        }
    }


}
