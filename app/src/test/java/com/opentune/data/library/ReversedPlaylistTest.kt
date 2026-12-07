package com.opentune.data.library

import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], application = android.app.Application::class)
class ReversedPlaylistTest {
    private fun ref(id: String) = SongRef(id, "Song $id", "Artist")

    @Test fun aReversedPlaylistPlaysLastSongFirstAndKeepsItsOwnOrder() {
        val p = LocalPlaylist("p", "Tej's", listOf(ref("a"), ref("b"), ref("c")))
        assertEquals(listOf("a", "b", "c"), p.ordered.map { it.videoId })
        val flipped = p.copy(reversed = true)
        assertEquals(listOf("c", "b", "a"), flipped.ordered.map { it.videoId })
        // What's stored, and sent to YouTube Music, doesn't change.
        assertEquals(listOf("a", "b", "c"), flipped.songs.map { it.videoId })
    }

    @Test fun theChoiceIsKeptAndCanBeUndone() {
        LibraryStore.init(RuntimeEnvironment.getApplication())
        val id = LibraryStore.createPlaylist("Reverse me")
        LibraryStore.setReversed(id, true)
        assertEquals(true, LibraryStore.playlist(id)!!.reversed)
        LibraryStore.setReversed(id, false)
        assertEquals(false, LibraryStore.playlist(id)!!.reversed)
        LibraryStore.deletePlaylist(id)
    }
}
