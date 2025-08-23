package p774yf;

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
import md0.km0;
import md0.t73;
import md0.uo0;
import md0.v33;
import ng.C55054b;
import org.jetbrains.annotations.NotNull;
import p288he.C31880d0;
import p347jf.C36576g;

/* compiled from: SearchFormQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lyf/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__errorSummary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__lodging", "d", "__searchForm", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yf.a */
/* loaded from: classes13.dex */
public final class C85326a {

    /* renamed from: a */
    @NotNull
    public static final C85326a f352117a = new C85326a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorSummary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lodging;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchForm;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSErrorSummary", C41062e.m123518e("EGDSErrorSummary")).m146496c(C31880d0.f119840a.m94567a()).m146494a());
        __errorSummary = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSearchForm", C41063f.m123530q("ActivitySearchForm", "CarSearchForm", "CruiseSearchForm", "FlightSearchForm", "FlightSearchInputForm", "GroundTransportationSearchForm", "LodgingSearchForm", "MishopUIChangePackageForm", "PackageSearchForm", "PackagesSearchForm")).m146496c(C36576g.f140323a.m109245a()).m146494a(), new C46501u.a("LodgingSearchForm", C41062e.m123518e("LodgingSearchForm")).m146496c(C55054b.f217830a.m171302a()).m146494a(), new C46499t.a("errorSummary", km0.INSTANCE.m152787a()).m146486e(listM123530q).m146484c());
        __lodging = listM123530q2;
        C46499t.a aVar = new C46499t.a("lodging", C46503v.m146498b(uo0.INSTANCE.m159261a()));
        t73.Companion companion2 = t73.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m158452h()).m146463b(new C46464b0("propertySearchCriteriaInput")).m146462a())).m146486e(listM123530q2).m146484c());
        __searchForm = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("searchForm", C46503v.m146498b(companion2.m158445a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160783l9()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m268123a() {
        return __root;
    }
}
