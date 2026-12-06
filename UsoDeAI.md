# Declaração de Uso de Inteligência Artificial

- **a. Ferramenta(s) utilizada(s) e respetiva versão:**
  - Google Gemini (interface web / caderno, modelo de 2026).

- **b. Finalidade do uso:**
  - Apoio no desenho da arquitetura orientada a objetos (hierarquias de classes, classes abstratas, interfaces e enumerações) para evitar duplicação de código e facilitar a extensão do jogo com novos objetos, personagens e comportamentos.
  - Apoio no desenvolvimento e depuração (debugging) da lógica de movimentação, colisões, empurrão de objetos, transições de nível, reinício e leitura/avaliação de regras no motor de jogo.
  - Apoio na estruturação e revisão do código e da documentação para cumprir os requisitos do projeto de POO.

- **c. Secção ou secções e/ou elementos do código onde foi utilizada:**
 - Hierarquia de classes e interfaces (objects.*): Estruturação da base GeneralObject, StaticObject e MovableObject (ou PushableObject), definição da interface Pushable, classe abstrata Character (com contador de movimentos e turn(Direction)), subclasses como Baba, Ghost, Box, Rock, Flag e palavras (WordObject, WordBox, WordIs, WordMove, WordStop, WordWin), bem como o enum BoxRules.

  - Lógica de desenvolvimento e motor de jogo (Room, GameEngine e classes auxiliares): Implementação e ajustes na lógica de movimento (playerMove / moveCharacter), verificação de limites e posições livres, empurrão de objetos, regras de vitória/derrota/bloqueio, passagem e reinício de níveis e integração com ImageGUI/ImageTile e update().