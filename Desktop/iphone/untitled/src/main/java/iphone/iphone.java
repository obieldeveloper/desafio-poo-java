import iphone.aplicativos.AparelhoTelefonico;
import iphone.aplicativos.NavegadorNaInternet;
import iphone.aplicativos.Reprodutor;

class Iphone {
    public static void main(String[] args) {

        AparelhoTelefonico ap = new AparelhoTelefonico() {
            @Override
            public void ligar(String numero) {
                System.out.println("Ligando para " + numero);
            }

            @Override
            public void atender() {
                System.out.println("Atendendo");
            }

            @Override
            public void iniciarCorreioVoz() {
                System.out.println("Iniciando correio de voz");
            }
        };

        NavegadorNaInternet nv = new NavegadorNaInternet() {
            @Override
            public void exibirPagina(String url) {
                System.out.println("Exibindo página: " + url);
            }

            @Override
            public void adicionarNovaAba() {
                System.out.println("Nova aba aberta");
            }

            @Override
            public void atualizarPagina() {
                System.out.println("Atualizando página");
            }
        };

        Reprodutor rp = new Reprodutor() {
            @Override
            public void tocar() {
                System.out.println("Tocando música");
            }

            @Override
            public void PausarMusica() {
                System.out.println("Música pausada");
            }

            @Override
            public void selecionarMusica(String musica) {
                System.out.println("Selecionando: " + musica);
            }
        };

        // Testando
        ap.ligar("81999999999");
        nv.exibirPagina("google.com");
        rp.tocar();
    }
}