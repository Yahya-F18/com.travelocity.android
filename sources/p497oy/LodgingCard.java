package p497oy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import ge.EgdsIconRating;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import ge.EgdsTextWrapper;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClickStreamEventFragment;
import ke.ClientSideAnalytics;
import ke.ClientSideIncludeURLsAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.el0;
import md0.kb3;
import md0.uq4;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import re.UiGraphicFragment;

/* compiled from: LodgingCard.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bT\b\u0086\b\u0018\u00002\u00020\u0001:>L\\PonZpfqrsBtuVv_wkxGyz{bNj|}X~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001.\u0085\u0001:\u0086\u0001=\u0087\u0001<\u0088\u0001@h\u0089\u0001DR\u008a\u0001Bõ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0012\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u0012\u0012\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0012\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0012¢\u0006\u0004\b,\u0010-J¨\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00122\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00122\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00122\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00108\u001a\u0002072\b\u00106\u001a\u0004\u0018\u000105HÖ\u0003¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u00101R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b:\u0010?R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\b=\u0010FR\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bJ\u0010K\u001a\u0004\b@\u0010IR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bB\u0010T\u001a\u0004\bP\u0010UR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00128\u0006¢\u0006\f\n\u0004\bZ\u0010W\u001a\u0004\bZ\u0010YR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bR\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b<\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bN\u0010a\u001a\u0004\bb\u0010cR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\\\u0010d\u001a\u0004\bG\u0010eR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bb\u0010;\u001a\u0004\bD\u00101R\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b_\u0010W\u001a\u0004\bf\u0010YR\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001f\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bh\u0010W\u001a\u0004\bL\u0010YR\u001f\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bX\u0010W\u001a\u0004\bj\u0010YR\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bV\u0010mR\u001f\u0010+\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bn\u0010W\u001a\u0004\bk\u0010Y¨\u0006\u008b\u0001"}, m122960d2 = {"Loy/c1;", "Lma/m0;", "", "id", "Loy/c1$i;", "callOut", "Loy/c1$q;", "featuredHeader", "Lmd0/el0;", "cardBackgroundTheme", "Loy/c1$j;", "cardLink", "Loy/c1$z;", "impressionAnalytics", "Loy/c1$x;", "headingSection", "Loy/c1$m;", "dateSection", "", "Loy/c1$w0;", "summarySections", "Loy/c1$t;", "footerActions", "Loy/c1$c0;", "mediaSection", "Loy/c1$q0;", "renderAnalytics", "Loy/c1$o0;", "priceSection", "Loy/c1$k;", "compareSection", "clickActionId", "Loy/c1$t0;", "shoppingInvokeFunctionParams", "Loy/c1$u0;", "shoppingJoinListContainer", "Loy/c1$l;", "contents", "Loy/c1$b;", "adaptexSuccessActionTracking", "Loy/c1$s;", "footer", "Loy/c1$x0;", "tnlFields", "<init>", "(Ljava/lang/String;Loy/c1$i;Loy/c1$q;Lmd0/el0;Loy/c1$j;Loy/c1$z;Loy/c1$x;Loy/c1$m;Ljava/util/List;Ljava/util/List;Loy/c1$c0;Loy/c1$q0;Loy/c1$o0;Loy/c1$k;Ljava/lang/String;Ljava/util/List;Loy/c1$u0;Ljava/util/List;Ljava/util/List;Loy/c1$s;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Loy/c1$i;Loy/c1$q;Lmd0/el0;Loy/c1$j;Loy/c1$z;Loy/c1$x;Loy/c1$m;Ljava/util/List;Ljava/util/List;Loy/c1$c0;Loy/c1$q0;Loy/c1$o0;Loy/c1$k;Ljava/lang/String;Ljava/util/List;Loy/c1$u0;Ljava/util/List;Ljava/util/List;Loy/c1$s;Ljava/util/List;)Loy/c1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "o", "e", "Loy/c1$i;", "()Loy/c1$i;", PhoneLaunchActivity.TAG, "Loy/c1$q;", "k", "()Loy/c1$q;", "g", "Lmd0/el0;", "()Lmd0/el0;", "h", "Loy/c1$j;", "()Loy/c1$j;", "getCardLink$annotations", "()V", "i", "Loy/c1$z;", "p", "()Loy/c1$z;", "j", "Loy/c1$x;", "n", "()Loy/c1$x;", "Loy/c1$m;", "()Loy/c1$m;", "l", "Ljava/util/List;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/List;", "m", "Loy/c1$c0;", "q", "()Loy/c1$c0;", "Loy/c1$q0;", "s", "()Loy/c1$q0;", "Loy/c1$o0;", "r", "()Loy/c1$o0;", "Loy/c1$k;", "()Loy/c1$k;", "t", "Loy/c1$u0;", "u", "()Loy/c1$u0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "w", "Loy/c1$s;", "()Loy/c1$s;", "x", "z", "w0", "c0", "q0", "o0", "t0", "u0", "b", "x0", "s0", "d0", "p0", "f0", "y", "n0", "e0", "b0", "v0", "y0", "g0", "k0", "a0", "i0", "j0", "r0", "h0", "l0", "m0", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.c1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CallOut callOut;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FeaturedHeader featuredHeader;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final el0 cardBackgroundTheme;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final CardLink cardLink;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final HeadingSection headingSection;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final DateSection dateSection;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SummarySection> summarySections;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FooterAction> footerActions;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final MediaSection mediaSection;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final RenderAnalytics renderAnalytics;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final PriceSection priceSection;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final CompareSection compareSection;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final String clickActionId;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final List<ShoppingInvokeFunctionParam> shoppingInvokeFunctionParams;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final ShoppingJoinListContainer shoppingJoinListContainer;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final List<Content> contents;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final List<AdaptexSuccessActionTracking> adaptexSuccessActionTracking;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final Footer footer;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final List<TnlField1> tnlFields;

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0017\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Loy/c1$a;", "", "", "__typename", "Loy/c1$i0;", "onShoppingNavigateToOverlay", "Loy/c1$j0;", "onShoppingNavigateToURI", "Loy/c1$h0;", "onShoppingInvokeFunction", "Loy/c1$l0;", "onShoppingScrollsToView", "<init>", "(Ljava/lang/String;Loy/c1$i0;Loy/c1$j0;Loy/c1$h0;Loy/c1$l0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Loy/c1$i0;", "()Loy/c1$i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loy/c1$j0;", "()Loy/c1$j0;", "d", "Loy/c1$h0;", "()Loy/c1$h0;", "Loy/c1$l0;", "()Loy/c1$l0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnShoppingNavigateToOverlay onShoppingNavigateToOverlay;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnShoppingNavigateToURI onShoppingNavigateToURI;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final OnShoppingInvokeFunction onShoppingInvokeFunction;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final OnShoppingScrollsToView onShoppingScrollsToView;

        public Action(@NotNull String __typename, OnShoppingNavigateToOverlay onShoppingNavigateToOverlay, OnShoppingNavigateToURI onShoppingNavigateToURI, OnShoppingInvokeFunction onShoppingInvokeFunction, OnShoppingScrollsToView onShoppingScrollsToView) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onShoppingNavigateToOverlay = onShoppingNavigateToOverlay;
            this.onShoppingNavigateToURI = onShoppingNavigateToURI;
            this.onShoppingInvokeFunction = onShoppingInvokeFunction;
            this.onShoppingScrollsToView = onShoppingScrollsToView;
        }

        /* renamed from: a, reason: from getter */
        public final OnShoppingInvokeFunction getOnShoppingInvokeFunction() {
            return this.onShoppingInvokeFunction;
        }

        /* renamed from: b, reason: from getter */
        public final OnShoppingNavigateToOverlay getOnShoppingNavigateToOverlay() {
            return this.onShoppingNavigateToOverlay;
        }

        /* renamed from: c, reason: from getter */
        public final OnShoppingNavigateToURI getOnShoppingNavigateToURI() {
            return this.onShoppingNavigateToURI;
        }

        /* renamed from: d, reason: from getter */
        public final OnShoppingScrollsToView getOnShoppingScrollsToView() {
            return this.onShoppingScrollsToView;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.onShoppingNavigateToOverlay, action.onShoppingNavigateToOverlay) && Intrinsics.m123810e(this.onShoppingNavigateToURI, action.onShoppingNavigateToURI) && Intrinsics.m123810e(this.onShoppingInvokeFunction, action.onShoppingInvokeFunction) && Intrinsics.m123810e(this.onShoppingScrollsToView, action.onShoppingScrollsToView);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = this.onShoppingNavigateToOverlay;
            int iHashCode2 = (iHashCode + (onShoppingNavigateToOverlay == null ? 0 : onShoppingNavigateToOverlay.hashCode())) * 31;
            OnShoppingNavigateToURI onShoppingNavigateToURI = this.onShoppingNavigateToURI;
            int iHashCode3 = (iHashCode2 + (onShoppingNavigateToURI == null ? 0 : onShoppingNavigateToURI.hashCode())) * 31;
            OnShoppingInvokeFunction onShoppingInvokeFunction = this.onShoppingInvokeFunction;
            int iHashCode4 = (iHashCode3 + (onShoppingInvokeFunction == null ? 0 : onShoppingInvokeFunction.hashCode())) * 31;
            OnShoppingScrollsToView onShoppingScrollsToView = this.onShoppingScrollsToView;
            return iHashCode4 + (onShoppingScrollsToView != null ? onShoppingScrollsToView.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", onShoppingNavigateToOverlay=" + this.onShoppingNavigateToOverlay + ", onShoppingNavigateToURI=" + this.onShoppingNavigateToURI + ", onShoppingInvokeFunction=" + this.onShoppingInvokeFunction + ", onShoppingScrollsToView=" + this.onShoppingScrollsToView + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$a0;", "", "", "__typename", "Loy/vd;", "shoppingBasicFunctionParamsPair", "<init>", "(Ljava/lang/String;Loy/vd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/vd;", "()Loy/vd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$a0, reason: from toString */
    public static final /* data */ class KeyValueParam {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBasicFunctionParamsPair shoppingBasicFunctionParamsPair;

        public KeyValueParam(@NotNull String __typename, @NotNull ShoppingBasicFunctionParamsPair shoppingBasicFunctionParamsPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBasicFunctionParamsPair, "shoppingBasicFunctionParamsPair");
            this.__typename = __typename;
            this.shoppingBasicFunctionParamsPair = shoppingBasicFunctionParamsPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBasicFunctionParamsPair getShoppingBasicFunctionParamsPair() {
            return this.shoppingBasicFunctionParamsPair;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeyValueParam)) {
                return false;
            }
            KeyValueParam keyValueParam = (KeyValueParam) other;
            return Intrinsics.m123810e(this.__typename, keyValueParam.__typename) && Intrinsics.m123810e(this.shoppingBasicFunctionParamsPair, keyValueParam.shoppingBasicFunctionParamsPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBasicFunctionParamsPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "KeyValueParam(__typename=" + this.__typename + ", shoppingBasicFunctionParamsPair=" + this.shoppingBasicFunctionParamsPair + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Loy/c1$b;", "", "", "campaignId", "eventTarget", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$b, reason: from toString */
    public static final /* data */ class AdaptexSuccessActionTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String campaignId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String eventTarget;

        public AdaptexSuccessActionTracking(@NotNull String campaignId, String str) {
            Intrinsics.checkNotNullParameter(campaignId, "campaignId");
            this.campaignId = campaignId;
            this.eventTarget = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCampaignId() {
            return this.campaignId;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventTarget() {
            return this.eventTarget;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdaptexSuccessActionTracking)) {
                return false;
            }
            AdaptexSuccessActionTracking adaptexSuccessActionTracking = (AdaptexSuccessActionTracking) other;
            return Intrinsics.m123810e(this.campaignId, adaptexSuccessActionTracking.campaignId) && Intrinsics.m123810e(this.eventTarget, adaptexSuccessActionTracking.eventTarget);
        }

        public int hashCode() {
            int iHashCode = this.campaignId.hashCode() * 31;
            String str = this.eventTarget;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "AdaptexSuccessActionTracking(campaignId=" + this.campaignId + ", eventTarget=" + this.eventTarget + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$b0;", "", "", "__typename", "Loy/q0;", "locationInfo", "<init>", "(Ljava/lang/String;Loy/q0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/q0;", "()Loy/q0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$b0, reason: from toString */
    public static final /* data */ class LocationInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p497oy.LocationInfo locationInfo;

        public LocationInfo(@NotNull String __typename, @NotNull p497oy.LocationInfo locationInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(locationInfo, "locationInfo");
            this.__typename = __typename;
            this.locationInfo = locationInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p497oy.LocationInfo getLocationInfo() {
            return this.locationInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocationInfo)) {
                return false;
            }
            LocationInfo locationInfo = (LocationInfo) other;
            return Intrinsics.m123810e(this.__typename, locationInfo.__typename) && Intrinsics.m123810e(this.locationInfo, locationInfo.locationInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.locationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "LocationInfo(__typename=" + this.__typename + ", locationInfo=" + this.locationInfo + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Loy/c1$c;", "", "Loy/c1$y;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Loy/c1$y;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/c1$y;", "()Loy/c1$y;", "b", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$c, reason: from toString */
    public static final /* data */ class Amenity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Amenity(@NotNull Icon icon, @NotNull String text) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Amenity)) {
                return false;
            }
            Amenity amenity = (Amenity) other;
            return Intrinsics.m123810e(this.icon, amenity.icon) && Intrinsics.m123810e(this.text, amenity.text);
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Amenity(icon=" + this.icon + ", text=" + this.text + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Loy/c1$c0;", "", "", "__typename", "Loy/x4;", "lodgingCardMediaSection", "<init>", "(Ljava/lang/String;Loy/x4;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Loy/x4;)Loy/c1$c0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Loy/x4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loy/x4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$c0, reason: from toString */
    public static final /* data */ class MediaSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardMediaSection lodgingCardMediaSection;

        public MediaSection(@NotNull String __typename, @NotNull LodgingCardMediaSection lodgingCardMediaSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardMediaSection, "lodgingCardMediaSection");
            this.__typename = __typename;
            this.lodgingCardMediaSection = lodgingCardMediaSection;
        }

        /* renamed from: b */
        public static /* synthetic */ MediaSection m183036b(MediaSection mediaSection, String str, LodgingCardMediaSection c58924x4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = mediaSection.__typename;
            }
            if ((i14 & 2) != 0) {
                c58924x4 = mediaSection.lodgingCardMediaSection;
            }
            return mediaSection.m183037a(str, c58924x4);
        }

        @NotNull
        /* renamed from: a */
        public final MediaSection m183037a(@NotNull String __typename, @NotNull LodgingCardMediaSection lodgingCardMediaSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardMediaSection, "lodgingCardMediaSection");
            return new MediaSection(__typename, lodgingCardMediaSection);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final LodgingCardMediaSection getLodgingCardMediaSection() {
            return this.lodgingCardMediaSection;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaSection)) {
                return false;
            }
            MediaSection mediaSection = (MediaSection) other;
            return Intrinsics.m123810e(this.__typename, mediaSection.__typename) && Intrinsics.m123810e(this.lodgingCardMediaSection, mediaSection.lodgingCardMediaSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardMediaSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "MediaSection(__typename=" + this.__typename + ", lodgingCardMediaSection=" + this.lodgingCardMediaSection + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$d, reason: from toString */
    public static final /* data */ class Analytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics1(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics1)) {
                return false;
            }
            Analytics1 analytics1 = (Analytics1) other;
            return Intrinsics.m123810e(this.__typename, analytics1.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics1.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics1(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$d0;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$d0, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public Message(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, message.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$e;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$e, reason: from toString */
    public static final /* data */ class Analytics2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics2(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics2)) {
                return false;
            }
            Analytics2 analytics2 = (Analytics2) other;
            return Intrinsics.m123810e(this.__typename, analytics2.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics2.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics2(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$e0;", "", "", "__typename", "Lge/c9;", "egdsStylizedText", "<init>", "(Ljava/lang/String;Lge/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/c9;", "()Lge/c9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$e0, reason: from toString */
    public static final /* data */ class MissingFilters {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedText egdsStylizedText;

        public MissingFilters(@NotNull String __typename, @NotNull EgdsStylizedText egdsStylizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedText, "egdsStylizedText");
            this.__typename = __typename;
            this.egdsStylizedText = egdsStylizedText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedText getEgdsStylizedText() {
            return this.egdsStylizedText;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MissingFilters)) {
                return false;
            }
            MissingFilters missingFilters = (MissingFilters) other;
            return Intrinsics.m123810e(this.__typename, missingFilters.__typename) && Intrinsics.m123810e(this.egdsStylizedText, missingFilters.egdsStylizedText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedText.hashCode();
        }

        @NotNull
        public String toString() {
            return "MissingFilters(__typename=" + this.__typename + ", egdsStylizedText=" + this.egdsStylizedText + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$f;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$f, reason: from toString */
    public static final /* data */ class Analytics3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics3(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics3)) {
                return false;
            }
            Analytics3 analytics3 = (Analytics3) other;
            return Intrinsics.m123810e(this.__typename, analytics3.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics3.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics3(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$f0;", "", "", "__typename", "Lge/i4;", "egdsIconRating", "<init>", "(Ljava/lang/String;Lge/i4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/i4;", "()Lge/i4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$f0, reason: from toString */
    public static final /* data */ class OnEGDSIconRating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsIconRating egdsIconRating;

        public OnEGDSIconRating(@NotNull String __typename, @NotNull EgdsIconRating egdsIconRating) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsIconRating, "egdsIconRating");
            this.__typename = __typename;
            this.egdsIconRating = egdsIconRating;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsIconRating getEgdsIconRating() {
            return this.egdsIconRating;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSIconRating)) {
                return false;
            }
            OnEGDSIconRating onEGDSIconRating = (OnEGDSIconRating) other;
            return Intrinsics.m123810e(this.__typename, onEGDSIconRating.__typename) && Intrinsics.m123810e(this.egdsIconRating, onEGDSIconRating.egdsIconRating);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsIconRating.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSIconRating(__typename=" + this.__typename + ", egdsIconRating=" + this.egdsIconRating + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$g;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$g, reason: from toString */
    public static final /* data */ class Analytics4 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public Analytics4(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics4)) {
                return false;
            }
            Analytics4 analytics4 = (Analytics4) other;
            return Intrinsics.m123810e(this.__typename, analytics4.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics4.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics4(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Loy/c1$g0;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$g0, reason: from toString */
    public static final /* data */ class OnGraphQLPair {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public OnGraphQLPair(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnGraphQLPair)) {
                return false;
            }
            OnGraphQLPair onGraphQLPair = (OnGraphQLPair) other;
            return Intrinsics.m123810e(this.key, onGraphQLPair.key) && Intrinsics.m123810e(this.value, onGraphQLPair.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnGraphQLPair(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Loy/c1$h;", "", "", "__typename", "", "urls", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "Lke/m4;", "()Lke/m4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$h, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> urls;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public Analytics(@NotNull String __typename, List<String> list, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.urls = list;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
        }

        /* renamed from: b */
        public final List<String> m183057b() {
            return this.urls;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.urls, analytics.urls) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, analytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            List<String> list = this.urls;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", urls=" + this.urls + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u0011R\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001a\u0012\u0004\b%\u0010 \u001a\u0004\b$\u0010\u0011R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b#\u0010'R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b!\u0010)¨\u0006*"}, m122960d2 = {"Loy/c1$h0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionId", "Loy/c1$f;", "analytics", "name", "paramsId", "Lmd0/kb3;", "functionType", "", "Loy/c1$u;", "functionParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Loy/c1$f;Ljava/lang/String;Ljava/lang/String;Lmd0/kb3;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loy/c1$f;", "()Loy/c1$f;", "getAnalytics$annotations", "()V", "d", PhoneLaunchActivity.TAG, "e", "g", "getParamsId$annotations", "Lmd0/kb3;", "()Lmd0/kb3;", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$h0, reason: from toString */
    public static final /* data */ class OnShoppingInvokeFunction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics3 analytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String paramsId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final kb3 functionType;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final List<FunctionParam> functionParams;

        public OnShoppingInvokeFunction(String str, @NotNull String actionId, @NotNull Analytics3 analytics, @NotNull String name, String str2, @NotNull kb3 functionType, List<FunctionParam> list) {
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(functionType, "functionType");
            this.accessibility = str;
            this.actionId = actionId;
            this.analytics = analytics;
            this.name = name;
            this.paramsId = str2;
            this.functionType = functionType;
            this.functionParams = list;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Analytics3 getAnalytics() {
            return this.analytics;
        }

        /* renamed from: d */
        public final List<FunctionParam> m183062d() {
            return this.functionParams;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final kb3 getFunctionType() {
            return this.functionType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingInvokeFunction)) {
                return false;
            }
            OnShoppingInvokeFunction onShoppingInvokeFunction = (OnShoppingInvokeFunction) other;
            return Intrinsics.m123810e(this.accessibility, onShoppingInvokeFunction.accessibility) && Intrinsics.m123810e(this.actionId, onShoppingInvokeFunction.actionId) && Intrinsics.m123810e(this.analytics, onShoppingInvokeFunction.analytics) && Intrinsics.m123810e(this.name, onShoppingInvokeFunction.name) && Intrinsics.m123810e(this.paramsId, onShoppingInvokeFunction.paramsId) && this.functionType == onShoppingInvokeFunction.functionType && Intrinsics.m123810e(this.functionParams, onShoppingInvokeFunction.functionParams);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: g, reason: from getter */
        public final String getParamsId() {
            return this.paramsId;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.actionId.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.name.hashCode()) * 31;
            String str2 = this.paramsId;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.functionType.hashCode()) * 31;
            List<FunctionParam> list = this.functionParams;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnShoppingInvokeFunction(accessibility=" + this.accessibility + ", actionId=" + this.actionId + ", analytics=" + this.analytics + ", name=" + this.name + ", paramsId=" + this.paramsId + ", functionType=" + this.functionType + ", functionParams=" + this.functionParams + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Loy/c1$i;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$i, reason: from toString */
    public static final /* data */ class CallOut {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public CallOut(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CallOut) && Intrinsics.m123810e(this.text, ((CallOut) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "CallOut(text=" + this.text + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Loy/c1$i0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Loy/c1$d;", "analytics", "actionId", "overlayId", "<init>", "(Ljava/lang/String;Loy/c1$d;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loy/c1$d;", "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$i0, reason: from toString */
    public static final /* data */ class OnShoppingNavigateToOverlay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics1 analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String overlayId;

        public OnShoppingNavigateToOverlay(String str, @NotNull Analytics1 analytics, @NotNull String actionId, @NotNull String overlayId) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(overlayId, "overlayId");
            this.accessibility = str;
            this.analytics = analytics;
            this.actionId = actionId;
            this.overlayId = overlayId;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Analytics1 getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getOverlayId() {
            return this.overlayId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingNavigateToOverlay)) {
                return false;
            }
            OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = (OnShoppingNavigateToOverlay) other;
            return Intrinsics.m123810e(this.accessibility, onShoppingNavigateToOverlay.accessibility) && Intrinsics.m123810e(this.analytics, onShoppingNavigateToOverlay.analytics) && Intrinsics.m123810e(this.actionId, onShoppingNavigateToOverlay.actionId) && Intrinsics.m123810e(this.overlayId, onShoppingNavigateToOverlay.overlayId);
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.actionId.hashCode()) * 31) + this.overlayId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingNavigateToOverlay(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", actionId=" + this.actionId + ", overlayId=" + this.overlayId + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0019\u0010\u001f¨\u0006 "}, m122960d2 = {"Loy/c1$j;", "", "Loy/c1$s0;", "resource", "Lmd0/uq4;", "target", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Loy/c1$h;", "analytics", "<init>", "(Loy/c1$s0;Lmd0/uq4;Ljava/lang/String;Loy/c1$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/c1$s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loy/c1$s0;", "b", "Lmd0/uq4;", "d", "()Lmd0/uq4;", "Ljava/lang/String;", "Loy/c1$h;", "()Loy/c1$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$j, reason: from toString */
    public static final /* data */ class CardLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Resource resource;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final uq4 target;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics analytics;

        public CardLink(@NotNull Resource resource, @NotNull uq4 target, String str, @NotNull Analytics analytics) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.resource = resource;
            this.target = target;
            this.accessibility = str;
            this.analytics = analytics;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Resource getResource() {
            return this.resource;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final uq4 getTarget() {
            return this.target;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardLink)) {
                return false;
            }
            CardLink cardLink = (CardLink) other;
            return Intrinsics.m123810e(this.resource, cardLink.resource) && this.target == cardLink.target && Intrinsics.m123810e(this.accessibility, cardLink.accessibility) && Intrinsics.m123810e(this.analytics, cardLink.analytics);
        }

        public int hashCode() {
            int iHashCode = ((this.resource.hashCode() * 31) + this.target.hashCode()) * 31;
            String str = this.accessibility;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardLink(resource=" + this.resource + ", target=" + this.target + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b\u001f\u0010*¨\u0006+"}, m122960d2 = {"Loy/c1$j0;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Loy/c1$e;", "analytics", "actionId", "Loy/c1$r0;", "resource", "Lmd0/uq4;", "target", "", "useRelativePath", "Loy/c1$o;", "event", "<init>", "(Ljava/lang/String;Loy/c1$e;Ljava/lang/String;Loy/c1$r0;Lmd0/uq4;ZLoy/c1$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loy/c1$e;", "d", "Loy/c1$r0;", "e", "()Loy/c1$r0;", "Lmd0/uq4;", PhoneLaunchActivity.TAG, "()Lmd0/uq4;", "Z", "g", "()Z", "Loy/c1$o;", "()Loy/c1$o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$j0, reason: from toString */
    public static final /* data */ class OnShoppingNavigateToURI {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics2 analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Resource1 resource;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final uq4 target;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean useRelativePath;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Event event;

        public OnShoppingNavigateToURI(String str, @NotNull Analytics2 analytics, @NotNull String actionId, @NotNull Resource1 resource, @NotNull uq4 target, boolean z14, Event event) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(target, "target");
            this.accessibility = str;
            this.analytics = analytics;
            this.actionId = actionId;
            this.resource = resource;
            this.target = target;
            this.useRelativePath = z14;
            this.event = event;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Analytics2 getAnalytics() {
            return this.analytics;
        }

        /* renamed from: d, reason: from getter */
        public final Event getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final Resource1 getResource() {
            return this.resource;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingNavigateToURI)) {
                return false;
            }
            OnShoppingNavigateToURI onShoppingNavigateToURI = (OnShoppingNavigateToURI) other;
            return Intrinsics.m123810e(this.accessibility, onShoppingNavigateToURI.accessibility) && Intrinsics.m123810e(this.analytics, onShoppingNavigateToURI.analytics) && Intrinsics.m123810e(this.actionId, onShoppingNavigateToURI.actionId) && Intrinsics.m123810e(this.resource, onShoppingNavigateToURI.resource) && this.target == onShoppingNavigateToURI.target && this.useRelativePath == onShoppingNavigateToURI.useRelativePath && Intrinsics.m123810e(this.event, onShoppingNavigateToURI.event);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final uq4 getTarget() {
            return this.target;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getUseRelativePath() {
            return this.useRelativePath;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (((((((((((str == null ? 0 : str.hashCode()) * 31) + this.analytics.hashCode()) * 31) + this.actionId.hashCode()) * 31) + this.resource.hashCode()) * 31) + this.target.hashCode()) * 31) + Boolean.hashCode(this.useRelativePath)) * 31;
            Event event = this.event;
            return iHashCode + (event != null ? event.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnShoppingNavigateToURI(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", actionId=" + this.actionId + ", resource=" + this.resource + ", target=" + this.target + ", useRelativePath=" + this.useRelativePath + ", event=" + this.event + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$k;", "", "", "__typename", "Loy/o1;", "lodgingCardCompareSection", "<init>", "(Ljava/lang/String;Loy/o1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/o1;", "()Loy/o1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$k, reason: from toString */
    public static final /* data */ class CompareSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardCompareSection lodgingCardCompareSection;

        public CompareSection(@NotNull String __typename, @NotNull LodgingCardCompareSection lodgingCardCompareSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardCompareSection, "lodgingCardCompareSection");
            this.__typename = __typename;
            this.lodgingCardCompareSection = lodgingCardCompareSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardCompareSection getLodgingCardCompareSection() {
            return this.lodgingCardCompareSection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompareSection)) {
                return false;
            }
            CompareSection compareSection = (CompareSection) other;
            return Intrinsics.m123810e(this.__typename, compareSection.__typename) && Intrinsics.m123810e(this.lodgingCardCompareSection, compareSection.lodgingCardCompareSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardCompareSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "CompareSection(__typename=" + this.__typename + ", lodgingCardCompareSection=" + this.lodgingCardCompareSection + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Loy/c1$k0;", "", "", "paramsId", "", "Loy/c1$a0;", "keyValueParams", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$k0, reason: from toString */
    public static final /* data */ class OnShoppingProductCardFunctionParametersContainers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String paramsId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<KeyValueParam> keyValueParams;

        public OnShoppingProductCardFunctionParametersContainers(@NotNull String paramsId, List<KeyValueParam> list) {
            Intrinsics.checkNotNullParameter(paramsId, "paramsId");
            this.paramsId = paramsId;
            this.keyValueParams = list;
        }

        /* renamed from: a */
        public final List<KeyValueParam> m183084a() {
            return this.keyValueParams;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getParamsId() {
            return this.paramsId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingProductCardFunctionParametersContainers)) {
                return false;
            }
            OnShoppingProductCardFunctionParametersContainers onShoppingProductCardFunctionParametersContainers = (OnShoppingProductCardFunctionParametersContainers) other;
            return Intrinsics.m123810e(this.paramsId, onShoppingProductCardFunctionParametersContainers.paramsId) && Intrinsics.m123810e(this.keyValueParams, onShoppingProductCardFunctionParametersContainers.keyValueParams);
        }

        public int hashCode() {
            int iHashCode = this.paramsId.hashCode() * 31;
            List<KeyValueParam> list = this.keyValueParams;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnShoppingProductCardFunctionParametersContainers(paramsId=" + this.paramsId + ", keyValueParams=" + this.keyValueParams + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$l;", "", "", "__typename", "Loy/ra;", "productCardContent", "<init>", "(Ljava/lang/String;Loy/ra;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ra;", "()Loy/ra;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$l, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductCardContent productCardContent;

        public Content(@NotNull String __typename, @NotNull ProductCardContent productCardContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productCardContent, "productCardContent");
            this.__typename = __typename;
            this.productCardContent = productCardContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductCardContent getProductCardContent() {
            return this.productCardContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.productCardContent, content.productCardContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productCardContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", productCardContent=" + this.productCardContent + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Loy/c1$l0;", "", "", "actionId", "Loy/c1$g;", "analytics", "targetRef", "Loy/c1$n;", "event", "<init>", "(Ljava/lang/String;Loy/c1$g;Ljava/lang/String;Loy/c1$n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1$g;", "()Loy/c1$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Loy/c1$n;", "()Loy/c1$n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$l0, reason: from toString */
    public static final /* data */ class OnShoppingScrollsToView {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Analytics4 analytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String targetRef;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Event1 event;

        public OnShoppingScrollsToView(@NotNull String actionId, @NotNull Analytics4 analytics, @NotNull String targetRef, Event1 event1) {
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            Intrinsics.checkNotNullParameter(targetRef, "targetRef");
            this.actionId = actionId;
            this.analytics = analytics;
            this.targetRef = targetRef;
            this.event = event1;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Analytics4 getAnalytics() {
            return this.analytics;
        }

        /* renamed from: c, reason: from getter */
        public final Event1 getEvent() {
            return this.event;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTargetRef() {
            return this.targetRef;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingScrollsToView)) {
                return false;
            }
            OnShoppingScrollsToView onShoppingScrollsToView = (OnShoppingScrollsToView) other;
            return Intrinsics.m123810e(this.actionId, onShoppingScrollsToView.actionId) && Intrinsics.m123810e(this.analytics, onShoppingScrollsToView.analytics) && Intrinsics.m123810e(this.targetRef, onShoppingScrollsToView.targetRef) && Intrinsics.m123810e(this.event, onShoppingScrollsToView.event);
        }

        public int hashCode() {
            int iHashCode = ((((this.actionId.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.targetRef.hashCode()) * 31;
            Event1 event1 = this.event;
            return iHashCode + (event1 == null ? 0 : event1.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnShoppingScrollsToView(actionId=" + this.actionId + ", analytics=" + this.analytics + ", targetRef=" + this.targetRef + ", event=" + this.event + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$m;", "", "", "__typename", "Loy/s1;", "lodgingCardDateSection", "<init>", "(Ljava/lang/String;Loy/s1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/s1;", "()Loy/s1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$m, reason: from toString */
    public static final /* data */ class DateSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardDateSection lodgingCardDateSection;

        public DateSection(@NotNull String __typename, @NotNull LodgingCardDateSection lodgingCardDateSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardDateSection, "lodgingCardDateSection");
            this.__typename = __typename;
            this.lodgingCardDateSection = lodgingCardDateSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardDateSection getLodgingCardDateSection() {
            return this.lodgingCardDateSection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateSection)) {
                return false;
            }
            DateSection dateSection = (DateSection) other;
            return Intrinsics.m123810e(this.__typename, dateSection.__typename) && Intrinsics.m123810e(this.lodgingCardDateSection, dateSection.lodgingCardDateSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardDateSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateSection(__typename=" + this.__typename + ", lodgingCardDateSection=" + this.lodgingCardDateSection + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$m0;", "", "", "__typename", "Loy/wa;", "productCardOverLay", "<init>", "(Ljava/lang/String;Loy/wa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/wa;", "()Loy/wa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$m0, reason: from toString */
    public static final /* data */ class Overlay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductCardOverLay productCardOverLay;

        public Overlay(@NotNull String __typename, @NotNull ProductCardOverLay productCardOverLay) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productCardOverLay, "productCardOverLay");
            this.__typename = __typename;
            this.productCardOverLay = productCardOverLay;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductCardOverLay getProductCardOverLay() {
            return this.productCardOverLay;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Overlay)) {
                return false;
            }
            Overlay overlay = (Overlay) other;
            return Intrinsics.m123810e(this.__typename, overlay.__typename) && Intrinsics.m123810e(this.productCardOverLay, overlay.productCardOverLay);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productCardOverLay.hashCode();
        }

        @NotNull
        public String toString() {
            return "Overlay(__typename=" + this.__typename + ", productCardOverLay=" + this.productCardOverLay + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$n;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$n, reason: from toString */
    public static final /* data */ class Event1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public Event1(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Event1)) {
                return false;
            }
            Event1 event1 = (Event1) other;
            return Intrinsics.m123810e(this.__typename, event1.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, event1.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Event1(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Loy/c1$n0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "theme", Constants.HOTEL_FILTER_ACCESSIBILITY, "Loy/c1$v;", "graphic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loy/c1$v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Loy/c1$v;", "()Loy/c1$v;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$n0, reason: from toString */
    public static final /* data */ class PerkBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String theme;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        public PerkBadge(String str, String str2, String str3, Graphic graphic) {
            this.text = str;
            this.theme = str2;
            this.accessibility = str3;
            this.graphic = graphic;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: d, reason: from getter */
        public final String getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PerkBadge)) {
                return false;
            }
            PerkBadge perkBadge = (PerkBadge) other;
            return Intrinsics.m123810e(this.text, perkBadge.text) && Intrinsics.m123810e(this.theme, perkBadge.theme) && Intrinsics.m123810e(this.accessibility, perkBadge.accessibility) && Intrinsics.m123810e(this.graphic, perkBadge.graphic);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.theme;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Graphic graphic = this.graphic;
            return iHashCode3 + (graphic != null ? graphic.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PerkBadge(text=" + this.text + ", theme=" + this.theme + ", accessibility=" + this.accessibility + ", graphic=" + this.graphic + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$o;", "", "", "__typename", "Lke/a;", "clickStreamEventFragment", "<init>", "(Ljava/lang/String;Lke/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/a;", "()Lke/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$o, reason: from toString */
    public static final /* data */ class Event {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamEventFragment clickStreamEventFragment;

        public Event(@NotNull String __typename, @NotNull ClickStreamEventFragment clickStreamEventFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamEventFragment, "clickStreamEventFragment");
            this.__typename = __typename;
            this.clickStreamEventFragment = clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamEventFragment getClickStreamEventFragment() {
            return this.clickStreamEventFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Event)) {
                return false;
            }
            Event event = (Event) other;
            return Intrinsics.m123810e(this.__typename, event.__typename) && Intrinsics.m123810e(this.clickStreamEventFragment, event.clickStreamEventFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamEventFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Event(__typename=" + this.__typename + ", clickStreamEventFragment=" + this.clickStreamEventFragment + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$o0;", "", "", "__typename", "Loy/v8;", "lodgingPriceSection", "<init>", "(Ljava/lang/String;Loy/v8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/v8;", "()Loy/v8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$o0, reason: from toString */
    public static final /* data */ class PriceSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingPriceSection lodgingPriceSection;

        public PriceSection(@NotNull String __typename, @NotNull LodgingPriceSection lodgingPriceSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingPriceSection, "lodgingPriceSection");
            this.__typename = __typename;
            this.lodgingPriceSection = lodgingPriceSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingPriceSection getLodgingPriceSection() {
            return this.lodgingPriceSection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceSection)) {
                return false;
            }
            PriceSection priceSection = (PriceSection) other;
            return Intrinsics.m123810e(this.__typename, priceSection.__typename) && Intrinsics.m123810e(this.lodgingPriceSection, priceSection.lodgingPriceSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingPriceSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceSection(__typename=" + this.__typename + ", lodgingPriceSection=" + this.lodgingPriceSection + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$p;", "", "", "__typename", "Loy/v1;", "lodgingCardFeaturedElement", "<init>", "(Ljava/lang/String;Loy/v1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/v1;", "()Loy/v1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$p, reason: from toString */
    public static final /* data */ class FeaturedElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardFeaturedElement lodgingCardFeaturedElement;

        public FeaturedElement(@NotNull String __typename, @NotNull LodgingCardFeaturedElement lodgingCardFeaturedElement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardFeaturedElement, "lodgingCardFeaturedElement");
            this.__typename = __typename;
            this.lodgingCardFeaturedElement = lodgingCardFeaturedElement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardFeaturedElement getLodgingCardFeaturedElement() {
            return this.lodgingCardFeaturedElement;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeaturedElement)) {
                return false;
            }
            FeaturedElement featuredElement = (FeaturedElement) other;
            return Intrinsics.m123810e(this.__typename, featuredElement.__typename) && Intrinsics.m123810e(this.lodgingCardFeaturedElement, featuredElement.lodgingCardFeaturedElement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardFeaturedElement.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeaturedElement(__typename=" + this.__typename + ", lodgingCardFeaturedElement=" + this.lodgingCardFeaturedElement + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$p0;", "", "", "__typename", "Loy/c1$f0;", "onEGDSIconRating", "<init>", "(Ljava/lang/String;Loy/c1$f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1$f0;", "()Loy/c1$f0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$p0, reason: from toString */
    public static final /* data */ class ProductRating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSIconRating onEGDSIconRating;

        public ProductRating(@NotNull String __typename, OnEGDSIconRating onEGDSIconRating) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSIconRating = onEGDSIconRating;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSIconRating getOnEGDSIconRating() {
            return this.onEGDSIconRating;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductRating)) {
                return false;
            }
            ProductRating productRating = (ProductRating) other;
            return Intrinsics.m123810e(this.__typename, productRating.__typename) && Intrinsics.m123810e(this.onEGDSIconRating, productRating.onEGDSIconRating);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSIconRating onEGDSIconRating = this.onEGDSIconRating;
            return iHashCode + (onEGDSIconRating == null ? 0 : onEGDSIconRating.hashCode());
        }

        @NotNull
        public String toString() {
            return "ProductRating(__typename=" + this.__typename + ", onEGDSIconRating=" + this.onEGDSIconRating + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Loy/c1$q;", "", "Loy/c1$w;", "header", "<init>", "(Loy/c1$w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/c1$w;", "()Loy/c1$w;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$q, reason: from toString */
    public static final /* data */ class FeaturedHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Header header;

        public FeaturedHeader(@NotNull Header header) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.header = header;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FeaturedHeader) && Intrinsics.m123810e(this.header, ((FeaturedHeader) other).header);
        }

        public int hashCode() {
            return this.header.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeaturedHeader(header=" + this.header + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$q0;", "", "", "__typename", "Lke/s;", "clientSideIncludeURLsAnalytics", "<init>", "(Ljava/lang/String;Lke/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s;", "()Lke/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$q0, reason: from toString */
    public static final /* data */ class RenderAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;

        public RenderAnalytics(@NotNull String __typename, @NotNull ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideIncludeURLsAnalytics, "clientSideIncludeURLsAnalytics");
            this.__typename = __typename;
            this.clientSideIncludeURLsAnalytics = clientSideIncludeURLsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideIncludeURLsAnalytics getClientSideIncludeURLsAnalytics() {
            return this.clientSideIncludeURLsAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RenderAnalytics)) {
                return false;
            }
            RenderAnalytics renderAnalytics = (RenderAnalytics) other;
            return Intrinsics.m123810e(this.__typename, renderAnalytics.__typename) && Intrinsics.m123810e(this.clientSideIncludeURLsAnalytics, renderAnalytics.clientSideIncludeURLsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideIncludeURLsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "RenderAnalytics(__typename=" + this.__typename + ", clientSideIncludeURLsAnalytics=" + this.clientSideIncludeURLsAnalytics + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$r;", "", "", "__typename", "Loy/z1;", "lodgingCardFeaturedMessage", "<init>", "(Ljava/lang/String;Loy/z1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/z1;", "()Loy/z1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$r, reason: from toString */
    public static final /* data */ class FeaturedMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardFeaturedMessage lodgingCardFeaturedMessage;

        public FeaturedMessage(@NotNull String __typename, @NotNull LodgingCardFeaturedMessage lodgingCardFeaturedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardFeaturedMessage, "lodgingCardFeaturedMessage");
            this.__typename = __typename;
            this.lodgingCardFeaturedMessage = lodgingCardFeaturedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardFeaturedMessage getLodgingCardFeaturedMessage() {
            return this.lodgingCardFeaturedMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeaturedMessage)) {
                return false;
            }
            FeaturedMessage featuredMessage = (FeaturedMessage) other;
            return Intrinsics.m123810e(this.__typename, featuredMessage.__typename) && Intrinsics.m123810e(this.lodgingCardFeaturedMessage, featuredMessage.lodgingCardFeaturedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardFeaturedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeaturedMessage(__typename=" + this.__typename + ", lodgingCardFeaturedMessage=" + this.lodgingCardFeaturedMessage + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Loy/c1$r0;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$r0, reason: from toString */
    public static final /* data */ class Resource1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Resource1(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Resource1) && Intrinsics.m123810e(this.value, ((Resource1) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Resource1(value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$s;", "", "", "__typename", "Loy/ie;", "shoppingProductCardFooterSection", "<init>", "(Ljava/lang/String;Loy/ie;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ie;", "()Loy/ie;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$s, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductCardFooterSection shoppingProductCardFooterSection;

        public Footer(@NotNull String __typename, @NotNull ShoppingProductCardFooterSection shoppingProductCardFooterSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductCardFooterSection, "shoppingProductCardFooterSection");
            this.__typename = __typename;
            this.shoppingProductCardFooterSection = shoppingProductCardFooterSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductCardFooterSection getShoppingProductCardFooterSection() {
            return this.shoppingProductCardFooterSection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.shoppingProductCardFooterSection, footer.shoppingProductCardFooterSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductCardFooterSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", shoppingProductCardFooterSection=" + this.shoppingProductCardFooterSection + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Loy/c1$s0;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$s0, reason: from toString */
    public static final /* data */ class Resource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Resource(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Resource) && Intrinsics.m123810e(this.value, ((Resource) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Resource(value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$t;", "", "", "__typename", "Loy/c2;", "lodgingCardFooterAction", "<init>", "(Ljava/lang/String;Loy/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c2;", "()Loy/c2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$t, reason: from toString */
    public static final /* data */ class FooterAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardFooterAction lodgingCardFooterAction;

        public FooterAction(@NotNull String __typename, @NotNull LodgingCardFooterAction lodgingCardFooterAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardFooterAction, "lodgingCardFooterAction");
            this.__typename = __typename;
            this.lodgingCardFooterAction = lodgingCardFooterAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardFooterAction getLodgingCardFooterAction() {
            return this.lodgingCardFooterAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FooterAction)) {
                return false;
            }
            FooterAction footerAction = (FooterAction) other;
            return Intrinsics.m123810e(this.__typename, footerAction.__typename) && Intrinsics.m123810e(this.lodgingCardFooterAction, footerAction.lodgingCardFooterAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardFooterAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "FooterAction(__typename=" + this.__typename + ", lodgingCardFooterAction=" + this.lodgingCardFooterAction + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$t0;", "", "", "__typename", "Loy/c1$k0;", "onShoppingProductCardFunctionParametersContainers", "<init>", "(Ljava/lang/String;Loy/c1$k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1$k0;", "()Loy/c1$k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$t0, reason: from toString */
    public static final /* data */ class ShoppingInvokeFunctionParam {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnShoppingProductCardFunctionParametersContainers onShoppingProductCardFunctionParametersContainers;

        public ShoppingInvokeFunctionParam(@NotNull String __typename, @NotNull OnShoppingProductCardFunctionParametersContainers onShoppingProductCardFunctionParametersContainers) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onShoppingProductCardFunctionParametersContainers, "onShoppingProductCardFunctionParametersContainers");
            this.__typename = __typename;
            this.onShoppingProductCardFunctionParametersContainers = onShoppingProductCardFunctionParametersContainers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnShoppingProductCardFunctionParametersContainers getOnShoppingProductCardFunctionParametersContainers() {
            return this.onShoppingProductCardFunctionParametersContainers;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShoppingInvokeFunctionParam)) {
                return false;
            }
            ShoppingInvokeFunctionParam shoppingInvokeFunctionParam = (ShoppingInvokeFunctionParam) other;
            return Intrinsics.m123810e(this.__typename, shoppingInvokeFunctionParam.__typename) && Intrinsics.m123810e(this.onShoppingProductCardFunctionParametersContainers, shoppingInvokeFunctionParam.onShoppingProductCardFunctionParametersContainers);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onShoppingProductCardFunctionParametersContainers.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingInvokeFunctionParam(__typename=" + this.__typename + ", onShoppingProductCardFunctionParametersContainers=" + this.onShoppingProductCardFunctionParametersContainers + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$u;", "", "", "__typename", "Loy/vd;", "shoppingBasicFunctionParamsPair", "<init>", "(Ljava/lang/String;Loy/vd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/vd;", "()Loy/vd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$u, reason: from toString */
    public static final /* data */ class FunctionParam {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingBasicFunctionParamsPair shoppingBasicFunctionParamsPair;

        public FunctionParam(@NotNull String __typename, @NotNull ShoppingBasicFunctionParamsPair shoppingBasicFunctionParamsPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingBasicFunctionParamsPair, "shoppingBasicFunctionParamsPair");
            this.__typename = __typename;
            this.shoppingBasicFunctionParamsPair = shoppingBasicFunctionParamsPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingBasicFunctionParamsPair getShoppingBasicFunctionParamsPair() {
            return this.shoppingBasicFunctionParamsPair;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FunctionParam)) {
                return false;
            }
            FunctionParam functionParam = (FunctionParam) other;
            return Intrinsics.m123810e(this.__typename, functionParam.__typename) && Intrinsics.m123810e(this.shoppingBasicFunctionParamsPair, functionParam.shoppingBasicFunctionParamsPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingBasicFunctionParamsPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "FunctionParam(__typename=" + this.__typename + ", shoppingBasicFunctionParamsPair=" + this.shoppingBasicFunctionParamsPair + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loy/c1$u0;", "", "", "Loy/c1$a;", "actions", "Loy/c1$m0;", "overlays", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$u0, reason: from toString */
    public static final /* data */ class ShoppingJoinListContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Action> actions;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Overlay> overlays;

        public ShoppingJoinListContainer(List<Action> list, List<Overlay> list2) {
            this.actions = list;
            this.overlays = list2;
        }

        /* renamed from: a */
        public final List<Action> m183125a() {
            return this.actions;
        }

        /* renamed from: b */
        public final List<Overlay> m183126b() {
            return this.overlays;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShoppingJoinListContainer)) {
                return false;
            }
            ShoppingJoinListContainer shoppingJoinListContainer = (ShoppingJoinListContainer) other;
            return Intrinsics.m123810e(this.actions, shoppingJoinListContainer.actions) && Intrinsics.m123810e(this.overlays, shoppingJoinListContainer.overlays);
        }

        public int hashCode() {
            List<Action> list = this.actions;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Overlay> list2 = this.overlays;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ShoppingJoinListContainer(actions=" + this.actions + ", overlays=" + this.overlays + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$v;", "", "", "__typename", "Lre/se0;", "uiGraphicFragment", "<init>", "(Ljava/lang/String;Lre/se0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/se0;", "()Lre/se0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$v, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiGraphicFragment uiGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UiGraphicFragment uiGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiGraphicFragment, "uiGraphicFragment");
            this.__typename = __typename;
            this.uiGraphicFragment = uiGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiGraphicFragment getUiGraphicFragment() {
            return this.uiGraphicFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uiGraphicFragment, graphic.uiGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uiGraphicFragment=" + this.uiGraphicFragment + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$v0;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$v0, reason: from toString */
    public static final /* data */ class StandardBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public StandardBadge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardBadge, "egdsStandardBadge");
            this.__typename = __typename;
            this.egdsStandardBadge = egdsStandardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardBadge getEgdsStandardBadge() {
            return this.egdsStandardBadge;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandardBadge)) {
                return false;
            }
            StandardBadge standardBadge = (StandardBadge) other;
            return Intrinsics.m123810e(this.__typename, standardBadge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, standardBadge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandardBadge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Loy/c1$w;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$w, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Header(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header) && Intrinsics.m123810e(this.text, ((Header) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(text=" + this.text + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$w0;", "", "", "__typename", "Loy/m5;", "lodgingCardProductSummarySection", "<init>", "(Ljava/lang/String;Loy/m5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/m5;", "()Loy/m5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$w0, reason: from toString */
    public static final /* data */ class SummarySection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingCardProductSummarySection lodgingCardProductSummarySection;

        public SummarySection(@NotNull String __typename, LodgingCardProductSummarySection c58732m5) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.lodgingCardProductSummarySection = c58732m5;
        }

        /* renamed from: a, reason: from getter */
        public final LodgingCardProductSummarySection getLodgingCardProductSummarySection() {
            return this.lodgingCardProductSummarySection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SummarySection)) {
                return false;
            }
            SummarySection summarySection = (SummarySection) other;
            return Intrinsics.m123810e(this.__typename, summarySection.__typename) && Intrinsics.m123810e(this.lodgingCardProductSummarySection, summarySection.lodgingCardProductSummarySection);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LodgingCardProductSummarySection c58732m5 = this.lodgingCardProductSummarySection;
            return iHashCode + (c58732m5 == null ? 0 : c58732m5.hashCode());
        }

        @NotNull
        public String toString() {
            return "SummarySection(__typename=" + this.__typename + ", lodgingCardProductSummarySection=" + this.lodgingCardProductSummarySection + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0004\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0004\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010(\u0012\u0004\b/\u00100\u001a\u0004\b+\u0010*R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b1\u0010(\u001a\u0004\b'\u0010*R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b$\u0010*R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u0010*R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b2\u00105R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b1\u0010*R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b6\u0010*R(\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010(\u0012\u0004\b8\u00100\u001a\u0004\b7\u0010*¨\u00069"}, m122960d2 = {"Loy/c1$x;", "", "", "heading", "", "Loy/c1$d0;", C20312i.f69494e, "Loy/c1$p0;", "productRating", "Loy/c1$r;", "featuredMessages", "Loy/c1$p;", "featuredElements", "Loy/c1$c;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Loy/c1$n0;", "perkBadges", "Loy/c1$e0;", "missingFilters", "Loy/c1$b0;", "locationInfo", "Loy/c1$v0;", "standardBadges", "Loy/c1$y0;", "tnlFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Loy/c1$p0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Loy/c1$e0;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loy/c1$p0;", "i", "()Loy/c1$p0;", "getFeaturedMessages$annotations", "()V", "e", "g", "h", "Loy/c1$e0;", "()Loy/c1$e0;", "j", "k", "getTnlFields$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$x, reason: from toString */
    public static final /* data */ class HeadingSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Message> messages;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ProductRating productRating;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<FeaturedMessage> featuredMessages;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<FeaturedElement> featuredElements;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Amenity> amenities;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final List<PerkBadge> perkBadges;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final MissingFilters missingFilters;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final List<LocationInfo> locationInfo;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final List<StandardBadge> standardBadges;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final List<TnlField> tnlFields;

        public HeadingSection(@NotNull String heading, @NotNull List<Message> messages, ProductRating productRating, @NotNull List<FeaturedMessage> featuredMessages, List<FeaturedElement> list, @NotNull List<Amenity> amenities, List<PerkBadge> list2, MissingFilters missingFilters, List<LocationInfo> list3, List<StandardBadge> list4, List<TnlField> list5) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(featuredMessages, "featuredMessages");
            Intrinsics.checkNotNullParameter(amenities, "amenities");
            this.heading = heading;
            this.messages = messages;
            this.productRating = productRating;
            this.featuredMessages = featuredMessages;
            this.featuredElements = list;
            this.amenities = amenities;
            this.perkBadges = list2;
            this.missingFilters = missingFilters;
            this.locationInfo = list3;
            this.standardBadges = list4;
            this.tnlFields = list5;
        }

        @NotNull
        /* renamed from: a */
        public final List<Amenity> m183134a() {
            return this.amenities;
        }

        /* renamed from: b */
        public final List<FeaturedElement> m183135b() {
            return this.featuredElements;
        }

        @NotNull
        /* renamed from: c */
        public final List<FeaturedMessage> m183136c() {
            return this.featuredMessages;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* renamed from: e */
        public final List<LocationInfo> m183138e() {
            return this.locationInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeadingSection)) {
                return false;
            }
            HeadingSection headingSection = (HeadingSection) other;
            return Intrinsics.m123810e(this.heading, headingSection.heading) && Intrinsics.m123810e(this.messages, headingSection.messages) && Intrinsics.m123810e(this.productRating, headingSection.productRating) && Intrinsics.m123810e(this.featuredMessages, headingSection.featuredMessages) && Intrinsics.m123810e(this.featuredElements, headingSection.featuredElements) && Intrinsics.m123810e(this.amenities, headingSection.amenities) && Intrinsics.m123810e(this.perkBadges, headingSection.perkBadges) && Intrinsics.m123810e(this.missingFilters, headingSection.missingFilters) && Intrinsics.m123810e(this.locationInfo, headingSection.locationInfo) && Intrinsics.m123810e(this.standardBadges, headingSection.standardBadges) && Intrinsics.m123810e(this.tnlFields, headingSection.tnlFields);
        }

        @NotNull
        /* renamed from: f */
        public final List<Message> m183139f() {
            return this.messages;
        }

        /* renamed from: g, reason: from getter */
        public final MissingFilters getMissingFilters() {
            return this.missingFilters;
        }

        /* renamed from: h */
        public final List<PerkBadge> m183141h() {
            return this.perkBadges;
        }

        public int hashCode() {
            int iHashCode = ((this.heading.hashCode() * 31) + this.messages.hashCode()) * 31;
            ProductRating productRating = this.productRating;
            int iHashCode2 = (((iHashCode + (productRating == null ? 0 : productRating.hashCode())) * 31) + this.featuredMessages.hashCode()) * 31;
            List<FeaturedElement> list = this.featuredElements;
            int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.amenities.hashCode()) * 31;
            List<PerkBadge> list2 = this.perkBadges;
            int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
            MissingFilters missingFilters = this.missingFilters;
            int iHashCode5 = (iHashCode4 + (missingFilters == null ? 0 : missingFilters.hashCode())) * 31;
            List<LocationInfo> list3 = this.locationInfo;
            int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<StandardBadge> list4 = this.standardBadges;
            int iHashCode7 = (iHashCode6 + (list4 == null ? 0 : list4.hashCode())) * 31;
            List<TnlField> list5 = this.tnlFields;
            return iHashCode7 + (list5 != null ? list5.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final ProductRating getProductRating() {
            return this.productRating;
        }

        /* renamed from: j */
        public final List<StandardBadge> m183143j() {
            return this.standardBadges;
        }

        /* renamed from: k */
        public final List<TnlField> m183144k() {
            return this.tnlFields;
        }

        @NotNull
        public String toString() {
            return "HeadingSection(heading=" + this.heading + ", messages=" + this.messages + ", productRating=" + this.productRating + ", featuredMessages=" + this.featuredMessages + ", featuredElements=" + this.featuredElements + ", amenities=" + this.amenities + ", perkBadges=" + this.perkBadges + ", missingFilters=" + this.missingFilters + ", locationInfo=" + this.locationInfo + ", standardBadges=" + this.standardBadges + ", tnlFields=" + this.tnlFields + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Loy/c1$x0;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$x0, reason: from toString */
    public static final /* data */ class TnlField1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public TnlField1(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TnlField1)) {
                return false;
            }
            TnlField1 tnlField1 = (TnlField1) other;
            return Intrinsics.m123810e(this.key, tnlField1.key) && Intrinsics.m123810e(this.value, tnlField1.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "TnlField1(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$y;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$y, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/c1$y0;", "", "", "__typename", "Loy/c1$g0;", "onGraphQLPair", "<init>", "(Ljava/lang/String;Loy/c1$g0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1$g0;", "()Loy/c1$g0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$y0, reason: from toString */
    public static final /* data */ class TnlField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnGraphQLPair onGraphQLPair;

        public TnlField(@NotNull String __typename, @NotNull OnGraphQLPair onGraphQLPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onGraphQLPair, "onGraphQLPair");
            this.__typename = __typename;
            this.onGraphQLPair = onGraphQLPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnGraphQLPair getOnGraphQLPair() {
            return this.onGraphQLPair;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TnlField)) {
                return false;
            }
            TnlField tnlField = (TnlField) other;
            return Intrinsics.m123810e(this.__typename, tnlField.__typename) && Intrinsics.m123810e(this.onGraphQLPair, tnlField.onGraphQLPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onGraphQLPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "TnlField(__typename=" + this.__typename + ", onGraphQLPair=" + this.onGraphQLPair + ")";
        }
    }

    /* compiled from: LodgingCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0013\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\n¨\u0006\u0019"}, m122960d2 = {"Loy/c1$z;", "", "", "event", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getUrl$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.c1$z, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String linkName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String url;

        public ImpressionAnalytics(@NotNull String event, String str, @NotNull String referrerId, String str2) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            this.event = event;
            this.linkName = str;
            this.referrerId = referrerId;
            this.url = str2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        /* renamed from: d, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.event, impressionAnalytics.event) && Intrinsics.m123810e(this.linkName, impressionAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, impressionAnalytics.referrerId) && Intrinsics.m123810e(this.url, impressionAnalytics.url);
        }

        public int hashCode() {
            int iHashCode = this.event.hashCode() * 31;
            String str = this.linkName;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.referrerId.hashCode()) * 31;
            String str2 = this.url;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(event=" + this.event + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", url=" + this.url + ")";
        }
    }

    public LodgingCard(@NotNull String id4, CallOut callOut, FeaturedHeader featuredHeader, el0 el0Var, CardLink cardLink, ImpressionAnalytics impressionAnalytics, HeadingSection headingSection, DateSection dateSection, @NotNull List<SummarySection> summarySections, @NotNull List<FooterAction> footerActions, @NotNull MediaSection mediaSection, RenderAnalytics renderAnalytics, PriceSection priceSection, CompareSection compareSection, String str, List<ShoppingInvokeFunctionParam> list, ShoppingJoinListContainer shoppingJoinListContainer, List<Content> list2, List<AdaptexSuccessActionTracking> list3, Footer footer, List<TnlField1> list4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(summarySections, "summarySections");
        Intrinsics.checkNotNullParameter(footerActions, "footerActions");
        Intrinsics.checkNotNullParameter(mediaSection, "mediaSection");
        this.id = id4;
        this.callOut = callOut;
        this.featuredHeader = featuredHeader;
        this.cardBackgroundTheme = el0Var;
        this.cardLink = cardLink;
        this.impressionAnalytics = impressionAnalytics;
        this.headingSection = headingSection;
        this.dateSection = dateSection;
        this.summarySections = summarySections;
        this.footerActions = footerActions;
        this.mediaSection = mediaSection;
        this.renderAnalytics = renderAnalytics;
        this.priceSection = priceSection;
        this.compareSection = compareSection;
        this.clickActionId = str;
        this.shoppingInvokeFunctionParams = list;
        this.shoppingJoinListContainer = shoppingJoinListContainer;
        this.contents = list2;
        this.adaptexSuccessActionTracking = list3;
        this.footer = footer;
        this.tnlFields = list4;
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingCard m183000b(LodgingCard lodgingCard, String str, CallOut callOut, FeaturedHeader featuredHeader, el0 el0Var, CardLink cardLink, ImpressionAnalytics impressionAnalytics, HeadingSection headingSection, DateSection dateSection, List list, List list2, MediaSection mediaSection, RenderAnalytics renderAnalytics, PriceSection priceSection, CompareSection compareSection, String str2, List list3, ShoppingJoinListContainer shoppingJoinListContainer, List list4, List list5, Footer footer, List list6, int i14, Object obj) {
        List list7;
        Footer footer2;
        String str3 = (i14 & 1) != 0 ? lodgingCard.id : str;
        CallOut callOut2 = (i14 & 2) != 0 ? lodgingCard.callOut : callOut;
        FeaturedHeader featuredHeader2 = (i14 & 4) != 0 ? lodgingCard.featuredHeader : featuredHeader;
        el0 el0Var2 = (i14 & 8) != 0 ? lodgingCard.cardBackgroundTheme : el0Var;
        CardLink cardLink2 = (i14 & 16) != 0 ? lodgingCard.cardLink : cardLink;
        ImpressionAnalytics impressionAnalytics2 = (i14 & 32) != 0 ? lodgingCard.impressionAnalytics : impressionAnalytics;
        HeadingSection headingSection2 = (i14 & 64) != 0 ? lodgingCard.headingSection : headingSection;
        DateSection dateSection2 = (i14 & 128) != 0 ? lodgingCard.dateSection : dateSection;
        List list8 = (i14 & 256) != 0 ? lodgingCard.summarySections : list;
        List list9 = (i14 & 512) != 0 ? lodgingCard.footerActions : list2;
        MediaSection mediaSection2 = (i14 & 1024) != 0 ? lodgingCard.mediaSection : mediaSection;
        RenderAnalytics renderAnalytics2 = (i14 & 2048) != 0 ? lodgingCard.renderAnalytics : renderAnalytics;
        PriceSection priceSection2 = (i14 & 4096) != 0 ? lodgingCard.priceSection : priceSection;
        CompareSection compareSection2 = (i14 & Segment.SIZE) != 0 ? lodgingCard.compareSection : compareSection;
        String str4 = str3;
        String str5 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? lodgingCard.clickActionId : str2;
        List list10 = (i14 & 32768) != 0 ? lodgingCard.shoppingInvokeFunctionParams : list3;
        ShoppingJoinListContainer shoppingJoinListContainer2 = (i14 & 65536) != 0 ? lodgingCard.shoppingJoinListContainer : shoppingJoinListContainer;
        List list11 = (i14 & 131072) != 0 ? lodgingCard.contents : list4;
        List list12 = (i14 & 262144) != 0 ? lodgingCard.adaptexSuccessActionTracking : list5;
        Footer footer3 = (i14 & 524288) != 0 ? lodgingCard.footer : footer;
        if ((i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0) {
            footer2 = footer3;
            list7 = lodgingCard.tnlFields;
        } else {
            list7 = list6;
            footer2 = footer3;
        }
        return lodgingCard.m183001a(str4, callOut2, featuredHeader2, el0Var2, cardLink2, impressionAnalytics2, headingSection2, dateSection2, list8, list9, mediaSection2, renderAnalytics2, priceSection2, compareSection2, str5, list10, shoppingJoinListContainer2, list11, list12, footer2, list7);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingCard m183001a(@NotNull String id4, CallOut callOut, FeaturedHeader featuredHeader, el0 cardBackgroundTheme, CardLink cardLink, ImpressionAnalytics impressionAnalytics, HeadingSection headingSection, DateSection dateSection, @NotNull List<SummarySection> summarySections, @NotNull List<FooterAction> footerActions, @NotNull MediaSection mediaSection, RenderAnalytics renderAnalytics, PriceSection priceSection, CompareSection compareSection, String clickActionId, List<ShoppingInvokeFunctionParam> shoppingInvokeFunctionParams, ShoppingJoinListContainer shoppingJoinListContainer, List<Content> contents, List<AdaptexSuccessActionTracking> adaptexSuccessActionTracking, Footer footer, List<TnlField1> tnlFields) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(summarySections, "summarySections");
        Intrinsics.checkNotNullParameter(footerActions, "footerActions");
        Intrinsics.checkNotNullParameter(mediaSection, "mediaSection");
        return new LodgingCard(id4, callOut, featuredHeader, cardBackgroundTheme, cardLink, impressionAnalytics, headingSection, dateSection, summarySections, footerActions, mediaSection, renderAnalytics, priceSection, compareSection, clickActionId, shoppingInvokeFunctionParams, shoppingJoinListContainer, contents, adaptexSuccessActionTracking, footer, tnlFields);
    }

    /* renamed from: c */
    public final List<AdaptexSuccessActionTracking> m183002c() {
        return this.adaptexSuccessActionTracking;
    }

    /* renamed from: d, reason: from getter */
    public final CallOut getCallOut() {
        return this.callOut;
    }

    /* renamed from: e, reason: from getter */
    public final el0 getCardBackgroundTheme() {
        return this.cardBackgroundTheme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCard)) {
            return false;
        }
        LodgingCard lodgingCard = (LodgingCard) other;
        return Intrinsics.m123810e(this.id, lodgingCard.id) && Intrinsics.m123810e(this.callOut, lodgingCard.callOut) && Intrinsics.m123810e(this.featuredHeader, lodgingCard.featuredHeader) && this.cardBackgroundTheme == lodgingCard.cardBackgroundTheme && Intrinsics.m123810e(this.cardLink, lodgingCard.cardLink) && Intrinsics.m123810e(this.impressionAnalytics, lodgingCard.impressionAnalytics) && Intrinsics.m123810e(this.headingSection, lodgingCard.headingSection) && Intrinsics.m123810e(this.dateSection, lodgingCard.dateSection) && Intrinsics.m123810e(this.summarySections, lodgingCard.summarySections) && Intrinsics.m123810e(this.footerActions, lodgingCard.footerActions) && Intrinsics.m123810e(this.mediaSection, lodgingCard.mediaSection) && Intrinsics.m123810e(this.renderAnalytics, lodgingCard.renderAnalytics) && Intrinsics.m123810e(this.priceSection, lodgingCard.priceSection) && Intrinsics.m123810e(this.compareSection, lodgingCard.compareSection) && Intrinsics.m123810e(this.clickActionId, lodgingCard.clickActionId) && Intrinsics.m123810e(this.shoppingInvokeFunctionParams, lodgingCard.shoppingInvokeFunctionParams) && Intrinsics.m123810e(this.shoppingJoinListContainer, lodgingCard.shoppingJoinListContainer) && Intrinsics.m123810e(this.contents, lodgingCard.contents) && Intrinsics.m123810e(this.adaptexSuccessActionTracking, lodgingCard.adaptexSuccessActionTracking) && Intrinsics.m123810e(this.footer, lodgingCard.footer) && Intrinsics.m123810e(this.tnlFields, lodgingCard.tnlFields);
    }

    /* renamed from: f, reason: from getter */
    public final CardLink getCardLink() {
        return this.cardLink;
    }

    /* renamed from: g, reason: from getter */
    public final String getClickActionId() {
        return this.clickActionId;
    }

    /* renamed from: h, reason: from getter */
    public final CompareSection getCompareSection() {
        return this.compareSection;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        CallOut callOut = this.callOut;
        int iHashCode2 = (iHashCode + (callOut == null ? 0 : callOut.hashCode())) * 31;
        FeaturedHeader featuredHeader = this.featuredHeader;
        int iHashCode3 = (iHashCode2 + (featuredHeader == null ? 0 : featuredHeader.hashCode())) * 31;
        el0 el0Var = this.cardBackgroundTheme;
        int iHashCode4 = (iHashCode3 + (el0Var == null ? 0 : el0Var.hashCode())) * 31;
        CardLink cardLink = this.cardLink;
        int iHashCode5 = (iHashCode4 + (cardLink == null ? 0 : cardLink.hashCode())) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        int iHashCode6 = (iHashCode5 + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
        HeadingSection headingSection = this.headingSection;
        int iHashCode7 = (iHashCode6 + (headingSection == null ? 0 : headingSection.hashCode())) * 31;
        DateSection dateSection = this.dateSection;
        int iHashCode8 = (((((((iHashCode7 + (dateSection == null ? 0 : dateSection.hashCode())) * 31) + this.summarySections.hashCode()) * 31) + this.footerActions.hashCode()) * 31) + this.mediaSection.hashCode()) * 31;
        RenderAnalytics renderAnalytics = this.renderAnalytics;
        int iHashCode9 = (iHashCode8 + (renderAnalytics == null ? 0 : renderAnalytics.hashCode())) * 31;
        PriceSection priceSection = this.priceSection;
        int iHashCode10 = (iHashCode9 + (priceSection == null ? 0 : priceSection.hashCode())) * 31;
        CompareSection compareSection = this.compareSection;
        int iHashCode11 = (iHashCode10 + (compareSection == null ? 0 : compareSection.hashCode())) * 31;
        String str = this.clickActionId;
        int iHashCode12 = (iHashCode11 + (str == null ? 0 : str.hashCode())) * 31;
        List<ShoppingInvokeFunctionParam> list = this.shoppingInvokeFunctionParams;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
        int iHashCode14 = (iHashCode13 + (shoppingJoinListContainer == null ? 0 : shoppingJoinListContainer.hashCode())) * 31;
        List<Content> list2 = this.contents;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AdaptexSuccessActionTracking> list3 = this.adaptexSuccessActionTracking;
        int iHashCode16 = (iHashCode15 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Footer footer = this.footer;
        int iHashCode17 = (iHashCode16 + (footer == null ? 0 : footer.hashCode())) * 31;
        List<TnlField1> list4 = this.tnlFields;
        return iHashCode17 + (list4 != null ? list4.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<Content> m183008i() {
        return this.contents;
    }

    /* renamed from: j, reason: from getter */
    public final DateSection getDateSection() {
        return this.dateSection;
    }

    /* renamed from: k, reason: from getter */
    public final FeaturedHeader getFeaturedHeader() {
        return this.featuredHeader;
    }

    /* renamed from: l, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: m */
    public final List<FooterAction> m183012m() {
        return this.footerActions;
    }

    /* renamed from: n, reason: from getter */
    public final HeadingSection getHeadingSection() {
        return this.headingSection;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: p, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final MediaSection getMediaSection() {
        return this.mediaSection;
    }

    /* renamed from: r, reason: from getter */
    public final PriceSection getPriceSection() {
        return this.priceSection;
    }

    /* renamed from: s, reason: from getter */
    public final RenderAnalytics getRenderAnalytics() {
        return this.renderAnalytics;
    }

    /* renamed from: t */
    public final List<ShoppingInvokeFunctionParam> m183019t() {
        return this.shoppingInvokeFunctionParams;
    }

    @NotNull
    public String toString() {
        return "LodgingCard(id=" + this.id + ", callOut=" + this.callOut + ", featuredHeader=" + this.featuredHeader + ", cardBackgroundTheme=" + this.cardBackgroundTheme + ", cardLink=" + this.cardLink + ", impressionAnalytics=" + this.impressionAnalytics + ", headingSection=" + this.headingSection + ", dateSection=" + this.dateSection + ", summarySections=" + this.summarySections + ", footerActions=" + this.footerActions + ", mediaSection=" + this.mediaSection + ", renderAnalytics=" + this.renderAnalytics + ", priceSection=" + this.priceSection + ", compareSection=" + this.compareSection + ", clickActionId=" + this.clickActionId + ", shoppingInvokeFunctionParams=" + this.shoppingInvokeFunctionParams + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ", contents=" + this.contents + ", adaptexSuccessActionTracking=" + this.adaptexSuccessActionTracking + ", footer=" + this.footer + ", tnlFields=" + this.tnlFields + ")";
    }

    /* renamed from: u, reason: from getter */
    public final ShoppingJoinListContainer getShoppingJoinListContainer() {
        return this.shoppingJoinListContainer;
    }

    @NotNull
    /* renamed from: v */
    public final List<SummarySection> m183021v() {
        return this.summarySections;
    }

    /* renamed from: w */
    public final List<TnlField1> m183022w() {
        return this.tnlFields;
    }
}
