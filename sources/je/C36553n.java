package je;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.ef1;
import md0.pr0;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadInfoSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lje/n;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__typeaheadMultiSelect", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: je.n */
/* loaded from: classes12.dex */
public final class C36553n {

    /* renamed from: a */
    @NotNull
    public static final C36553n f140197a = new C36553n();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __typeaheadMultiSelect;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTypeaheadMultiSelect", C41062e.m123518e("EGDSTypeaheadMultiSelect")).m146496c(C36554o.f140200a.m109189a()).m146494a());
        __typeaheadMultiSelect = listM123530q;
        ye1.Companion companion2 = ye1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("allowExactMatch", C46503v.m146498b(companion2.m162790a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("client", companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("domain", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("isDestination", C46503v.m146498b(companion2.m162790a())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a(CarConstants.KEY_LINE_OF_BUSINESS, companion.m149368a()).m146484c();
        bf1.Companion companion3 = bf1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a("maxNumberOfResults", companion3.m147782a()).m146484c(), new C46499t.a("packageType", companion.m149368a()).m146484c(), new C46499t.a("personalize", C46503v.m146498b(companion2.m162790a())).m146484c(), new C46499t.a("regionType", companion3.m147782a()).m146484c(), new C46499t.a("typeaheadFeatures", companion.m149368a()).m146484c(), new C46499t.a("regionId", companion.m149368a()).m146484c(), new C46499t.a("emptyResultsPlaceholder", companion.m149368a()).m146484c(), new C46499t.a("typeaheadMultiSelect", pr0.INSTANCE.m155772a()).m146486e(listM123530q).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m109188a() {
        return __root;
    }
}
