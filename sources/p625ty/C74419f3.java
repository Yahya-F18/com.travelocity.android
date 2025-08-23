package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a23;
import md0.an3;
import md0.ef1;
import md0.o02;
import md0.ps2;
import md0.tc2;
import md0.ze1;
import org.jetbrains.annotations.NotNull;
import p016ak.C1239y;
import py.C61592h1;
import py.C61600k0;
import sx.C70173k1;

/* compiled from: PropertyPriceOnPropertyOffersSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lty/f3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__options", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__lead", "d", "__strikeOut", "e", "__displayMessages", PhoneLaunchActivity.TAG, "__total", "g", "__priceMessaging", "h", "__reassuranceMessage", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.f3 */
/* loaded from: classes15.dex */
public final class C74419f3 {

    /* renamed from: a */
    @NotNull
    public static final C74419f3 f300665a = new C74419f3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lead;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __strikeOut;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayMessages;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __total;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceMessaging;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reassuranceMessage;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPriceOption", C41062e.m123518e("PropertyPriceOption")).m146496c(C61592h1.f244948a.m192305a()).m146494a());
        __options = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Money", C41062e.m123518e("Money"));
        C1239y c1239y = C1239y.f6337a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c1239y.m3784a()).m146494a());
        __lead = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Money", C41062e.m123518e("Money")).m146496c(c1239y.m3784a()).m146494a());
        __strikeOut = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceDisplayMessage", C41062e.m123518e("PriceDisplayMessage")).m146496c(C70173k1.f280899a.m218882a()).m146494a());
        __displayMessages = listM123530q4;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("amount", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c());
        __total = listM123518e;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage"));
        C61600k0 c61600k0 = C61600k0.f244984a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c61600k0.m192313a()).m146494a());
        __priceMessaging = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(c61600k0.m192313a()).m146494a());
        __reassuranceMessage = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(a23.INSTANCE.m147043a()))).m146486e(listM123530q).m146484c();
        tc2.Companion companion2 = tc2.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("lead", companion2.m158518a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("roomNightMessage", companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("strikeOut", companion2.m158518a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("displayMessages", C46503v.m146497a(C46503v.m146498b(ps2.INSTANCE.m155790a()))).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("multiItemPriceToken", companion.m149368a()).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("strikeOutType", an3.INSTANCE.m147365a()).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("total", companion2.m158518a()).m146486e(listM123518e).m146484c();
        o02.Companion companion3 = o02.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, new C46499t.a("priceMessaging", C46503v.m146497a(C46503v.m146498b(companion3.m154764a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("reassuranceMessage", companion3.m154764a()).m146486e(listM123530q6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234470a() {
        return __root;
    }
}
