package p625ty;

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
import md0.a10;
import md0.bm0;
import md0.ef1;
import md0.sn3;
import md0.tn3;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p405le.C43672r0;

/* compiled from: PriceInsightDisclaimerSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lty/n1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__description", "d", "__openEvent", "e", "__closeEvent", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.n1 */
/* loaded from: classes15.dex */
public final class C74465n1 {

    /* renamed from: a */
    @NotNull
    public static final C74465n1 f300987a = new C74465n1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __description;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __openEvent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeEvent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f300993g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c();
        sn3.Companion companion2 = sn3.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("theme", companion2.m158101a()).m146484c();
        tn3.Companion companion3 = tn3.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, companion3.m158686a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("size", companion.m149368a()).m146484c();
        bm0.Companion companion4 = bm0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("decorative", companion4.m147872a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __title = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", companion2.m158101a()).m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, companion3.m158686a()).m146484c(), new C46499t.a("size", companion.m149368a()).m146484c(), new C46499t.a("decorative", companion4.m147872a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __description = listM123530q2;
        C46499t c46499tM146484c5 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43672r0 c43672r0 = C43672r0.f174872a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c5, aVar.m146496c(c43672r0.m137108a()).m146494a());
        __openEvent = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43672r0.m137108a()).m146494a());
        __closeEvent = listM123530q4;
        zp0.Companion companion5 = zp0.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("title", C46503v.m146498b(companion5.m163516a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("description", C46503v.m146498b(companion5.m163516a())).m146486e(listM123530q2).m146484c();
        a10.Companion companion6 = a10.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c6, c46499tM146484c7, new C46499t.a("openEvent", C46503v.m146498b(companion6.m147017a())).m146486e(listM123530q3).m146484c(), new C46499t.a("closeEvent", C46503v.m146498b(companion6.m147017a())).m146486e(listM123530q4).m146484c());
        f300993g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234516a() {
        return __root;
    }
}
