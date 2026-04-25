public class Lampada {
    private boolean ligada;

    public void setLigada(boolean situacao)
    {
        ligada = situacao;
    }

    public boolean getLigada()
    {
        return ligada;
    }

    public Lampada()
    {
        ligada = false;
        System.out.println("O método construtor foi executado");
    }

    public void ligar()
    {
        if(ligada)
        {
            System.out.println("A lâmpada já está lidaga! ");
        }
        else {
            ligada = true;
        }
    }

    public void desligar()
    {
        if(!ligada)
        {
            System.out.println("A lâmpada já está desligada!");
        }
        else {
            ligada = false;
        }

    }

    public void mostrarEstado()
    {
        if (ligada)
        {
            System.out.println("Ligada");
        }
        else
        {
            System.out.println("Desligada");
        }
    }
}

