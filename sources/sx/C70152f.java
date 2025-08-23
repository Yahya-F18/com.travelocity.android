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
import md0.a10;
import md0.bf1;
import md0.c10;
import md0.ef1;
import md0.pq4;
import md0.pt2;
import md0.ze1;
import org.jetbrains.annotations.NotNull;

/* compiled from: APICreatePriceInsightsTrackingActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lsx/f;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__existingTrackingDialog", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__systemNotificationPermissionsDisabledAction", "d", "__analytics", "e", "__clientSideErrorRepresentationDialog", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sx.f */
/* loaded from: classes15.dex */
public final class C70152f {

    /* renamed from: a */
    @NotNull
    public static final C70152f f280795a = new C70152f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __existingTrackingDialog;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __systemNotificationPermissionsDisabledAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideErrorRepresentationDialog;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsExistingTrackingDialogAction", C41062e.m123518e("PriceInsightsExistingTrackingDialogAction")).m146496c(C70160h.f280837a.m218869a()).m146494a());
        __existingTrackingDialog = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIDisableSystemNotificationsAction", C41062e.m123518e("UIDisableSystemNotificationsAction")).m146496c(C70181n0.f280937a.m218890a()).m146494a());
        __systemNotificationPermissionsDisabledAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C70136b.f280739a.m218845a()).m146494a());
        __analytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideErrorRepresentationDialog", C41062e.m123518e("ClientSideErrorRepresentationDialog")).m146496c(C70148e.f280778a.m218857a()).m146494a());
        __clientSideErrorRepresentationDialog = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("priceShown", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("existingTrackingDialog", pt2.INSTANCE.m155810a()).m146486e(listM123530q).m146484c(), new C46499t.a("systemNotificationPermissionsDisabledAction", C46503v.m146498b(pq4.INSTANCE.m155768a())).m146486e(listM123530q2).m146484c(), new C46499t.a("analytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q3).m146484c(), new C46499t.a("clientSideErrorRepresentationDialog", c10.INSTANCE.m148084a()).m146486e(listM123530q4).m146484c(), new C46499t.a("timeSeriesTierShown", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c(), new C46499t.a("priceTrend", companion.m149368a()).m146484c(), new C46499t.a("lowestPredictedPrice", ze1.INSTANCE.m163346a()).m146484c(), new C46499t.a("lowestPredictedPriceDate", companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m218861a() {
        return __root;
    }
}
