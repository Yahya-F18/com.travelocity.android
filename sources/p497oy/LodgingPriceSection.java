package p497oy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import ge.EgdsStandardBadge;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p587rx.PriceDisplayMessage;

/* compiled from: LodgingPriceSection.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001:\u0017\u001f!\"#\u0019$%\u0015&'(\u001b)*+\u0017,\u001d-./01B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u00062"}, m122960d2 = {"Loy/v8;", "Lma/m0;", "Loy/v8$b;", "badge", "Loy/v8$v;", "standardBadge", "Loy/v8$q;", "priceSummary", "<init>", "(Loy/v8$b;Loy/v8$v;Loy/v8$q;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Loy/v8$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Loy/v8$b;", "e", "Loy/v8$v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loy/v8$v;", PhoneLaunchActivity.TAG, "Loy/v8$q;", "b", "()Loy/v8$q;", Defaults.ABLY_VERSION_PARAM, "q", "u", "l", "p", "h", "i", "m", "s", "j", "g", "k", "n", "r", "w", "o", "t", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.v8, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingPriceSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final StandardBadge standardBadge;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PriceSummary priceSummary;

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v8$a;", "", "", "__typename", "Loy/o7;", "lodgingEnrichedMessageActionTrigger", "<init>", "(Ljava/lang/String;Loy/o7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/o7;", "()Loy/o7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessageActionTrigger lodgingEnrichedMessageActionTrigger;

        public Action(@NotNull String __typename, @NotNull LodgingEnrichedMessageActionTrigger lodgingEnrichedMessageActionTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessageActionTrigger, "lodgingEnrichedMessageActionTrigger");
            this.__typename = __typename;
            this.lodgingEnrichedMessageActionTrigger = lodgingEnrichedMessageActionTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessageActionTrigger getLodgingEnrichedMessageActionTrigger() {
            return this.lodgingEnrichedMessageActionTrigger;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessageActionTrigger, action.lodgingEnrichedMessageActionTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessageActionTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", lodgingEnrichedMessageActionTrigger=" + this.lodgingEnrichedMessageActionTrigger + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v8$b;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public Badge(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, badge.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Loy/v8$c;", "", "", "", "content", "Loy/v8$s;", "primaryUIButton", "<init>", "(Ljava/util/List;Loy/v8$s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Loy/v8$s;", "()Loy/v8$s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$c, reason: from toString */
    public static final /* data */ class Disclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PrimaryUIButton primaryUIButton;

        public Disclaimer(@NotNull List<String> content, PrimaryUIButton primaryUIButton) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
            this.primaryUIButton = primaryUIButton;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m184263a() {
            return this.content;
        }

        /* renamed from: b, reason: from getter */
        public final PrimaryUIButton getPrimaryUIButton() {
            return this.primaryUIButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            return Intrinsics.m123810e(this.content, disclaimer.content) && Intrinsics.m123810e(this.primaryUIButton, disclaimer.primaryUIButton);
        }

        public int hashCode() {
            int iHashCode = this.content.hashCode() * 31;
            PrimaryUIButton primaryUIButton = this.primaryUIButton;
            return iHashCode + (primaryUIButton == null ? 0 : primaryUIButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "Disclaimer(content=" + this.content + ", primaryUIButton=" + this.primaryUIButton + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Loy/v8$d;", "", "", "Loy/v8$h;", "lineItems", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$d, reason: from toString */
    public static final /* data */ class DisplayMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<LineItem> lineItems;

        public DisplayMessage(@NotNull List<LineItem> lineItems) {
            Intrinsics.checkNotNullParameter(lineItems, "lineItems");
            this.lineItems = lineItems;
        }

        @NotNull
        /* renamed from: a */
        public final List<LineItem> m184265a() {
            return this.lineItems;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayMessage) && Intrinsics.m123810e(this.lineItems, ((DisplayMessage) other).lineItems);
        }

        public int hashCode() {
            return this.lineItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayMessage(lineItems=" + this.lineItems + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v8$e;", "", "", "__typename", "Lrx/ha;", "priceDisplayMessage", "<init>", "(Ljava/lang/String;Lrx/ha;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/ha;", "()Lrx/ha;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$e, reason: from toString */
    public static final /* data */ class DisplayMessagesV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceDisplayMessage priceDisplayMessage;

        public DisplayMessagesV2(@NotNull String __typename, @NotNull PriceDisplayMessage priceDisplayMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceDisplayMessage, "priceDisplayMessage");
            this.__typename = __typename;
            this.priceDisplayMessage = priceDisplayMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceDisplayMessage getPriceDisplayMessage() {
            return this.priceDisplayMessage;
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
            if (!(other instanceof DisplayMessagesV2)) {
                return false;
            }
            DisplayMessagesV2 displayMessagesV2 = (DisplayMessagesV2) other;
            return Intrinsics.m123810e(this.__typename, displayMessagesV2.__typename) && Intrinsics.m123810e(this.priceDisplayMessage, displayMessagesV2.priceDisplayMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceDisplayMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayMessagesV2(__typename=" + this.__typename + ", priceDisplayMessage=" + this.priceDisplayMessage + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Loy/v8$f;", "", "", "formatted", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFormatted$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$f, reason: from toString */
    public static final /* data */ class DisplayPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String formatted;

        public DisplayPrice(@NotNull String formatted) {
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            this.formatted = formatted;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayPrice) && Intrinsics.m123810e(this.formatted, ((DisplayPrice) other).formatted);
        }

        public int hashCode() {
            return this.formatted.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayPrice(formatted=" + this.formatted + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v8$g;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$g, reason: from toString */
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

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Loy/v8$h;", "", "", "__typename", "Loy/v8$i;", "onDisplayPrice", "Loy/v8$j;", "onLodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/v8$i;Loy/v8$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Loy/v8$i;", "()Loy/v8$i;", "Loy/v8$j;", "()Loy/v8$j;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$h, reason: from toString */
    public static final /* data */ class LineItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnDisplayPrice onDisplayPrice;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnLodgingEnrichedMessage onLodgingEnrichedMessage;

        public LineItem(@NotNull String __typename, OnDisplayPrice onDisplayPrice, OnLodgingEnrichedMessage onLodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onDisplayPrice = onDisplayPrice;
            this.onLodgingEnrichedMessage = onLodgingEnrichedMessage;
        }

        /* renamed from: a, reason: from getter */
        public final OnDisplayPrice getOnDisplayPrice() {
            return this.onDisplayPrice;
        }

        /* renamed from: b, reason: from getter */
        public final OnLodgingEnrichedMessage getOnLodgingEnrichedMessage() {
            return this.onLodgingEnrichedMessage;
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
            if (!(other instanceof LineItem)) {
                return false;
            }
            LineItem lineItem = (LineItem) other;
            return Intrinsics.m123810e(this.__typename, lineItem.__typename) && Intrinsics.m123810e(this.onDisplayPrice, lineItem.onDisplayPrice) && Intrinsics.m123810e(this.onLodgingEnrichedMessage, lineItem.onLodgingEnrichedMessage);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnDisplayPrice onDisplayPrice = this.onDisplayPrice;
            int iHashCode2 = (iHashCode + (onDisplayPrice == null ? 0 : onDisplayPrice.hashCode())) * 31;
            OnLodgingEnrichedMessage onLodgingEnrichedMessage = this.onLodgingEnrichedMessage;
            return iHashCode2 + (onLodgingEnrichedMessage != null ? onLodgingEnrichedMessage.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LineItem(__typename=" + this.__typename + ", onDisplayPrice=" + this.onDisplayPrice + ", onLodgingEnrichedMessage=" + this.onLodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Loy/v8$i;", "", "", "role", "Loy/v8$m;", AppsFlyerConstants.PRICE, "Loy/v8$c;", "disclaimer", "<init>", "(Ljava/lang/String;Loy/v8$m;Loy/v8$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Loy/v8$m;", "()Loy/v8$m;", "Loy/v8$c;", "()Loy/v8$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$i, reason: from toString */
    public static final /* data */ class OnDisplayPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String role;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Price price;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Disclaimer disclaimer;

        public OnDisplayPrice(@NotNull String role, @NotNull Price price, Disclaimer disclaimer) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(price, "price");
            this.role = role;
            this.price = price;
            this.disclaimer = disclaimer;
        }

        /* renamed from: a, reason: from getter */
        public final Disclaimer getDisclaimer() {
            return this.disclaimer;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Price getPrice() {
            return this.price;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getRole() {
            return this.role;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnDisplayPrice)) {
                return false;
            }
            OnDisplayPrice onDisplayPrice = (OnDisplayPrice) other;
            return Intrinsics.m123810e(this.role, onDisplayPrice.role) && Intrinsics.m123810e(this.price, onDisplayPrice.price) && Intrinsics.m123810e(this.disclaimer, onDisplayPrice.disclaimer);
        }

        public int hashCode() {
            int iHashCode = ((this.role.hashCode() * 31) + this.price.hashCode()) * 31;
            Disclaimer disclaimer = this.disclaimer;
            return iHashCode + (disclaimer == null ? 0 : disclaimer.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnDisplayPrice(role=" + this.role + ", price=" + this.price + ", disclaimer=" + this.disclaimer + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Loy/v8$j;", "", "", "value", "state", "Loy/v8$g;", IconElement.JSON_PROPERTY_ICON, "", "Loy/v8$a;", "actions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Loy/v8$g;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loy/v8$g;", "()Loy/v8$g;", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$j, reason: from toString */
    public static final /* data */ class OnLodgingEnrichedMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String state;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Icon icon;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<Action> actions;

        public OnLodgingEnrichedMessage(@NotNull String value, String str, Icon icon, List<Action> list) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.state = str;
            this.icon = icon;
            this.actions = list;
        }

        /* renamed from: a */
        public final List<Action> m184277a() {
            return this.actions;
        }

        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final String getState() {
            return this.state;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLodgingEnrichedMessage)) {
                return false;
            }
            OnLodgingEnrichedMessage onLodgingEnrichedMessage = (OnLodgingEnrichedMessage) other;
            return Intrinsics.m123810e(this.value, onLodgingEnrichedMessage.value) && Intrinsics.m123810e(this.state, onLodgingEnrichedMessage.state) && Intrinsics.m123810e(this.icon, onLodgingEnrichedMessage.icon) && Intrinsics.m123810e(this.actions, onLodgingEnrichedMessage.actions);
        }

        public int hashCode() {
            int iHashCode = this.value.hashCode() * 31;
            String str = this.state;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Icon icon = this.icon;
            int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
            List<Action> list = this.actions;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnLodgingEnrichedMessage(value=" + this.value + ", state=" + this.state + ", icon=" + this.icon + ", actions=" + this.actions + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m122960d2 = {"Loy/v8$k;", "", "Loy/v8$f;", "displayPrice", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Loy/v8$n;", "priceDisclaimer", "Loy/v8$w;", "strikeOut", "<init>", "(Loy/v8$f;Ljava/lang/String;Loy/v8$n;Loy/v8$w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/v8$f;", "b", "()Loy/v8$f;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Loy/v8$n;", "()Loy/v8$n;", "d", "Loy/v8$w;", "()Loy/v8$w;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$k, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DisplayPrice displayPrice;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PriceDisclaimer priceDisclaimer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final StrikeOut strikeOut;

        public Option(DisplayPrice displayPrice, String str, PriceDisclaimer priceDisclaimer, StrikeOut strikeOut) {
            this.displayPrice = displayPrice;
            this.accessibilityLabel = str;
            this.priceDisclaimer = priceDisclaimer;
            this.strikeOut = strikeOut;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b, reason: from getter */
        public final DisplayPrice getDisplayPrice() {
            return this.displayPrice;
        }

        /* renamed from: c, reason: from getter */
        public final PriceDisclaimer getPriceDisclaimer() {
            return this.priceDisclaimer;
        }

        /* renamed from: d, reason: from getter */
        public final StrikeOut getStrikeOut() {
            return this.strikeOut;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.displayPrice, option.displayPrice) && Intrinsics.m123810e(this.accessibilityLabel, option.accessibilityLabel) && Intrinsics.m123810e(this.priceDisclaimer, option.priceDisclaimer) && Intrinsics.m123810e(this.strikeOut, option.strikeOut);
        }

        public int hashCode() {
            DisplayPrice displayPrice = this.displayPrice;
            int iHashCode = (displayPrice == null ? 0 : displayPrice.hashCode()) * 31;
            String str = this.accessibilityLabel;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            PriceDisclaimer priceDisclaimer = this.priceDisclaimer;
            int iHashCode3 = (iHashCode2 + (priceDisclaimer == null ? 0 : priceDisclaimer.hashCode())) * 31;
            StrikeOut strikeOut = this.strikeOut;
            return iHashCode3 + (strikeOut != null ? strikeOut.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Option(displayPrice=" + this.displayPrice + ", accessibilityLabel=" + this.accessibilityLabel + ", priceDisclaimer=" + this.priceDisclaimer + ", strikeOut=" + this.strikeOut + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v8$l;", "", "", "__typename", "Loy/ad;", "propertyPriceOption", "<init>", "(Ljava/lang/String;Loy/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ad;", "()Loy/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$l, reason: from toString */
    public static final /* data */ class OptionsV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyPriceOption propertyPriceOption;

        public OptionsV2(@NotNull String __typename, @NotNull PropertyPriceOption propertyPriceOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPriceOption, "propertyPriceOption");
            this.__typename = __typename;
            this.propertyPriceOption = propertyPriceOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyPriceOption getPropertyPriceOption() {
            return this.propertyPriceOption;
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
            if (!(other instanceof OptionsV2)) {
                return false;
            }
            OptionsV2 optionsV2 = (OptionsV2) other;
            return Intrinsics.m123810e(this.__typename, optionsV2.__typename) && Intrinsics.m123810e(this.propertyPriceOption, optionsV2.propertyPriceOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPriceOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "OptionsV2(__typename=" + this.__typename + ", propertyPriceOption=" + this.propertyPriceOption + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Loy/v8$m;", "", "", "formatted", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$m, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String formatted;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        public Price(@NotNull String formatted, String str) {
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            this.formatted = formatted;
            this.accessibilityLabel = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.formatted, price.formatted) && Intrinsics.m123810e(this.accessibilityLabel, price.accessibilityLabel);
        }

        public int hashCode() {
            int iHashCode = this.formatted.hashCode() * 31;
            String str = this.accessibilityLabel;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Price(formatted=" + this.formatted + ", accessibilityLabel=" + this.accessibilityLabel + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Loy/v8$n;", "", "", "", "content", "Loy/v8$r;", "primaryUIButton", "<init>", "(Ljava/util/List;Loy/v8$r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Loy/v8$r;", "()Loy/v8$r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$n, reason: from toString */
    public static final /* data */ class PriceDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PrimaryUIButton1 primaryUIButton;

        public PriceDisclaimer(@NotNull List<String> content, PrimaryUIButton1 primaryUIButton1) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.content = content;
            this.primaryUIButton = primaryUIButton1;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m184289a() {
            return this.content;
        }

        /* renamed from: b, reason: from getter */
        public final PrimaryUIButton1 getPrimaryUIButton() {
            return this.primaryUIButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceDisclaimer)) {
                return false;
            }
            PriceDisclaimer priceDisclaimer = (PriceDisclaimer) other;
            return Intrinsics.m123810e(this.content, priceDisclaimer.content) && Intrinsics.m123810e(this.primaryUIButton, priceDisclaimer.primaryUIButton);
        }

        public int hashCode() {
            int iHashCode = this.content.hashCode() * 31;
            PrimaryUIButton1 primaryUIButton1 = this.primaryUIButton;
            return iHashCode + (primaryUIButton1 == null ? 0 : primaryUIButton1.hashCode());
        }

        @NotNull
        public String toString() {
            return "PriceDisclaimer(content=" + this.content + ", primaryUIButton=" + this.primaryUIButton + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Loy/v8$o;", "", "", "value", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$o, reason: from toString */
    public static final /* data */ class PriceMessaging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public PriceMessaging(@NotNull String value) {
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
            return (other instanceof PriceMessaging) && Intrinsics.m123810e(this.value, ((PriceMessaging) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceMessaging(value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v8$p;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$p, reason: from toString */
    public static final /* data */ class PriceMessagingV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public PriceMessagingV2(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof PriceMessagingV2)) {
                return false;
            }
            PriceMessagingV2 priceMessagingV2 = (PriceMessagingV2) other;
            return Intrinsics.m123810e(this.__typename, priceMessagingV2.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, priceMessagingV2.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceMessagingV2(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b!\u0010 R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u001d\u0010 R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b\"\u0010 R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'¨\u0006("}, m122960d2 = {"Loy/v8$q;", "", "", "Loy/v8$e;", "displayMessagesV2", "Loy/v8$l;", "optionsV2", "Loy/v8$p;", "priceMessagingV2", "Loy/v8$d;", "displayMessages", "Loy/v8$k;", UrlParamsAndKeys.optionsParam, "Loy/v8$o;", "priceMessaging", "Loy/v8$t;", "reassuranceMessage", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Loy/v8$t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", "g", "Loy/v8$t;", "()Loy/v8$t;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$q, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<DisplayMessagesV2> displayMessagesV2;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<OptionsV2> optionsV2;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<PriceMessagingV2> priceMessagingV2;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<DisplayMessage> displayMessages;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<Option> options;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final List<PriceMessaging> priceMessaging;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final ReassuranceMessage reassuranceMessage;

        public PriceSummary(List<DisplayMessagesV2> list, List<OptionsV2> list2, List<PriceMessagingV2> list3, List<DisplayMessage> list4, List<Option> list5, List<PriceMessaging> list6, ReassuranceMessage reassuranceMessage) {
            this.displayMessagesV2 = list;
            this.optionsV2 = list2;
            this.priceMessagingV2 = list3;
            this.displayMessages = list4;
            this.options = list5;
            this.priceMessaging = list6;
            this.reassuranceMessage = reassuranceMessage;
        }

        /* renamed from: a */
        public final List<DisplayMessage> m184294a() {
            return this.displayMessages;
        }

        /* renamed from: b */
        public final List<DisplayMessagesV2> m184295b() {
            return this.displayMessagesV2;
        }

        /* renamed from: c */
        public final List<Option> m184296c() {
            return this.options;
        }

        /* renamed from: d */
        public final List<OptionsV2> m184297d() {
            return this.optionsV2;
        }

        /* renamed from: e */
        public final List<PriceMessaging> m184298e() {
            return this.priceMessaging;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.displayMessagesV2, priceSummary.displayMessagesV2) && Intrinsics.m123810e(this.optionsV2, priceSummary.optionsV2) && Intrinsics.m123810e(this.priceMessagingV2, priceSummary.priceMessagingV2) && Intrinsics.m123810e(this.displayMessages, priceSummary.displayMessages) && Intrinsics.m123810e(this.options, priceSummary.options) && Intrinsics.m123810e(this.priceMessaging, priceSummary.priceMessaging) && Intrinsics.m123810e(this.reassuranceMessage, priceSummary.reassuranceMessage);
        }

        /* renamed from: f */
        public final List<PriceMessagingV2> m184299f() {
            return this.priceMessagingV2;
        }

        /* renamed from: g, reason: from getter */
        public final ReassuranceMessage getReassuranceMessage() {
            return this.reassuranceMessage;
        }

        public int hashCode() {
            List<DisplayMessagesV2> list = this.displayMessagesV2;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<OptionsV2> list2 = this.optionsV2;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<PriceMessagingV2> list3 = this.priceMessagingV2;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<DisplayMessage> list4 = this.displayMessages;
            int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
            List<Option> list5 = this.options;
            int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
            List<PriceMessaging> list6 = this.priceMessaging;
            int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
            ReassuranceMessage reassuranceMessage = this.reassuranceMessage;
            return iHashCode6 + (reassuranceMessage != null ? reassuranceMessage.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PriceSummary(displayMessagesV2=" + this.displayMessagesV2 + ", optionsV2=" + this.optionsV2 + ", priceMessagingV2=" + this.priceMessagingV2 + ", displayMessages=" + this.displayMessages + ", options=" + this.options + ", priceMessaging=" + this.priceMessaging + ", reassuranceMessage=" + this.reassuranceMessage + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Loy/v8$r;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "primary", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$r, reason: from toString */
    public static final /* data */ class PrimaryUIButton1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String primary;

        public PrimaryUIButton1(String str, String str2) {
            this.accessibility = str;
            this.primary = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryUIButton1)) {
                return false;
            }
            PrimaryUIButton1 primaryUIButton1 = (PrimaryUIButton1) other;
            return Intrinsics.m123810e(this.accessibility, primaryUIButton1.accessibility) && Intrinsics.m123810e(this.primary, primaryUIButton1.primary);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.primary;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PrimaryUIButton1(accessibility=" + this.accessibility + ", primary=" + this.primary + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Loy/v8$s;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "primary", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$s, reason: from toString */
    public static final /* data */ class PrimaryUIButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String primary;

        public PrimaryUIButton(String str, String str2) {
            this.accessibility = str;
            this.primary = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryUIButton)) {
                return false;
            }
            PrimaryUIButton primaryUIButton = (PrimaryUIButton) other;
            return Intrinsics.m123810e(this.accessibility, primaryUIButton.accessibility) && Intrinsics.m123810e(this.primary, primaryUIButton.primary);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.primary;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PrimaryUIButton(accessibility=" + this.accessibility + ", primary=" + this.primary + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v8$t;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$t, reason: from toString */
    public static final /* data */ class ReassuranceMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public ReassuranceMessage(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof ReassuranceMessage)) {
                return false;
            }
            ReassuranceMessage reassuranceMessage = (ReassuranceMessage) other;
            return Intrinsics.m123810e(this.__typename, reassuranceMessage.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, reassuranceMessage.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReassuranceMessage(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/v8$u;", "", "", "__typename", "Lge/r7;", "egdsStandardBadge", "<init>", "(Ljava/lang/String;Lge/r7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/r7;", "()Lge/r7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$u, reason: from toString */
    public static final /* data */ class StandardBadge1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardBadge egdsStandardBadge;

        public StandardBadge1(@NotNull String __typename, @NotNull EgdsStandardBadge egdsStandardBadge) {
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
            if (!(other instanceof StandardBadge1)) {
                return false;
            }
            StandardBadge1 standardBadge1 = (StandardBadge1) other;
            return Intrinsics.m123810e(this.__typename, standardBadge1.__typename) && Intrinsics.m123810e(this.egdsStandardBadge, standardBadge1.egdsStandardBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandardBadge1(__typename=" + this.__typename + ", egdsStandardBadge=" + this.egdsStandardBadge + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Loy/v8$v;", "", "Loy/v8$u;", "standardBadge", "<init>", "(Loy/v8$u;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/v8$u;", "()Loy/v8$u;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$v, reason: from toString */
    public static final /* data */ class StandardBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final StandardBadge1 standardBadge;

        public StandardBadge(@NotNull StandardBadge1 standardBadge) {
            Intrinsics.checkNotNullParameter(standardBadge, "standardBadge");
            this.standardBadge = standardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final StandardBadge1 getStandardBadge() {
            return this.standardBadge;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StandardBadge) && Intrinsics.m123810e(this.standardBadge, ((StandardBadge) other).standardBadge);
        }

        public int hashCode() {
            return this.standardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandardBadge(standardBadge=" + this.standardBadge + ")";
        }
    }

    /* compiled from: LodgingPriceSection.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Loy/v8$w;", "", "", "formatted", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFormatted$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.v8$w, reason: from toString */
    public static final /* data */ class StrikeOut {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String formatted;

        public StrikeOut(@NotNull String formatted) {
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            this.formatted = formatted;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StrikeOut) && Intrinsics.m123810e(this.formatted, ((StrikeOut) other).formatted);
        }

        public int hashCode() {
            return this.formatted.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrikeOut(formatted=" + this.formatted + ")";
        }
    }

    public LodgingPriceSection(Badge badge, StandardBadge standardBadge, PriceSummary priceSummary) {
        this.badge = badge;
        this.standardBadge = standardBadge;
        this.priceSummary = priceSummary;
    }

    /* renamed from: a, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final PriceSummary getPriceSummary() {
        return this.priceSummary;
    }

    /* renamed from: c, reason: from getter */
    public final StandardBadge getStandardBadge() {
        return this.standardBadge;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPriceSection)) {
            return false;
        }
        LodgingPriceSection lodgingPriceSection = (LodgingPriceSection) other;
        return Intrinsics.m123810e(this.badge, lodgingPriceSection.badge) && Intrinsics.m123810e(this.standardBadge, lodgingPriceSection.standardBadge) && Intrinsics.m123810e(this.priceSummary, lodgingPriceSection.priceSummary);
    }

    public int hashCode() {
        Badge badge = this.badge;
        int iHashCode = (badge == null ? 0 : badge.hashCode()) * 31;
        StandardBadge standardBadge = this.standardBadge;
        int iHashCode2 = (iHashCode + (standardBadge == null ? 0 : standardBadge.hashCode())) * 31;
        PriceSummary priceSummary = this.priceSummary;
        return iHashCode2 + (priceSummary != null ? priceSummary.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingPriceSection(badge=" + this.badge + ", standardBadge=" + this.standardBadge + ", priceSummary=" + this.priceSummary + ")";
    }
}
