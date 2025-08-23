package p505p5;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.hls.playlist.C4361b;
import androidx.media3.exoplayer.hls.playlist.C4362c;
import androidx.media3.exoplayer.upstream.C4463c;
import java.util.List;
import p611t5.C71650b;

/* compiled from: FilteringHlsPlaylistParserFactory.java */
/* renamed from: p5.d */
/* loaded from: classes.dex */
public final class C59481d implements InterfaceC59483f {

    /* renamed from: a */
    public final InterfaceC59483f f236308a;

    /* renamed from: b */
    public final List<StreamKey> f236309b;

    public C59481d(InterfaceC59483f interfaceC59483f, List<StreamKey> list) {
        this.f236308a = interfaceC59483f;
        this.f236309b = list;
    }

    @Override // p505p5.InterfaceC59483f
    /* renamed from: a */
    public C4463c.a<AbstractC59482e> mo186027a() {
        return new C71650b(this.f236308a.mo186027a(), this.f236309b);
    }

    @Override // p505p5.InterfaceC59483f
    /* renamed from: b */
    public C4463c.a<AbstractC59482e> mo186028b(C4362c c4362c, C4361b c4361b) {
        return new C71650b(this.f236308a.mo186028b(c4362c, c4361b), this.f236309b);
    }
}
