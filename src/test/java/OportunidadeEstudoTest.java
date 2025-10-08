import org.example.BolsaEstudo;
import org.example.OportunidadeEstudo;
import org.junit.Assert;
import org.junit.Test;

import java.lang.annotation.Target;

public class OportunidadeEstudoTest {
    private final OportunidadeEstudo op = new OportunidadeEstudo();
    private static final double DELTA = 0.00001;

    @Test
    public void bolsa90(){
        BolsaEstudo bs = new BolsaEstudo(1500,9.5,"Graduação");
        //ERRO PROPOSITAL
        Assert.assertEquals(90, op.calcularBolsa(bs),DELTA);
        }

    @Test
    public void bolsa50(){
        BolsaEstudo bs = new BolsaEstudo(3500,8.5,"Pós");
        Assert.assertEquals(50, op.calcularBolsa(bs),DELTA);
    }

    @Test
    public void bolsa35(){
        BolsaEstudo bs = new BolsaEstudo(4500,7.0,"Curso técnico");
        Assert.assertEquals(35, op.calcularBolsa(bs),DELTA);
    }

    @Test
    public void semBolsa(){
        BolsaEstudo bs = new BolsaEstudo(5000,5,"Graduação");
        Assert.assertEquals(0, op.calcularBolsa(bs),DELTA);
    }

    @Test
    public void bolsa100(){
        BolsaEstudo bs = new BolsaEstudo(1000,10,"Curso técnico");
        //ERRO PROPOSITAL
        Assert.assertEquals(100, op.calcularBolsa(bs),DELTA);
    }

    }


