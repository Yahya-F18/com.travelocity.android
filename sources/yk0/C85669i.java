package yk0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: CheckoutTimer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lyk0/i;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "b", "()J", "J", "startTime", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk0.i */
/* loaded from: classes17.dex */
public final class C85669i {

    /* renamed from: a, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: a */
    public final void m269103a() {
        this.startTime = System.currentTimeMillis();
    }

    /* renamed from: b */
    public final long m269104b() {
        if (this.startTime == 0) {
            return -1L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
        this.startTime = 0L;
        return jCurrentTimeMillis;
    }
}
