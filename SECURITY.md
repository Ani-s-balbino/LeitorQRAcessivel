# Segurança

O Leitor QR Acessível (Android) ajuda pessoas cegas a encontrar e ler QR codes com voz, bipes e vibração. Ele lê conteúdo de códigos de terceiros, que deve ser tratado como não confiável. Esta revisão foi feita em 19/12/2026, lendo o código do repositório. Não houve auditoria de segurança independente nem teste de intrusão.

## Como o aplicativo funciona

- **Permissões:** o `AndroidManifest.xml` declara apenas `CAMERA` e `VIBRATE`. Não declara `INTERNET`, então o próprio aplicativo não abre conexões de rede.
- **Leitura:** o QR code é lido no aparelho, com a biblioteca ML Kit de leitura de códigos de barras (`com.google.mlkit:barcode-scanning`). Não há outro componente de rede nas dependências do aplicativo.
- **Dados guardados:** `allowBackup` está desligado e as regras de extração excluem backup na nuvem e transferência entre aparelhos.
- **Abrir só por ação da pessoa:** o conteúdo lido nunca é aberto sozinho. O aplicativo descreve o que encontrou e só abre algo quando a pessoa toca no botão de abrir ou no cartão do resultado.
- **Esquemas bloqueados:** endereços dos tipos `javascript`, `intent`, `file`, `content`, `android-app`, `data` e `vbscript` não são abertos. O aplicativo avisa por voz.
- **Links:** `http` e `https` abrem por meio do seletor de aplicativos do Android. Em `http`, o aplicativo avisa que a conexão não é segura. Endereços como `www.exemplo.com` viram `https`.
- **Outros tipos:** telefone abre o discador, sem ligar. E-mail e mensagem de texto abrem o rascunho em um aplicativo escolhido pela pessoa. Contato abre a tela de novo contato, sem salvar. Localização abre o mapa.
- **Wi-Fi:** o aplicativo não lê a senha em voz alta. Ao abrir, copia a senha para a área de transferência, marcada como sensível no Android 13 ou superior, e leva às configurações de Wi-Fi.

## Limitações conhecidas

- Ao abrir um link, um atalho de aplicativo (`esquema://...`) ou um mapa, o conteúdo do QR code passa para outro aplicativo, que pode acessar a internet. A segurança dessa etapa depende do aplicativo escolhido. Um QR code pode levar a um site de golpe: confira o endereço falado antes de abrir.
- A lista de esquemas bloqueados é fixa e não cobre todos os esquemas possíveis.
- A senha de Wi-Fi fica na área de transferência até ser substituída. Antes do Android 13, a marcação de conteúdo sensível não existe.
- A versão de lançamento é gerada com `isMinifyEnabled = false` (sem ofuscação nem redução de código).
- Não rodei uma auditoria de vulnerabilidades das dependências do Gradle, e não executei o aplicativo nesta revisão.

## O que reportar

- Conteúdo de um QR code que seja aberto, executado ou lido em voz alta de forma insegura, por exemplo um esquema que deveria estar bloqueado.
- Uso da câmera ou de outras permissões além do necessário.
- Envio de dados do aparelho ou do conteúdo lido para fora do aparelho sem aviso.
- Dependência com vulnerabilidade conhecida que afete o aplicativo.
- Credencial, chave de assinatura ou dado pessoal publicado por engano.

## Como reportar

1. Use a opção **Security**, depois **Report a vulnerability**, nesta página do repositório. Ela mantém o relato privado entre você e a mantenedora.
2. Descreva o que acontece, como reproduzir, a versão ou o commit afetado e o impacto que você imagina. Não coloque credenciais, tokens nem dados pessoais de terceiros no relato.
3. Não abra uma issue pública com detalhes que permitam explorar o problema.

## O que esperar

Os relatos são analisados pela mantenedora, que mantém este projeto sozinha e sem prazo contratual. Se o relato envolver uma credencial ou token exposto, revogue-o você mesma antes de qualquer outra providência: remover o arquivo do histórico não desfaz a exposição.

## Versões com suporte

Apenas a versão mais recente, no branch principal, recebe correções.
