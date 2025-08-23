package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.an3;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;
import p497oy.PropertyPriceOption;
import p587rx.PriceDisplayMessageWithTrigger;
import p813zj.Money;

/* compiled from: PropertyPriceOnPropertyOffers.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001:\u00075'+3-\"%B}\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010*\u001a\u0004\b'\u0010(R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b.\u0010*\u001a\u0004\b-\u0010\u0019R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010/\u0012\u0004\b2\u0010*\u001a\u0004\b0\u00101R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b3\u0010$R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b4\u0010,\u001a\u0004\b5\u0010\u0019R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b9\u0010*\u001a\u0004\b4\u00108R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b6\u0010<R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u0010#\u001a\u0004\b%\u0010$R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b+\u0010@¨\u0006A"}, m122960d2 = {"Lsy/wm;", "Lma/m0;", "", "Lsy/wm$c;", UrlParamsAndKeys.optionsParam, "Lsy/wm$b;", "lead", "", "roomNightMessage", "Lsy/wm$f;", "strikeOut", "Lsy/wm$a;", "displayMessages", "multiItemPriceToken", "Lmd0/an3;", "strikeOutType", "Lsy/wm$g;", "total", "Lsy/wm$d;", "priceMessaging", "Lsy/wm$e;", "reassuranceMessage", "<init>", "(Ljava/util/List;Lsy/wm$b;Ljava/lang/String;Lsy/wm$f;Ljava/util/List;Ljava/lang/String;Lmd0/an3;Lsy/wm$g;Ljava/util/List;Lsy/wm$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "Lsy/wm$b;", "b", "()Lsy/wm$b;", "getLead$annotations", "()V", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "getRoomNightMessage$annotations", "Lsy/wm$f;", "h", "()Lsy/wm$f;", "getStrikeOut$annotations", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "Lmd0/an3;", "()Lmd0/an3;", "getStrikeOutType$annotations", "k", "Lsy/wm$g;", "()Lsy/wm$g;", "l", "m", "Lsy/wm$e;", "()Lsy/wm$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.wm, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyPriceOnPropertyOffers implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Option> options;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Lead lead;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String roomNightMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final StrikeOut strikeOut;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<DisplayMessage> displayMessages;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String multiItemPriceToken;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final an3 strikeOutType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Total total;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<PriceMessaging> priceMessaging;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ReassuranceMessage reassuranceMessage;

    /* compiled from: PropertyPriceOnPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/wm$a;", "", "", "__typename", "Lrx/ka;", "priceDisplayMessageWithTrigger", "<init>", "(Ljava/lang/String;Lrx/ka;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/ka;", "()Lrx/ka;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.wm$a, reason: from toString */
    public static final /* data */ class DisplayMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceDisplayMessageWithTrigger priceDisplayMessageWithTrigger;

        public DisplayMessage(@NotNull String __typename, @NotNull PriceDisplayMessageWithTrigger priceDisplayMessageWithTrigger) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceDisplayMessageWithTrigger, "priceDisplayMessageWithTrigger");
            this.__typename = __typename;
            this.priceDisplayMessageWithTrigger = priceDisplayMessageWithTrigger;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceDisplayMessageWithTrigger getPriceDisplayMessageWithTrigger() {
            return this.priceDisplayMessageWithTrigger;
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
            if (!(other instanceof DisplayMessage)) {
                return false;
            }
            DisplayMessage displayMessage = (DisplayMessage) other;
            return Intrinsics.m123810e(this.__typename, displayMessage.__typename) && Intrinsics.m123810e(this.priceDisplayMessageWithTrigger, displayMessage.priceDisplayMessageWithTrigger);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceDisplayMessageWithTrigger.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayMessage(__typename=" + this.__typename + ", priceDisplayMessageWithTrigger=" + this.priceDisplayMessageWithTrigger + ")";
        }
    }

    /* compiled from: PropertyPriceOnPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/wm$b;", "", "", "__typename", "Lzj/m3;", "money", "<init>", "(Ljava/lang/String;Lzj/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/m3;", "()Lzj/m3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.wm$b, reason: from toString */
    public static final /* data */ class Lead {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Money money;

        public Lead(@NotNull String __typename, @NotNull Money money) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(money, "money");
            this.__typename = __typename;
            this.money = money;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Money getMoney() {
            return this.money;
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
            if (!(other instanceof Lead)) {
                return false;
            }
            Lead lead = (Lead) other;
            return Intrinsics.m123810e(this.__typename, lead.__typename) && Intrinsics.m123810e(this.money, lead.money);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.money.hashCode();
        }

        @NotNull
        public String toString() {
            return "Lead(__typename=" + this.__typename + ", money=" + this.money + ")";
        }
    }

    /* compiled from: PropertyPriceOnPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/wm$c;", "", "", "__typename", "Loy/ad;", "propertyPriceOption", "<init>", "(Ljava/lang/String;Loy/ad;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/ad;", "()Loy/ad;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.wm$c, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyPriceOption propertyPriceOption;

        public Option(@NotNull String __typename, @NotNull PropertyPriceOption propertyPriceOption) {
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
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.propertyPriceOption, option.propertyPriceOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPriceOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", propertyPriceOption=" + this.propertyPriceOption + ")";
        }
    }

    /* compiled from: PropertyPriceOnPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/wm$d;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.wm$d, reason: from toString */
    public static final /* data */ class PriceMessaging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public PriceMessaging(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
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
            if (!(other instanceof PriceMessaging)) {
                return false;
            }
            PriceMessaging priceMessaging = (PriceMessaging) other;
            return Intrinsics.m123810e(this.__typename, priceMessaging.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, priceMessaging.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceMessaging(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: PropertyPriceOnPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/wm$e;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.wm$e, reason: from toString */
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

    /* compiled from: PropertyPriceOnPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/wm$f;", "", "", "__typename", "Lzj/m3;", "money", "<init>", "(Ljava/lang/String;Lzj/m3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/m3;", "()Lzj/m3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.wm$f, reason: from toString */
    public static final /* data */ class StrikeOut {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Money money;

        public StrikeOut(@NotNull String __typename, @NotNull Money money) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(money, "money");
            this.__typename = __typename;
            this.money = money;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Money getMoney() {
            return this.money;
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
            if (!(other instanceof StrikeOut)) {
                return false;
            }
            StrikeOut strikeOut = (StrikeOut) other;
            return Intrinsics.m123810e(this.__typename, strikeOut.__typename) && Intrinsics.m123810e(this.money, strikeOut.money);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.money.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrikeOut(__typename=" + this.__typename + ", money=" + this.money + ")";
        }
    }

    /* compiled from: PropertyPriceOnPropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/wm$g;", "", "", "amount", "<init>", "(D)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "()D", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.wm$g, reason: from toString */
    public static final /* data */ class Total {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final double amount;

        public Total(double d14) {
            this.amount = d14;
        }

        /* renamed from: a, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Total) && Double.compare(this.amount, ((Total) other).amount) == 0;
        }

        public int hashCode() {
            return Double.hashCode(this.amount);
        }

        @NotNull
        public String toString() {
            return "Total(amount=" + this.amount + ")";
        }
    }

    public PropertyPriceOnPropertyOffers(List<Option> list, Lead lead, String str, StrikeOut strikeOut, List<DisplayMessage> list2, String str2, an3 an3Var, Total total, List<PriceMessaging> list3, ReassuranceMessage reassuranceMessage) {
        this.options = list;
        this.lead = lead;
        this.roomNightMessage = str;
        this.strikeOut = strikeOut;
        this.displayMessages = list2;
        this.multiItemPriceToken = str2;
        this.strikeOutType = an3Var;
        this.total = total;
        this.priceMessaging = list3;
        this.reassuranceMessage = reassuranceMessage;
    }

    /* renamed from: a */
    public final List<DisplayMessage> m222375a() {
        return this.displayMessages;
    }

    /* renamed from: b, reason: from getter */
    public final Lead getLead() {
        return this.lead;
    }

    /* renamed from: c, reason: from getter */
    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    /* renamed from: d */
    public final List<Option> m222378d() {
        return this.options;
    }

    /* renamed from: e */
    public final List<PriceMessaging> m222379e() {
        return this.priceMessaging;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyPriceOnPropertyOffers)) {
            return false;
        }
        PropertyPriceOnPropertyOffers propertyPriceOnPropertyOffers = (PropertyPriceOnPropertyOffers) other;
        return Intrinsics.m123810e(this.options, propertyPriceOnPropertyOffers.options) && Intrinsics.m123810e(this.lead, propertyPriceOnPropertyOffers.lead) && Intrinsics.m123810e(this.roomNightMessage, propertyPriceOnPropertyOffers.roomNightMessage) && Intrinsics.m123810e(this.strikeOut, propertyPriceOnPropertyOffers.strikeOut) && Intrinsics.m123810e(this.displayMessages, propertyPriceOnPropertyOffers.displayMessages) && Intrinsics.m123810e(this.multiItemPriceToken, propertyPriceOnPropertyOffers.multiItemPriceToken) && this.strikeOutType == propertyPriceOnPropertyOffers.strikeOutType && Intrinsics.m123810e(this.total, propertyPriceOnPropertyOffers.total) && Intrinsics.m123810e(this.priceMessaging, propertyPriceOnPropertyOffers.priceMessaging) && Intrinsics.m123810e(this.reassuranceMessage, propertyPriceOnPropertyOffers.reassuranceMessage);
    }

    /* renamed from: f, reason: from getter */
    public final ReassuranceMessage getReassuranceMessage() {
        return this.reassuranceMessage;
    }

    /* renamed from: g, reason: from getter */
    public final String getRoomNightMessage() {
        return this.roomNightMessage;
    }

    /* renamed from: h, reason: from getter */
    public final StrikeOut getStrikeOut() {
        return this.strikeOut;
    }

    public int hashCode() {
        List<Option> list = this.options;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Lead lead = this.lead;
        int iHashCode2 = (iHashCode + (lead == null ? 0 : lead.hashCode())) * 31;
        String str = this.roomNightMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        StrikeOut strikeOut = this.strikeOut;
        int iHashCode4 = (iHashCode3 + (strikeOut == null ? 0 : strikeOut.hashCode())) * 31;
        List<DisplayMessage> list2 = this.displayMessages;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.multiItemPriceToken;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        an3 an3Var = this.strikeOutType;
        int iHashCode7 = (iHashCode6 + (an3Var == null ? 0 : an3Var.hashCode())) * 31;
        Total total = this.total;
        int iHashCode8 = (iHashCode7 + (total == null ? 0 : total.hashCode())) * 31;
        List<PriceMessaging> list3 = this.priceMessaging;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ReassuranceMessage reassuranceMessage = this.reassuranceMessage;
        return iHashCode9 + (reassuranceMessage != null ? reassuranceMessage.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final an3 getStrikeOutType() {
        return this.strikeOutType;
    }

    /* renamed from: j, reason: from getter */
    public final Total getTotal() {
        return this.total;
    }

    @NotNull
    public String toString() {
        return "PropertyPriceOnPropertyOffers(options=" + this.options + ", lead=" + this.lead + ", roomNightMessage=" + this.roomNightMessage + ", strikeOut=" + this.strikeOut + ", displayMessages=" + this.displayMessages + ", multiItemPriceToken=" + this.multiItemPriceToken + ", strikeOutType=" + this.strikeOutType + ", total=" + this.total + ", priceMessaging=" + this.priceMessaging + ", reassuranceMessage=" + this.reassuranceMessage + ")";
    }
}
