package p491os;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bx2;
import md0.dx2;
import md0.ef1;
import md0.sy2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductGalleryDialogSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Los/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__toolbar", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__trigger", "d", "__primaryButton", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: os.h */
/* loaded from: classes14.dex */
public final class C58306h {

    /* renamed from: a */
    @NotNull
    public static final C58306h f232021a = new C58306h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolbar;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f232026f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductDialogToolbar", C41062e.m123518e("ProductDialogToolbar")).m146496c(C58303e.f232004a.m182484a()).m146494a());
        __toolbar = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductDialogTriggerMessage", C41062e.m123518e("ProductDialogTriggerMessage")).m146496c(C58305g.f232016a.m182486a()).m146494a());
        __trigger = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductScrollToButton", C41062e.m123518e("ProductScrollToButton")).m146496c(C58310l.f232045a.m182491a()).m146494a());
        __primaryButton = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("toolbar", bx2.INSTANCE.m148031a()).m146486e(listM123530q).m146484c(), new C46499t.a("trigger", dx2.INSTANCE.m149112a()).m146486e(listM123530q2).m146484c(), new C46499t.a("primaryButton", sy2.INSTANCE.m158279a()).m146486e(listM123530q3).m146484c());
        f232026f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m182487a() {
        return __root;
    }
}
