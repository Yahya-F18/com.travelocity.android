package lo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;
import yp2.C85873b;
import yp2.C85876e;

/* compiled from: ActivitySearchFormTracker.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Llo2/b;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "Ll10/c0;", "searchButton", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll10/c0;)V", "Ll10/j;", "errorSummary", "b", "(Ll10/j;)V", "Ltz2/v;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lo2.b */
/* loaded from: classes2.dex */
public final class C44483b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    public C44483b(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: a */
    public final void m139984a(EGDSSearchFormButtonFragment searchButton) {
        C68042r.m213549l(this.tracking, C85876e.m269611a(searchButton));
    }

    /* renamed from: b */
    public final void m139985b(EGDSErrorSummaryFragment errorSummary) {
        C68042r.m213549l(this.tracking, errorSummary != null ? C85873b.m269603b(errorSummary) : null);
    }
}
