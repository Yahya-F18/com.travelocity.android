package w03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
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
import org.jetbrains.annotations.NotNull;
import p03.C59201m2;
import p03.C59205n2;
import x03.C81308i3;
import x03.C81313j3;
import x03.C81320l0;
import x03.C81346q1;
import x03.C81387y2;
import x03.EnumC81318k3;

/* compiled from: IdentityRefreshQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lw03/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__profile", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__loyaltyMembershipInfo", "d", "__identityRefresh", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: w03.d */
/* loaded from: classes3.dex */
public final class C78663d {

    /* renamed from: a */
    @NotNull
    public static final C78663d f322321a = new C78663d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __profile;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyMembershipInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __identityRefresh;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("Profile", C41062e.m123518e("Profile")).m146496c(C59205n2.f235401a.m185173a()).m146494a());
        __profile = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("LoyaltyMembershipInfo", C41062e.m123518e("LoyaltyMembershipInfo")).m146496c(C59201m2.f235388a.m185169a()).m146494a());
        __loyaltyMembershipInfo = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(EnumC81318k3.INSTANCE.m257154a())).m146484c(), new C46499t.a(Scopes.PROFILE, C81308i3.INSTANCE.m257115a()).m146486e(listM123530q).m146484c(), new C46499t.a("loyaltyMembershipInfo", C81387y2.INSTANCE.m257349a()).m146486e(listM123530q2).m146484c());
        __identityRefresh = listM123530q3;
        __root = C41062e.m123518e(new C46499t.a("identityRefresh", C81346q1.INSTANCE.m257243a()).m146483b(C41062e.m123518e(new C46491p.a(C81313j3.INSTANCE.m257142h()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m247016a() {
        return __root;
    }
}
