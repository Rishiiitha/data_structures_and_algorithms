class SmallestInfiniteSet {
    int num=1;
    Set<Integer>set=new HashSet<>();
    public SmallestInfiniteSet() {
        num=1;
        set=new HashSet<>(); 
    }
    public int popSmallest() {
        while(set.contains(num))num++;
        set.add(num);
        return num;
    }
    public void addBack(int num) {
        if(set.contains(num))set.remove(num);
        if(num<this.num)this.num=num;
        return;
    }
}

