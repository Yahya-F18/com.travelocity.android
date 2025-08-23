package p505p5;

import androidx.media3.exoplayer.hls.playlist.C4361b;
import androidx.media3.exoplayer.hls.playlist.C4362c;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser;
import androidx.media3.exoplayer.upstream.C4463c;

/* compiled from: DefaultHlsPlaylistParserFactory.java */
/* renamed from: p5.a */
/* loaded from: classes.dex */
public final class C59478a implements InterfaceC59483f {
    @Override // p505p5.InterfaceC59483f
    /* renamed from: a */
    public C4463c.a<AbstractC59482e> mo186027a() {
        return new HlsPlaylistParser();
    }

    @Override // p505p5.InterfaceC59483f
    /* renamed from: b */
    public C4463c.a<AbstractC59482e> mo186028b(C4362c c4362c, C4361b c4361b) {
        return new HlsPlaylistParser(c4362c, c4361b);
    }
}
