package model;

public class Posição {
    //boolean pra true ou false 
    boolean minaTrue = false;//se na posição tem mina, false define que por padrão não tem mina
    boolean revelada = false;//se a posição já foi revelada, false por padrão,não está revelada
    boolean bandeira = false;//se foi posicionado uma bandeira, false por padrão não foi posicionada
    int minaAoRedor = 0;//qntidade de minas ao redor
}
