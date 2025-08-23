package p416lw;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.EnumC46996bm;
import md0.a10;
import md0.bh2;
import md0.ch2;
import md0.dh2;
import md0.ef1;
import md0.gh2;
import md0.jq0;
import md0.k04;
import md0.ly2;
import md0.pr4;
import md0.qq0;
import md0.tq4;
import md0.uq4;
import md0.xm1;
import md0.z13;
import md0.zg2;
import org.jetbrains.annotations.NotNull;
import p288he.C31874b2;
import p288he.C31885e1;
import p405le.C43674s0;
import p625ty.C74425g3;
import t30.C71480h4;

/* compiled from: OfferRecommendationCardsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b6\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0007\u001a\u0004\b8\u00109¨\u0006;"}, m122960d2 = {"Llw/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onImage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onRecommendationMediaItem", "d", "__onImage1", "e", "__media1", PhoneLaunchActivity.TAG, "__onRecommendationImageGallery", "g", "__media", "h", "__heading", "i", "__onEGDSPlainText", "j", "__onProductRatingLink", "k", "__supportingMessages", "l", "__onProductRatingSummary", "m", "__listItems", "n", "__onEGDSTextIconList", "o", "__onEGDSParagraph", "p", "__content", "q", "__details", "r", "__tripSaveItem", "s", "__impression", "t", "__resource", "u", "__analytics", Defaults.ABLY_VERSION_PARAM, "__cardAction", "w", "__price", "x", "__badges", "y", "__render", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw.a */
/* loaded from: classes15.dex */
public final class C45466a {

    /* renamed from: a */
    @NotNull
    public static final C45466a f182635a = new C45466a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onImage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onRecommendationMediaItem;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onImage1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onRecommendationImageGallery;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSPlainText;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onProductRatingLink;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __supportingMessages;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onProductRatingSummary;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listItems;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSTextIconList;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSParagraph;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __details;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripSaveItem;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardAction;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __render;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Image", C41062e.m123518e("Image"));
        C45472g c45472g = C45472g.f182685a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c45472g.m143299a()).m146494a());
        __onImage = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RecommendationMediaItem", C41062e.m123518e("RecommendationMediaItem")).m146496c(C45476k.f182703a.m143303a()).m146494a());
        __onRecommendationMediaItem = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c45472g.m143299a()).m146494a());
        __onImage1 = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(listM123530q3).m146494a());
        __media1 = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("accessibilityText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ASPECT_RATIO, C46503v.m146498b(EnumC46996bm.INSTANCE.m147866a())).m146482a("galleryAspectRatio").m146484c(), new C46499t.a("media", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(xm1.INSTANCE.m162376a())))).m146482a("images").m146486e(listM123530q4).m146484c());
        __onRecommendationImageGallery = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(listM123530q).m146494a(), new C46501u.a("RecommendationMediaItem", C41062e.m123518e("RecommendationMediaItem")).m146496c(listM123530q2).m146494a(), new C46501u.a("RecommendationImageGallery", C41062e.m123518e("RecommendationImageGallery")).m146496c(listM123530q5).m146494a());
        __media = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subTitle", companion.m149368a()).m146484c());
        __heading = listM123530q7;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onEGDSPlainText = listM123518e;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductRatingLink", C41062e.m123518e("ProductRatingLink")).m146496c(C45474i.f182694a.m143301a()).m146494a());
        __onProductRatingLink = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(listM123518e).m146494a(), new C46501u.a("ProductRatingLink", C41062e.m123518e("ProductRatingLink")).m146496c(listM123530q8).m146494a());
        __supportingMessages = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("theme", companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("secondary", companion.m149368a()).m146484c(), new C46499t.a("supportingMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ly2.INSTANCE.m153546a())))).m146486e(listM123530q9).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c());
        __onProductRatingSummary = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextIconListItem", C41062e.m123518e("EGDSTextIconListItem")).m146496c(C31874b2.f119821a.m94561a()).m146494a());
        __listItems = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("egdsElementId", companion.m149368a()).m146484c(), new C46499t.a("listItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(jq0.INSTANCE.m152278a())))).m146486e(listM123530q11).m146484c(), new C46499t.a("size", qq0.INSTANCE.m156338a()).m146484c());
        __onEGDSTextIconList = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSParagraph", C41062e.m123518e("EGDSParagraph")).m146496c(C31885e1.f119862a.m94572a()).m146494a());
        __onEGDSParagraph = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductRatingSummary", C41062e.m123518e("ProductRatingSummary")).m146496c(listM123530q10).m146494a(), new C46501u.a("EGDSTextIconList", C41062e.m123518e("EGDSTextIconList")).m146496c(listM123530q12).m146494a(), new C46501u.a("EGDSParagraph", C41062e.m123518e("EGDSParagraph")).m146496c(listM123530q13).m146494a());
        __content = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("content", C46503v.m146498b(ch2.INSTANCE.m148324a())).m146486e(listM123530q14).m146484c());
        __details = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSaveItem", C41062e.m123518e("TripsSaveItem")).m146496c(C71480h4.f286462a.m223365a()).m146494a());
        __tripSaveItem = listM123530q16;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C45469d c45469d = C45469d.f182675a;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c45469d.m143296a()).m146494a());
        __impression = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("URI", C41063f.m123530q("ClipboardURI", "FBMessengerURI", "GenericURI", "GeoURI", "HttpURI", "MailToURI", "MobileAppURI", "RelativeURI", "SelfReferencedURI", "SMSToURI", "TelURI", "Uri", "WhatsappURI")).m146496c(C43674s0.f174879a.m137110a()).m146494a());
        __resource = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c45469d.m143296a()).m146494a());
        __analytics = listM123530q19;
        C46499t c46499tM146484c3 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("resource", C46503v.m146498b(pr4.INSTANCE.m155782a())).m146486e(listM123530q18).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("target", C46503v.m146498b(uq4.INSTANCE.m159326a())).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, new C46499t.a("analytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q19).m146484c());
        __cardAction = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPrice", C41062e.m123518e("PropertyPrice")).m146496c(C74425g3.f300703a.m234476a()).m146494a());
        __price = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("OffersRecommendationBadges", C41062e.m123518e("OffersRecommendationBadges")).m146496c(C45467b.f182661a.m143294a()).m146494a());
        __badges = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c45469d.m143296a()).m146494a());
        __render = listM123530q23;
        __root = C41063f.m123530q(new C46499t.a("media", C46503v.m146498b(dh2.INSTANCE.m148854a())).m146486e(listM123530q6).m146484c(), new C46499t.a("heading", C46503v.m146498b(gh2.INSTANCE.m150525a())).m146486e(listM123530q7).m146484c(), new C46499t.a("details", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(bh2.INSTANCE.m147812a())))).m146486e(listM123530q15).m146484c(), new C46499t.a("tripSaveItem", k04.INSTANCE.m152472a()).m146486e(listM123530q16).m146484c(), new C46499t.a("impression", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q17).m146484c(), new C46499t.a("cardAction", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q20).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(z13.INSTANCE.m163167a())).m146486e(listM123530q21).m146484c(), new C46499t.a("badges", zg2.INSTANCE.m163382a()).m146486e(listM123530q22).m146484c(), new C46499t.a("render", companion2.m147017a()).m146486e(listM123530q23).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m143293a() {
        return __root;
    }
}
