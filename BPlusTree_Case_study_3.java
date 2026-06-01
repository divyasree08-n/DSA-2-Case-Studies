class BPlusNode {

    boolean isLeaf;
    int[] keys;
    BPlusNode[] children;
    BPlusNode next;

    BPlusNode(boolean isLeaf, int[] keys) {
        this.isLeaf = isLeaf;
        this.keys = keys;
    }
}

public class BPlusTree_Case_study_3 {

    static int rangeCount(BPlusNode root, int lo, int hi) {

        BPlusNode node = root;

        // Descend to first leaf that may contain lo
        while (!node.isLeaf) {

            int i = 0;

            while (i < node.keys.length &&
                   lo >= node.keys[i]) {
                i++;
            }

            node = node.children[i];
        }

        int count = 0;

        // Scan forward only within range
        while (node != null) {

            for (int k : node.keys) {

                // stop immediately after hi
                if (k > hi)
                    return count;

                if (k >= lo && k <= hi)
                    count++;
            }

            node = node.next;
        }

        return count;
    }

    public static void main(String[] args) {

        // Creating sample leaf nodes

        BPlusNode leaf1 =
            new BPlusNode(true,
            new int[]{10,20,30,40});

        BPlusNode leaf2 =
            new BPlusNode(true,
            new int[]{50,60,70,80});

        BPlusNode leaf3 =
            new BPlusNode(true,
            new int[]{90,100,110,120});

        // Linking leaves
        leaf1.next = leaf2;
        leaf2.next = leaf3;

        // Root node
        BPlusNode root =
            new BPlusNode(false,
            new int[]{50,90});

        root.children =
            new BPlusNode[]{leaf1,leaf2,leaf3};

        int result =
            rangeCount(root,30,95);

        System.out.println(
            "Keys between 30 and 95 = "
            + result);
    }
}
    

