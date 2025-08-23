package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.util.C4176a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: AudioProcessingPipeline.java */
/* renamed from: androidx.media3.common.audio.a */
/* loaded from: classes.dex */
public final class C4167a {

    /* renamed from: a */
    public final AbstractC55507l0<AudioProcessor> f22831a;

    /* renamed from: b */
    public final List<AudioProcessor> f22832b = new ArrayList();

    /* renamed from: c */
    public ByteBuffer[] f22833c = new ByteBuffer[0];

    /* renamed from: d */
    public AudioProcessor.C4166a f22834d;

    /* renamed from: e */
    public AudioProcessor.C4166a f22835e;

    /* renamed from: f */
    public boolean f22836f;

    public C4167a(AbstractC55507l0<AudioProcessor> abstractC55507l0) {
        this.f22831a = abstractC55507l0;
        AudioProcessor.C4166a c4166a = AudioProcessor.C4166a.f22826e;
        this.f22834d = c4166a;
        this.f22835e = c4166a;
        this.f22836f = false;
    }

    /* renamed from: a */
    public AudioProcessor.C4166a m18945a(AudioProcessor.C4166a c4166a) throws AudioProcessor.UnhandledAudioFormatException {
        if (c4166a.equals(AudioProcessor.C4166a.f22826e)) {
            throw new AudioProcessor.UnhandledAudioFormatException(c4166a);
        }
        for (int i14 = 0; i14 < this.f22831a.size(); i14++) {
            AudioProcessor audioProcessor = this.f22831a.get(i14);
            AudioProcessor.C4166a c4166aMo18944f = audioProcessor.mo18944f(c4166a);
            if (audioProcessor.mo18939a()) {
                C4176a.m19076g(!c4166aMo18944f.equals(AudioProcessor.C4166a.f22826e));
                c4166a = c4166aMo18944f;
            }
        }
        this.f22835e = c4166a;
        return c4166a;
    }

    /* renamed from: b */
    public void m18946b() {
        this.f22832b.clear();
        this.f22834d = this.f22835e;
        this.f22836f = false;
        for (int i14 = 0; i14 < this.f22831a.size(); i14++) {
            AudioProcessor audioProcessor = this.f22831a.get(i14);
            audioProcessor.flush();
            if (audioProcessor.mo18939a()) {
                this.f22832b.add(audioProcessor);
            }
        }
        this.f22833c = new ByteBuffer[this.f22832b.size()];
        for (int i15 = 0; i15 <= m18947c(); i15++) {
            this.f22833c[i15] = this.f22832b.get(i15).mo18943e();
        }
    }

    /* renamed from: c */
    public final int m18947c() {
        return this.f22833c.length - 1;
    }

    /* renamed from: d */
    public ByteBuffer m18948d() {
        if (!m18950f()) {
            return AudioProcessor.f22824a;
        }
        ByteBuffer byteBuffer = this.f22833c[m18947c()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        m18951g(AudioProcessor.f22824a);
        return this.f22833c[m18947c()];
    }

    /* renamed from: e */
    public boolean m18949e() {
        return this.f22836f && this.f22832b.get(m18947c()).mo18940b() && !this.f22833c[m18947c()].hasRemaining();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4167a)) {
            return false;
        }
        C4167a c4167a = (C4167a) obj;
        if (this.f22831a.size() != c4167a.f22831a.size()) {
            return false;
        }
        for (int i14 = 0; i14 < this.f22831a.size(); i14++) {
            if (this.f22831a.get(i14) != c4167a.f22831a.get(i14)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public boolean m18950f() {
        return !this.f22832b.isEmpty();
    }

    /* renamed from: g */
    public final void m18951g(ByteBuffer byteBuffer) {
        boolean z14;
        for (boolean z15 = true; z15; z15 = z14) {
            z14 = false;
            int i14 = 0;
            while (i14 <= m18947c()) {
                if (!this.f22833c[i14].hasRemaining()) {
                    AudioProcessor audioProcessor = this.f22832b.get(i14);
                    if (!audioProcessor.mo18940b()) {
                        ByteBuffer byteBuffer2 = i14 > 0 ? this.f22833c[i14 - 1] : byteBuffer.hasRemaining() ? byteBuffer : AudioProcessor.f22824a;
                        long jRemaining = byteBuffer2.remaining();
                        audioProcessor.mo18941c(byteBuffer2);
                        this.f22833c[i14] = audioProcessor.mo18943e();
                        z14 |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.f22833c[i14].hasRemaining();
                    } else if (!this.f22833c[i14].hasRemaining() && i14 < m18947c()) {
                        this.f22832b.get(i14 + 1).mo18942d();
                    }
                }
                i14++;
            }
        }
    }

    /* renamed from: h */
    public void m18952h() {
        if (!m18950f() || this.f22836f) {
            return;
        }
        this.f22836f = true;
        this.f22832b.get(0).mo18942d();
    }

    public int hashCode() {
        return this.f22831a.hashCode();
    }

    /* renamed from: i */
    public void m18953i(ByteBuffer byteBuffer) {
        if (!m18950f() || this.f22836f) {
            return;
        }
        m18951g(byteBuffer);
    }

    /* renamed from: j */
    public void m18954j() {
        for (int i14 = 0; i14 < this.f22831a.size(); i14++) {
            AudioProcessor audioProcessor = this.f22831a.get(i14);
            audioProcessor.flush();
            audioProcessor.reset();
        }
        this.f22833c = new ByteBuffer[0];
        AudioProcessor.C4166a c4166a = AudioProcessor.C4166a.f22826e;
        this.f22834d = c4166a;
        this.f22835e = c4166a;
        this.f22836f = false;
    }
}
