package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferCategoryOverlayContentBodyCategorizedOffers.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001dB1\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lsy/db;", "Lma/m0;", "", "Lsy/db$a;", C20312i.f69494e, "", "offerIdentifiers", "Lsy/db$b;", "offerFilters", "<init>", "(Ljava/util/List;Ljava/util/List;Lsy/db$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lsy/db$b;", "b", "()Lsy/db$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.db, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class OfferCategoryOverlayContentBodyCategorizedOffers implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Message> messages;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> offerIdentifiers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OfferFilters offerFilters;

    /* compiled from: OfferCategoryOverlayContentBodyCategorizedOffers.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/db$a;", "", "", "__typename", "Lsy/ya;", "offerCategoryMessage", "<init>", "(Ljava/lang/String;Lsy/ya;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/ya;", "()Lsy/ya;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.db$a, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OfferCategoryMessage offerCategoryMessage;

        public Message(@NotNull String __typename, @NotNull OfferCategoryMessage offerCategoryMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerCategoryMessage, "offerCategoryMessage");
            this.__typename = __typename;
            this.offerCategoryMessage = offerCategoryMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OfferCategoryMessage getOfferCategoryMessage() {
            return this.offerCategoryMessage;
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
            return Intrinsics.m123810e(this.__typename, message.__typename) && Intrinsics.m123810e(this.offerCategoryMessage, message.offerCategoryMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerCategoryMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(__typename=" + this.__typename + ", offerCategoryMessage=" + this.offerCategoryMessage + ")";
        }
    }

    /* compiled from: OfferCategoryOverlayContentBodyCategorizedOffers.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/db$b;", "", "", "__typename", "Lsy/w6;", "lodgingOfferFilters", "<init>", "(Ljava/lang/String;Lsy/w6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/w6;", "()Lsy/w6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.db$b, reason: from toString */
    public static final /* data */ class OfferFilters {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferFilters lodgingOfferFilters;

        public OfferFilters(@NotNull String __typename, @NotNull LodgingOfferFilters lodgingOfferFilters) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferFilters, "lodgingOfferFilters");
            this.__typename = __typename;
            this.lodgingOfferFilters = lodgingOfferFilters;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferFilters getLodgingOfferFilters() {
            return this.lodgingOfferFilters;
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
            if (!(other instanceof OfferFilters)) {
                return false;
            }
            OfferFilters offerFilters = (OfferFilters) other;
            return Intrinsics.m123810e(this.__typename, offerFilters.__typename) && Intrinsics.m123810e(this.lodgingOfferFilters, offerFilters.lodgingOfferFilters);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferFilters.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferFilters(__typename=" + this.__typename + ", lodgingOfferFilters=" + this.lodgingOfferFilters + ")";
        }
    }

    public OfferCategoryOverlayContentBodyCategorizedOffers(List<Message> list, List<String> list2, OfferFilters offerFilters) {
        this.messages = list;
        this.offerIdentifiers = list2;
        this.offerFilters = offerFilters;
    }

    /* renamed from: a */
    public final List<Message> m219604a() {
        return this.messages;
    }

    /* renamed from: b, reason: from getter */
    public final OfferFilters getOfferFilters() {
        return this.offerFilters;
    }

    /* renamed from: c */
    public final List<String> m219606c() {
        return this.offerIdentifiers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferCategoryOverlayContentBodyCategorizedOffers)) {
            return false;
        }
        OfferCategoryOverlayContentBodyCategorizedOffers offerCategoryOverlayContentBodyCategorizedOffers = (OfferCategoryOverlayContentBodyCategorizedOffers) other;
        return Intrinsics.m123810e(this.messages, offerCategoryOverlayContentBodyCategorizedOffers.messages) && Intrinsics.m123810e(this.offerIdentifiers, offerCategoryOverlayContentBodyCategorizedOffers.offerIdentifiers) && Intrinsics.m123810e(this.offerFilters, offerCategoryOverlayContentBodyCategorizedOffers.offerFilters);
    }

    public int hashCode() {
        List<Message> list = this.messages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.offerIdentifiers;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        OfferFilters offerFilters = this.offerFilters;
        return iHashCode2 + (offerFilters != null ? offerFilters.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OfferCategoryOverlayContentBodyCategorizedOffers(messages=" + this.messages + ", offerIdentifiers=" + this.offerIdentifiers + ", offerFilters=" + this.offerFilters + ")";
    }
}
