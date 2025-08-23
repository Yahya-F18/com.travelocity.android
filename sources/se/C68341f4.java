package se;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bm0;
import md0.ef1;
import md0.hk0;
import md0.k90;
import md0.ma0;
import md0.r60;
import md0.sn3;
import md0.sp0;
import md0.tn3;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31887f;
import p288he.C31933q1;
import p288he.C31952v0;
import p288he.C31960x1;

/* compiled from: CreditCardApplicationBenefitDetailSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lse/f4;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onEGDSStylizedText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__benefitHeading", "d", "__subHeading", "e", "__styledDescription", PhoneLaunchActivity.TAG, "__showMorePeek", "g", "__intermediateHeading", "h", "__badge", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.f4 */
/* loaded from: classes13.dex */
public final class C68341f4 {

    /* renamed from: a */
    @NotNull
    public static final C68341f4 f273616a = new C68341f4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSStylizedText;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __benefitHeading;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subHeading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __styledDescription;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __showMorePeek;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __intermediateHeading;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: j */
    public static final int f273625j;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146482a("stylizedText").m146484c(), new C46499t.a("theme", sn3.INSTANCE.m158101a()).m146482a("stylizedTheme").m146484c(), new C46499t.a("size", companion.m149368a()).m146482a("stylizedSize").m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, tn3.INSTANCE.m158686a()).m146484c(), new C46499t.a("decorative", bm0.INSTANCE.m147872a()).m146484c());
        __onEGDSStylizedText = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationSizedHeading", C41062e.m123518e("CreditCardApplicationSizedHeading")).m146496c(C68484q4.f274364a.m214392a()).m146494a(), new C46501u.a("EGDSLoyaltyBadge", C41062e.m123518e("EGDSLoyaltyBadge")).m146496c(C31952v0.f120101a.m94639a()).m146494a(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(listM123530q).m146494a());
        __benefitHeading = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(C31933q1.f120015a.m94620a()).m146494a());
        __subHeading = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardSpannableText", C41062e.m123518e("CreditCardSpannableText")).m146496c(C68511s5.f274499a.m214419a()).m146494a());
        __styledDescription = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardExpandoPeek", C41062e.m123518e("CreditCardExpandoPeek")).m146496c(C68329e5.f273555a.m214237a()).m146494a());
        __showMorePeek = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C31960x1.f120128a.m94647a()).m146494a());
        __intermediateHeading = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C31887f.f119866a.m94574a()).m146494a());
        __badge = listM123530q7;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("benefitHeading", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(r60.INSTANCE.m156608a())))).m146482a("heading").m146486e(listM123530q2).m146484c(), new C46499t.a("subHeading", sp0.INSTANCE.m158128a()).m146486e(listM123530q3).m146484c(), new C46499t.a("styledDescription", C46503v.m146498b(ma0.INSTANCE.m153757a())).m146482a("detailDescription").m146486e(listM123530q4).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("showMorePeek", k90.INSTANCE.m152599a()).m146486e(listM123530q5).m146484c(), new C46499t.a("intermediateHeading", zp0.INSTANCE.m163516a()).m146486e(listM123530q6).m146484c(), new C46499t.a("badge", hk0.INSTANCE.m151098a()).m146486e(listM123530q7).m146484c());
        f273625j = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214249a() {
        return __root;
    }
}
