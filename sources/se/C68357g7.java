package se;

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
import md0.u33;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43682z;

/* compiled from: FlightDelayBenefitPassSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/g7;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__brandLogo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__qrCode", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.g7 */
/* loaded from: classes13.dex */
public final class C68357g7 {

    /* renamed from: a */
    @NotNull
    public static final C68357g7 f273714a = new C68357g7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __brandLogo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __qrCode;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f273718e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Image", C41062e.m123518e("Image"));
        C43682z c43682z = C43682z.f174896a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43682z.m137118a()).m146494a());
        __brandLogo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a(), new C46501u.a("Base64Image", C41062e.m123518e("Base64Image")).m146496c(C68362h.f273734a.m214270a()).m146494a());
        __qrCode = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("brandLogo", C46503v.m146498b(xm1.INSTANCE.m162376a())).m146486e(listM123530q).m146484c(), new C46499t.a("expiresOn", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("expiresOnAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("expiresOnLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("paginationText", companion.m149368a()).m146484c(), new C46499t.a("passAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("qrCode", C46503v.m146498b(u33.INSTANCE.m158950a())).m146486e(listM123530q2).m146484c(), new C46499t.a("qrId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("qrIdAccessibilityLabel", companion.m149368a()).m146484c());
        f273718e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214265a() {
        return __root;
    }
}
