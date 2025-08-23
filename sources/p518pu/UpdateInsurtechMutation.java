package p518pu;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.OfferIdentityInput;
import md0.jt1;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p390ku.OfferIdentity;
import p552qu.C63097q;
import p552qu.C63101u;
import p623tu.C74136b;
import qa.InterfaceC62145g;
import ru.InsurtechSignal;

/* compiled from: UpdateInsurtechMutation.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005-/03*BI\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0010R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b3\u00102R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b-\u00102R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106¨\u00068"}, m122960d2 = {"Lpu/b;", "Lma/q0;", "Lpu/b$b;", "Lmd0/u40;", "context", "", "sessionId", "", "Lmd0/kg2;", "offersToAdd", "offersToRemove", "coveredOfferTokens", "targetOfferIdentity", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lmd0/kg2;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", PhoneLaunchActivity.TAG, "Lmd0/kg2;", "()Lmd0/kg2;", "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pu.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UpdateInsurtechMutation implements InterfaceC46494q0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<OfferIdentityInput> offersToAdd;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<OfferIdentityInput> offersToRemove;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<OfferIdentityInput> coveredOfferTokens;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final OfferIdentityInput targetOfferIdentity;

    /* compiled from: UpdateInsurtechMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lpu/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m190543a() {
            return "mutation UpdateInsurtech($context: ContextInput!, $sessionId: String!, $offersToAdd: [OfferIdentityInput!]!, $offersToRemove: [OfferIdentityInput!]!, $coveredOfferTokens: [OfferIdentityInput!]!, $targetOfferIdentity: OfferIdentityInput!) { updateInsurtechOffer(context: $context, updateInsurtechOfferRequest: { sessionIdentifier: $sessionId offersToAdd: $offersToAdd offersToRemove: $offersToRemove coveredOfferTokens: $coveredOfferTokens targetOfferIdentity: $targetOfferIdentity } ) { status message selectedOffers { __typename ...offerIdentity } signals { __typename ...insurtechSignal } } }  fragment offerIdentity on OfferIdentity { type value }  fragment insurtechDomainInfo on InsurtechDomainInfo { name refId }  fragment insurtechSignal on InsurtechSignal { id signal domainInfoList { __typename ...insurtechDomainInfo } }";
        }

        public Companion() {
        }
    }

    /* compiled from: UpdateInsurtechMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lpu/b$b;", "Lma/q0$a;", "Lpu/b$e;", "updateInsurtechOffer", "<init>", "(Lpu/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lpu/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpu/b$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpdateInsurtechOffer updateInsurtechOffer;

        public Data(@NotNull UpdateInsurtechOffer updateInsurtechOffer) {
            Intrinsics.checkNotNullParameter(updateInsurtechOffer, "updateInsurtechOffer");
            this.updateInsurtechOffer = updateInsurtechOffer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpdateInsurtechOffer getUpdateInsurtechOffer() {
            return this.updateInsurtechOffer;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.updateInsurtechOffer, ((Data) other).updateInsurtechOffer);
        }

        public int hashCode() {
            return this.updateInsurtechOffer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(updateInsurtechOffer=" + this.updateInsurtechOffer + ")";
        }
    }

    /* compiled from: UpdateInsurtechMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/b$c;", "", "", "__typename", "Lku/wb;", "offerIdentity", "<init>", "(Ljava/lang/String;Lku/wb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lku/wb;", "()Lku/wb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.b$c, reason: from toString */
    public static final /* data */ class SelectedOffer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OfferIdentity offerIdentity;

        public SelectedOffer(@NotNull String __typename, @NotNull OfferIdentity offerIdentity) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerIdentity, "offerIdentity");
            this.__typename = __typename;
            this.offerIdentity = offerIdentity;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OfferIdentity getOfferIdentity() {
            return this.offerIdentity;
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
            if (!(other instanceof SelectedOffer)) {
                return false;
            }
            SelectedOffer selectedOffer = (SelectedOffer) other;
            return Intrinsics.m123810e(this.__typename, selectedOffer.__typename) && Intrinsics.m123810e(this.offerIdentity, selectedOffer.offerIdentity);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerIdentity.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedOffer(__typename=" + this.__typename + ", offerIdentity=" + this.offerIdentity + ")";
        }
    }

    /* compiled from: UpdateInsurtechMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpu/b$d;", "", "", "__typename", "Lru/j;", "insurtechSignal", "<init>", "(Ljava/lang/String;Lru/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lru/j;", "()Lru/j;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.b$d, reason: from toString */
    public static final /* data */ class Signal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurtechSignal insurtechSignal;

        public Signal(@NotNull String __typename, @NotNull InsurtechSignal insurtechSignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurtechSignal, "insurtechSignal");
            this.__typename = __typename;
            this.insurtechSignal = insurtechSignal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurtechSignal getInsurtechSignal() {
            return this.insurtechSignal;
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
            if (!(other instanceof Signal)) {
                return false;
            }
            Signal signal = (Signal) other;
            return Intrinsics.m123810e(this.__typename, signal.__typename) && Intrinsics.m123810e(this.insurtechSignal, signal.insurtechSignal);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurtechSignal.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signal(__typename=" + this.__typename + ", insurtechSignal=" + this.insurtechSignal + ")";
        }
    }

    /* compiled from: UpdateInsurtechMutation.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u001e¨\u0006!"}, m122960d2 = {"Lpu/b$e;", "", "Lmd0/jt1;", "status", "", GrowthMobileProviderImpl.MESSAGE, "", "Lpu/b$c;", "selectedOffers", "Lpu/b$d;", "signals", "<init>", "(Lmd0/jt1;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/jt1;", "d", "()Lmd0/jt1;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "getSignals$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pu.b$e, reason: from toString */
    public static final /* data */ class UpdateInsurtechOffer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final jt1 status;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String message;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SelectedOffer> selectedOffers;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<Signal> signals;

        public UpdateInsurtechOffer(@NotNull jt1 status, String str, @NotNull List<SelectedOffer> selectedOffers, List<Signal> list) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(selectedOffers, "selectedOffers");
            this.status = status;
            this.message = str;
            this.selectedOffers = selectedOffers;
            this.signals = list;
        }

        /* renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* renamed from: b */
        public final List<SelectedOffer> m190550b() {
            return this.selectedOffers;
        }

        /* renamed from: c */
        public final List<Signal> m190551c() {
            return this.signals;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final jt1 getStatus() {
            return this.status;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateInsurtechOffer)) {
                return false;
            }
            UpdateInsurtechOffer updateInsurtechOffer = (UpdateInsurtechOffer) other;
            return this.status == updateInsurtechOffer.status && Intrinsics.m123810e(this.message, updateInsurtechOffer.message) && Intrinsics.m123810e(this.selectedOffers, updateInsurtechOffer.selectedOffers) && Intrinsics.m123810e(this.signals, updateInsurtechOffer.signals);
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            String str = this.message;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.selectedOffers.hashCode()) * 31;
            List<Signal> list = this.signals;
            return iHashCode2 + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UpdateInsurtechOffer(status=" + this.status + ", message=" + this.message + ", selectedOffers=" + this.selectedOffers + ", signals=" + this.signals + ")";
        }
    }

    public UpdateInsurtechMutation(@NotNull ContextInput context, @NotNull String sessionId, @NotNull List<OfferIdentityInput> offersToAdd, @NotNull List<OfferIdentityInput> offersToRemove, @NotNull List<OfferIdentityInput> coveredOfferTokens, @NotNull OfferIdentityInput targetOfferIdentity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(offersToAdd, "offersToAdd");
        Intrinsics.checkNotNullParameter(offersToRemove, "offersToRemove");
        Intrinsics.checkNotNullParameter(coveredOfferTokens, "coveredOfferTokens");
        Intrinsics.checkNotNullParameter(targetOfferIdentity, "targetOfferIdentity");
        this.context = context;
        this.sessionId = sessionId;
        this.offersToAdd = offersToAdd;
        this.offersToRemove = offersToRemove;
        this.coveredOfferTokens = coveredOfferTokens;
        this.targetOfferIdentity = targetOfferIdentity;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C63097q.f251712a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final List<OfferIdentityInput> m190538b() {
        return this.coveredOfferTokens;
    }

    @NotNull
    /* renamed from: c */
    public final List<OfferIdentityInput> m190539c() {
        return this.offersToAdd;
    }

    @NotNull
    /* renamed from: d */
    public final List<OfferIdentityInput> m190540d() {
        return this.offersToRemove;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m190543a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateInsurtechMutation)) {
            return false;
        }
        UpdateInsurtechMutation updateInsurtechMutation = (UpdateInsurtechMutation) other;
        return Intrinsics.m123810e(this.context, updateInsurtechMutation.context) && Intrinsics.m123810e(this.sessionId, updateInsurtechMutation.sessionId) && Intrinsics.m123810e(this.offersToAdd, updateInsurtechMutation.offersToAdd) && Intrinsics.m123810e(this.offersToRemove, updateInsurtechMutation.offersToRemove) && Intrinsics.m123810e(this.coveredOfferTokens, updateInsurtechMutation.coveredOfferTokens) && Intrinsics.m123810e(this.targetOfferIdentity, updateInsurtechMutation.targetOfferIdentity);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final OfferIdentityInput getTargetOfferIdentity() {
        return this.targetOfferIdentity;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.offersToAdd.hashCode()) * 31) + this.offersToRemove.hashCode()) * 31) + this.coveredOfferTokens.hashCode()) * 31) + this.targetOfferIdentity.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "469b71acd154600212bf96f6b6b2f444c118c1a2a0234b791a39dadcebeef190";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "UpdateInsurtech";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C74136b.f299619a.m233763a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C63101u.f251720a.m196364a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UpdateInsurtechMutation(context=" + this.context + ", sessionId=" + this.sessionId + ", offersToAdd=" + this.offersToAdd + ", offersToRemove=" + this.offersToRemove + ", coveredOfferTokens=" + this.coveredOfferTokens + ", targetOfferIdentity=" + this.targetOfferIdentity + ")";
    }
}
