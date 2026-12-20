/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package irrgarten;

import irrgarten.UI.GraphicUI;
import irrgarten.UI.UI;
import irrgarten.controller.Controller;
import javax.swing.SwingUtilities;

/**
 *
 * @author Alvaro Perez Sanchez y Adrian Hernando Leal
 */
public class IrrgartenGrafico {
    
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {      // permite inciar la interfaz grafica en el hilo de eventos de Swing
           Game game = new Game(2, false);
           UI view = new GraphicUI();
           Controller controller = new Controller(game, view);
           controller.play();
        });
    }
}
