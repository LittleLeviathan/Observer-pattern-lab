public class MyTopicHeckler implements Observer {

    private String name;
    private Subject topic;
    private int aggressiveness;

    public MyTopicHeckler(String nm, int aggressiveness){
        this(nm, aggressiveness, null);
    }
    public MyTopicHeckler(String nm, int aggressiveness, Subject topic){
        this.name=nm;
        this.aggressiveness=aggressiveness;
        this.topic=topic;
    }

    @Override
    public void update() {
        String msg = (String) topic.getUpdate(this);
        if(msg == null){
            System.out.println(name+":: No new message");
        }else
            System.out.println(name+":: Consuming message::"+msg);
    }

    @Override
    public void setSubject(Subject sub) {
        this.topic=sub;
    }

}
