package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.InterfaceC4182d;
import java.nio.ByteBuffer;
import p200e5.C24001d;
import p200e5.C24005f;
import p200e5.C24026w;
import p425m5.C46288v3;

/* loaded from: classes.dex */
public interface AudioSink {

    public static final class InitializationException extends Exception {

        /* renamed from: d */
        public final int f23283d;

        /* renamed from: e */
        public final boolean f23284e;

        /* renamed from: f */
        public final C4165a f23285f;

        public InitializationException(int i14, int i15, int i16, int i17, C4165a c4165a, boolean z14, Exception exc) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("AudioTrack init failed ");
            sb4.append(i14);
            sb4.append(" ");
            sb4.append("Config(");
            sb4.append(i15);
            sb4.append(", ");
            sb4.append(i16);
            sb4.append(", ");
            sb4.append(i17);
            sb4.append(")");
            sb4.append(" ");
            sb4.append(c4165a);
            sb4.append(z14 ? " (recoverable)" : "");
            super(sb4.toString(), exc);
            this.f23283d = i14;
            this.f23284e = z14;
            this.f23285f = c4165a;
        }
    }

    public static final class UnexpectedDiscontinuityException extends Exception {

        /* renamed from: d */
        public final long f23286d;

        /* renamed from: e */
        public final long f23287e;

        public UnexpectedDiscontinuityException(long j14, long j15) {
            super("Unexpected audio track timestamp discontinuity: expected " + j15 + ", got " + j14);
            this.f23286d = j14;
            this.f23287e = j15;
        }
    }

    public static final class WriteException extends Exception {

        /* renamed from: d */
        public final int f23288d;

        /* renamed from: e */
        public final boolean f23289e;

        /* renamed from: f */
        public final C4165a f23290f;

        public WriteException(int i14, C4165a c4165a, boolean z14) {
            super("AudioTrack write failed: " + i14);
            this.f23289e = z14;
            this.f23288d = i14;
            this.f23290f = c4165a;
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.AudioSink$a */
    public static final class C4246a {

        /* renamed from: a */
        public final int f23291a;

        /* renamed from: b */
        public final int f23292b;

        /* renamed from: c */
        public final int f23293c;

        /* renamed from: d */
        public final boolean f23294d;

        /* renamed from: e */
        public final boolean f23295e;

        /* renamed from: f */
        public final int f23296f;

        public C4246a(int i14, int i15, int i16, boolean z14, boolean z15, int i17) {
            this.f23291a = i14;
            this.f23292b = i15;
            this.f23293c = i16;
            this.f23294d = z14;
            this.f23295e = z15;
            this.f23296f = i17;
        }
    }

    /* renamed from: A */
    void mo19599A(boolean z14);

    /* renamed from: a */
    boolean mo19600a(C4165a c4165a);

    /* renamed from: b */
    boolean mo19601b();

    /* renamed from: c */
    void mo19602c();

    /* renamed from: d */
    void mo19603d(C24026w c24026w);

    /* renamed from: e */
    C24026w mo19604e();

    /* renamed from: f */
    void mo19605f();

    void flush();

    /* renamed from: h */
    void mo19607h(float f14);

    /* renamed from: i */
    void mo19608i(C24005f c24005f);

    /* renamed from: j */
    void mo19609j(InterfaceC4247b interfaceC4247b);

    /* renamed from: l */
    void mo19611l();

    /* renamed from: m */
    void mo19612m(C4165a c4165a, int i14, int[] iArr) throws ConfigurationException;

    /* renamed from: n */
    void mo19613n();

    /* renamed from: o */
    int mo19614o(C4165a c4165a);

    /* renamed from: p */
    default C4277i mo19615p(C4165a c4165a) {
        return C4277i.f23425d;
    }

    /* renamed from: q */
    boolean mo19616q();

    /* renamed from: r */
    void mo19617r(int i14);

    void reset();

    /* renamed from: s */
    boolean mo19618s(ByteBuffer byteBuffer, long j14, int i14) throws WriteException, InitializationException;

    /* renamed from: t */
    void mo19619t(C24001d c24001d);

    /* renamed from: u */
    void mo19620u() throws WriteException;

    /* renamed from: w */
    long mo19622w(boolean z14);

    /* renamed from: y */
    void mo19624y();

    public static final class ConfigurationException extends Exception {

        /* renamed from: d */
        public final C4165a f23282d;

        public ConfigurationException(Throwable th4, C4165a c4165a) {
            super(th4);
            this.f23282d = c4165a;
        }

        public ConfigurationException(String str, C4165a c4165a) {
            super(str);
            this.f23282d = c4165a;
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.AudioSink$b */
    public interface InterfaceC4247b {
        /* renamed from: f */
        void mo19631f(int i14, long j14, long j15);

        /* renamed from: i */
        void mo19634i();

        void onSkipSilenceEnabledChanged(boolean z14);

        /* renamed from: e */
        default void mo19630e() {
        }

        /* renamed from: g */
        default void mo19632g() {
        }

        /* renamed from: h */
        default void mo19633h() {
        }

        /* renamed from: j */
        default void mo19635j() {
        }

        /* renamed from: a */
        default void mo19626a(C4246a c4246a) {
        }

        /* renamed from: b */
        default void mo19627b(C4246a c4246a) {
        }

        /* renamed from: c */
        default void mo19628c(Exception exc) {
        }

        /* renamed from: d */
        default void mo19629d(long j14) {
        }
    }

    default void release() {
    }

    /* renamed from: g */
    default void mo19606g(InterfaceC4182d interfaceC4182d) {
    }

    /* renamed from: k */
    default void mo19610k(int i14) {
    }

    default void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
    }

    /* renamed from: x */
    default void m19623x(long j14) {
    }

    /* renamed from: z */
    default void mo19625z(C46288v3 c46288v3) {
    }

    /* renamed from: v */
    default void mo19621v(int i14, int i15) {
    }
}
