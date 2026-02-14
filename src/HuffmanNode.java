import java.util.Collections;
import java.util.LinkedList;

public class HuffmanNode implements Comparable<HuffmanNode>{
    public char letter;
    public Integer value;
    public HuffmanNode leftchild;
    public HuffmanNode rightchild;

    public HuffmanNode(char l, Integer v){
        letter = l;
        value = v;
    }

    public char getNodeLetter(){
        return letter;
    }

    public Integer getNodeValue(){
        return value;
    }


    public boolean estFeuille(){
        if(leftchild == null && rightchild == null)
            return true;
        return false;
    }


    public void addChild(HuffmanNode n){
        if(leftchild == null){
            leftchild = n;
            return;
        }
        else if(rightchild == null){
            rightchild = n;
            return;
        }    
    }

    @Override
    public int compareTo(HuffmanNode a){
        return Integer.compare(value, a.value);
    }

    public static HuffmanNode createTree(LinkedList<HuffmanNode> list){
        
        while(list.size() > 1){
            Collections.sort(list);
            HuffmanNode left = list.pop();
            HuffmanNode right = list.pop();
            HuffmanNode res = new HuffmanNode('#', left.value + right.value);
            
            res.addChild(left);
            res.addChild(right);
            list.add(res);
        }
        return list.getFirst(); 
    }


    public int getHeight() {
        int leftHeight = 0;
        int rightHeight = 0;

        if (this.leftchild != null) {
            leftHeight = this.leftchild.getHeight();
        }

        if (this.rightchild != null) {
            rightHeight = this.rightchild.getHeight();
        }

        return 1 + Math.max(leftHeight, rightHeight);
    }

    
    
    
    
    private void printTree(HuffmanNode root, StringBuilder sb) {
        printTree(root, "", true, sb);
    }
    
    private void printTree(HuffmanNode node, String prefix, boolean isLeft, StringBuilder sb) {
        if (node != null) {
            sb.append(prefix).append(isLeft ? "├── " : "└── ").append(node.value).append(" (").append(node.letter).append(")\n");
            printTree(node.leftchild, prefix + (isLeft ? "│   " : "    "), true, sb);
            printTree(node.rightchild, prefix + (isLeft ? "│   " : "    "), false, sb);
        }
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        printTree(this, sb);
        return sb.toString();
    }
    /*
    public static void main(String[] args) {
        
        HuffmanNode a = new HuffmanNode('a', 15);
        HuffmanNode b = new HuffmanNode('b', 7);
        HuffmanNode c = new HuffmanNode('c', 6);
        HuffmanNode d = new HuffmanNode('d', 6);
        HuffmanNode e = new HuffmanNode('e', 6);

        LinkedList<HuffmanNode> tab =  new LinkedList<HuffmanNode>();
        tab.add(a);
        tab.add(c);
        tab.add(d);
        tab.add(b);
        tab.add(e);

        
        HuffmanNode tree = createTree(tab);
        System.out.println(tree);
        
    }
    */
}

