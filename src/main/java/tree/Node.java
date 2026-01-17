package tree;

//tree structure

//nodes: leaf node (final answer) or decision node (i.e. number>0 / split rule then go left)

public class Node {

    int splitFeatureIndex; // the index of a column (i.e. dark energy)
    double splitValue; // threshold value

    Double leafValue;

    //references to the child branches
    private Node left;
    private Node right;

    //2 constructors, one for leaf node, one for decision node

    //leaf node constructor
    public Node (double leafValue){
        this.leafValue = leafValue;
    }

    // decision node constructor
    public Node (int splitFeatureIndex, double splitValue){
        this.splitFeatureIndex = splitFeatureIndex;
        this.splitValue = splitValue;
        this.left = left;
        this.right = right;

    }

    // return true only if the leaf value is not null.
    public boolean isLeaf() {
        return leafValue != null;
    }

    public int getSplitFeatureIndex() { return splitFeatureIndex; }

    public double getSplitValue() { return splitValue; }

    public Node getLeft() { return left; }
    public void setLeft(Node left) { this.left = left; }

    public Node getRight() { return right; }
    public void setRight(Node right) { this.right = right; }

    public Double getLeafValue() { return leafValue; }
}
