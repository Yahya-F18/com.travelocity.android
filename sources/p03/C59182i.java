package p03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;
import x03.C81320l0;
import x03.C81324m;
import x03.C81369v;

/* compiled from: ConsentNestedCheckBoxSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lp03/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__selectAllCheckbox", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__subCheckboxes", "d", "__validationRules", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: p03.i */
/* loaded from: classes3.dex */
public final class C59182i {

    /* renamed from: a */
    @NotNull
    public static final C59182i f235320a = new C59182i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectAllCheckbox;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subCheckboxes;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validationRules;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        C81320l0.Companion companion = C81320l0.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSBasicCheckBox", C41062e.m123518e("EGDSBasicCheckBox"));
        C59162d c59162d = C59162d.f235249a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c59162d.m185130a()).m146494a());
        __selectAllCheckbox = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("EGDSBasicCheckBox", C41062e.m123518e("EGDSBasicCheckBox")).m146496c(c59162d.m185130a()).m146494a());
        __subCheckboxes = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c(), new C46501u.a("EGDSRequiredInputValidation", C41062e.m123518e("EGDSRequiredInputValidation")).m146496c(C59244y1.f235520a.m185212a()).m146494a());
        __validationRules = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m257161a())).m146484c();
        C81324m.Companion companion2 = C81324m.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("selectAllCheckbox", C46503v.m146498b(companion2.m257181a())).m146486e(listM123530q).m146484c(), new C46499t.a("subCheckboxes", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m257181a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("validationRules", C46503v.m146497a(C46503v.m146498b(C81369v.INSTANCE.m257301a()))).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m185150a() {
        return __root;
    }
}
