package p750xr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.fq0;
import md0.j81;
import md0.no0;
import md0.s61;
import md0.u82;
import org.jetbrains.annotations.NotNull;
import p288he.C31901i1;
import p405le.C43644d0;
import se.C68279a7;

/* compiled from: PricingInformationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxr/t2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__mainPrice", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__subPrice", "d", "__mark", "e", "__loyaltyEarnMessage", PhoneLaunchActivity.TAG, "__priceLockup", "g", "__subTexts", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.t2 */
/* loaded from: classes14.dex */
public final class C83691t2 {

    /* renamed from: a */
    @NotNull
    public static final C83691t2 f345194a = new C83691t2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mainPrice;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subPrice;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mark;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyEarnMessage;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceLockup;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subTexts;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f345202i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __mainPrice = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __subPrice = listM123518e2;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C43644d0.f174770a.m137080a()).m146494a());
        __mark = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subLabel", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("mark", u82.INSTANCE.m159029a()).m146486e(listM123530q).m146484c());
        __loyaltyEarnMessage = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPriceLockup", C41062e.m123518e("EGDSPriceLockup")).m146496c(C31901i1.f119911a.m94588a()).m146494a());
        __priceLockup = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(C68279a7.f273295a.m214187a()).m146494a());
        __subTexts = listM123530q4;
        j81.Companion companion2 = j81.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("mainPrice", C46503v.m146498b(companion2.m152026a())).m146486e(listM123518e).m146484c(), new C46499t.a("subPrice", companion2.m152026a()).m146486e(listM123518e2).m146484c(), new C46499t.a("loyaltyEarnMessage", s61.INSTANCE.m157147a()).m146486e(listM123530q2).m146484c(), new C46499t.a("tripType", companion.m149368a()).m146484c(), new C46499t.a("priceLockup", C46503v.m146498b(no0.INSTANCE.m154523a())).m146486e(listM123530q3).m146484c(), new C46499t.a("subTexts", C46503v.m146497a(C46503v.m146498b(fq0.INSTANCE.m150115a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("subText", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c());
        f345202i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263629a() {
        return __root;
    }
}
