package turing.config;

import java.io.File;
import java.util.prefs.Preferences;

/**
 * Classe para salvar/recuperar as configurações do simulador via API preferences.
 * 
 * @author Leandro Ap. de Almeida
 * 
 * @since 1.0
 */
public final class Configuracoes {
    
    
    /**Objeto para acesso à API preferences.*/
    private static final Preferences prefs = Preferences.userNodeForPackage(
        Configuracoes.class
    );
    
    
    /**
     * Salvar o path do diretório do último arquivo aberto.
     * 
     * @param arquivo Arquivo aberto.
     */
    public static void salvarDiretorio(File arquivo) {
        
        prefs.put("diretorio", arquivo.getParent());
        
    }
    
    
    /**
     * Obter o path do diretório do último arquivo aberto salvo.
     * 
     * @return Path do diretório do último arquivo aberto salvo.
     */
    public static File obterDiretorio() {
        
        return new File(prefs.get("diretorio", "."));
        
    }
    
    
    /**
     * Salvar o modelo de fita selecionado na interface do simulador.
     * 
     * @param modelo Modelo de fita selecionado na interface do simulador.
     */
    public static void salvarModeloFita(int modelo) {
        
        prefs.putInt("modelo_fita", modelo);
        
    }
    
    
    /**
     * Obter o modelo de fita selecionado na interface do simulador.
     * 
     * @return Modelo de fita selecionado na interface do simulador.
     */
    public static int obterModeloFita() {
        
        return prefs.getInt("modelo_fita", 1);
        
    }
    
    
}
