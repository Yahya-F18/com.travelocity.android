package androidx.media3.exoplayer;

/* loaded from: classes.dex */
public final class ExoTimeoutException extends RuntimeException {

    /* renamed from: d */
    public final int f23250d;

    public ExoTimeoutException(int i14) {
        super(m19550a(i14));
        this.f23250d = i14;
    }

    /* renamed from: a */
    public static String m19550a(int i14) {
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}
