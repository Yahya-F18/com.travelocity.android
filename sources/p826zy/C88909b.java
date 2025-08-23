package p826zy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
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
import md0.a10;
import md0.a12;
import md0.b13;
import md0.cf1;
import md0.ef1;
import md0.eo3;
import md0.fp0;
import md0.hh2;
import md0.ig2;
import md0.k43;
import md0.n02;
import md0.nf3;
import md0.o02;
import md0.of3;
import md0.p03;
import md0.ps2;
import md0.sq4;
import md0.v12;
import md0.v33;
import md0.xp0;
import md0.z13;
import org.jetbrains.annotations.NotNull;
import p288he.C31949u1;
import p405le.C43643d;
import p405le.C43680x;
import p625ty.C74478p2;
import p625ty.C74516w;
import p625ty.C74520w3;
import r10.C63550l;
import sx.C70170j1;

/* compiled from: PropertyPriceSummaryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b2\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0007\u001a\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lzy/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__propertyInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__amount", "d", "__label", "e", "__totalPrice", PhoneLaunchActivity.TAG, "__ratePlans", "g", "__singleUnitOffer", "h", "__displayMessages", "i", "__propertyPrice", "j", "__stickyBar", "k", "__trigger", "l", "__singleUnitOfferDialog", "m", "__listingsHeader", "n", "__onIcon", "o", "__onMark", "p", "__graphic", "q", "__switch", "r", "__impressionTracking", "s", "__lodgingOneKeyBurnSwitch", "t", "__tnlFields", "u", "__propertyOffers", Defaults.ABLY_VERSION_PARAM, "__travelers", "w", "__offersTravelerSelector", "x", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zy.b */
/* loaded from: classes15.dex */
public final class C88909b {

    /* renamed from: a */
    @NotNull
    public static final C88909b f367638a = new C88909b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amount;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __label;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalPrice;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ratePlans;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __singleUnitOffer;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayMessages;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyPrice;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stickyBar;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __singleUnitOfferDialog;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listingsHeader;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMark;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __switch;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionTracking;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lodgingOneKeyBurnSwitch;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tnlFields;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyOffers;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelers;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offersTravelerSelector;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: y */
    public static final int f367662y;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyInfo", C41062e.m123518e("PropertyInfo")).m146496c(C74478p2.f301055a.m234529a()).m146494a());
        __propertyInfo = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __amount = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __label = listM123518e2;
        o02.Companion companion2 = o02.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("amount", companion2.m154764a()).m146486e(listM123518e).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion2.m154764a()).m146486e(listM123518e2).m146484c());
        __totalPrice = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RatePlan", C41062e.m123518e("RatePlan")).m146496c(C74516w.f301375a.m234567a()).m146494a(), new C46501u.a("RatePlan", C41062e.m123518e("RatePlan")).m146496c(C74520w3.f301394a.m234571a()).m146494a());
        __ratePlans = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("totalPrice", eo3.INSTANCE.m149522a()).m146486e(listM123530q2).m146484c(), new C46499t.a("ratePlans", C46503v.m146497a(C46503v.m146498b(k43.INSTANCE.m152542a()))).m146486e(listM123530q3).m146484c());
        __singleUnitOffer = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceDisplayMessage", C41062e.m123518e("PriceDisplayMessage")).m146496c(C70170j1.f280876a.m218879a()).m146494a());
        __displayMessages = listM123530q5;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("displayMessages", C46503v.m146497a(C46503v.m146498b(ps2.INSTANCE.m155790a()))).m146486e(listM123530q5).m146484c());
        __propertyPrice = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("propertyPrice", z13.INSTANCE.m163167a()).m146486e(listM123518e3).m146484c());
        __stickyBar = listM123518e4;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("secondaryValue", companion.m149368a()).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __trigger = listM123530q6;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("trigger", C46503v.m146498b(n02.INSTANCE.m154170a())).m146486e(listM123530q6).m146484c());
        __singleUnitOfferDialog = listM123518e5;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __listingsHeader = listM123518e6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __onIcon = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMark = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q7).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(listM123530q8).m146494a());
        __graphic = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardSwitch", C41062e.m123518e("EGDSStandardSwitch")).m146496c(C31949u1.f120088a.m94636a()).m146494a());
        __switch = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __impressionTracking = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146482a("switchGraphic").m146486e(listM123530q9).m146484c(), new C46499t.a("switch", C46503v.m146498b(xp0.INSTANCE.m162415a())).m146486e(listM123530q10).m146484c(), new C46499t.a("impressionTracking", a10.INSTANCE.m147017a()).m146486e(listM123530q11).m146484c());
        __lodgingOneKeyBurnSwitch = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __tnlFields = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("singleUnitOffer", nf3.INSTANCE.m154393a()).m146486e(listM123530q4).m146484c(), new C46499t.a("stickyBar", p03.INSTANCE.m155342a()).m146486e(listM123518e4).m146484c(), new C46499t.a("singleUnitOfferDialog", of3.INSTANCE.m155016a()).m146486e(listM123518e5).m146484c(), new C46499t.a("listingsHeader", C46503v.m146498b(a12.INSTANCE.m147021a())).m146486e(listM123518e6).m146484c(), new C46499t.a("lodgingOneKeyBurnSwitch", v12.INSTANCE.m159486a()).m146485d(C41062e.m123518e(new CompiledCondition("includeLodgingOneKeyBurnSwitch", false))).m146486e(listM123530q12).m146484c(), new C46499t.a("tnlFields", C46503v.m146497a(C46503v.m146498b(cf1.INSTANCE.m148294a()))).m146486e(listM123530q13).m146484c());
        __propertyOffers = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSearchFormTravelersField", C41062e.m123518e("EGDSSearchFormTravelersField")).m146496c(C63550l.f253465a.m197900a()).m146494a());
        __travelers = listM123530q15;
        List<AbstractC46511z> listM123518e7 = C41062e.m123518e(new C46499t.a("travelers", fp0.INSTANCE.m150099a()).m146486e(listM123530q15).m146484c());
        __offersTravelerSelector = listM123518e7;
        C46499t.a aVar = new C46499t.a("propertyInfo", C46503v.m146498b(b13.INSTANCE.m147575a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41063f.m123530q(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160490Q7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160504R7()).m146463b(new C46464b0("propertyId")).m146462a())).m146486e(listM123530q).m146484c(), new C46499t.a("propertyOffers", ig2.INSTANCE.m151610a()).m146483b(C41063f.m123530q(new C46491p.a(companion3.m160546U7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160588X7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion3.m160614Z7()).m146463b(new C46464b0("propertySearchCriteriaInput")).m146462a())).m146486e(listM123530q14).m146484c(), new C46499t.a("offersTravelerSelector", hh2.INSTANCE.m151063a()).m146483b(C41063f.m123530q(new C46491p.a(companion3.m160878s6()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160892t6()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion3.m160906u6()).m146463b(new C46464b0("propertySearchCriteriaInput")).m146462a())).m146486e(listM123518e7).m146484c());
        f367662y = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m279416a() {
        return __root;
    }
}
