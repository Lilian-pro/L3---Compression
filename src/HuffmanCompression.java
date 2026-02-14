import java.util.Hashtable;
import java.util.LinkedList;
import java.io.IOException;



public class HuffmanCompression implements Compression{

    private Hashtable<Character, String> charToCode;
    private Hashtable<String, Character> codeToChar;

    public HuffmanCompression(){
        charToCode = new Hashtable<Character, String>();
        codeToChar = new Hashtable<String, Character>();
    }

    public static Hashtable<Character, Integer> countLetters(String data){
        Hashtable<Character, Integer> lettercount = new Hashtable<Character, Integer>();

        for(char c : data.toCharArray()){
            if(Character.isLetter(c) || c == ' ' || c == ',' || c == '.'){
                c = Character.toLowerCase(c);
                lettercount.put(c, lettercount.getOrDefault(c, 0) + 1);
            }
        }
        return lettercount;
    }

    public static Hashtable<String, Character> convertToHashtable(String input) {
        // Enlever les accolades
        input = input.substring(1, input.length() - 1);

        // Créer une nouvelle hashtable
        Hashtable<String, Character> table = new Hashtable<>();

        // Séparer la chaîne d'entrée par des virgules
        String[] pairs = input.split(", ");

        // Parcourir chaque paire et les ajouter à la hashtable
        for (String pair : pairs) {
            // Séparer la clé et la valeur par le signe "="
            String[] keyValue = pair.split("=");

            // La clé est la première partie
            String key = keyValue[0].trim();
            String valueStr = keyValue[1].trim();

            // Si la valeur n'est pas vide, on ajoute le caractère à la hashtable
            if (valueStr.length() > 0) {
                Character value = valueStr.charAt(0);
                table.put(key, value);
            } else {
                // Si la valeur est vide (par exemple, "1110= "), on peut choisir d'ajouter un caractère par défaut
                table.put(key, ' ');  // Par exemple, on peut ajouter un espace par défaut si la valeur est vide
            }
        }

        return table;
    }

    public byte[] compress(String data){
        
        Hashtable<Character, Integer> fc = countLetters(data);
        HuffmanNode tree = this.buildHuffmanTree(fc);

        String str = "";

        this.generateCodes(tree, str);

        for(char c : data.toCharArray()){
            str += charToCode.get(c);
        }
        return str.getBytes();
    }

    public String decompress(byte[] data){
        String str = new String(data);
        String temp = "";
        String result = "";
        
        try{
            codeToChar = convertToHashtable(FileManager.readFile("save.txt"));
        } catch (IOException e) {
            System.err.println("Erreur : " + e.getMessage());
        }

        while(!str.isEmpty()){
            temp += str.charAt(0);
            str = str.substring(1);
            //System.out.println("temp : "+temp);
            //System.out.println("str : "+str);

            if(codeToChar.containsKey(temp)){
                result += codeToChar.get(temp);
                temp = "";

            }

        }
        System.out.println("Voici le result : "+result);

        return result;
    }

    private void generateCodes(HuffmanNode root, String code){
        if(root != null){
            if(root.estFeuille()){
                charToCode.put(root.getNodeLetter(), code);
                //je veut save dans un file le code to char

                codeToChar.put(code, root.getNodeLetter());
                try{
                    FileManager.writeFile("save.txt", codeToChar.toString());
                } catch (IOException e) {
                    System.err.println("Erreur : " + e.getMessage());
                }
            }
            else{    
                generateCodes(root.leftchild, code + "0");
                generateCodes(root.rightchild, code + "1");
            
            }
        }

    }

    private HuffmanNode buildHuffmanTree(Hashtable<Character, Integer> frequencyTable){

        LinkedList<HuffmanNode> nodes =  new LinkedList<HuffmanNode>();
        
        for(Character c : frequencyTable.keySet()){
            HuffmanNode n = new HuffmanNode(c, frequencyTable.get(c));
            nodes.add(n);
            
        }
        
        HuffmanNode tree = HuffmanNode.createTree(nodes);
        return tree;
    }
    
    public static void main(String[] args) {
        String test = "fbdbsjkkvjhksbjvbsdkjbkjsvhdsjvbjk";
        HuffmanCompression hc = new HuffmanCompression();
        Hashtable<Character, Integer> fc= countLetters(test);
        //System.out.println(fc);
        HuffmanNode tree = hc.buildHuffmanTree(fc);

        hc.generateCodes(tree, "");
        System.out.println(hc.charToCode);
        byte[] truc = hc.compress(test);
        
        System.out.println(test);
        
        try {
            FileManager.writeFileBytes("test.txt", truc);
        } catch (Exception e) {System.out.println(e);}

        try{
            System.out.println(hc.decompress(FileManager.readFileBytes("test.txt")));
        }catch(Exception e){System.out.println(e);}

        System.out.println(hc.charToCode);

        System.out.println(hc.codeToChar);

    }
    
}
