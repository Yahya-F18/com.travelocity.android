package h20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import ma.CompiledCondition;
import md0.b13;
import md0.ef1;
import md0.fd2;
import md0.qy1;
import md0.sn3;
import md0.t22;
import md0.v33;
import md0.yb2;
import org.jetbrains.annotations.NotNull;
import py.C61585f0;

/* compiled from: LodgingProductCardQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lh20/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onMishopUIText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__propertyCancellationInfo", "d", "__packageDetails", "e", "__card", PhoneLaunchActivity.TAG, "__onLodgingProductViewSuccess", "g", "__lodgingProduct", "h", "__propertyInfo", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h20.a */
/* loaded from: classes15.dex */
public final class C31240a {

    /* renamed from: a */
    @NotNull
    public static final C31240a f117018a = new C31240a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIText;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyCancellationInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packageDetails;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLodgingProductViewSuccess;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lodgingProduct;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyInfo;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: j */
    public static final int f117027j;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", sn3.INSTANCE.m158101a()).m146484c());
        __onMishopUIText = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIText", C41062e.m123518e("MishopUIText")).m146496c(listM123530q).m146494a());
        __propertyCancellationInfo = listM123530q2;
        C46499t.a aVar = new C46499t.a("propertyCancellationInfo", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(yb2.INSTANCE.m162748a()))));
        fd2.Companion companion2 = fd2.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m149928l()).m146463b(new C46464b0("propertyNaturalKeyInput")).m146462a())).m146486e(listM123530q2).m146484c());
        __packageDetails = listM123518e;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCard", C41062e.m123518e("LodgingCard")).m146496c(C61585f0.f244887a.m192298a()).m146494a());
        __card = listM123530q3;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("card", C46503v.m146498b(qy1.INSTANCE.m156480a())).m146486e(listM123530q3).m146484c());
        __onLodgingProductViewSuccess = listM123518e2;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingProductViewSuccess", C41062e.m123518e("LodgingProductViewSuccess")).m146496c(listM123518e2).m146494a());
        __lodgingProduct = listM123530q4;
        C46499t.a aVar2 = new C46499t.a("lodgingProduct", C46503v.m146498b(t22.INSTANCE.m158361a()));
        b13.Companion companion3 = b13.INSTANCE;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m147576b()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion3.m147577c()).m146463b(new C46464b0("searchOffer")).m146462a())).m146486e(listM123530q4).m146484c());
        __propertyInfo = listM123518e3;
        C46499t.a aVarM146485d = new C46499t.a("packageDetails", C46503v.m146498b(companion2.m149917a())).m146485d(C41062e.m123518e(new CompiledCondition("includeCancellationInfo", false)));
        v33.Companion companion4 = v33.INSTANCE;
        __root = C41063f.m123530q(aVarM146485d.m146483b(C41062e.m123518e(new C46491p.a(companion4.m160433M6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c(), new C46499t.a("propertyInfo", C46503v.m146498b(companion3.m147575a())).m146483b(C41063f.m123530q(new C46491p.a(companion4.m160490Q7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion4.m160504R7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion4.m160518S7()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion4.m160532T7()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e3).m146484c());
        f117027j = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m93146a() {
        return __root;
    }
}
