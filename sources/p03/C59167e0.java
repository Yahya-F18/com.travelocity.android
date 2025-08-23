package p03;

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
import x03.C81291f1;
import x03.C81299h;
import x03.C81320l0;
import x03.C81347q2;
import x03.C81355s0;

/* compiled from: IdentityErrorResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lp03/e0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__updateAction", "d", "__errorFields", "e", "__clientSideImpressionEventAnalytics", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.e0 */
/* loaded from: classes3.dex */
public final class C59167e0 {

    /* renamed from: a */
    @NotNull
    public static final C59167e0 f235273a = new C59167e0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updateAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorFields;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideImpressionEventAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("IdentitySubmitAction", C41062e.m123518e("IdentitySubmitAction")).m146496c(C59152a1.f235218a.m185120a()).m146494a());
        __action = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("actionForElement", C46503v.m146498b(companion.m257161a())).m146484c(), new C46499t.a("action", C46503v.m146498b(C81355s0.INSTANCE.m257265a())).m146486e(listM123530q).m146484c());
        __updateAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("IdentityUpdateErrorSummary", C41062e.m123518e("IdentityUpdateErrorSummary")).m146496c(C59210p.f235413a.m185178a()).m146494a());
        __errorFields = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C59174g.f235298a.m185142a()).m146494a());
        __clientSideImpressionEventAnalytics = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("updateAction", C81347q2.INSTANCE.m257245a()).m146486e(listM123530q2).m146484c(), new C46499t.a("errorFields", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C81291f1.INSTANCE.m257051a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("clientSideImpressionEventAnalytics", C46503v.m146498b(C81299h.INSTANCE.m257081a())).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185135a() {
        return __root;
    }
}
