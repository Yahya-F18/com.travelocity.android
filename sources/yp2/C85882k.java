package yp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: CommonUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0016\u0010\f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\n¨\u0006\r"}, m122960d2 = {"Lyp2/k;", "", "<init>", "()V", "", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "J", "startTime", "endTime", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yp2.k */
/* loaded from: classes2.dex */
public final class C85882k {

    /* renamed from: a, reason: from kotlin metadata */
    public long startTime;

    /* renamed from: b, reason: from kotlin metadata */
    public long endTime;

    /* renamed from: a */
    public final long m269687a() {
        return this.endTime - this.startTime;
    }

    /* renamed from: b */
    public final void m269688b() {
        this.startTime = System.currentTimeMillis();
    }

    /* renamed from: c */
    public final void m269689c() {
        this.endTime = System.currentTimeMillis();
    }
}
