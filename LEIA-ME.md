# Chainsaw Devils (Fabric 1.21.1)

## Compilar
1. Instale o JDK 21.
2. Dentro desta pasta, gere o wrapper do Gradle (precisa do Gradle instalado uma vez): `gradle wrapper --gradle-version 8.10`
   - Alternativa: baixe o template em https://fabricmc.net/develop/template, e copie `src/` + `fabric.mod.json` para dentro dele.
3. `./gradlew runClient`  -> abre o Minecraft para testar
4. `./gradlew build`      -> o .jar fica em `build/libs/chainsawdevils-1.0.0.jar` (NÃO o `-sources`)
5. Coloque o .jar + o Fabric API na pasta `mods` do Minecraft 1.21.1 com Fabric Loader.

## Jogar
Aba "Ovos de geração" (modo criativo): ovo da Makima e de cada demônio.
- Botão direito na Makima SEM demônio: ela invoca um demônio aleatório e diz o preço do contrato.
- Botão direito no demônio segurando o preço: contrato firmado, ele te segue e luta por você.
- Botão direito na Makima COM demônio: ela propõe que você seja o cachorro dela; clique de novo (em até 20s) para aceitar.
