package m10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.eq0;
import md0.jn0;
import org.jetbrains.annotations.NotNull;
import p288he.C31895h;
import p288he.C31951v;

/* compiled from: SearchToolsCompositeLocalizedTextModelSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lm10/x;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__localizedFragment", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__models", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m10.x */
/* loaded from: classes15.dex */
public final class C45911x {

    /* renamed from: a */
    @NotNull
    public static final C45911x f184378a = new C45911x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __localizedFragment;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __models;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText"));
        C31895h c31895h = C31895h.f119893a;
        C46501u c46501uM146494a = aVar.m146496c(c31895h.m94582a()).m146494a();
        C46501u.a aVar2 = new C46501u.a("EGDSCardinalLocalizedText", C41062e.m123518e("EGDSCardinalLocalizedText"));
        C31951v c31951v = C31951v.f120095a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, c46501uM146494a, aVar2.m146496c(c31951v.m94638a()).m146494a());
        __localizedFragment = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(c31895h.m94582a()).m146494a(), new C46501u.a("EGDSCardinalLocalizedText", C41062e.m123518e("EGDSCardinalLocalizedText")).m146496c(c31951v.m94638a()).m146494a());
        __models = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("localizedFragment", C46503v.m146498b(jn0.INSTANCE.m152239a())).m146486e(listM123530q).m146484c(), new C46499t.a("models", C46503v.m146498b(eq0.INSTANCE.m149546a())).m146486e(listM123530q2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m144617a() {
        return __root;
    }
}
