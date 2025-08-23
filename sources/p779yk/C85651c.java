package p779yk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46899b5;
import md0.C49988q1;
import md0.C51211w1;
import md0.ef1;
import md0.hl0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p288he.C31958x;
import p743xk.C83124y0;

/* compiled from: ActivityImageGalleryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lyk/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__carousel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__thumbnailDialog", "d", "__imageGallery", "e", "__activityInfo", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk.c */
/* loaded from: classes13.dex */
public final class C85651c {

    /* renamed from: a */
    @NotNull
    public static final C85651c f353281a = new C85651c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carousel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thumbnailDialog;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __imageGallery;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityInfo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f353287g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSCarousel", C41062e.m123518e("EGDSCarousel")).m146496c(C31958x.f120120a.m94645a()).m146494a());
        __carousel = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityThumbnailMediaGalleryDialog", C41062e.m123518e("ActivityThumbnailMediaGalleryDialog")).m146496c(C83124y0.f343146a.m262333a()).m146494a());
        __thumbnailDialog = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("carousel", hl0.INSTANCE.m151114a()).m146486e(listM123530q).m146484c(), new C46499t.a("thumbnailDialog", C46899b5.INSTANCE.m147646a()).m146486e(listM123530q2).m146484c());
        __imageGallery = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("imageGallery", C49988q1.INSTANCE.m155928a()).m146486e(listM123530q3).m146484c());
        __activityInfo = listM123518e;
        C46499t.a aVar = new C46499t.a("activityInfo", C46503v.m146498b(C51211w1.INSTANCE.m161505a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160885t()).m146463b(new C46464b0("activityId")).m146462a(), new C46491p.a(companion2.m160899u()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160913v()).m146463b(new C46464b0("dateRange")).m146462a())).m146486e(listM123518e).m146484c());
        f353287g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m269074a() {
        return __root;
    }
}
