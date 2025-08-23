package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import com.google.android.gms.common.Scopes;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC47821fm;
import md0.d73;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;

/* compiled from: UserDetailsAndConsentSubmitSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001:\u0004%,)#B\u0095\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b#\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b'\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b.\u0010\u001bR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b/\u0010\u001bR\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b2\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b4\u0010\u001bR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b5\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b6\u00101R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b*\u0010<R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b3\u0010?¨\u0006@"}, m122960d2 = {"Ldw/u9;", "Lma/m0;", "Lmd0/fm;", "authStepIdentifier", "", "authStepVariant", "", "Ldw/u9$a;", "backButtonATOWidgets", "cmsToken", "", "emailMarketingConsent", "migrationContext", "migrationStepIdentifier", "Ldw/u9$c;", "outcomeAnalytics", "redirectURL", "Lmd0/d73;", ULScreensKt.SCENARIO, "success", "Ldw/u9$b;", "loyaltyMembershipInfo", "Ldw/u9$d;", Scopes.PROFILE, "<init>", "(Lmd0/fm;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lmd0/d73;Ljava/lang/Boolean;Ldw/u9$b;Ldw/u9$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/fm;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/fm;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "h", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "i", "j", "k", "l", "m", "Lmd0/d73;", "()Lmd0/d73;", "n", "o", "Ldw/u9$b;", "()Ldw/u9$b;", "p", "Ldw/u9$d;", "()Ldw/u9$d;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.u9, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UserDetailsAndConsentSubmitSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC47821fm authStepIdentifier;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String authStepVariant;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<BackButtonATOWidget> backButtonATOWidgets;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String cmsToken;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Boolean emailMarketingConsent;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String migrationContext;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String migrationStepIdentifier;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<OutcomeAnalytic> outcomeAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String redirectURL;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final d73 scenario;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Boolean success;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final LoyaltyMembershipInfo loyaltyMembershipInfo;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final Profile profile;

    /* compiled from: UserDetailsAndConsentSubmitSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/u9$a;", "", "", "__typename", "Lfw/s0;", "identityAccountTakeOverWidgetAction", "<init>", "(Ljava/lang/String;Lfw/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/s0;", "()Lfw/s0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.u9$a, reason: from toString */
    public static final /* data */ class BackButtonATOWidget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction;

        public BackButtonATOWidget(@NotNull String __typename, @NotNull IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityAccountTakeOverWidgetAction, "identityAccountTakeOverWidgetAction");
            this.__typename = __typename;
            this.identityAccountTakeOverWidgetAction = identityAccountTakeOverWidgetAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAccountTakeOverWidgetAction getIdentityAccountTakeOverWidgetAction() {
            return this.identityAccountTakeOverWidgetAction;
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
            if (!(other instanceof BackButtonATOWidget)) {
                return false;
            }
            BackButtonATOWidget backButtonATOWidget = (BackButtonATOWidget) other;
            return Intrinsics.m123810e(this.__typename, backButtonATOWidget.__typename) && Intrinsics.m123810e(this.identityAccountTakeOverWidgetAction, backButtonATOWidget.identityAccountTakeOverWidgetAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAccountTakeOverWidgetAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackButtonATOWidget(__typename=" + this.__typename + ", identityAccountTakeOverWidgetAction=" + this.identityAccountTakeOverWidgetAction + ")";
        }
    }

    /* compiled from: UserDetailsAndConsentSubmitSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/u9$b;", "", "", "__typename", "Lfw/x3;", "identityLoyaltyMembershipInfo", "<init>", "(Ljava/lang/String;Lfw/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x3;", "()Lfw/x3;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.u9$b, reason: from toString */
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

    /* compiled from: UserDetailsAndConsentSubmitSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/u9$c;", "", "", "__typename", "Lfw/u0;", "identityAnalyticsOutcomeEvent", "<init>", "(Ljava/lang/String;Lfw/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/u0;", "()Lfw/u0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.u9$c, reason: from toString */
    public static final /* data */ class OutcomeAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent;

        public OutcomeAnalytic(@NotNull String __typename, @NotNull IdentityAnalyticsOutcomeEvent identityAnalyticsOutcomeEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityAnalyticsOutcomeEvent, "identityAnalyticsOutcomeEvent");
            this.__typename = __typename;
            this.identityAnalyticsOutcomeEvent = identityAnalyticsOutcomeEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityAnalyticsOutcomeEvent getIdentityAnalyticsOutcomeEvent() {
            return this.identityAnalyticsOutcomeEvent;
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
            if (!(other instanceof OutcomeAnalytic)) {
                return false;
            }
            OutcomeAnalytic outcomeAnalytic = (OutcomeAnalytic) other;
            return Intrinsics.m123810e(this.__typename, outcomeAnalytic.__typename) && Intrinsics.m123810e(this.identityAnalyticsOutcomeEvent, outcomeAnalytic.identityAnalyticsOutcomeEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAnalyticsOutcomeEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "OutcomeAnalytic(__typename=" + this.__typename + ", identityAnalyticsOutcomeEvent=" + this.identityAnalyticsOutcomeEvent + ")";
        }
    }

    /* compiled from: UserDetailsAndConsentSubmitSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/u9$d;", "", "", "__typename", "Lfw/u4;", "identityProfile", "<init>", "(Ljava/lang/String;Lfw/u4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/u4;", "()Lfw/u4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.u9$d, reason: from toString */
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

    public UserDetailsAndConsentSubmitSuccessResponse(EnumC47821fm enumC47821fm, String str, List<BackButtonATOWidget> list, String str2, Boolean bool, String str3, String str4, List<OutcomeAnalytic> list2, String str5, d73 d73Var, Boolean bool2, LoyaltyMembershipInfo loyaltyMembershipInfo, Profile profile) {
        this.authStepIdentifier = enumC47821fm;
        this.authStepVariant = str;
        this.backButtonATOWidgets = list;
        this.cmsToken = str2;
        this.emailMarketingConsent = bool;
        this.migrationContext = str3;
        this.migrationStepIdentifier = str4;
        this.outcomeAnalytics = list2;
        this.redirectURL = str5;
        this.scenario = d73Var;
        this.success = bool2;
        this.loyaltyMembershipInfo = loyaltyMembershipInfo;
        this.profile = profile;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC47821fm getAuthStepIdentifier() {
        return this.authStepIdentifier;
    }

    /* renamed from: b, reason: from getter */
    public final String getAuthStepVariant() {
        return this.authStepVariant;
    }

    /* renamed from: c */
    public final List<BackButtonATOWidget> m69138c() {
        return this.backButtonATOWidgets;
    }

    /* renamed from: d, reason: from getter */
    public final String getCmsToken() {
        return this.cmsToken;
    }

    /* renamed from: e, reason: from getter */
    public final Boolean getEmailMarketingConsent() {
        return this.emailMarketingConsent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserDetailsAndConsentSubmitSuccessResponse)) {
            return false;
        }
        UserDetailsAndConsentSubmitSuccessResponse userDetailsAndConsentSubmitSuccessResponse = (UserDetailsAndConsentSubmitSuccessResponse) other;
        return this.authStepIdentifier == userDetailsAndConsentSubmitSuccessResponse.authStepIdentifier && Intrinsics.m123810e(this.authStepVariant, userDetailsAndConsentSubmitSuccessResponse.authStepVariant) && Intrinsics.m123810e(this.backButtonATOWidgets, userDetailsAndConsentSubmitSuccessResponse.backButtonATOWidgets) && Intrinsics.m123810e(this.cmsToken, userDetailsAndConsentSubmitSuccessResponse.cmsToken) && Intrinsics.m123810e(this.emailMarketingConsent, userDetailsAndConsentSubmitSuccessResponse.emailMarketingConsent) && Intrinsics.m123810e(this.migrationContext, userDetailsAndConsentSubmitSuccessResponse.migrationContext) && Intrinsics.m123810e(this.migrationStepIdentifier, userDetailsAndConsentSubmitSuccessResponse.migrationStepIdentifier) && Intrinsics.m123810e(this.outcomeAnalytics, userDetailsAndConsentSubmitSuccessResponse.outcomeAnalytics) && Intrinsics.m123810e(this.redirectURL, userDetailsAndConsentSubmitSuccessResponse.redirectURL) && this.scenario == userDetailsAndConsentSubmitSuccessResponse.scenario && Intrinsics.m123810e(this.success, userDetailsAndConsentSubmitSuccessResponse.success) && Intrinsics.m123810e(this.loyaltyMembershipInfo, userDetailsAndConsentSubmitSuccessResponse.loyaltyMembershipInfo) && Intrinsics.m123810e(this.profile, userDetailsAndConsentSubmitSuccessResponse.profile);
    }

    /* renamed from: f, reason: from getter */
    public final LoyaltyMembershipInfo getLoyaltyMembershipInfo() {
        return this.loyaltyMembershipInfo;
    }

    /* renamed from: g, reason: from getter */
    public final String getMigrationContext() {
        return this.migrationContext;
    }

    /* renamed from: h, reason: from getter */
    public final String getMigrationStepIdentifier() {
        return this.migrationStepIdentifier;
    }

    public int hashCode() {
        EnumC47821fm enumC47821fm = this.authStepIdentifier;
        int iHashCode = (enumC47821fm == null ? 0 : enumC47821fm.hashCode()) * 31;
        String str = this.authStepVariant;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<BackButtonATOWidget> list = this.backButtonATOWidgets;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.cmsToken;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.emailMarketingConsent;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.migrationContext;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.migrationStepIdentifier;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<OutcomeAnalytic> list2 = this.outcomeAnalytics;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str5 = this.redirectURL;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        d73 d73Var = this.scenario;
        int iHashCode10 = (iHashCode9 + (d73Var == null ? 0 : d73Var.hashCode())) * 31;
        Boolean bool2 = this.success;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LoyaltyMembershipInfo loyaltyMembershipInfo = this.loyaltyMembershipInfo;
        int iHashCode12 = (iHashCode11 + (loyaltyMembershipInfo == null ? 0 : loyaltyMembershipInfo.hashCode())) * 31;
        Profile profile = this.profile;
        return iHashCode12 + (profile != null ? profile.hashCode() : 0);
    }

    /* renamed from: i */
    public final List<OutcomeAnalytic> m69144i() {
        return this.outcomeAnalytics;
    }

    /* renamed from: j, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* renamed from: k, reason: from getter */
    public final String getRedirectURL() {
        return this.redirectURL;
    }

    /* renamed from: l, reason: from getter */
    public final d73 getScenario() {
        return this.scenario;
    }

    /* renamed from: m, reason: from getter */
    public final Boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public String toString() {
        return "UserDetailsAndConsentSubmitSuccessResponse(authStepIdentifier=" + this.authStepIdentifier + ", authStepVariant=" + this.authStepVariant + ", backButtonATOWidgets=" + this.backButtonATOWidgets + ", cmsToken=" + this.cmsToken + ", emailMarketingConsent=" + this.emailMarketingConsent + ", migrationContext=" + this.migrationContext + ", migrationStepIdentifier=" + this.migrationStepIdentifier + ", outcomeAnalytics=" + this.outcomeAnalytics + ", redirectURL=" + this.redirectURL + ", scenario=" + this.scenario + ", success=" + this.success + ", loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ", profile=" + this.profile + ")";
    }
}
