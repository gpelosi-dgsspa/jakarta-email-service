package dgs.group.email.enums;

public enum BodyTypeEnum {

    TEXT_HTML ("text/html; charset=utf-8"),
    TEXT_PLAIN("text/plain; charset=utf-8");

    private final String bodyType;

    private BodyTypeEnum(String bodyType){
        this.bodyType=bodyType;
    }

    public String getDefinition(){
        return bodyType;
    }

}
