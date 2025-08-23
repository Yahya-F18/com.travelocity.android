package p178df;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.eq1;
import md0.fq1;
import md0.pq1;
import md0.qq1;
import md0.sq1;
import md0.vq1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurancePrimingProductSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldf/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badge", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__header", "d", "__price", "e", "__solicitations", PhoneLaunchActivity.TAG, "__infoDialog", "g", "__additionalInfo", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: df.d */
/* loaded from: classes13.dex */
public final class C21713d {

    /* renamed from: a */
    @NotNull
    public static final C21713d f75147a = new C21713d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __solicitations;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __infoDialog;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __additionalInfo;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f75155i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __badge = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsuranceHeader", C41062e.m123518e("InsuranceHeader")).m146496c(C21711b.f75135a.m63794a()).m146494a(), new C46499t.a("badge", fq1.INSTANCE.m150117a()).m146486e(listM123530q).m146484c());
        __header = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subtextFirst", companion.m149368a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __price = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("sentence", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __solicitations = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsuranceInfoDialog", C41062e.m123518e("InsuranceInfoDialog")).m146496c(C21712c.f75139a.m63795a()).m146494a());
        __infoDialog = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("infoDialog", qq1.INSTANCE.m156341a()).m146486e(listM123530q5).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __additionalInfo = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a(TabsElement.JSON_PROPERTY_DIVIDER, ye1.INSTANCE.m162790a()).m146484c(), new C46499t.a("header", pq1.INSTANCE.m155762a()).m146486e(listM123530q2).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, sq1.INSTANCE.m158143a()).m146486e(listM123530q3).m146484c(), new C46499t.a("solicitations", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(vq1.INSTANCE.m161332a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("additionalInfo", C46503v.m146497a(C46503v.m146498b(eq1.INSTANCE.m149548a()))).m146486e(listM123530q6).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        f75155i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m63796a() {
        return __root;
    }
}
