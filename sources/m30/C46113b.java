package m30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.qr4;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;

/* compiled from: GraphicFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lm30/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onIcon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onIllustration", "d", "__onMark", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m30.b */
/* loaded from: classes15.dex */
public final class C46113b {

    /* renamed from: a */
    @NotNull
    public static final C46113b f185104a = new C46113b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIllustration;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f185109f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __onIcon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146482a("link").m146484c(), new C46499t.a("egdsElementId", companion.m149368a()).m146484c());
        __onIllustration = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C46131t.f185218a.m145495a()).m146494a());
        __onMark = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q).m146494a(), new C46501u.a("Illustration", C41062e.m123518e("Illustration")).m146496c(listM123530q2).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q3).m146494a());
        f185109f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m145477a() {
        return __root;
    }
}
