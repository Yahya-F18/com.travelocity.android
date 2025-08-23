package se;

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
import md0.f70;
import md0.l70;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardApplicationFormModuleSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/o4;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__inputFields", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__visibilityConditions", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.o4 */
/* loaded from: classes13.dex */
public final class C68458o4 {

    /* renamed from: a */
    @NotNull
    public static final C68458o4 f274230a = new C68458o4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inputFields;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __visibilityConditions;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f274234e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationFormModuleInput", C41062e.m123518e("CreditCardApplicationFormModuleInput")).m146496c(C68445n4.f274166a.m214353a()).m146494a());
        __inputFields = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardApplicationFormVisibilityCondition", C41062e.m123518e("CreditCardApplicationFormVisibilityCondition")).m146496c(C68547v5.f274690a.m214455a()).m146494a());
        __visibilityConditions = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("description", companion.m149368a()).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("inputFields", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f70.INSTANCE.m149817a())))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("heading", companion.m149368a()).m146484c();
        ye1.Companion companion2 = ye1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, new C46499t.a("isRequired", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("moduleId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("parentId", companion.m149368a()).m146484c(), new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("visibilityConditions", C46503v.m146497a(C46503v.m146498b(l70.INSTANCE.m153131a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("visible", C46503v.m146498b(companion2.m162790a())).m146484c());
        f274234e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214366a() {
        return __root;
    }
}
