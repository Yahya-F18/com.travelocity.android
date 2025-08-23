package f60;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ec4;
import md0.ef1;
import md0.fc4;
import md0.fd4;
import md0.i10;
import md0.ni4;
import md0.oi4;
import md0.r84;
import md0.rb4;
import md0.ub4;
import md0.uw3;
import md0.wc4;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43645e;
import p405le.C43682z;
import u50.C74845w;
import u50.C74847y;
import z40.C86774d;

/* compiled from: TripsPlannedItemCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0007\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lf60/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cardAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__media", "d", "__analytics", "e", "__menu", PhoneLaunchActivity.TAG, "__badge", "g", "__enrichedSecondaries", "h", "__itemPricePrimer", "i", "__priceAlertsToggle", "j", "__commentsAndVotes", "k", "__logo", "l", "__contextualCardPrimer", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f60.c */
/* loaded from: classes16.dex */
public final class C26431c {

    /* renamed from: a */
    @NotNull
    public static final C26431c f96372a = new C26431c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardAction;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __menu;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __enrichedSecondaries;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __itemPricePrimer;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceAlertsToggle;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __commentsAndVotes;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __logo;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contextualCardPrimer;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: n */
    public static final int f96385n;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIPlannedItemCardAction", C41063f.m123530q("TripsUIItemCardNoAction", "TripsUIViewPackageAction", "UILinkAction")).m146496c(C86774d.f358244a.m272432a()).m146494a());
        __cardAction = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsItemCardMedia", C41063f.m123530q("Image", "TripsUIFigure", "TripsUIItemCardMediaGalleryImage", "TripsUIItemCardMediaGalleryImageCarousel")).m146496c(C26430b.f96369a.m78620a()).m146494a());
        __media = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __analytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemCardMenu", C41062e.m123518e("TripsUIItemCardMenu")).m146496c(C26446r.f96477a.m78636a()).m146494a());
        __menu = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUISavedBadge", C41062e.m123518e("TripsUISavedBadge")).m146496c(C26450v.f96498a.m78640a()).m146494a());
        __badge = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIEnrichedSecondary", C41063f.m123530q("EGDSGraphicText", "EGDSPlainText", "EGDSStylizedText", "TripsUIBadgeText", "TripsUIEnrichedSecondaryGroup", "TripsUITruncatedText")).m146496c(C74845w.f302618a.m235120a()).m146494a());
        __enrichedSecondaries = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemPricePrimer", C41062e.m123518e("TripsUIItemPricePrimer")).m146496c(C26429a.f96366a.m78619a()).m146494a());
        __itemPricePrimer = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemCardPriceAlertsToggle", C41062e.m123518e("TripsUIItemCardPriceAlertsToggle")).m146496c(C26447s.f96482a.m78637a()).m146494a());
        __priceAlertsToggle = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemCardCommentActionCount", C41062e.m123518e("TripsUIItemCardCommentActionCount")).m146496c(C26441m.f96451a.m78631a()).m146494a(), new C46501u.a("TripsUIItemCardVoteActionCount", C41062e.m123518e("TripsUIItemCardVoteActionCount")).m146496c(C26448t.f96488a.m78638a()).m146494a());
        __commentsAndVotes = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __logo = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIItemCardContextualContentPrimer", C41062e.m123518e("TripsUIItemCardContextualContentPrimer")).m146496c(C74847y.f302626a.m235122a()).m146494a());
        __contextualCardPrimer = listM123530q11;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("cardAction", C46503v.m146498b(ni4.INSTANCE.m154435a())).m146482a("plannedCardAction").m146486e(listM123530q).m146484c(), new C46499t.a("media", uw3.INSTANCE.m159412a()).m146486e(listM123530q2).m146484c(), new C46499t.a("mediaPosition", C46503v.m146498b(ec4.INSTANCE.m149335a())).m146484c(), new C46499t.a("analytics", i10.INSTANCE.m151380a()).m146486e(listM123530q3).m146484c(), new C46499t.a("menu", fc4.INSTANCE.m149893a()).m146486e(listM123530q4).m146484c(), new C46499t.a("badge", oi4.INSTANCE.m155058a()).m146486e(listM123530q5).m146484c(), new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("enrichedSecondaries", C46503v.m146497a(C46503v.m146498b(r84.INSTANCE.m156643a()))).m146486e(listM123530q6).m146484c(), new C46499t.a("itemPricePrimer", fd4.INSTANCE.m149933a()).m146486e(listM123530q7).m146484c(), new C46499t.a("priceAlertsToggle", wc4.INSTANCE.m161678a()).m146486e(listM123530q8).m146484c(), new C46499t.a("commentsAndVotes", C46503v.m146497a(C46503v.m146498b(rb4.INSTANCE.m156708a()))).m146486e(listM123530q9).m146484c(), new C46499t.a("logo", xm1.INSTANCE.m162376a()).m146486e(listM123530q10).m146484c(), new C46499t.a("contextualCardPrimer", ub4.INSTANCE.m159075a()).m146486e(listM123530q11).m146484c(), new C46499t.a(ConditionArgument.JSON_PROPERTY_IDENTIFIER, C46503v.m146498b(companion.m149368a())).m146484c());
        f96385n = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m78621a() {
        return __root;
    }
}
