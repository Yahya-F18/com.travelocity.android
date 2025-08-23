package com.p063eg.shareduicomponents.pricesummary;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ni2.C55186f;
import ni2.LodgingEnrichedMessageData;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p497oy.LodgingEnrichedMessage;
import p497oy.LodgingPriceSection;
import p497oy.PropertyPriceOption;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;
import qr1.C62959d;
import qr1.C62963h;
import sy.Offer;
import sy.PropertyPrice;
import sy.PropertyUnitCategorization;

/* compiled from: PriceSummaryData.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b@\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u00018Bÿ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&J?\u0010*\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u00022\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u001d¢\u0006\u0004\b,\u0010-J\u0088\u0002\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001dHÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00106\u001a\u00020\u001d2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u00101\"\u0004\b;\u0010<R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u00109\u001a\u0004\b=\u00101\"\u0004\b>\u0010<R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00109\u001a\u0004\b@\u00101\"\u0004\bA\u0010<R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00109\u001a\u0004\bC\u00101\"\u0004\bD\u0010<R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00109\u001a\u0004\bF\u00101\"\u0004\bG\u0010<R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00109\u001a\u0004\bI\u00101\"\u0004\bJ\u0010<R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u00109\u001a\u0004\bL\u00101\"\u0004\bM\u0010<R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00109\u001a\u0004\bN\u00101\"\u0004\bO\u0010<R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00109\u001a\u0004\bP\u00101\"\u0004\bQ\u0010<R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00109\u001a\u0004\bR\u00101\"\u0004\bS\u0010<R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u00109\u001a\u0004\bH\u00101\"\u0004\bU\u0010<R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010\\\u001a\u0004\bE\u0010]\"\u0004\b^\u0010_R$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u00109\u001a\u0004\b`\u00101\"\u0004\ba\u0010<R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u00109\u001a\u0004\bb\u00101\"\u0004\bc\u0010<R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010d\u001a\u0004\bT\u0010e\"\u0004\bf\u0010gR$\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010d\u001a\u0004\bV\u0010e\"\u0004\bh\u0010gR$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010i\u001a\u0004\bK\u0010j\"\u0004\bk\u0010lR*\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010W\u001a\u0004\bB\u0010Y\"\u0004\bm\u0010[R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bn\u0010-\"\u0004\bp\u0010q¨\u0006r"}, m122960d2 = {"Lcom/eg/shareduicomponents/pricesummary/c;", "", "", "lead", "leadAccessibilityLabel", "leadDisclaimerText", "strikeOut", "secondaryStrikeOut", "strikeOutAccessibilityLabel", "secondaryStrikeOutAccessibilityLabel", "disclaimerText", "secondaryStrikeOutDisclaimerText", "strikeoutDisclaimerText", "informativeDisclaimerText", "", "Lcom/eg/shareduicomponents/pricesummary/l3;", "secondaryMessageList", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "scarcity", "scarcityAccessibilityLabel", "Lni2/e;", "reassuranceMessage", "reassuranceMessageRight", "Lsy/np$k0;", "joinListContainer", "", "Lsy/np$c;", "contents", "", "isLobCarAndPriceStripe", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lqr1/d;Ljava/lang/String;Ljava/lang/String;Lni2/e;Lni2/e;Lsy/np$k0;Ljava/util/List;Z)V", "Lrx/b8;", "data", "beforeLead", "", "w", "(Lrx/b8;Z)V", "role", AppsFlyerConstants.PRICE, ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "u", "()Z", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lqr1/d;Ljava/lang/String;Ljava/lang/String;Lni2/e;Lni2/e;Lsy/np$k0;Ljava/util/List;Z)Lcom/eg/shareduicomponents/pricesummary/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "z", "(Ljava/lang/String;)V", "i", "A", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "setLeadDisclaimerText", "d", "q", "D", "e", "n", "setSecondaryStrikeOut", PhoneLaunchActivity.TAG, "r", "E", "g", "o", "setSecondaryStrikeOutAccessibilityLabel", "getDisclaimerText", "setDisclaimerText", "p", "setSecondaryStrikeOutDisclaimerText", "s", "F", "k", "setInformativeDisclaimerText", "l", "Ljava/util/List;", "m", "()Ljava/util/List;", "setSecondaryMessageList", "(Ljava/util/List;)V", "Lqr1/d;", "()Lqr1/d;", "setIcon", "(Lqr1/d;)V", "getScarcity", "setScarcity", "getScarcityAccessibilityLabel", "setScarcityAccessibilityLabel", "Lni2/e;", "()Lni2/e;", "B", "(Lni2/e;)V", "C", "Lsy/np$k0;", "()Lsy/np$k0;", "y", "(Lsy/np$k0;)V", "x", "t", "Z", "setLobCarAndPriceStripe", "(Z)V", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.pricesummary.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceSummaryData {

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: v */
    public static final int f45741v = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String lead;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public String leadAccessibilityLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public String leadDisclaimerText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String strikeOut;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public String secondaryStrikeOut;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public String strikeOutAccessibilityLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public String secondaryStrikeOutAccessibilityLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public String disclaimerText;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public String secondaryStrikeOutDisclaimerText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public String strikeoutDisclaimerText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public String informativeDisclaimerText;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public List<SecondaryMessage> secondaryMessageList;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public C62959d icon;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public String scarcity;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public String scarcityAccessibilityLabel;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public LodgingEnrichedMessageData reassuranceMessage;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public LodgingEnrichedMessageData reassuranceMessageRight;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public PropertyUnitCategorization.ShoppingJoinListContainer joinListContainer;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public List<PropertyUnitCategorization.Content> contents;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public boolean isLobCarAndPriceStripe;

    /* compiled from: PriceSummaryData.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f*\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u00020\f*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/shareduicomponents/pricesummary/c$a;", "", "<init>", "()V", "Lsy/np;", "Lcom/eg/shareduicomponents/pricesummary/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/np;)Lcom/eg/shareduicomponents/pricesummary/b;", "Lsy/ca;", "", "showStrikeOut", "priceSummaryActionPattern", "Lcom/eg/shareduicomponents/pricesummary/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/ca;ZLcom/eg/shareduicomponents/pricesummary/b;)Lcom/eg/shareduicomponents/pricesummary/c;", "Loy/v8$q;", "b", "(Loy/v8$q;)Lcom/eg/shareduicomponents/pricesummary/c;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.pricesummary.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static /* synthetic */ PriceSummaryData m36790d(Companion companion, Offer offer, boolean z14, PriceSummaryActionPatternObject c9339b, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = true;
            }
            if ((i14 & 2) != 0) {
                c9339b = null;
            }
            return companion.m36793c(offer, z14, c9339b);
        }

        @NotNull
        /* renamed from: a */
        public final PriceSummaryActionPatternObject m36791a(@NotNull PropertyUnitCategorization propertyUnitCategorization) {
            Intrinsics.checkNotNullParameter(propertyUnitCategorization, "<this>");
            return new PriceSummaryActionPatternObject(propertyUnitCategorization.getShoppingJoinListContainer(), propertyUnitCategorization.m221091d());
        }

        @NotNull
        /* renamed from: b */
        public final PriceSummaryData m36792b(@NotNull LodgingPriceSection.PriceSummary priceSummary) {
            List<LodgingPriceSection.OptionsV2> listM184297d;
            LodgingPriceSection.OptionsV2 optionsV2;
            List<String> listM182923a;
            ArrayList arrayList;
            Icon icon;
            LodgingEnrichedMessage lodgingEnrichedMessage;
            LodgingEnrichedMessage lodgingEnrichedMessage2;
            Intrinsics.checkNotNullParameter(priceSummary, "<this>");
            PriceSummaryData priceSummaryData = new PriceSummaryData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 1048575, null);
            LodgingPriceSection.ReassuranceMessage reassuranceMessage = priceSummary.getReassuranceMessage();
            priceSummaryData.m36761B((reassuranceMessage == null || (lodgingEnrichedMessage2 = reassuranceMessage.getLodgingEnrichedMessage()) == null) ? null : C55186f.m171760d(lodgingEnrichedMessage2, null, null, 0, null, 15, null));
            LodgingPriceSection.ReassuranceMessage reassuranceMessage2 = priceSummary.getReassuranceMessage();
            priceSummaryData.m36762C((reassuranceMessage2 == null || (lodgingEnrichedMessage = reassuranceMessage2.getLodgingEnrichedMessage()) == null) ? null : C55186f.m171760d(lodgingEnrichedMessage, null, null, C33519j.INSTANCE.m99526b(), null, 11, null));
            List<LodgingPriceSection.DisplayMessagesV2> listM184295b = priceSummary.m184295b();
            if (listM184295b != null) {
                Iterator<T> it = listM184295b.iterator();
                boolean z14 = true;
                while (it.hasNext()) {
                    for (PriceDisplayMessage.LineItem lineItem : ((LodgingPriceSection.DisplayMessagesV2) it.next()).getPriceDisplayMessage().m208341b()) {
                        DisplayPrice displayPrice = lineItem.getDisplayPrice();
                        if (displayPrice != null) {
                            priceSummaryData.m36786w(displayPrice, z14);
                            if (Intrinsics.m123810e(displayPrice.getRole(), "LEAD")) {
                                z14 = false;
                            }
                        }
                        LodgingEnrichedMessage lodgingEnrichedMessage3 = lineItem.getLodgingEnrichedMessage();
                        if (lodgingEnrichedMessage3 != null && !StringsKt.m130339n0(lodgingEnrichedMessage3.getValue())) {
                            List<SecondaryMessage> listM36776m = priceSummaryData.m36776m();
                            String value = lodgingEnrichedMessage3.getValue();
                            List<LodgingEnrichedMessage.Action> listM183808b = lodgingEnrichedMessage3.m183808b();
                            if (listM183808b != null) {
                                List<LodgingEnrichedMessage.Action> list = listM183808b;
                                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                                Iterator<T> it4 = list.iterator();
                                while (it4.hasNext()) {
                                    arrayList2.add(((LodgingEnrichedMessage.Action) it4.next()).getLodgingEnrichedMessageActionTrigger());
                                }
                                arrayList = arrayList2;
                            } else {
                                arrayList = null;
                            }
                            String state = lodgingEnrichedMessage3.getState();
                            LodgingEnrichedMessage.Icon icon2 = lodgingEnrichedMessage3.getIcon();
                            listM36776m.add(new SecondaryMessage(value, state, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null), arrayList, false, 16, null));
                        }
                    }
                }
            }
            if (!priceSummaryData.m36784u() && (listM184297d = priceSummary.m184297d()) != null && (optionsV2 = (LodgingPriceSection.OptionsV2) CollectionsKt.firstOrNull(listM184297d)) != null) {
                PropertyPriceOption propertyPriceOption = optionsV2.getPropertyPriceOption();
                PropertyPriceOption.DisplayPrice displayPrice2 = propertyPriceOption.getDisplayPrice();
                priceSummaryData.m36789z(displayPrice2 != null ? displayPrice2.getFormatted() : null);
                priceSummaryData.m36760A(propertyPriceOption.getAccessibilityLabel());
                PropertyPriceOption.PriceDisclaimer priceDisclaimer = propertyPriceOption.getPriceDisclaimer();
                priceSummaryData.m36765F((priceDisclaimer == null || (listM182923a = priceDisclaimer.m182923a()) == null) ? null : (String) CollectionsKt.firstOrNull(listM182923a));
                PropertyPriceOption.StrikeOut strikeOut = propertyPriceOption.getStrikeOut();
                priceSummaryData.m36763D(strikeOut != null ? strikeOut.getFormatted() : null);
                List<LodgingPriceSection.PriceMessagingV2> listM184299f = priceSummary.m184299f();
                if (listM184299f != null) {
                    Iterator<T> it5 = listM184299f.iterator();
                    while (it5.hasNext()) {
                        priceSummaryData.m36776m().add(new SecondaryMessage(((LodgingPriceSection.PriceMessagingV2) it5.next()).getLodgingEnrichedMessage().getValue(), null, null, null, false, 30, null));
                    }
                }
            }
            return priceSummaryData;
        }

        @NotNull
        /* renamed from: c */
        public final PriceSummaryData m36793c(@NotNull Offer offer, boolean z14, PriceSummaryActionPatternObject c9339b) {
            List<PropertyPrice.PriceMessaging> listM221061g;
            PropertyPriceOption propertyPriceOption;
            List<PropertyPrice.Option> listM221060f;
            LodgingEnrichedMessage lodgingEnrichedMessage;
            LodgingEnrichedMessage lodgingEnrichedMessage2;
            PropertyPrice propertyPrice;
            PropertyPrice propertyPrice2;
            List<PropertyPrice.DisplayMessage> listM221057c;
            ArrayList arrayList;
            Icon icon;
            Intrinsics.checkNotNullParameter(offer, "<this>");
            PriceSummaryData priceSummaryData = new PriceSummaryData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 1048575, null);
            priceSummaryData.m36788y(c9339b != null ? c9339b.getJoinListContainer() : null);
            priceSummaryData.m36787x(c9339b != null ? c9339b.m36756a() : null);
            Offer.Price price = offer.getPrice();
            if (price != null && (propertyPrice2 = price.getPropertyPrice()) != null && (listM221057c = propertyPrice2.m221057c()) != null) {
                Iterator<T> it = listM221057c.iterator();
                boolean z15 = true;
                while (it.hasNext()) {
                    for (PriceDisplayMessage.LineItem lineItem : ((PropertyPrice.DisplayMessage) it.next()).getPriceDisplayMessage().m208341b()) {
                        DisplayPrice displayPrice = lineItem.getDisplayPrice();
                        if (displayPrice != null) {
                            priceSummaryData.m36786w(displayPrice, z15);
                            if (Intrinsics.m123810e(displayPrice.getRole(), "LEAD")) {
                                z15 = false;
                            }
                        }
                        LodgingEnrichedMessage lodgingEnrichedMessage3 = lineItem.getLodgingEnrichedMessage();
                        if (lodgingEnrichedMessage3 != null) {
                            List<SecondaryMessage> listM36776m = priceSummaryData.m36776m();
                            String value = lodgingEnrichedMessage3.getValue();
                            String state = lodgingEnrichedMessage3.getState();
                            List<LodgingEnrichedMessage.Action> listM183808b = lodgingEnrichedMessage3.m183808b();
                            if (listM183808b != null) {
                                List<LodgingEnrichedMessage.Action> list = listM183808b;
                                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
                                Iterator<T> it4 = list.iterator();
                                while (it4.hasNext()) {
                                    arrayList2.add(((LodgingEnrichedMessage.Action) it4.next()).getLodgingEnrichedMessageActionTrigger());
                                }
                                arrayList = arrayList2;
                            } else {
                                arrayList = null;
                            }
                            LodgingEnrichedMessage.Icon icon2 = lodgingEnrichedMessage3.getIcon();
                            listM36776m.add(new SecondaryMessage(value, state, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null), arrayList, false, 16, null));
                        }
                    }
                }
            }
            Offer.Price price2 = offer.getPrice();
            PropertyPrice.ReassuranceMessage reassuranceMessage = (price2 == null || (propertyPrice = price2.getPropertyPrice()) == null) ? null : propertyPrice.getReassuranceMessage();
            priceSummaryData.m36761B((reassuranceMessage == null || (lodgingEnrichedMessage2 = reassuranceMessage.getLodgingEnrichedMessage()) == null) ? null : C55186f.m171760d(lodgingEnrichedMessage2, null, null, 0, null, 15, null));
            priceSummaryData.m36762C((reassuranceMessage == null || (lodgingEnrichedMessage = reassuranceMessage.getLodgingEnrichedMessage()) == null) ? null : C55186f.m171760d(lodgingEnrichedMessage, null, null, C33519j.INSTANCE.m99526b(), null, 11, null));
            if (!priceSummaryData.m36784u()) {
                Offer.Price price3 = offer.getPrice();
                PropertyPrice propertyPrice3 = price3 != null ? price3.getPropertyPrice() : null;
                PropertyPrice.Option option = (propertyPrice3 == null || (listM221060f = propertyPrice3.m221060f()) == null) ? null : (PropertyPrice.Option) CollectionsKt.firstOrNull(listM221060f);
                if (option != null && (propertyPriceOption = option.getPropertyPriceOption()) != null) {
                    priceSummaryData.m36789z(propertyPriceOption.getFormattedDisplayPrice());
                    if (z14) {
                        PropertyPriceOption.StrikeOut strikeOut = propertyPriceOption.getStrikeOut();
                        priceSummaryData.m36763D(strikeOut != null ? strikeOut.getFormatted() : null);
                    }
                    PropertyPriceOption.Disclaimer disclaimer = propertyPriceOption.getDisclaimer();
                    priceSummaryData.m36765F(disclaimer != null ? disclaimer.getValue() : null);
                }
                if (propertyPrice3 == null || (listM221061g = propertyPrice3.m221061g()) == null) {
                    priceSummaryData.m36776m().addAll(C41063f.m123530q(new SecondaryMessage(String.valueOf(propertyPrice3 != null ? propertyPrice3.getRoomNightMessage() : null), null, null, null, false, 30, null), new SecondaryMessage(String.valueOf(offer.getTotalPriceMessage()), null, null, null, false, 30, null)));
                    return priceSummaryData;
                }
                Iterator<T> it5 = listM221061g.iterator();
                while (it5.hasNext()) {
                    priceSummaryData.m36776m().add(new SecondaryMessage(((PropertyPrice.PriceMessaging) it5.next()).getLodgingEnrichedMessage().getValue(), null, null, null, false, 30, null));
                }
            } else if (!z14) {
                priceSummaryData.m36763D(null);
                priceSummaryData.m36764E(null);
                priceSummaryData.m36765F(null);
                return priceSummaryData;
            }
            return priceSummaryData;
        }

        public Companion() {
        }
    }

    public PriceSummaryData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 1048575, null);
    }

    /* renamed from: c */
    public static /* synthetic */ PriceSummaryData m36759c(PriceSummaryData priceSummaryData, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, C62959d c62959d, String str12, String str13, LodgingEnrichedMessageData lodgingEnrichedMessageData, LodgingEnrichedMessageData lodgingEnrichedMessageData2, PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer, List list2, boolean z14, int i14, Object obj) {
        boolean z15;
        List list3;
        String str14 = (i14 & 1) != 0 ? priceSummaryData.lead : str;
        String str15 = (i14 & 2) != 0 ? priceSummaryData.leadAccessibilityLabel : str2;
        String str16 = (i14 & 4) != 0 ? priceSummaryData.leadDisclaimerText : str3;
        String str17 = (i14 & 8) != 0 ? priceSummaryData.strikeOut : str4;
        String str18 = (i14 & 16) != 0 ? priceSummaryData.secondaryStrikeOut : str5;
        String str19 = (i14 & 32) != 0 ? priceSummaryData.strikeOutAccessibilityLabel : str6;
        String str20 = (i14 & 64) != 0 ? priceSummaryData.secondaryStrikeOutAccessibilityLabel : str7;
        String str21 = (i14 & 128) != 0 ? priceSummaryData.disclaimerText : str8;
        String str22 = (i14 & 256) != 0 ? priceSummaryData.secondaryStrikeOutDisclaimerText : str9;
        String str23 = (i14 & 512) != 0 ? priceSummaryData.strikeoutDisclaimerText : str10;
        String str24 = (i14 & 1024) != 0 ? priceSummaryData.informativeDisclaimerText : str11;
        List list4 = (i14 & 2048) != 0 ? priceSummaryData.secondaryMessageList : list;
        C62959d c62959d2 = (i14 & 4096) != 0 ? priceSummaryData.icon : c62959d;
        String str25 = (i14 & Segment.SIZE) != 0 ? priceSummaryData.scarcity : str12;
        String str26 = str14;
        String str27 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? priceSummaryData.scarcityAccessibilityLabel : str13;
        LodgingEnrichedMessageData lodgingEnrichedMessageData3 = (i14 & 32768) != 0 ? priceSummaryData.reassuranceMessage : lodgingEnrichedMessageData;
        LodgingEnrichedMessageData lodgingEnrichedMessageData4 = (i14 & 65536) != 0 ? priceSummaryData.reassuranceMessageRight : lodgingEnrichedMessageData2;
        PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer2 = (i14 & 131072) != 0 ? priceSummaryData.joinListContainer : shoppingJoinListContainer;
        List list5 = (i14 & 262144) != 0 ? priceSummaryData.contents : list2;
        if ((i14 & 524288) != 0) {
            list3 = list5;
            z15 = priceSummaryData.isLobCarAndPriceStripe;
        } else {
            z15 = z14;
            list3 = list5;
        }
        return priceSummaryData.m36766b(str26, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, list4, c62959d2, str25, str27, lodgingEnrichedMessageData3, lodgingEnrichedMessageData4, shoppingJoinListContainer2, list3, z15);
    }

    /* renamed from: A */
    public final void m36760A(String str) {
        this.leadAccessibilityLabel = str;
    }

    /* renamed from: B */
    public final void m36761B(LodgingEnrichedMessageData lodgingEnrichedMessageData) {
        this.reassuranceMessage = lodgingEnrichedMessageData;
    }

    /* renamed from: C */
    public final void m36762C(LodgingEnrichedMessageData lodgingEnrichedMessageData) {
        this.reassuranceMessageRight = lodgingEnrichedMessageData;
    }

    /* renamed from: D */
    public final void m36763D(String str) {
        this.strikeOut = str;
    }

    /* renamed from: E */
    public final void m36764E(String str) {
        this.strikeOutAccessibilityLabel = str;
    }

    /* renamed from: F */
    public final void m36765F(String str) {
        this.strikeoutDisclaimerText = str;
    }

    @NotNull
    /* renamed from: b */
    public final PriceSummaryData m36766b(String lead, String leadAccessibilityLabel, String leadDisclaimerText, String strikeOut, String secondaryStrikeOut, String strikeOutAccessibilityLabel, String secondaryStrikeOutAccessibilityLabel, String disclaimerText, String secondaryStrikeOutDisclaimerText, String strikeoutDisclaimerText, String informativeDisclaimerText, @NotNull List<SecondaryMessage> secondaryMessageList, C62959d icon, String scarcity, String scarcityAccessibilityLabel, LodgingEnrichedMessageData reassuranceMessage, LodgingEnrichedMessageData reassuranceMessageRight, PropertyUnitCategorization.ShoppingJoinListContainer joinListContainer, List<PropertyUnitCategorization.Content> contents, boolean isLobCarAndPriceStripe) {
        Intrinsics.checkNotNullParameter(secondaryMessageList, "secondaryMessageList");
        return new PriceSummaryData(lead, leadAccessibilityLabel, leadDisclaimerText, strikeOut, secondaryStrikeOut, strikeOutAccessibilityLabel, secondaryStrikeOutAccessibilityLabel, disclaimerText, secondaryStrikeOutDisclaimerText, strikeoutDisclaimerText, informativeDisclaimerText, secondaryMessageList, icon, scarcity, scarcityAccessibilityLabel, reassuranceMessage, reassuranceMessageRight, joinListContainer, contents, isLobCarAndPriceStripe);
    }

    /* renamed from: d */
    public final List<PropertyUnitCategorization.Content> m36767d() {
        return this.contents;
    }

    /* renamed from: e, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryData)) {
            return false;
        }
        PriceSummaryData priceSummaryData = (PriceSummaryData) other;
        return Intrinsics.m123810e(this.lead, priceSummaryData.lead) && Intrinsics.m123810e(this.leadAccessibilityLabel, priceSummaryData.leadAccessibilityLabel) && Intrinsics.m123810e(this.leadDisclaimerText, priceSummaryData.leadDisclaimerText) && Intrinsics.m123810e(this.strikeOut, priceSummaryData.strikeOut) && Intrinsics.m123810e(this.secondaryStrikeOut, priceSummaryData.secondaryStrikeOut) && Intrinsics.m123810e(this.strikeOutAccessibilityLabel, priceSummaryData.strikeOutAccessibilityLabel) && Intrinsics.m123810e(this.secondaryStrikeOutAccessibilityLabel, priceSummaryData.secondaryStrikeOutAccessibilityLabel) && Intrinsics.m123810e(this.disclaimerText, priceSummaryData.disclaimerText) && Intrinsics.m123810e(this.secondaryStrikeOutDisclaimerText, priceSummaryData.secondaryStrikeOutDisclaimerText) && Intrinsics.m123810e(this.strikeoutDisclaimerText, priceSummaryData.strikeoutDisclaimerText) && Intrinsics.m123810e(this.informativeDisclaimerText, priceSummaryData.informativeDisclaimerText) && Intrinsics.m123810e(this.secondaryMessageList, priceSummaryData.secondaryMessageList) && Intrinsics.m123810e(this.icon, priceSummaryData.icon) && Intrinsics.m123810e(this.scarcity, priceSummaryData.scarcity) && Intrinsics.m123810e(this.scarcityAccessibilityLabel, priceSummaryData.scarcityAccessibilityLabel) && Intrinsics.m123810e(this.reassuranceMessage, priceSummaryData.reassuranceMessage) && Intrinsics.m123810e(this.reassuranceMessageRight, priceSummaryData.reassuranceMessageRight) && Intrinsics.m123810e(this.joinListContainer, priceSummaryData.joinListContainer) && Intrinsics.m123810e(this.contents, priceSummaryData.contents) && this.isLobCarAndPriceStripe == priceSummaryData.isLobCarAndPriceStripe;
    }

    /* renamed from: f, reason: from getter */
    public final String getInformativeDisclaimerText() {
        return this.informativeDisclaimerText;
    }

    /* renamed from: g, reason: from getter */
    public final PropertyUnitCategorization.ShoppingJoinListContainer getJoinListContainer() {
        return this.joinListContainer;
    }

    /* renamed from: h, reason: from getter */
    public final String getLead() {
        return this.lead;
    }

    public int hashCode() {
        String str = this.lead;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.leadAccessibilityLabel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.leadDisclaimerText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.strikeOut;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryStrikeOut;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.strikeOutAccessibilityLabel;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secondaryStrikeOutAccessibilityLabel;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.disclaimerText;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.secondaryStrikeOutDisclaimerText;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.strikeoutDisclaimerText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.informativeDisclaimerText;
        int iHashCode11 = (((iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31) + this.secondaryMessageList.hashCode()) * 31;
        C62959d c62959d = this.icon;
        int iHashCode12 = (iHashCode11 + (c62959d == null ? 0 : c62959d.hashCode())) * 31;
        String str12 = this.scarcity;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.scarcityAccessibilityLabel;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        LodgingEnrichedMessageData lodgingEnrichedMessageData = this.reassuranceMessage;
        int iHashCode15 = (iHashCode14 + (lodgingEnrichedMessageData == null ? 0 : lodgingEnrichedMessageData.hashCode())) * 31;
        LodgingEnrichedMessageData lodgingEnrichedMessageData2 = this.reassuranceMessageRight;
        int iHashCode16 = (iHashCode15 + (lodgingEnrichedMessageData2 == null ? 0 : lodgingEnrichedMessageData2.hashCode())) * 31;
        PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer = this.joinListContainer;
        int iHashCode17 = (iHashCode16 + (shoppingJoinListContainer == null ? 0 : shoppingJoinListContainer.hashCode())) * 31;
        List<PropertyUnitCategorization.Content> list = this.contents;
        return ((iHashCode17 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLobCarAndPriceStripe);
    }

    /* renamed from: i, reason: from getter */
    public final String getLeadAccessibilityLabel() {
        return this.leadAccessibilityLabel;
    }

    /* renamed from: j, reason: from getter */
    public final String getLeadDisclaimerText() {
        return this.leadDisclaimerText;
    }

    /* renamed from: k, reason: from getter */
    public final LodgingEnrichedMessageData getReassuranceMessage() {
        return this.reassuranceMessage;
    }

    /* renamed from: l, reason: from getter */
    public final LodgingEnrichedMessageData getReassuranceMessageRight() {
        return this.reassuranceMessageRight;
    }

    @NotNull
    /* renamed from: m */
    public final List<SecondaryMessage> m36776m() {
        return this.secondaryMessageList;
    }

    /* renamed from: n, reason: from getter */
    public final String getSecondaryStrikeOut() {
        return this.secondaryStrikeOut;
    }

    /* renamed from: o, reason: from getter */
    public final String getSecondaryStrikeOutAccessibilityLabel() {
        return this.secondaryStrikeOutAccessibilityLabel;
    }

    /* renamed from: p, reason: from getter */
    public final String getSecondaryStrikeOutDisclaimerText() {
        return this.secondaryStrikeOutDisclaimerText;
    }

    /* renamed from: q, reason: from getter */
    public final String getStrikeOut() {
        return this.strikeOut;
    }

    /* renamed from: r, reason: from getter */
    public final String getStrikeOutAccessibilityLabel() {
        return this.strikeOutAccessibilityLabel;
    }

    /* renamed from: s, reason: from getter */
    public final String getStrikeoutDisclaimerText() {
        return this.strikeoutDisclaimerText;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getIsLobCarAndPriceStripe() {
        return this.isLobCarAndPriceStripe;
    }

    @NotNull
    public String toString() {
        return "PriceSummaryData(lead=" + this.lead + ", leadAccessibilityLabel=" + this.leadAccessibilityLabel + ", leadDisclaimerText=" + this.leadDisclaimerText + ", strikeOut=" + this.strikeOut + ", secondaryStrikeOut=" + this.secondaryStrikeOut + ", strikeOutAccessibilityLabel=" + this.strikeOutAccessibilityLabel + ", secondaryStrikeOutAccessibilityLabel=" + this.secondaryStrikeOutAccessibilityLabel + ", disclaimerText=" + this.disclaimerText + ", secondaryStrikeOutDisclaimerText=" + this.secondaryStrikeOutDisclaimerText + ", strikeoutDisclaimerText=" + this.strikeoutDisclaimerText + ", informativeDisclaimerText=" + this.informativeDisclaimerText + ", secondaryMessageList=" + this.secondaryMessageList + ", icon=" + this.icon + ", scarcity=" + this.scarcity + ", scarcityAccessibilityLabel=" + this.scarcityAccessibilityLabel + ", reassuranceMessage=" + this.reassuranceMessage + ", reassuranceMessageRight=" + this.reassuranceMessageRight + ", joinListContainer=" + this.joinListContainer + ", contents=" + this.contents + ", isLobCarAndPriceStripe=" + this.isLobCarAndPriceStripe + ")";
    }

    /* renamed from: u */
    public final boolean m36784u() {
        return this.lead != null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: v */
    public final void m36785v(String role, String price, String accessibilityLabel, String disclaimerText, boolean beforeLead) {
        switch (role.hashCode()) {
            case -1700468164:
                if (role.equals("STRIKEOUT")) {
                    this.strikeOut = price;
                    this.strikeOutAccessibilityLabel = accessibilityLabel;
                    this.strikeoutDisclaimerText = disclaimerText;
                    break;
                }
                break;
            case -849359599:
                if (role.equals("SECONDARY_STRIKEOUT")) {
                    this.secondaryStrikeOut = price;
                    this.secondaryStrikeOutAccessibilityLabel = accessibilityLabel;
                    this.secondaryStrikeOutDisclaimerText = disclaimerText;
                    break;
                }
                break;
            case -173405732:
                if (role.equals("INFORMATIVE")) {
                    this.informativeDisclaimerText = disclaimerText;
                    this.secondaryMessageList.add(new SecondaryMessage(price, role, null, null, beforeLead, 12, null));
                    break;
                }
                break;
            case 2332508:
                if (role.equals("LEAD")) {
                    this.lead = price;
                    this.leadAccessibilityLabel = accessibilityLabel;
                    this.leadDisclaimerText = disclaimerText;
                    break;
                }
                break;
            case 1346586340:
                if (role.equals("MESSAGING")) {
                    this.scarcity = price;
                    this.scarcityAccessibilityLabel = accessibilityLabel;
                    break;
                }
                break;
        }
    }

    /* renamed from: w */
    public final void m36786w(DisplayPrice data, boolean beforeLead) {
        List<String> listM207980a;
        String role = data.getRole();
        String formatted = data.getPrice().getFormatted();
        String accessibilityLabel = data.getPrice().getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        String str = accessibilityLabel;
        DisplayPrice.Disclaimer disclaimer = data.getDisclaimer();
        m36785v(role, formatted, str, (disclaimer == null || (listM207980a = disclaimer.m207980a()) == null) ? null : (String) CollectionsKt.firstOrNull(listM207980a), beforeLead);
    }

    /* renamed from: x */
    public final void m36787x(List<PropertyUnitCategorization.Content> list) {
        this.contents = list;
    }

    /* renamed from: y */
    public final void m36788y(PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer) {
        this.joinListContainer = shoppingJoinListContainer;
    }

    /* renamed from: z */
    public final void m36789z(String str) {
        this.lead = str;
    }

    public PriceSummaryData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, @NotNull List<SecondaryMessage> secondaryMessageList, C62959d c62959d, String str12, String str13, LodgingEnrichedMessageData lodgingEnrichedMessageData, LodgingEnrichedMessageData lodgingEnrichedMessageData2, PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer, List<PropertyUnitCategorization.Content> list, boolean z14) {
        Intrinsics.checkNotNullParameter(secondaryMessageList, "secondaryMessageList");
        this.lead = str;
        this.leadAccessibilityLabel = str2;
        this.leadDisclaimerText = str3;
        this.strikeOut = str4;
        this.secondaryStrikeOut = str5;
        this.strikeOutAccessibilityLabel = str6;
        this.secondaryStrikeOutAccessibilityLabel = str7;
        this.disclaimerText = str8;
        this.secondaryStrikeOutDisclaimerText = str9;
        this.strikeoutDisclaimerText = str10;
        this.informativeDisclaimerText = str11;
        this.secondaryMessageList = secondaryMessageList;
        this.icon = c62959d;
        this.scarcity = str12;
        this.scarcityAccessibilityLabel = str13;
        this.reassuranceMessage = lodgingEnrichedMessageData;
        this.reassuranceMessageRight = lodgingEnrichedMessageData2;
        this.joinListContainer = shoppingJoinListContainer;
        this.contents = list;
        this.isLobCarAndPriceStripe = z14;
    }

    public /* synthetic */ PriceSummaryData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List list, C62959d c62959d, String str12, String str13, LodgingEnrichedMessageData lodgingEnrichedMessageData, LodgingEnrichedMessageData lodgingEnrichedMessageData2, PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer, List list2, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? null : str7, (i14 & 128) != 0 ? null : str8, (i14 & 256) != 0 ? null : str9, (i14 & 512) != 0 ? null : str10, (i14 & 1024) != 0 ? null : str11, (i14 & 2048) != 0 ? new ArrayList() : list, (i14 & 4096) != 0 ? null : c62959d, (i14 & Segment.SIZE) != 0 ? null : str12, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str13, (i14 & 32768) != 0 ? null : lodgingEnrichedMessageData, (i14 & 65536) != 0 ? null : lodgingEnrichedMessageData2, (i14 & 131072) != 0 ? null : shoppingJoinListContainer, (i14 & 262144) != 0 ? null : list2, (i14 & 524288) != 0 ? false : z14);
    }
}
