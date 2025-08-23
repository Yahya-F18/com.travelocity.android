package p706wj;

import com.expedia.flights.shared.FlightsConstants;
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
import md0.fp0;
import md0.hh2;
import md0.v33;
import md0.wg2;
import org.jetbrains.annotations.NotNull;
import r10.C63550l;
import se.C68346f9;

/* compiled from: ContactHostContentQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lwj/m;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__contactHostContent", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__travelers", "d", "__offersTravelerSelector", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.m */
/* loaded from: classes13.dex */
public final class C79534m {

    /* renamed from: a */
    @NotNull
    public static final C79534m f328078a = new C79534m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contactHostContent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelers;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offersTravelerSelector;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f328083f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("OffersInquiryFormLayout", C41062e.m123518e("OffersInquiryFormLayout")).m146496c(C68346f9.f273646a.m214254a()).m146494a());
        __contactHostContent = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSearchFormTravelersField", C41062e.m123518e("EGDSSearchFormTravelersField")).m146496c(C63550l.f253465a.m197900a()).m146494a());
        __travelers = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("travelers", fp0.INSTANCE.m150099a()).m146486e(listM123530q2).m146484c());
        __offersTravelerSelector = listM123518e;
        C46499t.a aVar = new C46499t.a("contactHostContent", wg2.INSTANCE.m161727a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41063f.m123530q(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160442N1()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160456O1()).m146463b(new C46464b0("inquiryFormInput")).m146462a(), new C46491p.a(companion2.m160470P1()).m146463b(new C46464b0("marketing")).m146462a(), new C46491p.a(companion2.m160484Q1()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion2.m160498R1()).m146463b(new C46464b0("referrer")).m146462a(), new C46491p.a(companion2.m160512S1()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion2.m160526T1()).m146463b(new C46464b0("searchOffer")).m146462a(), new C46491p.a(companion2.m160540U1()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion2.m160554V1()).m146463b(new C46464b0("travelAdTrackingInfo")).m146462a())).m146486e(listM123530q).m146484c(), new C46499t.a("offersTravelerSelector", hh2.INSTANCE.m151063a()).m146483b(C41063f.m123530q(new C46491p.a(companion2.m160878s6()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160892t6()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion2.m160906u6()).m146463b(new C46464b0("searchCriteria")).m146462a())).m146486e(listM123518e).m146484c());
        f328083f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250710a() {
        return __root;
    }
}
