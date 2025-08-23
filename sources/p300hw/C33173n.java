package p300hw;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gw.C30807f2;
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
import md0.em1;
import md0.nz4;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p220ew.C25810j0;
import p220ew.C25813k0;

/* compiled from: IdentityUserDetailsFormQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lhw/n;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__identityUserDetailsForm", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__userCommunicationConsentSection", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw.n */
/* loaded from: classes15.dex */
public final class C33173n {

    /* renamed from: a */
    @NotNull
    public static final C33173n f125004a = new C33173n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __identityUserDetailsForm;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __userCommunicationConsentSection;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f125008e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("IdentityUserDetailsFormSuccessResponse", C41062e.m123518e("IdentityUserDetailsFormSuccessResponse")).m146496c(C25813k0.f93372a.m76585a()).m146494a(), new C46501u.a("IdentityUserDetailsFormErrorResponse", C41062e.m123518e("IdentityUserDetailsFormErrorResponse")).m146496c(C25810j0.f93356a.m76582a()).m146494a());
        __identityUserDetailsForm = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UserCommunicationConsentSectionResponse", C41062e.m123518e("UserCommunicationConsentSectionResponse")).m146496c(C30807f2.f115178a.m91898a()).m146494a());
        __userCommunicationConsentSection = listM123530q2;
        C46499t.a aVar = new C46499t.a("identityUserDetailsForm", C46503v.m146498b(em1.INSTANCE.m149493a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41063f.m123530q(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160946x4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160960y4()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a())).m146486e(listM123530q).m146484c(), new C46499t.a("userCommunicationConsentSection", nz4.INSTANCE.m154754a()).m146483b(C41063f.m123530q(new C46491p.a(companion2.m160912uc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160926vc()).m146463b(new C46464b0("consentRequest")).m146462a())).m146486e(listM123530q2).m146484c());
        f125008e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m98302a() {
        return __root;
    }
}
