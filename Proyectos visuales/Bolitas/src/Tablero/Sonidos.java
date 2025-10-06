/**********************************************************************/
/* Autor: Francisco I. Leyva
 * P?gina web: http://www.panchosoft.com
 * Correo electr?nico: yagami_2@hotmail.com
 *
 *
/**********************************************************************/
package Tablero;

import java.applet.AudioClip;

public class Sonidos {
    /*Objeto audioclip*/
    AudioClip sonido;
    boolean silencio = false;
    
    /*Crea una nueva instancia de sonidos.*/
    public Sonidos() {
    }
    /*M?todo que imprime un sonido al error.*/
    public void sonidoFicha(){
        sonido = java.applet.Applet.newAudioClip( getClass().getResource("/Sonidos/tecla.wav") );
	if ( !silencio ) sonido.play();
    }
	
    /*M?todo que imprime un sonido al ganar.*/
    public void Exploto(){
	sonido = java.applet.Applet.newAudioClip( getClass().getResource("/Sonidos/exploto.wav" ) );
	if ( !silencio ) sonido.play();
    }
	
    /*M?todo que imprime un sonido al perder.*/
    public void Error(){
	sonido = java.applet.Applet.newAudioClip( getClass().getResource("/Sonidos/badmove.wav" ) );
	if (!silencio ) sonido.play();
    }
    
    public void Perdio(){
        sonido = java.applet.Applet.newAudioClip(getClass().getResource("/Sonidos/perdio.wav"));
        if(!silencio) sonido.play();
    }
    
    public void Recorrido(){
         sonido = java.applet.Applet.newAudioClip(getClass().getResource("/Sonidos/tocatecla.wav"));
        if(!silencio) sonido.play();
    }
}
