package padroes.projeto.factory;

public class Main {
    public static void main(String[] args) {

        InterfaceFactory fabrica = InterfaceFactory.getFactory("claro");

        Botao botao = fabrica.criarBotao();
        System.out.println(botao.renderizar());

        CampoTexto campoTexto = fabrica.criarCampoTexto();
        System.out.println(campoTexto.renderizar());

        InterfaceFactory fabricaEscura = InterfaceFactory.getFactory("escuro");

        Botao botaoEscuro = fabricaEscura.criarBotao();
        System.out.println(botaoEscuro.renderizar());

        CampoTexto campoTextoEscuro = fabricaEscura.criarCampoTexto();
        System.out.println(campoTextoEscuro.renderizar());
    }
}