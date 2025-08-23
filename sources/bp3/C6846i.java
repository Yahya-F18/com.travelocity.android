package bp3;

import java.util.concurrent.TimeUnit;

/* compiled from: Rate.java */
/* renamed from: bp3.i */
/* loaded from: classes10.dex */
public class C6846i {

    /* renamed from: a */
    public long f35758a;

    /* renamed from: b */
    public long f35759b;

    /* renamed from: c */
    public TimeUnit f35760c;

    /* compiled from: Rate.java */
    /* renamed from: bp3.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35761a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            f35761a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35761a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35761a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C6846i(long j14, long j15, TimeUnit timeUnit) {
        this.f35758a = j14;
        this.f35759b = j15;
        this.f35760c = timeUnit;
    }

    /* renamed from: a */
    public double m29488a() {
        int i14 = a.f35761a[this.f35760c.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? this.f35758a / this.f35760c.toSeconds(this.f35759b) : (this.f35758a / this.f35759b) * TimeUnit.SECONDS.toMillis(1L) : (this.f35758a / this.f35759b) * TimeUnit.SECONDS.toMicros(1L) : (this.f35758a / this.f35759b) * TimeUnit.SECONDS.toNanos(1L);
    }
}
