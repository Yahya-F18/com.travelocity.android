package p405le;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.dk0;
import md0.ef1;
import md0.ek0;
import md0.qr3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamAnalyticsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lle/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__event", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__recommendations", "d", "__onTripRecommendationModule", "e", "__onCheckinCheckoutInstructions", PhoneLaunchActivity.TAG, "__payload", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: le.c */
/* loaded from: classes12.dex */
public final class C43641c {

    /* renamed from: a */
    @NotNull
    public static final C43641c f174759a = new C43641c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __event;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __recommendations;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripRecommendationModule;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCheckinCheckoutInstructions;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __payload;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("clickstreamTraceId", companion.m149368a()).m146484c(), new C46499t.a("eventCategory", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c());
        __event = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("position", companion.m149368a()).m146484c(), new C46499t.a("priceDisplayed", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("currencyCode", companion.m149368a()).m146484c(), new C46499t.a("name", companion.m149368a()).m146484c());
        __recommendations = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("responseId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("recommendations", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(qr3.INSTANCE.m156361a())))).m146486e(listM123530q2).m146484c());
        __onTripRecommendationModule = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("pageName", C46503v.m146498b(companion.m149368a())).m146484c());
        __onCheckinCheckoutInstructions = listM123518e;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripRecommendationModule", C41062e.m123518e("TripRecommendationModule")).m146496c(listM123530q3).m146494a(), new C46501u.a("CheckinCheckoutInstructions", C41062e.m123518e("CheckinCheckoutInstructions")).m146496c(listM123518e).m146494a());
        __payload = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(dk0.INSTANCE.m148885a())).m146486e(listM123530q).m146484c(), new C46499t.a("payload", C46503v.m146498b(ek0.INSTANCE.m149453a())).m146486e(listM123530q4).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m137077a() {
        return __root;
    }
}
