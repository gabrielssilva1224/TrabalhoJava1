package controller;

import view.*;

public class NavegacaoController {

    public void abrirLogin() {
        javax.swing.SwingUtilities.invokeLater(() -> new LoginView().setVisible(true));
    }

    public void abrirHome() {
        javax.swing.SwingUtilities.invokeLater(() -> new HomeView().setVisible(true));
    }

    public void abrirFunc1() {
        javax.swing.SwingUtilities.invokeLater(() -> new Func1View().setVisible(true));
    }

    public void abrirFunc2() {
        javax.swing.SwingUtilities.invokeLater(() -> new Func2View().setVisible(true));
    }

    public void abrirFunc3() {
        javax.swing.SwingUtilities.invokeLater(() -> new Func3View().setVisible(true));
    }

    public void abrirFunc4() {
        javax.swing.SwingUtilities.invokeLater(() -> new Func4View().setVisible(true));
    }
}
