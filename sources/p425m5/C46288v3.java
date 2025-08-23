package p425m5;

import android.media.metrics.LogSessionId;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;

/* compiled from: PlayerId.java */
/* renamed from: m5.v3 */
/* loaded from: classes.dex */
public final class C46288v3 {

    /* renamed from: b */
    public static final C46288v3 f185628b;

    /* renamed from: a */
    public final a f185629a;

    /* compiled from: PlayerId.java */
    /* renamed from: m5.v3$a */
    public static final class a {

        /* renamed from: b */
        public static final a f185630b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* renamed from: a */
        public final LogSessionId f185631a;

        public a(LogSessionId logSessionId) {
            this.f185631a = logSessionId;
        }
    }

    static {
        f185628b = C4197k0.f23020a < 31 ? new C46288v3() : new C46288v3(a.f185630b);
    }

    public C46288v3() {
        C4176a.m19076g(C4197k0.f23020a < 31);
        this.f185629a = null;
    }

    /* renamed from: a */
    public LogSessionId m145917a() {
        return ((a) C4176a.m19074e(this.f185629a)).f185631a;
    }

    public C46288v3(LogSessionId logSessionId) {
        this(new a(logSessionId));
    }

    public C46288v3(a aVar) {
        this.f185629a = aVar;
    }
}
