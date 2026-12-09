package components.music;

/**
 * Immutable value describing a single song. Because a {@code Song} can never
 * change after construction, a {@code Playlist} can safely hand songs to and
 * receive songs from clients without creating harmful aliases.
 *
 * @param title
 *            the title of the song
 * @param artist
 *            the artist of the song
 * @param seconds
 *            the duration of the song in seconds
 */
public record Song(String title, String artist, int seconds) {

    /**
     * Creates a song.
     *
     * @requires title is not null and artist is not null and seconds >= 0
     */
    public Song {
        assert title != null : "Violation of: title is not null";
        assert artist != null : "Violation of: artist is not null";
        assert seconds >= 0 : "Violation of: seconds >= 0";
    }
}
