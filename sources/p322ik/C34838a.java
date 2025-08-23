package p322ik;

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
import md0.hr4;
import md0.lg3;
import md0.mg3;
import md0.sd2;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import ye.C85316x;

/* compiled from: SmartFormMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lik/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__serverSignals", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__updateFormData", "d", "__smartForm", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ik.a */
/* loaded from: classes13.dex */
public final class C34838a {

    /* renamed from: a */
    @NotNull
    public static final C34838a f132556a = new C34838a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverSignals;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updateFormData;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __smartForm;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f132561f;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("UISignalSharedType", C41062e.m123518e("UISignalSharedType")).m146496c(C85316x.f352088a.m268102a()).m146494a());
        __serverSignals = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("success", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c(), new C46499t.a("serverSignals", C46503v.m146497a(C46503v.m146498b(hr4.INSTANCE.m151214a()))).m146486e(listM123530q).m146484c());
        __updateFormData = listM123530q2;
        C46499t.a aVar = new C46499t.a("updateFormData", C46503v.m146498b(mg3.INSTANCE.m153846a()));
        lg3.Companion companion = lg3.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion.m153267b()).m146463b(new C46464b0("data")).m146462a())).m146486e(listM123530q2).m146484c());
        __smartForm = listM123518e;
        C46499t.a aVar2 = new C46499t.a("smartForm", C46503v.m146498b(companion.m153266a()));
        sd2.Companion companion2 = sd2.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion2.m157864o4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m157871p4()).m146463b(new C46464b0("sessionId")).m146462a(), new C46491p.a(companion2.m157878q4()).m146463b(new C46464b0("sessionToken")).m146462a())).m146486e(listM123518e).m146484c());
        f132561f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m104215a() {
        return __root;
    }
}
