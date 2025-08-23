package ss;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p587rx.DisplayPrice;
import p622ts.C74088b;
import p622ts.C74092f;
import qa.InterfaceC62145g;
import ws.C80815a;

/* compiled from: AbandonedCheckoutPriceDetailsQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006)$*+,&B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(¨\u0006-"}, m122960d2 = {"Lss/a;", "Lma/y0;", "Lss/a$c;", "", "abandonedCheckoutId", "Lmd0/u40;", "context", "<init>", "(Ljava/lang/String;Lmd0/u40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ss.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class AbandonedCheckoutPriceDetailsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String abandonedCheckoutId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: AbandonedCheckoutPriceDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010$¨\u0006%"}, m122960d2 = {"Lss/a$a;", "", "Lss/a$d;", "impressionTracking", "Lss/a$e;", "leadPrice", "", "", "secondaries", "urgencyMessage", "Lss/a$f;", "strikethroughPrice", "<init>", "(Lss/a$d;Lss/a$e;Ljava/util/List;Ljava/lang/String;Lss/a$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lss/a$d;", "()Lss/a$d;", "b", "Lss/a$e;", "()Lss/a$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "Ljava/lang/String;", "e", "Lss/a$f;", "()Lss/a$f;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.a$a, reason: from toString */
    public static final /* data */ class AbandonedCheckoutPriceDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ImpressionTracking impressionTracking;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LeadPrice leadPrice;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> secondaries;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String urgencyMessage;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final StrikethroughPrice strikethroughPrice;

        public AbandonedCheckoutPriceDetails(@NotNull ImpressionTracking impressionTracking, @NotNull LeadPrice leadPrice, @NotNull List<String> secondaries, @NotNull String urgencyMessage, StrikethroughPrice strikethroughPrice) {
            Intrinsics.checkNotNullParameter(impressionTracking, "impressionTracking");
            Intrinsics.checkNotNullParameter(leadPrice, "leadPrice");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(urgencyMessage, "urgencyMessage");
            this.impressionTracking = impressionTracking;
            this.leadPrice = leadPrice;
            this.secondaries = secondaries;
            this.urgencyMessage = urgencyMessage;
            this.strikethroughPrice = strikethroughPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ImpressionTracking getImpressionTracking() {
            return this.impressionTracking;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LeadPrice getLeadPrice() {
            return this.leadPrice;
        }

        @NotNull
        /* renamed from: c */
        public final List<String> m217466c() {
            return this.secondaries;
        }

        /* renamed from: d, reason: from getter */
        public final StrikethroughPrice getStrikethroughPrice() {
            return this.strikethroughPrice;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getUrgencyMessage() {
            return this.urgencyMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AbandonedCheckoutPriceDetails)) {
                return false;
            }
            AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails = (AbandonedCheckoutPriceDetails) other;
            return Intrinsics.m123810e(this.impressionTracking, abandonedCheckoutPriceDetails.impressionTracking) && Intrinsics.m123810e(this.leadPrice, abandonedCheckoutPriceDetails.leadPrice) && Intrinsics.m123810e(this.secondaries, abandonedCheckoutPriceDetails.secondaries) && Intrinsics.m123810e(this.urgencyMessage, abandonedCheckoutPriceDetails.urgencyMessage) && Intrinsics.m123810e(this.strikethroughPrice, abandonedCheckoutPriceDetails.strikethroughPrice);
        }

        public int hashCode() {
            int iHashCode = ((((((this.impressionTracking.hashCode() * 31) + this.leadPrice.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.urgencyMessage.hashCode()) * 31;
            StrikethroughPrice strikethroughPrice = this.strikethroughPrice;
            return iHashCode + (strikethroughPrice == null ? 0 : strikethroughPrice.hashCode());
        }

        @NotNull
        public String toString() {
            return "AbandonedCheckoutPriceDetails(impressionTracking=" + this.impressionTracking + ", leadPrice=" + this.leadPrice + ", secondaries=" + this.secondaries + ", urgencyMessage=" + this.urgencyMessage + ", strikethroughPrice=" + this.strikethroughPrice + ")";
        }
    }

    /* compiled from: AbandonedCheckoutPriceDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lss/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m217469a() {
            return "query AbandonedCheckoutPriceDetails($abandonedCheckoutId: String!, $context: ContextInput!) { abandonedCheckoutPriceDetails(abandonedCheckoutId: $abandonedCheckoutId, context: $context) { impressionTracking { __typename ...clientSideAnalytics } leadPrice { __typename ...displayPrice } secondaries urgencyMessage strikethroughPrice { __typename ...displayPrice } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }";
        }

        public Companion() {
        }
    }

    /* compiled from: AbandonedCheckoutPriceDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lss/a$c;", "Lma/y0$a;", "Lss/a$a;", "abandonedCheckoutPriceDetails", "<init>", "(Lss/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lss/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lss/a$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails;

        public Data(AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails) {
            this.abandonedCheckoutPriceDetails = abandonedCheckoutPriceDetails;
        }

        /* renamed from: a, reason: from getter */
        public final AbandonedCheckoutPriceDetails getAbandonedCheckoutPriceDetails() {
            return this.abandonedCheckoutPriceDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.abandonedCheckoutPriceDetails, ((Data) other).abandonedCheckoutPriceDetails);
        }

        public int hashCode() {
            AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails = this.abandonedCheckoutPriceDetails;
            if (abandonedCheckoutPriceDetails == null) {
                return 0;
            }
            return abandonedCheckoutPriceDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(abandonedCheckoutPriceDetails=" + this.abandonedCheckoutPriceDetails + ")";
        }
    }

    /* compiled from: AbandonedCheckoutPriceDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lss/a$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.a$d, reason: from toString */
    public static final /* data */ class ImpressionTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ImpressionTracking(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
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
            if (!(other instanceof ImpressionTracking)) {
                return false;
            }
            ImpressionTracking impressionTracking = (ImpressionTracking) other;
            return Intrinsics.m123810e(this.__typename, impressionTracking.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, impressionTracking.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionTracking(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: AbandonedCheckoutPriceDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lss/a$e;", "", "", "__typename", "Lrx/b8;", "displayPrice", "<init>", "(Ljava/lang/String;Lrx/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/b8;", "()Lrx/b8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.a$e, reason: from toString */
    public static final /* data */ class LeadPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DisplayPrice displayPrice;

        public LeadPrice(@NotNull String __typename, @NotNull DisplayPrice displayPrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
            this.__typename = __typename;
            this.displayPrice = displayPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DisplayPrice getDisplayPrice() {
            return this.displayPrice;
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
            if (!(other instanceof LeadPrice)) {
                return false;
            }
            LeadPrice leadPrice = (LeadPrice) other;
            return Intrinsics.m123810e(this.__typename, leadPrice.__typename) && Intrinsics.m123810e(this.displayPrice, leadPrice.displayPrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.displayPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeadPrice(__typename=" + this.__typename + ", displayPrice=" + this.displayPrice + ")";
        }
    }

    /* compiled from: AbandonedCheckoutPriceDetailsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lss/a$f;", "", "", "__typename", "Lrx/b8;", "displayPrice", "<init>", "(Ljava/lang/String;Lrx/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/b8;", "()Lrx/b8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ss.a$f, reason: from toString */
    public static final /* data */ class StrikethroughPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DisplayPrice displayPrice;

        public StrikethroughPrice(@NotNull String __typename, @NotNull DisplayPrice displayPrice) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(displayPrice, "displayPrice");
            this.__typename = __typename;
            this.displayPrice = displayPrice;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DisplayPrice getDisplayPrice() {
            return this.displayPrice;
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
            if (!(other instanceof StrikethroughPrice)) {
                return false;
            }
            StrikethroughPrice strikethroughPrice = (StrikethroughPrice) other;
            return Intrinsics.m123810e(this.__typename, strikethroughPrice.__typename) && Intrinsics.m123810e(this.displayPrice, strikethroughPrice.displayPrice);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.displayPrice.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrikethroughPrice(__typename=" + this.__typename + ", displayPrice=" + this.displayPrice + ")";
        }
    }

    public AbandonedCheckoutPriceDetailsQuery(@NotNull String abandonedCheckoutId, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(abandonedCheckoutId, "abandonedCheckoutId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.abandonedCheckoutId = abandonedCheckoutId;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAbandonedCheckoutId() {
        return this.abandonedCheckoutId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C74088b.f299378a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String document() {
        return INSTANCE.m217469a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbandonedCheckoutPriceDetailsQuery)) {
            return false;
        }
        AbandonedCheckoutPriceDetailsQuery abandonedCheckoutPriceDetailsQuery = (AbandonedCheckoutPriceDetailsQuery) other;
        return Intrinsics.m123810e(this.abandonedCheckoutId, abandonedCheckoutPriceDetailsQuery.abandonedCheckoutId) && Intrinsics.m123810e(this.context, abandonedCheckoutPriceDetailsQuery.context);
    }

    public int hashCode() {
        return (this.abandonedCheckoutId.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "a593ac76042d765c513a6b98a8df7bee7ee5ba7525415558c493034f0620fc16";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AbandonedCheckoutPriceDetails";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C80815a.f333955a.m255721a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C74092f.f299386a.m233610a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AbandonedCheckoutPriceDetailsQuery(abandonedCheckoutId=" + this.abandonedCheckoutId + ", context=" + this.context + ")";
    }
}
