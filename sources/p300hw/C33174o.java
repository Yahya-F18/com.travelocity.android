package p300hw;

import com.expedia.cars.utils.ReqResponseLog;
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
import md0.ef1;
import md0.om1;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p220ew.C25823o0;
import p220ew.C25825p0;

/* compiled from: IdentityVerifyOTPAuthenticationSubmitMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lhw/o;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__identityVerifyOTPAuthenticationSubmit", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw.o */
/* loaded from: classes15.dex */
public final class C33174o {

    /* renamed from: a */
    @NotNull
    public static final C33174o f125009a = new C33174o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __identityVerifyOTPAuthenticationSubmit;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f125012d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("IdentityVerifyOTPAuthenticationFailureResponse", C41062e.m123518e("IdentityVerifyOTPAuthenticationFailureResponse")).m146496c(C25823o0.f93426a.m76595a()).m146494a(), new C46501u.a("IdentityVerifyOTPAuthenticationSuccessResponse", C41062e.m123518e("IdentityVerifyOTPAuthenticationSuccessResponse")).m146496c(C25825p0.f93438a.m76597a()).m146494a());
        __identityVerifyOTPAuthenticationSubmit = listM123530q;
        C46499t.a aVar = new C46499t.a("identityVerifyOTPAuthenticationSubmit", om1.INSTANCE.m155109a());
        sd2.Companion companion = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m157751Y1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m157757Z1()).m146463b(new C46464b0("identityClientContext")).m146462a(), new C46491p.a(companion.m157764a2()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q).m146484c());
        f125012d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m98303a() {
        return __root;
    }
}
