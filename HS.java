import java.util.HashSet;

class HS {
    public static void main(String[] args) {

        HashSet<Integer> ids = new HashSet<>();

        ids.add(101);
        ids.add(102);
        ids.add(103);
        ids.add(101);

        System.out.println(ids);

        ids.remove(102);

        System.out.println(ids);

        System.out.println(ids.contains(103));

        System.out.println(ids.size());
    }
}