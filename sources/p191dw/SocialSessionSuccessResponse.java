package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.qh2;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;

/* compiled from: SocialSessionSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001b\u001f(B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Ldw/k9;", "Lma/m0;", "Ldw/k9$b;", "loyaltyMembershipInfo", "", "nonce", "Lmd0/qh2;", "onboardingAction", "Ldw/k9$c;", Scopes.PROFILE, "", "Ldw/k9$a;", "analytics", "<init>", "(Ldw/k9$b;Ljava/lang/String;Lmd0/qh2;Ldw/k9$c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldw/k9$b;", "b", "()Ldw/k9$b;", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lmd0/qh2;", "()Lmd0/qh2;", "g", "Ldw/k9$c;", "()Ldw/k9$c;", "h", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.k9, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SocialSessionSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final LoyaltyMembershipInfo loyaltyMembershipInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String nonce;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final qh2 onboardingAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Profile profile;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* compiled from: SocialSessionSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k9$a;", "", "", "__typename", "Ldw/q;", "clickStreamAnalytics", "<init>", "(Ljava/lang/String;Ldw/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldw/q;", "()Ldw/q;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k9$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickStreamAnalytics clickStreamAnalytics;

        public Analytic(@NotNull String __typename, @NotNull ClickStreamAnalytics clickStreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickStreamAnalytics, "clickStreamAnalytics");
            this.__typename = __typename;
            this.clickStreamAnalytics = clickStreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickStreamAnalytics getClickStreamAnalytics() {
            return this.clickStreamAnalytics;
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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.clickStreamAnalytics, analytic.clickStreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clickStreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ")";
        }
    }

    /* compiled from: SocialSessionSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k9$b;", "", "", "__typename", "Lfw/x3;", "identityLoyaltyMembershipInfo", "<init>", "(Ljava/lang/String;Lfw/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x3;", "()Lfw/x3;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k9$b, reason: from toString */
    public static final /* data */ class LoyaltyMembershipInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo;

        public LoyaltyMembershipInfo(@NotNull String __typename, @NotNull IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityLoyaltyMembershipInfo, "identityLoyaltyMembershipInfo");
            this.__typename = __typename;
            this.identityLoyaltyMembershipInfo = identityLoyaltyMembershipInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityLoyaltyMembershipInfo getIdentityLoyaltyMembershipInfo() {
            return this.identityLoyaltyMembershipInfo;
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
            return Intrinsics.m123810e(this.__typename, loyaltyMembershipInfo.__typename) && Intrinsics.m123810e(this.identityLoyaltyMembershipInfo, loyaltyMembershipInfo.identityLoyaltyMembershipInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityLoyaltyMembershipInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyMembershipInfo(__typename=" + this.__typename + ", identityLoyaltyMembershipInfo=" + this.identityLoyaltyMembershipInfo + ")";
        }
    }

    /* compiled from: SocialSessionSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k9$c;", "", "", "__typename", "Lfw/u4;", "identityProfile", "<init>", "(Ljava/lang/String;Lfw/u4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/u4;", "()Lfw/u4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k9$c, reason: from toString */
    public static final /* data */ class Profile {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityProfile identityProfile;

        public Profile(@NotNull String __typename, @NotNull IdentityProfile identityProfile) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityProfile, "identityProfile");
            this.__typename = __typename;
            this.identityProfile = identityProfile;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityProfile getIdentityProfile() {
            return this.identityProfile;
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
            return Intrinsics.m123810e(this.__typename, profile.__typename) && Intrinsics.m123810e(this.identityProfile, profile.identityProfile);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityProfile.hashCode();
        }

        @NotNull
        public String toString() {
            return "Profile(__typename=" + this.__typename + ", identityProfile=" + this.identityProfile + ")";
        }
    }

    public SocialSessionSuccessResponse(LoyaltyMembershipInfo loyaltyMembershipInfo, String str, qh2 qh2Var, Profile profile, List<Analytic> list) {
        this.loyaltyMembershipInfo = loyaltyMembershipInfo;
        this.nonce = str;
        this.onboardingAction = qh2Var;
        this.profile = profile;
        this.analytics = list;
    }

    /* renamed from: a */
    public final List<Analytic> m68744a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final LoyaltyMembershipInfo getLoyaltyMembershipInfo() {
        return this.loyaltyMembershipInfo;
    }

    /* renamed from: c, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* renamed from: d, reason: from getter */
    public final qh2 getOnboardingAction() {
        return this.onboardingAction;
    }

    /* renamed from: e, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialSessionSuccessResponse)) {
            return false;
        }
        SocialSessionSuccessResponse socialSessionSuccessResponse = (SocialSessionSuccessResponse) other;
        return Intrinsics.m123810e(this.loyaltyMembershipInfo, socialSessionSuccessResponse.loyaltyMembershipInfo) && Intrinsics.m123810e(this.nonce, socialSessionSuccessResponse.nonce) && this.onboardingAction == socialSessionSuccessResponse.onboardingAction && Intrinsics.m123810e(this.profile, socialSessionSuccessResponse.profile) && Intrinsics.m123810e(this.analytics, socialSessionSuccessResponse.analytics);
    }

    public int hashCode() {
        LoyaltyMembershipInfo loyaltyMembershipInfo = this.loyaltyMembershipInfo;
        int iHashCode = (loyaltyMembershipInfo == null ? 0 : loyaltyMembershipInfo.hashCode()) * 31;
        String str = this.nonce;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        qh2 qh2Var = this.onboardingAction;
        int iHashCode3 = (iHashCode2 + (qh2Var == null ? 0 : qh2Var.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode4 = (iHashCode3 + (profile == null ? 0 : profile.hashCode())) * 31;
        List<Analytic> list = this.analytics;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SocialSessionSuccessResponse(loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ", nonce=" + this.nonce + ", onboardingAction=" + this.onboardingAction + ", profile=" + this.profile + ", analytics=" + this.analytics + ")";
    }
}
