package gw;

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
import md0.lj1;
import md0.zq4;
import org.jetbrains.annotations.NotNull;
import p220ew.C25844z;

/* compiled from: IdentitySecondaryButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lgw/x0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__button", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw.x0 */
/* loaded from: classes15.dex */
public final class C30860x0 {

    /* renamed from: a */
    @NotNull
    public static final C30860x0 f115405a = new C30860x0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f115409e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(C30791b2.f115101a.m91882a()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentitySendEmailOTPAction", C41062e.m123518e("IdentitySendEmailOTPAction")).m146496c(C25844z.f93556a.m76616a()).m146494a(), new C46501u.a("IdentityLoadVerifyPasswordAction", C41062e.m123518e("IdentityLoadVerifyPasswordAction")).m146496c(C30818j0.f115228a.m91909a()).m146494a(), new C46501u.a("IdentitySendSMSOTPAction", C41062e.m123518e("IdentitySendSMSOTPAction")).m146496c(C30866z0.f115430a.m91957a()).m146494a());
        __action = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("button", C46503v.m146498b(zq4.INSTANCE.m163540a())).m146486e(listM123530q).m146484c(), new C46499t.a("action", C46503v.m146498b(lj1.INSTANCE.m153301a())).m146486e(listM123530q2).m146484c());
        f115409e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91951a() {
        return __root;
    }
}
