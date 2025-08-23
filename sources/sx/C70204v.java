package sx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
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
import md0.nu2;
import md0.rt2;
import md0.w00;
import md0.wt2;
import md0.yt2;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsGraphBasedContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lsx/v;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__accessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__data", "d", "__shading", "e", "__legend", PhoneLaunchActivity.TAG, "__trackingToggleActionData", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sx.v */
/* loaded from: classes15.dex */
public final class C70204v {

    /* renamed from: a */
    @NotNull
    public static final C70204v f281072a = new C70204v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibility;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __data;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legend;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trackingToggleActionData;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientAccessibility", C41062e.m123518e("ClientAccessibility")).m146496c(C70132a.f280728a.m218841a()).m146494a());
        __accessibility = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsGraphData", C41063f.m123530q("PriceInsightsGraphDataDottedLine", "PriceInsightsGraphDataMarker", "PriceInsightsGraphDataSolidLine")).m146496c(C70213y.f281113a.m218922a()).m146494a());
        __data = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsGraphShading", C41063f.m123530q("PriceInsightsGraphShadingHatch", "PriceInsightsGraphShadingSolid")).m146496c(C70141c0.f280756a.m218850a()).m146494a());
        __shading = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsGraphLegend", C41062e.m123518e("PriceInsightsGraphLegend")).m146496c(C70149e0.f280783a.m218858a()).m146494a());
        __legend = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsTrackingToggleActionMetadata", C41062e.m123518e("PriceInsightsTrackingToggleActionMetadata")).m146496c(C70165i0.f280860a.m218874a()).m146494a());
        __trackingToggleActionData = listM123530q5;
        C46499t c46499tM146484c = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, w00.INSTANCE.m161486a()).m146486e(listM123530q).m146484c();
        bf1.Companion companion2 = bf1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("totalHorizontalPoints", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("minValue", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("maxValue", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("data", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(rt2.INSTANCE.m156960a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("shading", C46503v.m146497a(C46503v.m146498b(yt2.INSTANCE.m163044a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("legend", C46503v.m146498b(wt2.INSTANCE.m161911a())).m146486e(listM123530q4).m146484c(), new C46499t.a("trackingToggleActionData", nu2.INSTANCE.m154680a()).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m218913a() {
        return __root;
    }
}
