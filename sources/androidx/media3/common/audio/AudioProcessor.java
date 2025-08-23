package androidx.media3.common.audio;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4197k0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import mm3.C52605m;

/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a */
    public static final ByteBuffer f22824a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {

        /* renamed from: d */
        public final C4166a f22825d;

        public UnhandledAudioFormatException(C4166a c4166a) {
            this("Unhandled input format:", c4166a);
        }

        public UnhandledAudioFormatException(String str, C4166a c4166a) {
            super(str + " " + c4166a);
            this.f22825d = c4166a;
        }
    }

    /* renamed from: androidx.media3.common.audio.AudioProcessor$a */
    public static final class C4166a {

        /* renamed from: e */
        public static final C4166a f22826e = new C4166a(-1, -1, -1);

        /* renamed from: a */
        public final int f22827a;

        /* renamed from: b */
        public final int f22828b;

        /* renamed from: c */
        public final int f22829c;

        /* renamed from: d */
        public final int f22830d;

        public C4166a(C4165a c4165a) {
            this(c4165a.f22790z, c4165a.f22789y, c4165a.f22756A);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C4166a)) {
                return false;
            }
            C4166a c4166a = (C4166a) obj;
            return this.f22827a == c4166a.f22827a && this.f22828b == c4166a.f22828b && this.f22829c == c4166a.f22829c;
        }

        public int hashCode() {
            return C52605m.m165272b(Integer.valueOf(this.f22827a), Integer.valueOf(this.f22828b), Integer.valueOf(this.f22829c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f22827a + ", channelCount=" + this.f22828b + ", encoding=" + this.f22829c + ']';
        }

        public C4166a(int i14, int i15, int i16) {
            this.f22827a = i14;
            this.f22828b = i15;
            this.f22829c = i16;
            this.f22830d = C4197k0.m19201I0(i16) ? C4197k0.m19270l0(i16, i15) : -1;
        }
    }

    /* renamed from: a */
    boolean mo18939a();

    /* renamed from: b */
    boolean mo18940b();

    /* renamed from: c */
    void mo18941c(ByteBuffer byteBuffer);

    /* renamed from: d */
    void mo18942d();

    /* renamed from: e */
    ByteBuffer mo18943e();

    /* renamed from: f */
    C4166a mo18944f(C4166a c4166a) throws UnhandledAudioFormatException;

    void flush();

    void reset();
}
