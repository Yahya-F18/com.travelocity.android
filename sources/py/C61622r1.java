package py;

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
import md0.qc3;
import md0.sc3;
import org.jetbrains.annotations.NotNull;
import p288he.C31960x1;

/* compiled from: ShoppingProductCardFooterSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lpy/r1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__items", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__contents", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py.r1 */
/* loaded from: classes15.dex */
public final class C61622r1 {

    /* renamed from: a */
    @NotNull
    public static final C61622r1 f245091a = new C61622r1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contents;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingLink", C41062e.m123518e("ShoppingLink")).m146496c(C61616p1.f245046a.m192329a()).m146494a(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C31960x1.f120128a.m94647a()).m146494a());
        __items = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("items", C46503v.m146497a(C46503v.m146498b(qc3.INSTANCE.m156141a()))).m146486e(listM123530q).m146484c());
        __contents = listM123518e;
        __root = C41063f.m123530q(new C46499t.a("contents", C46503v.m146497a(C46503v.m146498b(sc3.INSTANCE.m157238a()))).m146486e(listM123518e).m146484c(), new C46499t.a("actionId", companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m192335a() {
        return __root;
    }
}
