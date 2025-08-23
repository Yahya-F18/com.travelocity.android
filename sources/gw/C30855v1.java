package gw;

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
import md0.bo0;
import md0.ef1;
import md0.jm1;
import md0.tj1;
import md0.xi1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginNumberInputFieldSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lgw/v1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__input", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__validations", "d", "__customValidations", "e", "__analytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw.v1 */
/* loaded from: classes15.dex */
public final class C30855v1 {

    /* renamed from: a */
    @NotNull
    public static final C30855v1 f115382a = new C30855v1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __input;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validations;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __customValidations;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f115388g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSNumberInputField", C41062e.m123518e("EGDSNumberInputField")).m146496c(C30840q1.f115319a.m91931a()).m146494a());
        __input = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityRegexValidationRule", C41062e.m123518e("IdentityRegexValidationRule")).m146496c(C30864y1.f115424a.m91955a()).m146494a());
        __validations = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityCustomValidationRule", C41062e.m123518e("IdentityMatchValidationRule")).m146496c(C30865z.f115427a.m91956a()).m146494a());
        __customValidations = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityAnalyticsImpressionEvent", C41062e.m123518e("IdentityAnalyticsImpressionEvent")).m146496c(C30828m1.f115273a.m91919a()).m146494a(), new C46501u.a("IdentityAnalyticsInteractionEvent", C41062e.m123518e("IdentityAnalyticsInteractionEvent")).m146496c(C30831n1.f115282a.m91922a()).m146494a());
        __analytics = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("input", C46503v.m146498b(bo0.INSTANCE.m147908a())).m146486e(listM123530q).m146484c(), new C46499t.a("validations", C46503v.m146497a(C46503v.m146498b(jm1.INSTANCE.m152228a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("customValidations", C46503v.m146497a(C46503v.m146498b(tj1.INSTANCE.m158618a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("analytics", C46503v.m146497a(C46503v.m146498b(xi1.INSTANCE.m162320a()))).m146486e(listM123530q4).m146484c());
        f115388g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91946a() {
        return __root;
    }
}
