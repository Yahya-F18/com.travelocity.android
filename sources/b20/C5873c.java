package b20;

import a20.C0140k;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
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
import md0.ar0;
import md0.ef1;
import md0.hk0;
import md0.m73;
import md0.n73;
import md0.o73;
import md0.v33;
import md0.xn0;
import md0.yn0;
import org.jetbrains.annotations.NotNull;
import p288he.C31918m2;

/* compiled from: SearchFormPriceInsightsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lb20/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__button", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__price", "d", "__options", "e", "__triggerAction", PhoneLaunchActivity.TAG, "__explainabilityText", "g", "__flexibleDatesMonthly", "h", "__searchFormPriceInsights", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b20.c */
/* loaded from: classes15.dex */
public final class C5873c {

    /* renamed from: a */
    @NotNull
    public static final C5873c f31001a = new C5873c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __triggerAction;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __explainabilityText;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flexibleDatesMonthly;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchFormPriceInsights;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: j */
    public static final int f31010j;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSToggleButton", C41062e.m123518e("EGDSToggleButton")).m146496c(C31918m2.f119963a.m94605a()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("theme", companion.m149368a()).m146484c());
        __price = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("button", ar0.INSTANCE.m147414a()).m146486e(listM123530q).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, hk0.INSTANCE.m151098a()).m146486e(listM123530q2).m146484c());
        __options = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSMoreInfoTriggerAction", C41062e.m123518e("EGDSMoreInfoTriggerAction")).m146496c(C0140k.f635a.m373a()).m146494a());
        __triggerAction = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("triggerAction", C46503v.m146498b(yn0.INSTANCE.m162917a())).m146486e(listM123530q4).m146484c());
        __explainabilityText = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(m73.INSTANCE.m153720a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("explainabilityText", xn0.INSTANCE.m162387a()).m146486e(listM123530q5).m146484c());
        __flexibleDatesMonthly = listM123530q6;
        C46499t.a aVar = new C46499t.a("flexibleDatesMonthly", C46503v.m146498b(n73.INSTANCE.m154275a()));
        o73.Companion companion2 = o73.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m154894b()).m146463b(new C46464b0("gaiaId")).m146462a())).m146486e(listM123530q6).m146484c());
        __searchFormPriceInsights = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("searchFormPriceInsights", C46503v.m146498b(companion2.m154893a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160769k9()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
        f31010j = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m26523a() {
        return __root;
    }
}
