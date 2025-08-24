
package model;

public class Tabuleiro {
    int linha;
    int coluna;
    int minas;  
    Posição[][] grid;//grid sever para fazer layots, usaremos para o tabuleiro

    Tabuleiro(int linha, int coluna, int minas){
        this.linha = linha;
        this.coluna = coluna;
        this.minas = minas;
        grid = new Posição[linha][coluna]; // cada lugar do layout vai ter uma Posição()
        for (int i = 0; i < linha; i++) { //anda por cada linha do tabuleiro, e o i é uma variável para usar o loop
            for (int j = 0; j < coluna; j++) {// atribui cada linha a uma coluna
                grid[i][j] = new Posição();//cria a posição no layout
    }
}
}
}