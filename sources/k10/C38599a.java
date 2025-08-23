package k10;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i10.C33484b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.am0;
import md0.bf1;
import md0.ec0;
import md0.ef1;
import md0.nk0;
import md0.pn3;
import md0.ql0;
import md0.sl0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43655j;
import r10.C63552n;

/* compiled from: EGDSDateRangePickerFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lk10/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__models", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__dateRangeFormat", "d", "__datePickerContent", "e", "__selectedEndDate", PhoneLaunchActivity.TAG, "__selectedStartDate", "g", "__validDaysLowerBoundInclusive", "h", "__validDaysUpperBoundInclusive", "i", "__submitButtonAnalytics", "j", "__startDateButtonAnalytics", "k", "__endDateButtonAnalytics", "l", "__clearDatesButtonAnalytics", "m", "__nextButtonAnalytics", "n", "__previousButtonAnalytics", "o", "__flexibleDateContent", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k10.a */
/* loaded from: classes15.dex */
public final class C38599a {

    /* renamed from: a */
    @NotNull
    public static final C38599a f149248a = new C38599a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __models;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateRangeFormat;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __datePickerContent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedEndDate;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedStartDate;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validDaysLowerBoundInclusive;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validDaysUpperBoundInclusive;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __submitButtonAnalytics;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __startDateButtonAnalytics;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __endDateButtonAnalytics;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clearDatesButtonAnalytics;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextButtonAnalytics;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __previousButtonAnalytics;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flexibleDateContent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("source", C46503v.m146498b(companion.m149368a())).m146484c());
        __models = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("template", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("models", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(pn3.INSTANCE.m155729a())))).m146486e(listM123518e).m146484c());
        __dateRangeFormat = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSDatePickerContent", C41062e.m123518e("EGDSDatePickerContent")).m146496c(C38602d.f149277a.m115468a()).m146494a());
        __datePickerContent = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Date", C41062e.m123518e("Date"));
        C43655j c43655j = C43655j.f174798a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43655j.m137091a()).m146494a());
        __selectedEndDate = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(c43655j.m137091a()).m146494a());
        __selectedStartDate = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(c43655j.m137091a()).m146494a());
        __validDaysLowerBoundInclusive = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(c43655j.m137091a()).m146494a());
        __validDaysUpperBoundInclusive = listM123530q6;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C63552n c63552n = C63552n.f253475a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c63552n.m197902a()).m146494a());
        __submitButtonAnalytics = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c63552n.m197902a()).m146494a());
        __startDateButtonAnalytics = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c63552n.m197902a()).m146494a());
        __endDateButtonAnalytics = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c63552n.m197902a()).m146494a());
        __clearDatesButtonAnalytics = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c63552n.m197902a()).m146494a());
        __nextButtonAnalytics = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c63552n.m197902a()).m146494a());
        __previousButtonAnalytics = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSDatePickerFlexibilityContent", C41062e.m123518e("EGDSDatePickerFlexibilityContent")).m146496c(C33484b.f126475a.m99368a()).m146494a());
        __flexibleDateContent = listM123530q13;
        C46499t c46499tM146484c3 = new C46499t.a(MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("clearButtonText", companion.m149368a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("dateFormat", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("dateRangeFormat", nk0.INSTANCE.m154451a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("datePickerContent", C46503v.m146497a(C46503v.m146498b(ql0.INSTANCE.m156260a()))).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("endDatePlaceholderText", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("firstDayOfWeek", C46503v.m146498b(am0.INSTANCE.m147324a())).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("footerText", companion.m149368a()).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("maxNumberOfDaysSelected", bf1.INSTANCE.m147782a()).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        C46499t c46499tM146484c12 = new C46499t.a("sameDaySelectionAllowed", C46503v.m146498b(companion2.m162790a())).m146484c();
        ec0.Companion companion3 = ec0.INSTANCE;
        C46499t c46499tM146484c13 = new C46499t.a("selectedEndDate", companion3.m149322a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("selectedStartDate", companion3.m149322a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("showClearDatesButton", companion2.m162790a()).m146484c();
        C46499t c46499tM146484c16 = new C46499t.a("startDatePlaceholderText", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a("validDaysLowerBoundInclusive", companion3.m149322a()).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c18 = new C46499t.a("validDaysUpperBoundInclusive", companion3.m149322a()).m146486e(listM123530q6).m146484c();
        a10.Companion companion4 = a10.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, c46499tM146484c16, c46499tM146484c17, c46499tM146484c18, new C46499t.a("submitButtonAnalytics", companion4.m147017a()).m146486e(listM123530q7).m146484c(), new C46499t.a("startDateButtonAnalytics", companion4.m147017a()).m146486e(listM123530q8).m146484c(), new C46499t.a("endDateButtonAnalytics", companion4.m147017a()).m146486e(listM123530q9).m146484c(), new C46499t.a("clearDatesButtonAnalytics", companion4.m147017a()).m146486e(listM123530q10).m146484c(), new C46499t.a("nextButtonAnalytics", companion4.m147017a()).m146486e(listM123530q11).m146484c(), new C46499t.a("previousButtonAnalytics", companion4.m147017a()).m146486e(listM123530q12).m146484c(), new C46499t.a("flexibleDateContent", sl0.INSTANCE.m158060a()).m146486e(listM123530q13).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m115465a() {
        return __root;
    }
}
