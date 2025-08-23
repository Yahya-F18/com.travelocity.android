package p515po;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48904ku;
import md0.du0;
import md0.ef1;
import md0.xm1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43682z;

/* compiled from: ExperimentalCarouselConfigSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lpo/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__imagesList", "d", "__itemsVisible", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: po.i */
/* loaded from: classes14.dex */
public final class C60662i {

    /* renamed from: a */
    @NotNull
    public static final C60662i f241161a = new C60662i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __imagesList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __itemsVisible;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f241166f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ExperimentalCarouselAnalytics", C41062e.m123518e("ExperimentalCarouselAnalytics")).m146496c(C60660h.f241152a.m189436a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __imagesList = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BreakpointConfig", C41062e.m123518e("BreakpointConfig")).m146496c(C60646a.f241097a.m189422a()).m146494a());
        __itemsVisible = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("analytics", du0.INSTANCE.m149070a()).m146486e(listM123530q).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("hideNav", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("imagesList", C46503v.m146497a(C46503v.m146498b(xm1.INSTANCE.m162376a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("itemsVisible", C48904ku.INSTANCE.m152904a()).m146486e(listM123530q3).m146484c(), new C46499t.a("nextButton", companion.m149368a()).m146484c(), new C46499t.a("prevButton", companion.m149368a()).m146484c(), new C46499t.a("naturalWidth", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a(CarouselElement.JSON_PROPERTY_PEEK, C46503v.m146498b(companion2.m162790a())).m146484c());
        f241166f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m189438a() {
        return __root;
    }
}
