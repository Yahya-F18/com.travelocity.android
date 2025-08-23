package mt;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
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
import md0.fg1;
import md0.o45;
import md0.qt0;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpArticleClickStreamAnalyticsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lmt/q;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onHelpArticleEventPayload", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__article", "d", "__onEGClickstreamEvent", "e", "__event", PhoneLaunchActivity.TAG, "__onExperience", "g", "__experience", "h", "__onWorkFlowItem", "i", "__workFlowList", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mt.q */
/* loaded from: classes14.dex */
public final class C53146q {

    /* renamed from: a */
    @NotNull
    public static final C53146q f213111a = new C53146q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onHelpArticleEventPayload;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __article;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGClickstreamEvent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __event;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onExperience;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __experience;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onWorkFlowItem;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __workFlowList;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f213121k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("articleGroup", companion.m149368a()).m146484c(), new C46499t.a("articleLink", companion.m149368a()).m146484c(), new C46499t.a("articleLinkType", companion.m149368a()).m146484c(), new C46499t.a("articleName", companion.m149368a()).m146484c(), new C46499t.a("documentId", companion.m149368a()).m146484c(), new C46499t.a("searchTerm", companion.m149368a()).m146484c());
        __onHelpArticleEventPayload = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HelpArticleEventPayload", C41062e.m123518e("HelpArticleEventPayload")).m146496c(listM123530q).m146494a());
        __article = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("actionLocation", companion.m149368a()).m146484c(), new C46499t.a("clickstreamTraceId", companion.m149368a()).m146484c(), new C46499t.a("eventCategory", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c());
        __onEGClickstreamEvent = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent")).m146496c(listM123530q3).m146494a());
        __event = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("appName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.APP_VERSION_COOKIE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("pageName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("pageNameDetailed", C46503v.m146498b(companion.m149368a())).m146484c());
        __onExperience = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Experience", C41062e.m123518e("Experience")).m146496c(listM123530q5).m146494a());
        __experience = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("automationStatus", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerProperties.CHANNEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(CancelUrlParams.intent, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("orderLineId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("product", C46503v.m146498b(companion.m149368a())).m146484c());
        __onWorkFlowItem = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("WorkFlowItem", C41062e.m123518e("WorkFlowItem")).m146496c(listM123530q7).m146494a());
        __workFlowList = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a("article", fg1.INSTANCE.m149967a()).m146486e(listM123530q2).m146484c(), new C46499t.a("event", C46503v.m146498b(dk0.INSTANCE.m148885a())).m146486e(listM123530q4).m146484c(), new C46499t.a("experience", C46503v.m146498b(qt0.INSTANCE.m156379a())).m146486e(listM123530q6).m146484c(), new C46499t.a("workFlowList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(o45.INSTANCE.m154850a())))).m146486e(listM123530q8).m146484c());
        f213121k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166785a() {
        return __root;
    }
}
