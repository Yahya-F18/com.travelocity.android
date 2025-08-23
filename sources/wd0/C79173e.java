package wd0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import yd0.C85248f;
import yd0.C85254i;
import yd0.C85271q0;
import yd0.C85272r;
import yd0.C85286z;
import yd0.EnumC85269p0;

/* compiled from: UpdatedFopsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lwd0/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cardLogo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__binSpec", "d", "__contextualInfo", "e", "__paymentOption", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wd0.e */
/* loaded from: classes17.dex */
public final class C79173e {

    /* renamed from: a */
    @NotNull
    public static final C79173e f326134a = new C79173e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardLogo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __binSpec;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contextualInfo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentOption;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C85272r.Companion companion = C85272r.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m268034a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C79171c.f326130a.m249590a()).m146494a());
        __cardLogo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("brand", companion.m268034a()).m146484c(), new C46499t.a("cardLogo", C85286z.INSTANCE.m268069a()).m146486e(listM123530q).m146484c(), new C46499t.a("issuerCountry", companion.m268034a()).m146484c());
        __binSpec = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("binSpec", C85248f.INSTANCE.m267960a()).m146486e(listM123530q2).m146484c());
        __contextualInfo = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("paymentMethod", C46503v.m146498b(EnumC85269p0.INSTANCE.m268027a())).m146484c());
        __paymentOption = listM123518e2;
        __root = C41063f.m123530q(new C46499t.a("contextualInfo", C46503v.m146498b(C85254i.INSTANCE.m267979a())).m146486e(listM123518e).m146484c(), new C46499t.a("paymentOption", C46503v.m146498b(C85271q0.INSTANCE.m268032a())).m146486e(listM123518e2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m249592a() {
        return __root;
    }
}
