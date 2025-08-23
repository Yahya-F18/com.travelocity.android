package f60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.EnumC46996bm;
import md0.a10;
import md0.ef1;
import md0.qh1;
import md0.qr4;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p405le.C43679w;
import p405le.C43680x;

/* compiled from: TripsUIAssetSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lf60/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onIllustration", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__thumbnailClickAnalytics", "d", "__onImage", "e", "__url2", PhoneLaunchActivity.TAG, "__onMark", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f60.e */
/* loaded from: classes16.dex */
public final class C26433e {

    /* renamed from: a */
    @NotNull
    public static final C26433e f96393a = new C26433e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIllustration;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thumbnailClickAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onImage;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __url2;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f96400h;

    static {
        qr4.Companion companion = qr4.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("url", C46503v.m146498b(companion.m156363a())).m146482a("illustrationUrl").m146484c();
        ef1.Companion companion2 = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, new C46499t.a("id", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("egdsElementId", companion2.m149368a()).m146484c());
        __onIllustration = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __thumbnailClickAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(ImageElement.JSON_PROPERTY_ASPECT_RATIO, EnumC46996bm.INSTANCE.m147866a()).m146484c(), new C46499t.a("description", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(companion.m156363a())).m146482a("imageUrl").m146484c(), new C46499t.a("thumbnailClickAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q2).m146484c());
        __onImage = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46501u.a("HttpURI", C41062e.m123518e("HttpURI")).m146496c(C43679w.f174890a.m137115a()).m146494a());
        __url2 = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46499t.a("url", qh1.INSTANCE.m156200a()).m146482a("markUrl").m146486e(listM123530q4).m146484c(), new C46499t.a("size", companion2.m149368a()).m146482a("markSize").m146484c());
        __onMark = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion2.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(listM123530q).m146494a(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(listM123530q3).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q5).m146494a());
        f96400h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m78623a() {
        return __root;
    }
}
