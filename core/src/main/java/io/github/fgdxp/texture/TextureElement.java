package io.github.fgdxp.texture;

public enum TextureElement {
    BACKGROUND("background"),
    BUCKET("bucket"),
    DROP("drop");

    private String name;

    TextureElement(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
