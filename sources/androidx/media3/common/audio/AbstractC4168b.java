package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: BaseAudioProcessor.java */
/* renamed from: androidx.media3.common.audio.b */
/* loaded from: classes.dex */
public abstract class AbstractC4168b implements AudioProcessor {

    /* renamed from: b */
    public AudioProcessor.C4166a f22837b;

    /* renamed from: c */
    public AudioProcessor.C4166a f22838c;

    /* renamed from: d */
    public AudioProcessor.C4166a f22839d;

    /* renamed from: e */
    public AudioProcessor.C4166a f22840e;

    /* renamed from: f */
    public ByteBuffer f22841f;

    /* renamed from: g */
    public ByteBuffer f22842g;

    /* renamed from: h */
    public boolean f22843h;

    public AbstractC4168b() {
        ByteBuffer byteBuffer = AudioProcessor.f22824a;
        this.f22841f = byteBuffer;
        this.f22842g = byteBuffer;
        AudioProcessor.C4166a c4166a = AudioProcessor.C4166a.f22826e;
        this.f22839d = c4166a;
        this.f22840e = c4166a;
        this.f22837b = c4166a;
        this.f22838c = c4166a;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo18939a() {
        return this.f22840e != AudioProcessor.C4166a.f22826e;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: b */
    public boolean mo18940b() {
        return this.f22843h && this.f22842g == AudioProcessor.f22824a;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: d */
    public final void mo18942d() {
        this.f22843h = true;
        mo18958j();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: e */
    public ByteBuffer mo18943e() {
        ByteBuffer byteBuffer = this.f22842g;
        this.f22842g = AudioProcessor.f22824a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    /* renamed from: f */
    public final AudioProcessor.C4166a mo18944f(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException {
        this.f22839d = c4166a;
        this.f22840e = mo18956h(c4166a);
        return mo18939a() ? this.f22840e : AudioProcessor.C4166a.f22826e;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        this.f22842g = AudioProcessor.f22824a;
        this.f22843h = false;
        this.f22837b = this.f22839d;
        this.f22838c = this.f22840e;
        mo18957i();
    }

    /* renamed from: g */
    public final boolean m18955g() {
        return this.f22842g.hasRemaining();
    }

    /* renamed from: h */
    public abstract AudioProcessor.C4166a mo18956h(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException;

    /* renamed from: l */
    public final ByteBuffer m18960l(int i14) {
        if (this.f22841f.capacity() < i14) {
            this.f22841f = ByteBuffer.allocateDirect(i14).order(ByteOrder.nativeOrder());
        } else {
            this.f22841f.clear();
        }
        ByteBuffer byteBuffer = this.f22841f;
        this.f22842g = byteBuffer;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f22841f = AudioProcessor.f22824a;
        AudioProcessor.C4166a c4166a = AudioProcessor.C4166a.f22826e;
        this.f22839d = c4166a;
        this.f22840e = c4166a;
        this.f22837b = c4166a;
        this.f22838c = c4166a;
        mo18959k();
    }

    /* renamed from: i */
    public void mo18957i() {
    }

    /* renamed from: j */
    public void mo18958j() {
    }

    /* renamed from: k */
    public void mo18959k() {
    }
}
