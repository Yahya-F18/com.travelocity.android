package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import java.io.IOException;
import p465o5.InterfaceC56990g;
import p505p5.InterfaceC59483f;

/* loaded from: classes.dex */
public interface HlsPlaylistTracker {

    public static final class PlaylistResetException extends IOException {

        /* renamed from: d */
        public final Uri f24032d;

        public PlaylistResetException(Uri uri) {
            this.f24032d = uri;
        }
    }

    public static final class PlaylistStuckException extends IOException {

        /* renamed from: d */
        public final Uri f24033d;

        public PlaylistStuckException(Uri uri) {
            this.f24033d = uri;
        }
    }

    /* renamed from: androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker$a */
    public interface InterfaceC4357a {
        /* renamed from: a */
        HlsPlaylistTracker mo20470a(InterfaceC56990g interfaceC56990g, InterfaceC4462b interfaceC4462b, InterfaceC59483f interfaceC59483f);
    }

    /* renamed from: androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker$b */
    public interface InterfaceC4358b {
        /* renamed from: a */
        void mo20471a();

        /* renamed from: f */
        boolean mo20472f(Uri uri, InterfaceC4462b.c cVar, boolean z14);
    }

    /* renamed from: androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker$c */
    public interface InterfaceC4359c {
        /* renamed from: j */
        void mo20407j(C4361b c4361b);
    }

    /* renamed from: a */
    long mo20458a();

    /* renamed from: b */
    void mo20459b(InterfaceC4358b interfaceC4358b);

    /* renamed from: c */
    void mo20460c(InterfaceC4358b interfaceC4358b);

    /* renamed from: d */
    void mo20461d(Uri uri, InterfaceC4435m.a aVar, InterfaceC4359c interfaceC4359c);

    /* renamed from: e */
    void mo20462e(Uri uri) throws IOException;

    /* renamed from: g */
    C4362c mo20463g();

    /* renamed from: h */
    void mo20464h(Uri uri);

    /* renamed from: i */
    boolean mo20465i(Uri uri);

    /* renamed from: j */
    boolean mo20466j();

    /* renamed from: k */
    boolean mo20467k(Uri uri, long j14);

    /* renamed from: l */
    void mo20468l() throws IOException;

    /* renamed from: m */
    C4361b mo20469m(Uri uri, boolean z14);

    void stop();
}
