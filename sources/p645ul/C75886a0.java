package p645ul;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import md0.C46834av;
import md0.C46846ax;
import md0.C47257cv;
import md0.C47280cz;
import md0.C47871fv;
import md0.C47883fx;
import md0.C48513iy;
import md0.C51402wy;
import md0.ef1;
import md0.km2;
import md0.lm2;
import md0.th1;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;
import p405le.C43682z;

/* compiled from: CarRecommendationCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bd\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0007R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0007R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0007R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010\u0007R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0007R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0007R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0007R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0007R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0007R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0007R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0007R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0007R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0007R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0007R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0007R\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0007\u001a\u0004\bf\u0010g¨\u0006i"}, m122960d2 = {"Lul/a0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__icon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__icon1", "e", "__text", PhoneLaunchActivity.TAG, "__subText", "g", "__action1", "h", "__onDateTimeRecommendationCard", "i", "__icon2", "j", "__location", "k", "__city", "l", "__distanceText", "m", "__action2", "n", "__pickUpLocation", "o", "__onLocationRecommendationCard", "p", "__icon3", "q", "__action3", "r", "__analytics", "s", "__image", "t", "__title", "u", "__subText1", Defaults.ABLY_VERSION_PARAM, "__button", "w", "__title1", "x", "__subTitle", "y", "__text1", "z", "__button1", "A", "__closeDialog", "B", "__title2", "C", "__body", "D", "__confidenceMessage", "E", "__onPartnerRecommendationDialogContent", "F", "__content", "G", "__image1", "H", "__onPartnerRecommendationDialog", "I", "__dialog", "J", "__onPartnerRecommendationCard", "K", "__icon4", "L", "__action4", "M", "__analytics1", "N", "__image2", "O", "__title3", "P", "__subText2", "Q", "__button2", "R", "__onAlternateRecommendationCard", "S", "__icon5", "T", "__action5", "U", "__recommendationDialog", "V", "__onLimitedResultMessageOnRecommendationCard", "W", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul.a0 */
/* loaded from: classes14.dex */
public final class C75886a0 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeDialog;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title2;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __body;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __confidenceMessage;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPartnerRecommendationDialogContent;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image1;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPartnerRecommendationDialog;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onPartnerRecommendationCard;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon4;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action4;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics1;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image2;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title3;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subText2;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button2;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAlternateRecommendationCard;

    /* renamed from: S, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon5;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action5;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __recommendationDialog;

    /* renamed from: V, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLimitedResultMessageOnRecommendationCard;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: X */
    public static final int f307362X;

    /* renamed from: a */
    @NotNull
    public static final C75886a0 f307363a = new C75886a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __text;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subText;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onDateTimeRecommendationCard;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon2;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __location;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __city;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __distanceText;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action2;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pickUpLocation;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLocationRecommendationCard;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon3;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action3;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subText1;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title1;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subTitle;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __text1;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button1;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __icon = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("CarAction", C41062e.m123518e("CarAction"));
        C75885a c75885a = C75885a.f307335a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c75885a.m237875a()).m146494a());
        __action = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icon1 = listM123530q3;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("CarsRichText", C41062e.m123518e("CarsRichText"));
        C75904j0 c75904j0 = C75904j0.f307487a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c75904j0.m237894a()).m146494a());
        __text = listM123530q4;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText"));
        C75925u c75925u = C75925u.f307643a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c4, aVar4.m146496c(c75925u.m237915a()).m146494a());
        __subText = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(c75885a.m237875a()).m146494a());
        __action1 = listM123530q6;
        th1.Companion companion2 = th1.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q3).m146484c();
        C47280cz.Companion companion3 = C47280cz.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion3.m148593a()).m146486e(listM123530q4).m146484c();
        C47883fx.Companion companion4 = C47883fx.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("subText", companion4.m150202a()).m146486e(listM123530q5).m146484c();
        C46834av.Companion companion5 = C46834av.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("action", companion5.m147463a()).m146486e(listM123530q6).m146484c());
        __onDateTimeRecommendationCard = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icon2 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarsRichText", C41062e.m123518e("CarsRichText")).m146496c(c75904j0.m237894a()).m146494a());
        __location = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __city = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __distanceText = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(c75885a.m237875a()).m146494a());
        __action2 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarSearchLocation", C41062e.m123518e("CarSearchLocation")).m146496c(C75892d0.f307416a.m237882a()).m146494a());
        __pickUpLocation = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q8).m146484c(), new C46499t.a("location", companion3.m148593a()).m146486e(listM123530q9).m146484c(), new C46499t.a("city", companion4.m150202a()).m146486e(listM123530q10).m146484c(), new C46499t.a("distanceText", companion4.m150202a()).m146486e(listM123530q11).m146484c(), new C46499t.a("action", companion5.m147463a()).m146486e(listM123530q12).m146484c(), new C46499t.a("pickUpLocation", C48513iy.INSTANCE.m151846a()).m146486e(listM123530q13).m146484c());
        __onLocationRecommendationCard = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icon3 = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(c75885a.m237875a()).m146494a());
        __action3 = listM123530q16;
        C46499t c46499tM146484c8 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar5 = new C46501u.a("CarAnalytics", C41062e.m123518e("CarAnalytics"));
        C75889c c75889c = C75889c.f307401a;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(c46499tM146484c8, aVar5.m146496c(c75889c.m237879a()).m146494a());
        __analytics = listM123530q17;
        C46499t c46499tM146484c9 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar6 = new C46501u.a("Image", C41062e.m123518e("Image"));
        C43682z c43682z = C43682z.f174896a;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(c46499tM146484c9, aVar6.m146496c(c43682z.m137118a()).m146494a());
        __image = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __title = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __subText1 = listM123530q20;
        C46499t c46499tM146484c10 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar7 = new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem"));
        C75887b c75887b = C75887b.f307389a;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(c46499tM146484c10, aVar7.m146496c(c75887b.m237877a()).m146494a());
        __button = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __title1 = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __subTitle = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __text1 = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem")).m146496c(c75887b.m237877a()).m146494a());
        __button1 = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(c75885a.m237875a()).m146494a());
        __closeDialog = listM123530q26;
        C46499t c46499tM146484c11 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar8 = new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText"));
        C75912n0 c75912n0 = C75912n0.f307536a;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(c46499tM146484c11, aVar8.m146496c(c75912n0.m237902a()).m146494a());
        __title2 = listM123530q27;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75912n0.m237902a()).m146494a());
        __body = listM123530q28;
        List<AbstractC46511z> listM123530q29 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75912n0.m237902a()).m146494a());
        __confidenceMessage = listM123530q29;
        C46846ax.Companion companion6 = C46846ax.INSTANCE;
        List<AbstractC46511z> listM123530q30 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion6.m147487a())).m146486e(listM123530q27).m146484c(), new C46499t.a("body", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m147487a())))))).m146486e(listM123530q28).m146484c(), new C46499t.a("confidenceMessage", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m147487a())))).m146486e(listM123530q29).m146484c());
        __onPartnerRecommendationDialogContent = listM123530q30;
        List<AbstractC46511z> listM123530q31 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PartnerRecommendationDialogContent", C41062e.m123518e("PartnerRecommendationDialogContent")).m146496c(listM123530q30).m146494a());
        __content = listM123530q31;
        List<AbstractC46511z> listM123530q32 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a());
        __image1 = listM123530q32;
        C46499t c46499tM146484c12 = new C46499t.a("title", C46503v.m146498b(companion6.m147487a())).m146486e(listM123530q22).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("subTitle", C46503v.m146498b(companion6.m147487a())).m146486e(listM123530q23).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m147487a())))))).m146486e(listM123530q24).m146484c();
        C47257cv.Companion companion7 = C47257cv.INSTANCE;
        C46499t c46499tM146484c15 = new C46499t.a("button", C46503v.m146498b(companion7.m148523a())).m146486e(listM123530q25).m146484c();
        C46499t c46499tM146484c16 = new C46499t.a("closeDialog", C46503v.m146498b(companion5.m147463a())).m146486e(listM123530q26).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a("content", C46503v.m146498b(lm2.INSTANCE.m153343a())).m146486e(listM123530q31).m146484c();
        xm1.Companion companion8 = xm1.INSTANCE;
        List<AbstractC46511z> listM123530q33 = C41063f.m123530q(c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, c46499tM146484c16, c46499tM146484c17, new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(companion8.m162376a())).m146486e(listM123530q32).m146484c());
        __onPartnerRecommendationDialog = listM123530q33;
        List<AbstractC46511z> listM123530q34 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PartnerRecommendationDialog", C41062e.m123518e("PartnerRecommendationDialog")).m146496c(listM123530q33).m146494a());
        __dialog = listM123530q34;
        C46499t c46499tM146484c18 = new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q15).m146484c();
        C46499t c46499tM146484c19 = new C46499t.a("action", companion5.m147463a()).m146486e(listM123530q16).m146484c();
        C47871fv.Companion companion9 = C47871fv.INSTANCE;
        List<AbstractC46511z> listM123530q35 = C41063f.m123530q(c46499tM146484c18, c46499tM146484c19, new C46499t.a("analytics", companion9.m150174a()).m146486e(listM123530q17).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, companion8.m162376a()).m146486e(listM123530q18).m146484c(), new C46499t.a("title", companion6.m147487a()).m146486e(listM123530q19).m146484c(), new C46499t.a("subText", companion6.m147487a()).m146486e(listM123530q20).m146484c(), new C46499t.a("button", companion7.m148523a()).m146486e(listM123530q21).m146484c(), new C46499t.a("dialog", km2.INSTANCE.m152791a()).m146486e(listM123530q34).m146484c());
        __onPartnerRecommendationCard = listM123530q35;
        List<AbstractC46511z> listM123530q36 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icon4 = listM123530q36;
        List<AbstractC46511z> listM123530q37 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(c75885a.m237875a()).m146494a());
        __action4 = listM123530q37;
        List<AbstractC46511z> listM123530q38 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAnalytics", C41062e.m123518e("CarAnalytics")).m146496c(c75889c.m237879a()).m146494a());
        __analytics1 = listM123530q38;
        List<AbstractC46511z> listM123530q39 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a());
        __image2 = listM123530q39;
        List<AbstractC46511z> listM123530q40 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __title3 = listM123530q40;
        List<AbstractC46511z> listM123530q41 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarPhrase", C41063f.m123530q("CarActionableItem", "CarActionableItemForSignin", "CarDialogConfidenceMessage", "CarDialogContent", "CarOfferBadge", "CarPhraseHTMLText", "CarPhraseIconText", "CarPhraseMark", "CarPhrasePairText", "CarPhraseText", "CarsRichText")).m146496c(c75925u.m237915a()).m146494a());
        __subText2 = listM123530q41;
        List<AbstractC46511z> listM123530q42 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarActionableItem", C41062e.m123518e("CarActionableItem")).m146496c(c75887b.m237877a()).m146494a());
        __button2 = listM123530q42;
        List<AbstractC46511z> listM123530q43 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q36).m146484c(), new C46499t.a("action", companion5.m147463a()).m146486e(listM123530q37).m146484c(), new C46499t.a("analytics", companion9.m150174a()).m146486e(listM123530q38).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, companion8.m162376a()).m146486e(listM123530q39).m146484c(), new C46499t.a("title", companion6.m147487a()).m146486e(listM123530q40).m146484c(), new C46499t.a("subText", companion6.m147487a()).m146486e(listM123530q41).m146484c(), new C46499t.a("button", companion7.m148523a()).m146486e(listM123530q42).m146484c());
        __onAlternateRecommendationCard = listM123530q43;
        List<AbstractC46511z> listM123530q44 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icon5 = listM123530q44;
        List<AbstractC46511z> listM123530q45 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarAction", C41062e.m123518e("CarAction")).m146496c(c75885a.m237875a()).m146494a());
        __action5 = listM123530q45;
        List<AbstractC46511z> listM123530q46 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CarsDialog", C41062e.m123518e("CarsDialog")).m146496c(C75902i0.f307472a.m237892a()).m146494a());
        __recommendationDialog = listM123530q46;
        List<AbstractC46511z> listM123530q47 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q44).m146484c(), new C46499t.a("action", companion5.m147463a()).m146486e(listM123530q45).m146484c(), new C46499t.a("recommendationDialog", C51402wy.INSTANCE.m161979a()).m146486e(listM123530q46).m146484c());
        __onLimitedResultMessageOnRecommendationCard = listM123530q47;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q).m146484c(), new C46499t.a("action", companion5.m147463a()).m146486e(listM123530q2).m146484c(), new C46501u.a("DateTimeRecommendationCard", C41062e.m123518e("DateTimeRecommendationCard")).m146496c(listM123530q7).m146494a(), new C46501u.a("LocationRecommendationCard", C41062e.m123518e("LocationRecommendationCard")).m146496c(listM123530q14).m146494a(), new C46501u.a("PartnerRecommendationCard", C41062e.m123518e("PartnerRecommendationCard")).m146496c(listM123530q35).m146494a(), new C46501u.a("AlternateRecommendationCard", C41062e.m123518e("AlternateRecommendationCard")).m146496c(listM123530q43).m146494a(), new C46501u.a("LimitedResultMessageOnRecommendationCard", C41062e.m123518e("LimitedResultMessageOnRecommendationCard")).m146496c(listM123530q47).m146494a());
        f307362X = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m237876a() {
        return __root;
    }
}
