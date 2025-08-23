package p215en;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.ef0;
import md0.ef1;
import md0.fq0;
import md0.kp0;
import md0.lp0;
import md0.wp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31916m0;
import p288he.C31933q1;
import p405le.C43643d;

/* compiled from: BestTimeToGoMonthlyHotelPricingCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Len/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__interaction", "d", "__header", "e", "__body", PhoneLaunchActivity.TAG, "__priceSection", "g", "__actionSection", "h", "__closeAnalytics", "i", "__legalSheet", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en.d */
/* loaded from: classes14.dex */
public final class C25185d {

    /* renamed from: a */
    @NotNull
    public static final C25185d f90613a = new C25185d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interaction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSection;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionSection;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legalSheet;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f90623k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __interaction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSGraphicText", C41062e.m123518e("EGDSGraphicText")).m146496c(C31916m0.f119956a.m94603a()).m146494a());
        __header = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(C31933q1.f120015a.m94620a()).m146494a());
        __body = listM123530q4;
        a10.Companion companion2 = a10.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("interaction", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q2).m146484c();
        fq0.Companion companion3 = fq0.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("header", C46503v.m146498b(companion3.m150115a())).m146486e(listM123530q3).m146484c(), new C46499t.a("body", C46503v.m146498b(companion3.m150115a())).m146486e(listM123530q4).m146484c(), new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __priceSection = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C25176a.f90562a.m74845a()).m146494a());
        __actionSection = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __closeAnalytics = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("closeText", companion.m149368a()).m146484c(), new C46499t.a("sheetType", lp0.INSTANCE.m153389a()).m146484c(), new C46499t.a("closeAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q7).m146484c());
        __legalSheet = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a("priceSection", ef0.INSTANCE.m149366a()).m146486e(listM123530q5).m146484c(), new C46499t.a("actionSection", wp0.INSTANCE.m161845a()).m146486e(listM123530q6).m146484c(), new C46499t.a("legalSheet", kp0.INSTANCE.m152822a()).m146486e(listM123530q8).m146484c());
        f90623k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m74854a() {
        return __root;
    }
}
