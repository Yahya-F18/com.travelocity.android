package xd0;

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
import org.jetbrains.annotations.NotNull;
import wd0.C79169a;
import yd0.C85239a0;
import yd0.C85272r;
import yd0.C85274s;
import yd0.C85283w0;

/* compiled from: UpdatePaymentMethodMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lxd0/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__updatedFops", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__updatePaymentMethod", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xd0.b */
/* loaded from: classes17.dex */
public final class C82465b {

    /* renamed from: a */
    @NotNull
    public static final C82465b f340411a = new C82465b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updatedFops;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __updatePaymentMethod;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(C85272r.INSTANCE.m268034a())).m146484c(), new C46501u.a("CreditCardPaymentFop", C41062e.m123518e("CreditCardPaymentFop")).m146496c(C79169a.f326122a.m249588a()).m146494a());
        __updatedFops = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("updatedFops", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C85274s.INSTANCE.m268040a())))).m146486e(listM123530q).m146484c());
        __updatePaymentMethod = listM123518e;
        C46499t.a aVar = new C46499t.a("updatePaymentMethod", C46503v.m146498b(C85283w0.INSTANCE.m268060a()));
        C85239a0.Companion companion = C85239a0.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m267939d()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m267940e()).m146463b(new C46464b0("updatePaymentMethodRequest")).m146462a())).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m260490a() {
        return __root;
    }
}
