package io.github.fgdxp.texture;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.utils.Disposable;

public class DropAtlas implements Disposable {

    private static final String DROP_ATLAS_PATH = "output/drop.atlas";
    private final TextureAtlas dropAtlas;

    public DropAtlas() {
        dropAtlas = new TextureAtlas(DROP_ATLAS_PATH);
    }

    public TextureAtlas.AtlasRegion getRegion(TextureElement element) {
        TextureAtlas.AtlasRegion region = dropAtlas.findRegion(element.getName());
        if(region == null) throw new IllegalArgumentException("Region not found: " + element.getName());
        return region;
    }

    public Sprite createSprite(TextureElement element) {
        Sprite sprite = dropAtlas.createSprite(element.getName());
        if(sprite == null) throw new IllegalArgumentException("Sprite not found: " + element.getName());
        return sprite;
    }

    @Override
    public void dispose() {
        dropAtlas.dispose();
    }
}
