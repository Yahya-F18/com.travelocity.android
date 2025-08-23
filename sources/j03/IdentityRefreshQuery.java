package j03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.google.android.gms.common.Scopes;
import java.io.IOException;
import k03.C38590j;
import k03.C38594n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import o03.TravelerLoyaltyMembershipInfo;
import o03.TravelerProfile;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import w03.C78663d;
import x03.C81313j3;
import x03.ContextInput;
import x03.EnumC81318k3;

/* compiled from: IdentityRefreshQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005#&'()B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006*"}, m122960d2 = {"Lj03/d;", "Lma/y0;", "Lj03/d$b;", "Lx03/i;", "context", "<init>", "(Lx03/i;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx03/i;", "()Lx03/i;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: j03.d, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentityRefreshQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: IdentityRefreshQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lj03/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m107322a() {
            return "query identityRefresh($context: ContextInput!) { identityRefresh(context: $context) { action profile { __typename ...travelerProfile } loyaltyMembershipInfo { __typename ...travelerLoyaltyMembershipInfo } } }  fragment travelerProfile on Profile { tuid expUserId firstName middleName lastName emailAddress }  fragment tierMaintenanceAndProgressCriteria on TierMaintenanceAndProgressCriteria { __typename hotelNights tierName }  fragment travelerLoyaltyAmount on LoyaltyAmount { __typename amount currencyCode formattedPrice }  fragment travelerLoyaltyMembershipInfo on LoyaltyMembershipInfo { bookingCurrency currentLoyaltyTierCredits { __typename ...tierMaintenanceAndProgressCriteria } enrolledInRewardsDate isAllowedToShopWithPoints loyaltyMembershipActive loyaltyMonetaryValue { __typename ...travelerLoyaltyAmount } loyaltyPointsAvailable loyaltyPointsPending membershipTierName tierProgressionCredit { __typename ...tierMaintenanceAndProgressCriteria } isUserOneKey }";
        }

        public Companion() {
        }
    }

    /* compiled from: IdentityRefreshQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lj03/d$b;", "Lma/y0$a;", "Lj03/d$c;", "identityRefresh", "<init>", "(Lj03/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lj03/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lj03/d$c;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.d$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityRefresh identityRefresh;

        public Data(IdentityRefresh identityRefresh) {
            this.identityRefresh = identityRefresh;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityRefresh getIdentityRefresh() {
            return this.identityRefresh;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.identityRefresh, ((Data) other).identityRefresh);
        }

        public int hashCode() {
            IdentityRefresh identityRefresh = this.identityRefresh;
            if (identityRefresh == null) {
                return 0;
            }
            return identityRefresh.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(identityRefresh=" + this.identityRefresh + ")";
        }
    }

    /* compiled from: IdentityRefreshQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lj03/d$c;", "", "Lx03/k3;", "action", "Lj03/d$e;", Scopes.PROFILE, "Lj03/d$d;", "loyaltyMembershipInfo", "<init>", "(Lx03/k3;Lj03/d$e;Lj03/d$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx03/k3;", "()Lx03/k3;", "b", "Lj03/d$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lj03/d$e;", "Lj03/d$d;", "()Lj03/d$d;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.d$c, reason: from toString */
    public static final /* data */ class IdentityRefresh {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC81318k3 action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Profile profile;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LoyaltyMembershipInfo loyaltyMembershipInfo;

        public IdentityRefresh(@NotNull EnumC81318k3 action, Profile profile, LoyaltyMembershipInfo loyaltyMembershipInfo) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            this.profile = profile;
            this.loyaltyMembershipInfo = loyaltyMembershipInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC81318k3 getAction() {
            return this.action;
        }

        /* renamed from: b, reason: from getter */
        public final LoyaltyMembershipInfo getLoyaltyMembershipInfo() {
            return this.loyaltyMembershipInfo;
        }

        /* renamed from: c, reason: from getter */
        public final Profile getProfile() {
            return this.profile;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdentityRefresh)) {
                return false;
            }
            IdentityRefresh identityRefresh = (IdentityRefresh) other;
            return this.action == identityRefresh.action && Intrinsics.m123810e(this.profile, identityRefresh.profile) && Intrinsics.m123810e(this.loyaltyMembershipInfo, identityRefresh.loyaltyMembershipInfo);
        }

        public int hashCode() {
            int iHashCode = this.action.hashCode() * 31;
            Profile profile = this.profile;
            int iHashCode2 = (iHashCode + (profile == null ? 0 : profile.hashCode())) * 31;
            LoyaltyMembershipInfo loyaltyMembershipInfo = this.loyaltyMembershipInfo;
            return iHashCode2 + (loyaltyMembershipInfo != null ? loyaltyMembershipInfo.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "IdentityRefresh(action=" + this.action + ", profile=" + this.profile + ", loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ")";
        }
    }

    /* compiled from: IdentityRefreshQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj03/d$d;", "", "", "__typename", "Lo03/ia;", "travelerLoyaltyMembershipInfo", "<init>", "(Ljava/lang/String;Lo03/ia;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/ia;", "()Lo03/ia;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.d$d, reason: from toString */
    public static final /* data */ class LoyaltyMembershipInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerLoyaltyMembershipInfo travelerLoyaltyMembershipInfo;

        public LoyaltyMembershipInfo(@NotNull String __typename, @NotNull TravelerLoyaltyMembershipInfo travelerLoyaltyMembershipInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travelerLoyaltyMembershipInfo, "travelerLoyaltyMembershipInfo");
            this.__typename = __typename;
            this.travelerLoyaltyMembershipInfo = travelerLoyaltyMembershipInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerLoyaltyMembershipInfo getTravelerLoyaltyMembershipInfo() {
            return this.travelerLoyaltyMembershipInfo;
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
            if (!(other instanceof LoyaltyMembershipInfo)) {
                return false;
            }
            LoyaltyMembershipInfo loyaltyMembershipInfo = (LoyaltyMembershipInfo) other;
            return Intrinsics.m123810e(this.__typename, loyaltyMembershipInfo.__typename) && Intrinsics.m123810e(this.travelerLoyaltyMembershipInfo, loyaltyMembershipInfo.travelerLoyaltyMembershipInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travelerLoyaltyMembershipInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyMembershipInfo(__typename=" + this.__typename + ", travelerLoyaltyMembershipInfo=" + this.travelerLoyaltyMembershipInfo + ")";
        }
    }

    /* compiled from: IdentityRefreshQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lj03/d$e;", "", "", "__typename", "Lo03/na;", "travelerProfile", "<init>", "(Ljava/lang/String;Lo03/na;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/na;", "()Lo03/na;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: j03.d$e, reason: from toString */
    public static final /* data */ class Profile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerProfile travelerProfile;

        public Profile(@NotNull String __typename, @NotNull TravelerProfile travelerProfile) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travelerProfile, "travelerProfile");
            this.__typename = __typename;
            this.travelerProfile = travelerProfile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerProfile getTravelerProfile() {
            return this.travelerProfile;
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
            if (!(other instanceof Profile)) {
                return false;
            }
            Profile profile = (Profile) other;
            return Intrinsics.m123810e(this.__typename, profile.__typename) && Intrinsics.m123810e(this.travelerProfile, profile.travelerProfile);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travelerProfile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Profile(__typename=" + this.__typename + ", travelerProfile=" + this.travelerProfile + ")";
        }
    }

    public IdentityRefreshQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C38590j.f149234a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m107322a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof IdentityRefreshQuery) && Intrinsics.m123810e(this.context, ((IdentityRefreshQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4062ef873321f72eb4c98e6a9e0f871bea9db25b8816d13d7fefe5b3b86019ab";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "identityRefresh";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", C81313j3.INSTANCE.m257135a()).m146486e(C78663d.f322321a.m247016a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C38594n.f149242a.m115457a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "IdentityRefreshQuery(context=" + this.context + ")";
    }
}
