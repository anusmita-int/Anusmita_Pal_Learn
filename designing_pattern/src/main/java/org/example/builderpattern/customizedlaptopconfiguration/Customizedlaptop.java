package org.example.builderpattern.customizedlaptopconfiguration;

public class Customizedlaptop {
    private String processor;
    private int ram;
    private int storage;
    private String operatingSystem;
    Customizedlaptop(Builder builder)
    {
        this.processor=builder.processor;
        this.operatingSystem=builder.operatingSystem;
        this.ram=builder.ram;
        this.storage=builder.storage;
    }
    static class Builder{
        private String processor;
        private int ram;
        private int storage;
        private String operatingSystem;
        Builder processor(int ram)
        {
            this.processor=processor;
            return this;
        }
        Builder ram(int ram)
        {
           this.ram=ram;
           return  this;
        }
        Builder storage(int storage)
        {
            this.storage=storage;
            return this;
        }
        Builder operatingSystem( String operatingSystem)
        {
            this.operatingSystem=operatingSystem;
            return this;
        }
        public Customizedlaptop Build()
        {
            System.out.println(ram);
            return new Customizedlaptop(this);
        }



    }
    @Override
    public String toString() {
        return "Customizedlaptop{" +
                "processor='" + processor + '\'' +
                ", ram=" + ram +
                ", storage=" + storage +
                ", operatingSystem='" + operatingSystem + '\'' +
                '}';
    }
}
