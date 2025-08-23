package kq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e20.PackagesSearchFormFragment;
import e20.PackagesSearchFormSelectionItem;
import kotlin.C73824t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSErrorSummaryFragment;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSecondaryButtonSwapperFragment;
import l10.EgdsSearchFormInputField;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EgdsSearchFormTravelersField;
import q10.SearchFormClientSideAnalyticsFragment;
import s72.C68042r;
import tz2.InterfaceC74590v;
import yp2.C85873b;
import yp2.C85876e;
import yp2.C85877f;
import yp2.C85878g;
import yp2.C85879h;
import yp2.C85880i;

/* compiled from: PackagesTracker.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J!\u0010)\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010+¨\u0006,"}, m122960d2 = {"Lkq2/c;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "Ll10/c0;", "searchButton", "", "h", "(Ll10/c0;)V", "Le20/a$b;", "errorSummary", "i", "(Le20/a$b;)V", "Le20/r;", "triggeredPackage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Le20/r;)V", "Lq10/a;", "checkBox", "g", "(Lq10/a;)V", "Ln10/a;", "location", "e", "(Ln10/a;)V", "d", "b", "Ll10/g1;", "swapper", "j", "(Ll10/g1;)V", "Lq10/k1;", "travelers", PhoneLaunchActivity.TAG, "(Lq10/k1;)V", "", "optionValue", "Ll10/q1;", "cabinClass", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ll10/q1;)V", "Ltz2/v;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kq2.c */
/* loaded from: classes2.dex */
public final class C41553c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    public C41553c(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: a */
    public final void m130940a(String optionValue, EgdsSearchFormInputField cabinClass) {
        C68042r.m213549l(this.tracking, C85877f.m269617f(cabinClass, optionValue));
    }

    /* renamed from: b */
    public final void m130941b(EgdsSearchFormLocationField location) {
        C68042r.m213549l(this.tracking, C85878g.m269618a(location));
    }

    /* renamed from: c */
    public final void m130942c(PackagesSearchFormSelectionItem triggeredPackage) {
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        if (triggeredPackage != null) {
            InterfaceC74590v interfaceC74590v = this.tracking;
            PackagesSearchFormSelectionItem.SelectedAnalytics selectedAnalytics = triggeredPackage.getSelectedAnalytics();
            C68042r.m213549l(interfaceC74590v, (selectedAnalytics == null || (searchFormClientSideAnalyticsFragment = selectedAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) ? null : C73824t.m232872d(searchFormClientSideAnalyticsFragment));
        }
    }

    /* renamed from: d */
    public final void m130943d(EgdsSearchFormLocationField location) {
        C68042r.m213549l(this.tracking, C85878g.m269620c(location));
    }

    /* renamed from: e */
    public final void m130944e(EgdsSearchFormLocationField location) {
        C68042r.m213549l(this.tracking, C85878g.m269622e(location));
    }

    /* renamed from: f */
    public final void m130945f(EgdsSearchFormTravelersField travelers) {
        C68042r.m213549l(this.tracking, C85879h.m269633E(travelers));
    }

    /* renamed from: g */
    public final void m130946g(EGDSBasicCheckBoxFragment checkBox) {
        if (checkBox != null) {
            C68042r.m213549l(this.tracking, C85879h.m269647S(checkBox.getState()) ? C85878g.m269619b(checkBox) : C85878g.m269627j(checkBox));
        }
    }

    /* renamed from: h */
    public final void m130947h(EGDSSearchFormButtonFragment searchButton) {
        C68042r.m213549l(this.tracking, C85876e.m269611a(searchButton));
    }

    /* renamed from: i */
    public final void m130948i(PackagesSearchFormFragment.ErrorSummary errorSummary) {
        EGDSErrorSummaryFragment eGDSErrorSummaryFragment;
        C68042r.m213549l(this.tracking, (errorSummary == null || (eGDSErrorSummaryFragment = errorSummary.getEGDSErrorSummaryFragment()) == null) ? null : C85873b.m269603b(eGDSErrorSummaryFragment));
    }

    /* renamed from: j */
    public final void m130949j(EGDSSecondaryButtonSwapperFragment swapper) {
        C68042r.m213549l(this.tracking, C85880i.m269678a(swapper));
    }
}
