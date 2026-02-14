# L3 POO - TP3 : Compression et Décompression avec Huffman

## **Description**
Ce projet implémente un algorithme de compression et de décompression basé sur les arbres de Huffman.

## **Structure**
- `hints/` : Documents d'accompagnement (rapport type, guide des bonnes pratiques).  
- `TP/TP3_HuffmanAlgorithm.pdf` : Sujet détaillé du TP.  

## **Prérequis**
- Java JDK 11+  
- Maven (si utilisé pour la gestion des dépendances)  

## **Instructions**
1. Clonez le projet :  
   ```bash
   git clone https://git.univ-lemans.fr/<votre_depôt>.git
   cd <votre_depôt>

2. Compilez et exécutez :  
   ```bash
   javac -cp lib/commons-cli-1.4.jar -d bin src/*.java -Xlint:unchecked
   # Pour compresser
   java -cp lib/commons-cli-1.4.jar:bin Main --compress -i input.txt -o compressed.bin
   # Pour décompresser
   java -cp lib/commons-cli-1.4.jar:bin Main --decompress -i compressed.bin -o output.txt
   ```
3. Vérifiez les fichiers générés (`compressed.bin` et `output.txt`).

## **Auteurs**
- Eliott : [REMARS, Eliott.Remars.Etu@univ-lemans.fr]  
- Lilian : [COLLA, Lilian.Colla.Etu@univ-lemans.fr]  
- Sini : [AGHILAS]  
```

