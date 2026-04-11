package io.github.fgdxp.sounds;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

public class SoundHelper {
    private static final String DROP_SOUND = "drop.mp3";
    private static final String GAME_MUSIC = "music.mp3";

    private final Sound dropSound;
    private final Music gameMusic;

    public SoundHelper() {
        dropSound = Gdx.audio.newSound(Gdx.files.internal(DROP_SOUND));
        gameMusic = Gdx.audio.newMusic(Gdx.files.internal(GAME_MUSIC));
    }

    public void playDropSound() {
        dropSound.play();
    }

    public void startGameMusic() {
        gameMusic.setLooping(true);
        gameMusic.setVolume(.5f);
        gameMusic.play();
    }


}
