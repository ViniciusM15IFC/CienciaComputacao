package Javamon;

import java.util.ArrayList;
import java.util.List;

public class Tipo {
    private String nome;
    private List<Tipo> superEfetivos;
    private List<Tipo> naoEfetivos;
    private List<Tipo> imunes;

    public Tipo(String nome)
    {
        this.nome = nome;
    }

    public void addSuperEfetivos(Tipo... tipos)
    {
        for (Tipo tipo : tipos)
        {
            if (superEfetivos == null)
            {
                superEfetivos = new ArrayList<>();
            }
            superEfetivos.add(tipo);
        }
    }

    public void addNaoEfetivos(Tipo... tipos)
    {
        for (Tipo tipo : tipos)
        {
            if (naoEfetivos == null)
            {
                naoEfetivos = new ArrayList<>();
            }
            naoEfetivos.add(tipo);
        }
    }
    public void addImunes(Tipo... tipos)
    {
        for (Tipo tipo : tipos)
        {
            if (imunes == null)
            {
                imunes = new ArrayList<>();
            }
            imunes.add(tipo);
        }
    }

    public List<Tipo> getNaoEfetivos() {
        return naoEfetivos;
    }

    public List<Tipo> getImunes() {
        return imunes;
    }

    public List<Tipo> getSuperEfetivos() {
        return superEfetivos;
    }
}
