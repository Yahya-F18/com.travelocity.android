package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.C4176a;
import java.io.IOException;
import p632u5.C74793n;
import p632u5.C74794o;

/* compiled from: LoadErrorHandlingPolicy.java */
/* renamed from: androidx.media3.exoplayer.upstream.b */
/* loaded from: classes.dex */
public interface InterfaceC4462b {

    /* compiled from: LoadErrorHandlingPolicy.java */
    /* renamed from: androidx.media3.exoplayer.upstream.b$a */
    public static final class a {

        /* renamed from: a */
        public final int f24819a;

        /* renamed from: b */
        public final int f24820b;

        /* renamed from: c */
        public final int f24821c;

        /* renamed from: d */
        public final int f24822d;

        public a(int i14, int i15, int i16, int i17) {
            this.f24819a = i14;
            this.f24820b = i15;
            this.f24821c = i16;
            this.f24822d = i17;
        }

        /* renamed from: a */
        public boolean m21399a(int i14) {
            return i14 == 1 ? this.f24819a - this.f24820b > 1 : this.f24821c - this.f24822d > 1;
        }
    }

    /* compiled from: LoadErrorHandlingPolicy.java */
    /* renamed from: androidx.media3.exoplayer.upstream.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f24823a;

        /* renamed from: b */
        public final long f24824b;

        public b(int i14, long j14) {
            C4176a.m19070a(j14 >= 0);
            this.f24823a = i14;
            this.f24824b = j14;
        }
    }

    /* compiled from: LoadErrorHandlingPolicy.java */
    /* renamed from: androidx.media3.exoplayer.upstream.b$c */
    public static final class c {

        /* renamed from: a */
        public final C74793n f24825a;

        /* renamed from: b */
        public final C74794o f24826b;

        /* renamed from: c */
        public final IOException f24827c;

        /* renamed from: d */
        public final int f24828d;

        public c(C74793n c74793n, C74794o c74794o, IOException iOException, int i14) {
            this.f24825a = c74793n;
            this.f24826b = c74794o;
            this.f24827c = iOException;
            this.f24828d = i14;
        }
    }

    /* renamed from: b */
    b mo21394b(a aVar, c cVar);

    /* renamed from: c */
    long mo21395c(c cVar);

    /* renamed from: d */
    int mo21396d(int i14);

    /* renamed from: a */
    default void m21398a(long j14) {
    }
}
