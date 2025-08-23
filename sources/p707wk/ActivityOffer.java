package p707wk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC50819u3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityOffer.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001:\b,#7=%&(*B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b&\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b(\u00100R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b*\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b.\u00105R \u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u00106\u0012\u0004\b9\u0010:\u001a\u0004\b7\u00108R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010<\u0012\u0004\b?\u0010:\u001a\u0004\b=\u0010>R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b3\u0010BR\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b#\u0010\u001eR&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bE\u0010/\u0012\u0004\bF\u0010:\u001a\u0004\b;\u00100¨\u0006G"}, m122960d2 = {"Lwk/f5;", "Lma/m0;", "", "id", "promoId", "name", "description", "Lwk/f5$a;", "activityOfferMessages", "", "Lwk/f5$d;", "features", "", "hotelPickupAvailable", "", "maxTicketSelectionAllowed", "Lwk/f5$b;", "availableTime", "Lwk/f5$c;", "badges", "Lmd0/u3;", "priceType", "count", "Lwk/f5$h;", "ticketTypes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lwk/f5$a;Ljava/util/List;ZLjava/lang/Integer;Lwk/f5$b;Lwk/f5$c;Lmd0/u3;ILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", "l", PhoneLaunchActivity.TAG, "j", "g", "Lwk/f5$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwk/f5$a;", "i", "Ljava/util/List;", "()Ljava/util/List;", "Z", "()Z", "k", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lwk/f5$b;", "b", "()Lwk/f5$b;", "getAvailableTime$annotations", "()V", "m", "Lwk/f5$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwk/f5$c;", "getBadges$annotations", "n", "Lmd0/u3;", "()Lmd0/u3;", "o", "I", "p", "getTicketTypes$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.f5, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ActivityOffer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String promoId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ActivityOfferMessages activityOfferMessages;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Feature> features;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean hotelPickupAvailable;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Integer maxTicketSelectionAllowed;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AvailableTime availableTime;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Badges badges;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC50819u3 priceType;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final int count;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TicketType> ticketTypes;

    /* compiled from: ActivityOffer.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lwk/f5$a;", "", "Lwk/f5$e;", "nonRefundable", "", "vbpMessage", "Lwk/f5$f;", "offerLikelyToSellOut", "<init>", "(Lwk/f5$e;Ljava/lang/String;Lwk/f5$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwk/f5$e;", "()Lwk/f5$e;", "getNonRefundable$annotations", "()V", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/f5$f;", "()Lwk/f5$f;", "getOfferLikelyToSellOut$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.f5$a, reason: from toString */
    public static final /* data */ class ActivityOfferMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final NonRefundable nonRefundable;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String vbpMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OfferLikelyToSellOut offerLikelyToSellOut;

        public ActivityOfferMessages(NonRefundable nonRefundable, String str, OfferLikelyToSellOut offerLikelyToSellOut) {
            this.nonRefundable = nonRefundable;
            this.vbpMessage = str;
            this.offerLikelyToSellOut = offerLikelyToSellOut;
        }

        /* renamed from: a, reason: from getter */
        public final NonRefundable getNonRefundable() {
            return this.nonRefundable;
        }

        /* renamed from: b, reason: from getter */
        public final OfferLikelyToSellOut getOfferLikelyToSellOut() {
            return this.offerLikelyToSellOut;
        }

        /* renamed from: c, reason: from getter */
        public final String getVbpMessage() {
            return this.vbpMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityOfferMessages)) {
                return false;
            }
            ActivityOfferMessages activityOfferMessages = (ActivityOfferMessages) other;
            return Intrinsics.m123810e(this.nonRefundable, activityOfferMessages.nonRefundable) && Intrinsics.m123810e(this.vbpMessage, activityOfferMessages.vbpMessage) && Intrinsics.m123810e(this.offerLikelyToSellOut, activityOfferMessages.offerLikelyToSellOut);
        }

        public int hashCode() {
            NonRefundable nonRefundable = this.nonRefundable;
            int iHashCode = (nonRefundable == null ? 0 : nonRefundable.hashCode()) * 31;
            String str = this.vbpMessage;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            OfferLikelyToSellOut offerLikelyToSellOut = this.offerLikelyToSellOut;
            return iHashCode2 + (offerLikelyToSellOut != null ? offerLikelyToSellOut.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ActivityOfferMessages(nonRefundable=" + this.nonRefundable + ", vbpMessage=" + this.vbpMessage + ", offerLikelyToSellOut=" + this.offerLikelyToSellOut + ")";
        }
    }

    /* compiled from: ActivityOffer.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lwk/f5$b;", "", "", "formatted", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFormatted$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.f5$b, reason: from toString */
    public static final /* data */ class AvailableTime {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String formatted;

        public AvailableTime(@NotNull String formatted) {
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
            return (other instanceof AvailableTime) && Intrinsics.m123810e(this.formatted, ((AvailableTime) other).formatted);
        }

        public int hashCode() {
            return this.formatted.hashCode();
        }

        @NotNull
        public String toString() {
            return "AvailableTime(formatted=" + this.formatted + ")";
        }
    }

    /* compiled from: ActivityOffer.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwk/f5$c;", "", "Lwk/f5$g;", "secondary", "<init>", "(Lwk/f5$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwk/f5$g;", "()Lwk/f5$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.f5$c, reason: from toString */
    public static final /* data */ class Badges {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Secondary secondary;

        public Badges(Secondary secondary) {
            this.secondary = secondary;
        }

        /* renamed from: a, reason: from getter */
        public final Secondary getSecondary() {
            return this.secondary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Badges) && Intrinsics.m123810e(this.secondary, ((Badges) other).secondary);
        }

        public int hashCode() {
            Secondary secondary = this.secondary;
            if (secondary == null) {
                return 0;
            }
            return secondary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badges(secondary=" + this.secondary + ")";
        }
    }

    /* compiled from: ActivityOffer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/f5$d;", "", "", "__typename", "Lwk/y1;", "activityIcon", "<init>", "(Ljava/lang/String;Lwk/y1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/y1;", "()Lwk/y1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.f5$d, reason: from toString */
    public static final /* data */ class Feature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityIcon activityIcon;

        public Feature(@NotNull String __typename, @NotNull ActivityIcon activityIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityIcon, "activityIcon");
            this.__typename = __typename;
            this.activityIcon = activityIcon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityIcon getActivityIcon() {
            return this.activityIcon;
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
            if (!(other instanceof Feature)) {
                return false;
            }
            Feature feature = (Feature) other;
            return Intrinsics.m123810e(this.__typename, feature.__typename) && Intrinsics.m123810e(this.activityIcon, feature.activityIcon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Feature(__typename=" + this.__typename + ", activityIcon=" + this.activityIcon + ")";
        }
    }

    /* compiled from: ActivityOffer.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwk/f5$e;", "", "", "title", "subTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.f5$e, reason: from toString */
    public static final /* data */ class NonRefundable {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subTitle;

        public NonRefundable(String str, String str2) {
            this.title = str;
            this.subTitle = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NonRefundable)) {
                return false;
            }
            NonRefundable nonRefundable = (NonRefundable) other;
            return Intrinsics.m123810e(this.title, nonRefundable.title) && Intrinsics.m123810e(this.subTitle, nonRefundable.subTitle);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subTitle;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NonRefundable(title=" + this.title + ", subTitle=" + this.subTitle + ")";
        }
    }

    /* compiled from: ActivityOffer.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwk/f5$f;", "", "", "formatted", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.f5$f, reason: from toString */
    public static final /* data */ class OfferLikelyToSellOut {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String formatted;

        public OfferLikelyToSellOut(String str) {
            this.formatted = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferLikelyToSellOut) && Intrinsics.m123810e(this.formatted, ((OfferLikelyToSellOut) other).formatted);
        }

        public int hashCode() {
            String str = this.formatted;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferLikelyToSellOut(formatted=" + this.formatted + ")";
        }
    }

    /* compiled from: ActivityOffer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/f5$g;", "", "", "__typename", "Lwk/v;", "activityBadge", "<init>", "(Ljava/lang/String;Lwk/v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/v;", "()Lwk/v;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.f5$g, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityBadge activityBadge;

        public Secondary(@NotNull String __typename, @NotNull ActivityBadge activityBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityBadge, "activityBadge");
            this.__typename = __typename;
            this.activityBadge = activityBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityBadge getActivityBadge() {
            return this.activityBadge;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.activityBadge, secondary.activityBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", activityBadge=" + this.activityBadge + ")";
        }
    }

    /* compiled from: ActivityOffer.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwk/f5$h;", "", "", "__typename", "Lwk/p5;", "activityOfferTicketType", "<init>", "(Ljava/lang/String;Lwk/p5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/p5;", "()Lwk/p5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wk.f5$h, reason: from toString */
    public static final /* data */ class TicketType {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityOfferTicketType activityOfferTicketType;

        public TicketType(@NotNull String __typename, @NotNull ActivityOfferTicketType activityOfferTicketType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityOfferTicketType, "activityOfferTicketType");
            this.__typename = __typename;
            this.activityOfferTicketType = activityOfferTicketType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityOfferTicketType getActivityOfferTicketType() {
            return this.activityOfferTicketType;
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
            if (!(other instanceof TicketType)) {
                return false;
            }
            TicketType ticketType = (TicketType) other;
            return Intrinsics.m123810e(this.__typename, ticketType.__typename) && Intrinsics.m123810e(this.activityOfferTicketType, ticketType.activityOfferTicketType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityOfferTicketType.hashCode();
        }

        @NotNull
        public String toString() {
            return "TicketType(__typename=" + this.__typename + ", activityOfferTicketType=" + this.activityOfferTicketType + ")";
        }
    }

    public ActivityOffer(@NotNull String id4, String str, @NotNull String name, String str2, ActivityOfferMessages activityOfferMessages, @NotNull List<Feature> features, boolean z14, Integer num, @NotNull AvailableTime availableTime, Badges badges, @NotNull EnumC50819u3 priceType, int i14, @NotNull List<TicketType> ticketTypes) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(availableTime, "availableTime");
        Intrinsics.checkNotNullParameter(priceType, "priceType");
        Intrinsics.checkNotNullParameter(ticketTypes, "ticketTypes");
        this.id = id4;
        this.promoId = str;
        this.name = name;
        this.description = str2;
        this.activityOfferMessages = activityOfferMessages;
        this.features = features;
        this.hotelPickupAvailable = z14;
        this.maxTicketSelectionAllowed = num;
        this.availableTime = availableTime;
        this.badges = badges;
        this.priceType = priceType;
        this.count = i14;
        this.ticketTypes = ticketTypes;
    }

    /* renamed from: a, reason: from getter */
    public final ActivityOfferMessages getActivityOfferMessages() {
        return this.activityOfferMessages;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AvailableTime getAvailableTime() {
        return this.availableTime;
    }

    /* renamed from: c, reason: from getter */
    public final Badges getBadges() {
        return this.badges;
    }

    /* renamed from: d, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: e, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivityOffer)) {
            return false;
        }
        ActivityOffer activityOffer = (ActivityOffer) other;
        return Intrinsics.m123810e(this.id, activityOffer.id) && Intrinsics.m123810e(this.promoId, activityOffer.promoId) && Intrinsics.m123810e(this.name, activityOffer.name) && Intrinsics.m123810e(this.description, activityOffer.description) && Intrinsics.m123810e(this.activityOfferMessages, activityOffer.activityOfferMessages) && Intrinsics.m123810e(this.features, activityOffer.features) && this.hotelPickupAvailable == activityOffer.hotelPickupAvailable && Intrinsics.m123810e(this.maxTicketSelectionAllowed, activityOffer.maxTicketSelectionAllowed) && Intrinsics.m123810e(this.availableTime, activityOffer.availableTime) && Intrinsics.m123810e(this.badges, activityOffer.badges) && this.priceType == activityOffer.priceType && this.count == activityOffer.count && Intrinsics.m123810e(this.ticketTypes, activityOffer.ticketTypes);
    }

    @NotNull
    /* renamed from: f */
    public final List<Feature> m251222f() {
        return this.features;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getHotelPickupAvailable() {
        return this.hotelPickupAvailable;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.promoId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.name.hashCode()) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ActivityOfferMessages activityOfferMessages = this.activityOfferMessages;
        int iHashCode4 = (((((iHashCode3 + (activityOfferMessages == null ? 0 : activityOfferMessages.hashCode())) * 31) + this.features.hashCode()) * 31) + Boolean.hashCode(this.hotelPickupAvailable)) * 31;
        Integer num = this.maxTicketSelectionAllowed;
        int iHashCode5 = (((iHashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.availableTime.hashCode()) * 31;
        Badges badges = this.badges;
        return ((((((iHashCode5 + (badges != null ? badges.hashCode() : 0)) * 31) + this.priceType.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + this.ticketTypes.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final Integer getMaxTicketSelectionAllowed() {
        return this.maxTicketSelectionAllowed;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final EnumC50819u3 getPriceType() {
        return this.priceType;
    }

    /* renamed from: l, reason: from getter */
    public final String getPromoId() {
        return this.promoId;
    }

    @NotNull
    /* renamed from: m */
    public final List<TicketType> m251229m() {
        return this.ticketTypes;
    }

    @NotNull
    public String toString() {
        return "ActivityOffer(id=" + this.id + ", promoId=" + this.promoId + ", name=" + this.name + ", description=" + this.description + ", activityOfferMessages=" + this.activityOfferMessages + ", features=" + this.features + ", hotelPickupAvailable=" + this.hotelPickupAvailable + ", maxTicketSelectionAllowed=" + this.maxTicketSelectionAllowed + ", availableTime=" + this.availableTime + ", badges=" + this.badges + ", priceType=" + this.priceType + ", count=" + this.count + ", ticketTypes=" + this.ticketTypes + ")";
    }
}
