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
import md0.ef1;
import md0.ex2;
import md0.go0;
import md0.mx2;
import md0.uw2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductImageGallerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Los/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__categorizedImages", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__featured", "d", "__mediaGalleryDialog", "e", "__thumbnailGalleryDialog", PhoneLaunchActivity.TAG, "__galleryButtons", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: os.i */
/* loaded from: classes14.dex */
public final class C58307i {

    /* renamed from: a */
    @NotNull
    public static final C58307i f232027a = new C58307i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __categorizedImages;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __featured;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mediaGalleryDialog;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thumbnailGalleryDialog;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __galleryButtons;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f232034h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductCategorizedImages", C41062e.m123518e("ProductCategorizedImages")).m146496c(C58302d.f231997a.m182483a()).m146494a());
        __categorizedImages = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductImageInfo", C41062e.m123518e("ProductImageInfo")).m146496c(C58308j.f232035a.m182489a()).m146494a());
        __featured = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ProductGalleryDialog", C41062e.m123518e("ProductGalleryDialog"));
        C58306h c58306h = C58306h.f232021a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c58306h.m182487a()).m146494a());
        __mediaGalleryDialog = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductGalleryDialog", C41062e.m123518e("ProductGalleryDialog")).m146496c(c58306h.m182487a()).m146494a());
        __thumbnailGalleryDialog = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSOverlayButton", C41062e.m123518e("EGDSOverlayButton")).m146496c(C58300b.f231986a.m182481a()).m146494a());
        __galleryButtons = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("productIdentifierId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("categoryIdAll", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("categorizedImages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(uw2.INSTANCE.m159410a())))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("featured", mx2.INSTANCE.m154128a()).m146486e(listM123530q2).m146484c();
        ex2.Companion companion2 = ex2.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("mediaGalleryDialog", companion2.m149654a()).m146486e(listM123530q3).m146484c(), new C46499t.a("thumbnailGalleryDialog", companion2.m149654a()).m146486e(listM123530q4).m146484c(), new C46499t.a("galleryButtons", C46503v.m146497a(C46503v.m146498b(go0.INSTANCE.m150631a()))).m146486e(listM123530q5).m146484c());
        f232034h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m182488a() {
        return __root;
    }
}
