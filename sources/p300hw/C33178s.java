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
import md0.hi1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p220ew.C25800g;
import p220ew.C25803h;
import p220ew.C25806i;
import p220ew.C25809j;

/* compiled from: InputPhoneNumberQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lhw/s;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__identityAddPhoneCredentialForm", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw.s */
/* loaded from: classes15.dex */
public final class C33178s {

    /* renamed from: a */
    @NotNull
    public static final C33178s f125025a = new C33178s();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __identityAddPhoneCredentialForm;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f125028d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("IdentityAddPhoneFormSuccessResponse", C41062e.m123518e("IdentityAddPhoneFormSuccessResponse")).m146496c(C25806i.f93333a.m76578a()).m146494a(), new C46501u.a("IdentityAddPhoneFormNoActionSuccessResponse", C41062e.m123518e("IdentityAddPhoneFormNoActionSuccessResponse")).m146496c(C25803h.f93321a.m76575a()).m146494a(), new C46501u.a("IdentityAddPhoneFormFailureResponse", C41062e.m123518e("IdentityAddPhoneFormFailureResponse")).m146496c(C25800g.f93309a.m76572a()).m146494a(), new C46501u.a("IdentityAddPhoneReAuthenticationResponse", C41062e.m123518e("IdentityAddPhoneReAuthenticationResponse")).m146496c(C25809j.f93352a.m76581a()).m146494a());
        __identityAddPhoneCredentialForm = listM123530q;
        C46499t.a aVar = new C46499t.a("identityAddPhoneCredentialForm", C46503v.m146498b(hi1.INSTANCE.m151072a()));
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160792m4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160806n4()).m146463b(new C46464b0("identityClientContext")).m146462a(), new C46491p.a(companion.m160820o4()).m146463b(new C46464b0("identityClientInfo")).m146462a(), new C46491p.a(companion.m160834p4()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q).m146484c());
        f125028d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m98307a() {
        return __root;
    }
}
