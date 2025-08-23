package p491os;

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
import md0.a10;
import md0.cx2;
import md0.ef1;
import md0.mx2;
import md0.tw2;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;

/* compiled from: ProductCategorizedImagesSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Los/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__categoryContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__galleryButton", "d", "__clientSideAnalytics", "e", "__images", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: os.d */
/* loaded from: classes14.dex */
public final class C58302d {

    /* renamed from: a */
    @NotNull
    public static final C58302d f231997a = new C58302d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __categoryContent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __galleryButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __images;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f232003g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductCategorizedContent", C41063f.m123530q("ProductImageInfo", "ProductVideoInfo")).m146496c(C58301c.f231992a.m182482a()).m146494a());
        __categoryContent = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductDialogTriggerButton", C41062e.m123518e("ProductDialogTriggerButton")).m146496c(C58304f.f232010a.m182485a()).m146494a());
        __galleryButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clientSideAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductImageInfo", C41062e.m123518e("ProductImageInfo")).m146496c(C58308j.f232035a.m182489a()).m146494a());
        __images = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("categoryContent", C46503v.m146497a(C46503v.m146498b(tw2.INSTANCE.m158814a()))).m146486e(listM123530q).m146484c(), new C46499t.a("categoryId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("categoryName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("galleryButton", cx2.INSTANCE.m148561a()).m146486e(listM123530q2).m146484c(), new C46499t.a("clientSideAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q3).m146484c(), new C46499t.a("images", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(mx2.INSTANCE.m154128a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        f232003g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m182483a() {
        return __root;
    }
}
