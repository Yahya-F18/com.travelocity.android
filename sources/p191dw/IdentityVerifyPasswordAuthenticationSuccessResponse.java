package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC47821fm;
import md0.ak1;
import md0.d73;
import md0.hk1;
import md0.mk1;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;

/* compiled from: IdentityVerifyPasswordAuthenticationSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001:\u0003&@BB\u0085\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u00104\u001a\u0004\b5\u0010\u001cR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b(\u00108R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u00109\u001a\u0004\b0\u0010:R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u0010;\u001a\u0004\b6\u0010<R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b2\u0010=\u001a\u0004\b,\u0010>R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u0010\u001cR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\bB\u0010\u001cR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b$\u0010E¨\u0006F"}, m122960d2 = {"Ldw/m6;", "Lma/m0;", "", "Ldw/m6$a;", "analytics", "Ldw/m6$b;", "loyaltyMembershipInfo", "Ldw/m6$c;", Scopes.PROFILE, "", "success", "", "redirectionContext", "Lmd0/ak1;", "flowType", "Lmd0/hk1;", "loginType", "Lmd0/mk1;", "pageName", "Lmd0/fm;", "loginStepIdentifier", "authStepVariant", "cmsToken", "Lmd0/d73;", "flowScenario", "<init>", "(Ljava/util/List;Ldw/m6$b;Ldw/m6$c;Ljava/lang/Boolean;Ljava/lang/String;Lmd0/ak1;Lmd0/hk1;Lmd0/mk1;Lmd0/fm;Ljava/lang/String;Ljava/lang/String;Lmd0/d73;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ldw/m6$b;", "h", "()Ldw/m6$b;", PhoneLaunchActivity.TAG, "Ldw/m6$c;", "j", "()Ldw/m6$c;", "g", "Ljava/lang/Boolean;", "l", "()Ljava/lang/Boolean;", "Ljava/lang/String;", "k", "i", "Lmd0/ak1;", "()Lmd0/ak1;", "Lmd0/hk1;", "()Lmd0/hk1;", "Lmd0/mk1;", "()Lmd0/mk1;", "Lmd0/fm;", "()Lmd0/fm;", "m", "b", "n", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "o", "Lmd0/d73;", "()Lmd0/d73;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.m6, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityVerifyPasswordAuthenticationSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Analytic> analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LoyaltyMembershipInfo loyaltyMembershipInfo;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Profile profile;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Boolean success;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String redirectionContext;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ak1 flowType;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final hk1 loginType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final mk1 pageName;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final EnumC47821fm loginStepIdentifier;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String authStepVariant;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String cmsToken;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final d73 flowScenario;

    /* compiled from: IdentityVerifyPasswordAuthenticationSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Ldw/m6$a;", "", "", "__typename", "Lfw/t7;", "loginAnalyticsImpressionEvent", "Lfw/v7;", "loginAnalyticsInteractionEvent", "Lfw/u0;", "identityAnalyticsOutcomeEvent", "<init>", "(Ljava/lang/String;Lfw/t7;Lfw/v7;Lfw/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lfw/t7;", "()Lfw/t7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfw/v7;", "()Lfw/v7;", "Lfw/u0;", "()Lfw/u0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.m6$a, reason: from toString */
    public static final /* data */ class Analytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;

        public Analytic(@NotNull String __typename, LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent, LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent, IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.loginAnalyticsImpressionEvent = loginAnalyticsImpressionEvent;
            this.loginAnalyticsInteractionEvent = loginAnalyticsInteractionEvent;
            this.identityAnalyticsOutcomeEvent = identityAnalyticsOutcomeEvent;
        }

        /* renamed from: a, reason: from getter */
        public final IdentityAnalyticsOutcomeEvent getIdentityAnalyticsOutcomeEvent() {
            return this.identityAnalyticsOutcomeEvent;
        }

        /* renamed from: b, reason: from getter */
        public final LoginAnalyticsImpressionEvent getLoginAnalyticsImpressionEvent() {
            return this.loginAnalyticsImpressionEvent;
        }

        /* renamed from: c, reason: from getter */
        public final LoginAnalyticsInteractionEvent getLoginAnalyticsInteractionEvent() {
            return this.loginAnalyticsInteractionEvent;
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
            if (!(other instanceof Analytic)) {
                return false;
            }
            Analytic analytic = (Analytic) other;
            return Intrinsics.m123810e(this.__typename, analytic.__typename) && Intrinsics.m123810e(this.loginAnalyticsImpressionEvent, analytic.loginAnalyticsImpressionEvent) && Intrinsics.m123810e(this.loginAnalyticsInteractionEvent, analytic.loginAnalyticsInteractionEvent) && Intrinsics.m123810e(this.identityAnalyticsOutcomeEvent, analytic.identityAnalyticsOutcomeEvent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent = this.loginAnalyticsImpressionEvent;
            int iHashCode2 = (iHashCode + (loginAnalyticsImpressionEvent == null ? 0 : loginAnalyticsImpressionEvent.hashCode())) * 31;
            LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent = this.loginAnalyticsInteractionEvent;
            int iHashCode3 = (iHashCode2 + (loginAnalyticsInteractionEvent == null ? 0 : loginAnalyticsInteractionEvent.hashCode())) * 31;
            IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent = this.identityAnalyticsOutcomeEvent;
            return iHashCode3 + (identityAnalyticsOutcomeEvent != null ? identityAnalyticsOutcomeEvent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Analytic(__typename=" + this.__typename + ", loginAnalyticsImpressionEvent=" + this.loginAnalyticsImpressionEvent + ", loginAnalyticsInteractionEvent=" + this.loginAnalyticsInteractionEvent + ", identityAnalyticsOutcomeEvent=" + this.identityAnalyticsOutcomeEvent + ")";
        }
    }

    /* compiled from: IdentityVerifyPasswordAuthenticationSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/m6$b;", "", "", "__typename", "Lfw/x3;", "identityLoyaltyMembershipInfo", "<init>", "(Ljava/lang/String;Lfw/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x3;", "()Lfw/x3;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.m6$b, reason: from toString */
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

    /* compiled from: IdentityVerifyPasswordAuthenticationSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/m6$c;", "", "", "__typename", "Lfw/u4;", "identityProfile", "<init>", "(Ljava/lang/String;Lfw/u4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/u4;", "()Lfw/u4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.m6$c, reason: from toString */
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

    public IdentityVerifyPasswordAuthenticationSuccessResponse(List<Analytic> list, LoyaltyMembershipInfo loyaltyMembershipInfo, Profile profile, Boolean bool, String str, ak1 ak1Var, hk1 hk1Var, mk1 mk1Var, EnumC47821fm enumC47821fm, String str2, String str3, d73 d73Var) {
        this.analytics = list;
        this.loyaltyMembershipInfo = loyaltyMembershipInfo;
        this.profile = profile;
        this.success = bool;
        this.redirectionContext = str;
        this.flowType = ak1Var;
        this.loginType = hk1Var;
        this.pageName = mk1Var;
        this.loginStepIdentifier = enumC47821fm;
        this.authStepVariant = str2;
        this.cmsToken = str3;
        this.flowScenario = d73Var;
    }

    /* renamed from: a */
    public final List<Analytic> m68802a() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getAuthStepVariant() {
        return this.authStepVariant;
    }

    /* renamed from: c, reason: from getter */
    public final String getCmsToken() {
        return this.cmsToken;
    }

    /* renamed from: d, reason: from getter */
    public final d73 getFlowScenario() {
        return this.flowScenario;
    }

    /* renamed from: e, reason: from getter */
    public final ak1 getFlowType() {
        return this.flowType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityVerifyPasswordAuthenticationSuccessResponse)) {
            return false;
        }
        IdentityVerifyPasswordAuthenticationSuccessResponse identityVerifyPasswordAuthenticationSuccessResponse = (IdentityVerifyPasswordAuthenticationSuccessResponse) other;
        return Intrinsics.m123810e(this.analytics, identityVerifyPasswordAuthenticationSuccessResponse.analytics) && Intrinsics.m123810e(this.loyaltyMembershipInfo, identityVerifyPasswordAuthenticationSuccessResponse.loyaltyMembershipInfo) && Intrinsics.m123810e(this.profile, identityVerifyPasswordAuthenticationSuccessResponse.profile) && Intrinsics.m123810e(this.success, identityVerifyPasswordAuthenticationSuccessResponse.success) && Intrinsics.m123810e(this.redirectionContext, identityVerifyPasswordAuthenticationSuccessResponse.redirectionContext) && this.flowType == identityVerifyPasswordAuthenticationSuccessResponse.flowType && this.loginType == identityVerifyPasswordAuthenticationSuccessResponse.loginType && this.pageName == identityVerifyPasswordAuthenticationSuccessResponse.pageName && this.loginStepIdentifier == identityVerifyPasswordAuthenticationSuccessResponse.loginStepIdentifier && Intrinsics.m123810e(this.authStepVariant, identityVerifyPasswordAuthenticationSuccessResponse.authStepVariant) && Intrinsics.m123810e(this.cmsToken, identityVerifyPasswordAuthenticationSuccessResponse.cmsToken) && this.flowScenario == identityVerifyPasswordAuthenticationSuccessResponse.flowScenario;
    }

    /* renamed from: f, reason: from getter */
    public final EnumC47821fm getLoginStepIdentifier() {
        return this.loginStepIdentifier;
    }

    /* renamed from: g, reason: from getter */
    public final hk1 getLoginType() {
        return this.loginType;
    }

    /* renamed from: h, reason: from getter */
    public final LoyaltyMembershipInfo getLoyaltyMembershipInfo() {
        return this.loyaltyMembershipInfo;
    }

    public int hashCode() {
        List<Analytic> list = this.analytics;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        LoyaltyMembershipInfo loyaltyMembershipInfo = this.loyaltyMembershipInfo;
        int iHashCode2 = (iHashCode + (loyaltyMembershipInfo == null ? 0 : loyaltyMembershipInfo.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode3 = (iHashCode2 + (profile == null ? 0 : profile.hashCode())) * 31;
        Boolean bool = this.success;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.redirectionContext;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        ak1 ak1Var = this.flowType;
        int iHashCode6 = (iHashCode5 + (ak1Var == null ? 0 : ak1Var.hashCode())) * 31;
        hk1 hk1Var = this.loginType;
        int iHashCode7 = (iHashCode6 + (hk1Var == null ? 0 : hk1Var.hashCode())) * 31;
        mk1 mk1Var = this.pageName;
        int iHashCode8 = (iHashCode7 + (mk1Var == null ? 0 : mk1Var.hashCode())) * 31;
        EnumC47821fm enumC47821fm = this.loginStepIdentifier;
        int iHashCode9 = (iHashCode8 + (enumC47821fm == null ? 0 : enumC47821fm.hashCode())) * 31;
        String str2 = this.authStepVariant;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cmsToken;
        int iHashCode11 = (iHashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        d73 d73Var = this.flowScenario;
        return iHashCode11 + (d73Var != null ? d73Var.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final mk1 getPageName() {
        return this.pageName;
    }

    /* renamed from: j, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* renamed from: k, reason: from getter */
    public final String getRedirectionContext() {
        return this.redirectionContext;
    }

    /* renamed from: l, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public String toString() {
        return "IdentityVerifyPasswordAuthenticationSuccessResponse(analytics=" + this.analytics + ", loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ", profile=" + this.profile + ", success=" + this.success + ", redirectionContext=" + this.redirectionContext + ", flowType=" + this.flowType + ", loginType=" + this.loginType + ", pageName=" + this.pageName + ", loginStepIdentifier=" + this.loginStepIdentifier + ", authStepVariant=" + this.authStepVariant + ", cmsToken=" + this.cmsToken + ", flowScenario=" + this.flowScenario + ")";
    }
}
