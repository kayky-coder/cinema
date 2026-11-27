public class Sala {
    
    private boolean [][] assentos;

    public Sala(int fileiras, int colunas) {
        this.assentos = new boolean[fileiras][colunas];
    }

    public void reservar(int fileira, int coluna){
        if(assentos.length - 1 < fileira || assentos[0].length - 1 < coluna
            || fileira < 0 || coluna < 0){
            System.out.println("Assento inválido");
        } else if(assentos[fileira][coluna]){
            System.out.println("Assento já reservado");
        } else {
            assentos[fileira][coluna] = true;
            System.out.println("Assento reservado com sucesso");
        }

    }

    public void cancelar(int fileira, int coluna){
    
         if(assentos.length - 1 < fileira || assentos[0].length - 1 < coluna
            || fileira < 0 || coluna < 0){
       System.out.println("Assento inválido");
        } else if(assentos[fileira][coluna]){
            assentos[fileira][coluna] = false;
            System.out.println("Reserva cancelada com sucesso");
        } else {
            System.out.println("Assento não está reservado");
        }

    }

    public void mostrarSala(){
        for(int i = 0; i < assentos.length; i++){
            for(int j = 0; j < assentos[i].length; j++){
                if(assentos[i][j]){
                    System.out.print("[X]");
                } else {
                    System.out.print("[ ]");
                }
            }
            System.out.println();
        }
    }

}
