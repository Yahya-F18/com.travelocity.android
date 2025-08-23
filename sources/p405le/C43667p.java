package p405le;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.ef1;
import md0.l50;
import md0.nn0;
import md0.qn0;
import md0.ze1;
import org.jetbrains.annotations.NotNull;
import p016ak.C1176c;

/* compiled from: EgdsMapFeatureSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lle/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__markerPosition", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clientSideAnalytics", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: le.p */
/* loaded from: classes12.dex */
public final class C43667p {

    /* renamed from: a */
    @NotNull
    public static final C43667p f174853a = new C43667p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __markerPosition;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Coordinates", C41062e.m123518e("Coordinates")).m146496c(C1176c.f6008a.m3721a()).m146494a());
        __markerPosition = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clientSideAnalytics = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("markerPosition", C46503v.m146498b(l50.INSTANCE.m153105a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("markerStatus", qn0.INSTANCE.m156292a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("clientSideAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("description", companion.m149368a()).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("id", companion.m149368a()).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("name", companion.m149368a()).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("onEnterAccessibilityMessage", companion.m149368a()).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("onSelectAccessibilityMessage", companion.m149368a()).m146484c();
        ze1.Companion companion2 = ze1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, new C46499t.a(AppsFlyerConstants.PRICE, companion2.m163346a()).m146484c(), new C46499t.a("qualifiers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("score", companion2.m163346a()).m146484c(), new C46499t.a("type", nn0.INSTANCE.m154510a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m137103a() {
        return __root;
    }
}
