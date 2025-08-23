package p411lm;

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
import md0.fs4;
import md0.ms0;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p646um.C75993g1;
import p646um.C76038r2;

/* compiled from: EditContactInformationPhoneNumberMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Llm/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__editContactInformationPhoneNumber", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__editUniversalProfile", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lm.b */
/* loaded from: classes14.dex */
public final class C44346b {

    /* renamed from: a */
    @NotNull
    public static final C44346b f177892a = new C44346b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __editContactInformationPhoneNumber;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __editUniversalProfile;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f177896e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileSuccessResponse", C41062e.m123518e("UniversalProfileSuccessResponse")).m146496c(C76038r2.f308197a.m238111a()).m146494a(), new C46501u.a("UniversalProfileErrorResponse", C41062e.m123518e("UniversalProfileErrorResponse")).m146496c(C75993g1.f307981a.m238066a()).m146494a());
        __editContactInformationPhoneNumber = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t.a aVar = new C46499t.a("editContactInformationPhoneNumber", C46503v.m146498b(fs4.INSTANCE.m150148a()));
        ms0.Companion companion2 = ms0.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m154040k()).m146463b(new C46464b0(ReqResponseLog.KEY_REQUEST)).m146462a(), new C46491p.a(companion2.m154041l()).m146463b(new C46464b0("universalProfileContext")).m146462a())).m146486e(listM123530q).m146484c());
        __editUniversalProfile = listM123530q2;
        C46499t.a aVar2 = new C46499t.a("editUniversalProfile", C46503v.m146498b(companion2.m154030a()));
        sd2.Companion companion3 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m157903u1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m157910v1()).m146463b(new C46464b0("universalProfileClientInfo")).m146462a())).m146486e(listM123530q2).m146484c());
        f177896e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m139664a() {
        return __root;
    }
}
