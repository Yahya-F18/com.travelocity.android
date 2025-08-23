package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50424s5;
import md0.a10;
import md0.ef1;
import md0.hy1;
import md0.my1;
import md0.w22;
import md0.x02;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import py.C61605m;

/* compiled from: LodgingFormSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lty/k0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__inputs", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__lodgingRecommendationClickstreamEvent", "e", "__adaptExSuccessActionTracking", PhoneLaunchActivity.TAG, "__adaptExSuccessEvents", "g", "__submit", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.k0 */
/* loaded from: classes15.dex */
public final class C74446k0 {

    /* renamed from: a */
    @NotNull
    public static final C74446k0 f300874a = new C74446k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inputs;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lodgingRecommendationClickstreamEvent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExSuccessActionTracking;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExSuccessEvents;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __submit;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingTextInput", C41062e.m123518e("LodgingTextInput")).m146496c(C74522x0.f301420a.m234573a()).m146494a());
        __inputs = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("recommendationResponseId", companion.m149368a()).m146484c());
        __lodgingRecommendationClickstreamEvent = listM123518e;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AdaptexCampaignTrackingDetail", C41062e.m123518e("AdaptexCampaignTrackingDetail")).m146496c(C74445k.f300872a.m234496a()).m146494a());
        __adaptExSuccessActionTracking = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingAdaptExAnalyticsEvent", C41062e.m123518e("LodgingAdaptExAnalyticsEvent")).m146496c(C61605m.f245006a.m192318a()).m146494a());
        __adaptExSuccessEvents = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q2).m146484c(), new C46499t.a("lodgingRecommendationClickstreamEvent", w22.INSTANCE.m161533a()).m146486e(listM123518e).m146484c(), new C46499t.a("adaptExSuccessActionTracking", C46503v.m146497a(C46503v.m146498b(C50424s5.INSTANCE.m157131a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("adaptExSuccessEvents", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(hy1.INSTANCE.m151326a())))).m146486e(listM123530q4).m146484c());
        __submit = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("inputs", C46503v.m146497a(C46503v.m146498b(x02.INSTANCE.m162010a()))).m146486e(listM123530q).m146484c(), new C46499t.a("submit", C46503v.m146498b(my1.INSTANCE.m154138a())).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234497a() {
        return __root;
    }
}
