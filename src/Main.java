public class Main {
    public static void main(String[] args) {
        DoubleyLinkedPlaylist playlist = new DoubleyLinkedPlaylist();
        playlist.addSong("Sting - Shape Of My Heart");
        playlist.addSong("Steelheart - Shes Gone");
        playlist.addSong("Bill Withers - Aint No Sunshine");


        playlist.printPlaylist();

        playlist.nextSong();
        playlist.nextSong();
        playlist.previousSong();
        playlist.previousSong();
        playlist.removeCurrent();
        playlist.printPlaylist();


    }
}
