package controller;

public class Operacao {
	public Operacao()
	{
		super();
	}
	public int mdc(int x, int y) 
	{
	    if (y == 0) //condicao de parada
	    {
	        return x;
	    }
	    return mdc(y, x % y); //chamada de passo
	}
}
