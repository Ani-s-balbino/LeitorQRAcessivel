# Leitor QR Acessível — identidade Ameixa e Cacau

O tema claro usa marfim, ameixa, rosa antigo e cacau. O tema escuro utiliza ameixa profunda e texto claro. As superfícies permanecem próximas aos tons neutros para não competir com o conteúdo do QR Code.

A implementação está em:
- `app/src/main/res/values/colors.xml`
- `app/src/main/res/values-night/colors.xml`
- `app/src/main/res/values/themes.xml`

Os nomes antigos dos recursos XML foram preservados nesta primeira alteração para não quebrar referências existentes, mas os valores representam os papéis semânticos atuais. O botão primário usa ameixa; os containers secundário e terciário recebem rosa e dourado. Erro continua vermelho e texto permanece independente da cor do status.

Foram preservados:
- Tema Material 3 DayNight.
- Texto de corpo 18sp.
- Alvos de toque de 52dp.
- Contraste de contorno, leitura e feedback.
- TalkBack e mensagens de estado por texto/áudio.

Como este aplicativo utiliza câmera, lanterna e feedback háptico, a cor deve permanecer discreta. Não cobrir a área de captura com decorações saturadas.
