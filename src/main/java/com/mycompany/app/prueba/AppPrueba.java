package com.mycompany.app.prueba;


import com.mycompany.app.prueba.vista.MenuPrincipal; 


public class AppPrueba {

    public static void main(String[] args) {
        
   
        MenuPrincipal ventana = new MenuPrincipal();
        
        // 3. Truco: Centramos la ventana en la pantalla del usuario
        ventana.setLocationRelativeTo(null);
        
        // 4. Hacemos visible el JFrame [cite: 88]
        ventana.setVisible(true);
    }
}