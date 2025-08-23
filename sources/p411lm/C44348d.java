package p411lm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import km.C40843t;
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
import md0.pv4;
import md0.sx4;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p646um.C76006j2;

/* compiled from: UniversalProfileQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Llm/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__travelerInformation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__universalProfile", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lm.d */
/* loaded from: classes14.dex */
public final class C44348d {

    /* renamed from: a */
    @NotNull
    public static final C44348d f177902a = new C44348d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerInformation;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __universalProfile;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f177906e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileCommunicationPreferences", C41062e.m123518e("UniversalProfileCommunicationPreferences")).m146496c(C40843t.f158864a.m122536a()).m146494a(), new C46501u.a("UniversalProfileSignInComponent", C41062e.m123518e("UniversalProfileSignInComponent")).m146496c(C76006j2.f308040a.m238079a()).m146494a());
        __travelerInformation = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t.a aVar = new C46499t.a("travelerInformation", C46503v.m146498b(pv4.INSTANCE.m155842a()));
        sx4.Companion companion2 = sx4.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m158270h()).m146463b(new C46464b0("universalProfileContext")).m146462a())).m146486e(listM123530q).m146484c());
        __universalProfile = listM123530q2;
        C46499t.a aVar2 = new C46499t.a("universalProfile", C46503v.m146498b(companion2.m158263a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160884sc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160898tc()).m146463b(new C46464b0("universalProfileClientInfo")).m146462a())).m146486e(listM123530q2).m146484c());
        f177906e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m139666a() {
        return __root;
    }
}
