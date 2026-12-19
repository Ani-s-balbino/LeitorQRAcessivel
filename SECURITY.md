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
- **Wi-Fi:** no anúncio automático da leitura, o aplicativo não fala a senha. Ao abrir, ele copia a senha para a área de transferência, marcada como sensível no Android 13 ou superior, e leva às configurações de Wi-Fi. Veja as limitações abaixo: a senha continua aparecendo na tela.
- **Entrada e saída do aplicativo:** só a tela inicial (`MainActivity`) é acessível a outros aplicativos, e apenas como ícone de abertura. Nenhuma tela recebe links nem dados de fora. O aplicativo não grava arquivos, fotos nem vídeos: os quadros da câmera são analisados na memória.
- **Preferências:** vibração, bipes, voz do aplicativo e o aviso de que a câmera já foi pedida ficam em `SharedPreferences` privado do aplicativo.

## Limitações conhecidas

- Ao abrir um link, um atalho de aplicativo (`esquema://...`) ou um mapa, o conteúdo do QR code passa para outro aplicativo, que pode acessar a internet. A segurança dessa etapa depende do aplicativo escolhido. Um QR code pode levar a um site de golpe: confira o endereço falado antes de abrir.
- A lista de esquemas bloqueados é fixa e não cobre todos os esquemas possíveis.
- **A senha de Wi-Fi não é secreta dentro do aplicativo.** O texto lido, incluindo a senha, aparece na tela do resultado e é lido pelo leitor de tela quando a pessoa chega ao cartão. O botão **Ler novamente** fala o conteúdo inteiro, inclusive a senha. Os botões **Copiar** e **Compartilhar** também usam o conteúdo completo. Quem usa o aplicativo perto de outras pessoas ou com a voz ligada deve saber disso.
- O cartão de contato também mostra e lê o conteúdo completo no **Ler novamente**.
- A senha de Wi-Fi copiada fica na área de transferência até ser substituída. Antes do Android 13, a marcação de conteúdo sensível não existe.
- Atalhos de aplicativo (`esquema://...`) que não estão na lista de bloqueio abrem direto no aplicativo que os trata, sem seletor e sem aviso, porque o esquema é arbitrário. O nome do aplicativo só aparece para um esquema declarado em `<queries>` no manifesto.
- A voz do aplicativo, quando ligada (vem desligada), usa o mecanismo de voz escolhido nas configurações do Android. O que esse mecanismo faz com o texto, por exemplo se processa a fala na nuvem, depende dele e não é controlado pelo aplicativo.
- O script `scripts/instalar-android.ps1` baixa o APK de teste da release do GitHub e o instala com `adb`, sem conferir hash ou assinatura do arquivo. A versão padrão do script (`v1.3.2`) é mais antiga que a do código (1.4.0). Use `-Versao` para escolher a versão e prefira baixar o APK da página de releases deste repositório.
- A versão de lançamento é gerada com `isMinifyEnabled = false` (sem ofuscação nem redução de código).

## Dependências

Em 19/12/2026, consultei a base pública OSV (api.osv.dev) para as nove dependências declaradas em `app/build.gradle.kts`, nas versões exatas: `core-ktx` 1.19.1, `appcompat` 1.8.0, `material` 1.14.0, `camera-core`, `camera-camera2`, `camera-lifecycle` e `camera-view` 1.7.0, `mlkit barcode-scanning` 17.3.0 e `junit` 4.13.2. A base não retornou nenhum aviso para elas. Isso tem limites: a cobertura da OSV para pacotes do Google Maven pode ser incompleta, as dependências indiretas, o plugin do Android (9.5.3) e o Gradle (9.9.2) não foram consultados, e o `gradle-wrapper.properties` não fixa o hash da distribuição do Gradle (`distributionSha256Sum`). Não executei o aplicativo nesta revisão.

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
