public class SalaMultimidia extends SalaEstudo implements ComProjetor{
    private boolean projetLigado;

    public SalaMultimidia(String id, int capac) throws OperacaoSalaException{
        super(id, capac);
        projetLigado = false;
    }

    @Override 
    protected void validEntrar(int quant){
    }

    @Override 
    public void ligarProjetor() throws OperacaoSalaException{
        if (cOcupa() == 0){
            throw new OperacaoSalaException("Nao tem ninguem na sala");
        }
        if (projetLigado){
            throw new OperacaoSalaException("O projetor ja esta ligado");
        }

        projetLigado = true;
    }
}
