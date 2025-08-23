package androidx.compose.foundation.pager;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;

/* compiled from: PagerSnapDistance.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/foundation/pager/z;", "Landroidx/compose/foundation/pager/y;", "", "pagesLimit", "<init>", "(I)V", "startPage", "suggestedTargetPage", "", "velocity", "pageSize", "pageSpacing", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIFII)I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "I", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.pager.z */
/* loaded from: classes.dex */
public final class C2301z implements InterfaceC2300y {

    /* renamed from: b, reason: from kotlin metadata */
    public final int pagesLimit;

    public C2301z(int i14) {
        this.pagesLimit = i14;
    }

    @Override // androidx.compose.foundation.pager.InterfaceC2300y
    /* renamed from: a */
    public int mo8616a(int startPage, int suggestedTargetPage, float velocity, int pageSize, int pageSpacing) {
        long j14 = startPage;
        return C41123b.m123979q(suggestedTargetPage, (int) C41123b.m123970h(j14 - this.pagesLimit, 0L), (int) C41123b.m123975m(j14 + this.pagesLimit, 2147483647L));
    }

    public boolean equals(Object other) {
        return (other instanceof C2301z) && this.pagesLimit == ((C2301z) other).pagesLimit;
    }

    public int hashCode() {
        return Integer.hashCode(this.pagesLimit);
    }
}
