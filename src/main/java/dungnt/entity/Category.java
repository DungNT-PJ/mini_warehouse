package dungnt.entity;

import dungnt.util.ValidationUtils;

public class Category implements  BaseEntity<Integer>{
    private Integer id;
    private String name;
    private String description;

    public Category(int id, String name, String description) {
        this.id = ValidationUtils.requirePositive(id, "ID");
        this.name = ValidationUtils.requireNonBlank(name, "Name");
        this.description = description;
    }
    public Category(){
    }
    public Category(String name, String description){
        this.name = name;
        this.description = description;
    }
    @Override
    public Integer getID() {
        return this.id;
    }

    @Override
    public void setID(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Category{" + "ID=" + id + ", name='" + name + '\'' + ", description='" + description + '\'' + '}';
    }
}
