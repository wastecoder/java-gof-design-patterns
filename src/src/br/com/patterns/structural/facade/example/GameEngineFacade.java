package src.br.com.patterns.structural.facade.example;

public class GameEngineFacade {

    public void startGame() {
        SaveSystem saveSystem = new SaveSystem();
        SceneLoader sceneLoader = new SceneLoader();
        PlayerManager playerManager = new PlayerManager();
        SoundSystem soundSystem = new SoundSystem();
        HUD hud = new HUD();

        saveSystem.loadLastCheckpoint();
        sceneLoader.loadScene();
        playerManager.spawnPlayer();
        soundSystem.playBackgroundMusic();
        hud.initializeHUD();

        System.out.println("Game started successfully!");
    }

    public void saveProgress() {
        new SaveSystem().saveGame();
    }
}
