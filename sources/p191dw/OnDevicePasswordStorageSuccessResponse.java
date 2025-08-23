package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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

/* compiled from: OnDevicePasswordStorageSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0005!$\u001b\u001f-BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"¨\u0006."}, m122960d2 = {"Ldw/k8;", "Lma/m0;", "", "success", "", "Ldw/k8$a;", "backButtonAtoWidgets", "Ldw/k8$b;", "loyaltyMembershipInfo", "Ldw/k8$d;", Scopes.PROFILE, "Ldw/k8$e;", "redirectionContext", "Ldw/k8$c;", "outcomeAnalytics", "<init>", "(ZLjava/util/List;Ldw/k8$b;Ldw/k8$d;Ldw/k8$e;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PhoneLaunchActivity.TAG, "()Z", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Ldw/k8$b;", "b", "()Ldw/k8$b;", "g", "Ldw/k8$d;", "()Ldw/k8$d;", "h", "Ldw/k8$e;", "()Ldw/k8$e;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.k8, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class OnDevicePasswordStorageSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean success;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<BackButtonAtoWidget> backButtonAtoWidgets;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LoyaltyMembershipInfo loyaltyMembershipInfo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Profile profile;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final RedirectionContext redirectionContext;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<OutcomeAnalytic> outcomeAnalytics;

    /* compiled from: OnDevicePasswordStorageSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k8$a;", "", "", "__typename", "Lfw/s0;", "identityAccountTakeOverWidgetAction", "<init>", "(Ljava/lang/String;Lfw/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/s0;", "()Lfw/s0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k8$a, reason: from toString */
    public static final /* data */ class BackButtonAtoWidget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction;

        public BackButtonAtoWidget(@NotNull String __typename, @NotNull IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction) {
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
            if (!(other instanceof BackButtonAtoWidget)) {
                return false;
            }
            BackButtonAtoWidget backButtonAtoWidget = (BackButtonAtoWidget) other;
            return Intrinsics.m123810e(this.__typename, backButtonAtoWidget.__typename) && Intrinsics.m123810e(this.identityAccountTakeOverWidgetAction, backButtonAtoWidget.identityAccountTakeOverWidgetAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAccountTakeOverWidgetAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "BackButtonAtoWidget(__typename=" + this.__typename + ", identityAccountTakeOverWidgetAction=" + this.identityAccountTakeOverWidgetAction + ")";
        }
    }

    /* compiled from: OnDevicePasswordStorageSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k8$b;", "", "", "__typename", "Lfw/x3;", "identityLoyaltyMembershipInfo", "<init>", "(Ljava/lang/String;Lfw/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/x3;", "()Lfw/x3;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k8$b, reason: from toString */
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

    /* compiled from: OnDevicePasswordStorageSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k8$c;", "", "", "__typename", "Lfw/u0;", "identityAnalyticsOutcomeEvent", "<init>", "(Ljava/lang/String;Lfw/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/u0;", "()Lfw/u0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k8$c, reason: from toString */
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

    /* compiled from: OnDevicePasswordStorageSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/k8$d;", "", "", "__typename", "Lfw/u4;", "identityProfile", "<init>", "(Ljava/lang/String;Lfw/u4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/u4;", "()Lfw/u4;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k8$d, reason: from toString */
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

    /* compiled from: OnDevicePasswordStorageSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001b\u0010\f¨\u0006\u001d"}, m122960d2 = {"Ldw/k8$e;", "", "Lmd0/d73;", "flowScenario", "Lmd0/fm;", "authStepIdentifier", "", "authStepVariant", "cmsToken", "<init>", "(Lmd0/d73;Lmd0/fm;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/d73;", "d", "()Lmd0/d73;", "b", "Lmd0/fm;", "()Lmd0/fm;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.k8$e, reason: from toString */
    public static final /* data */ class RedirectionContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final d73 flowScenario;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EnumC47821fm authStepIdentifier;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String authStepVariant;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String cmsToken;

        public RedirectionContext(d73 d73Var, EnumC47821fm enumC47821fm, String str, String str2) {
            this.flowScenario = d73Var;
            this.authStepIdentifier = enumC47821fm;
            this.authStepVariant = str;
            this.cmsToken = str2;
        }

        /* renamed from: a, reason: from getter */
        public final EnumC47821fm getAuthStepIdentifier() {
            return this.authStepIdentifier;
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

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RedirectionContext)) {
                return false;
            }
            RedirectionContext redirectionContext = (RedirectionContext) other;
            return this.flowScenario == redirectionContext.flowScenario && this.authStepIdentifier == redirectionContext.authStepIdentifier && Intrinsics.m123810e(this.authStepVariant, redirectionContext.authStepVariant) && Intrinsics.m123810e(this.cmsToken, redirectionContext.cmsToken);
        }

        public int hashCode() {
            d73 d73Var = this.flowScenario;
            int iHashCode = (d73Var == null ? 0 : d73Var.hashCode()) * 31;
            EnumC47821fm enumC47821fm = this.authStepIdentifier;
            int iHashCode2 = (iHashCode + (enumC47821fm == null ? 0 : enumC47821fm.hashCode())) * 31;
            String str = this.authStepVariant;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.cmsToken;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RedirectionContext(flowScenario=" + this.flowScenario + ", authStepIdentifier=" + this.authStepIdentifier + ", authStepVariant=" + this.authStepVariant + ", cmsToken=" + this.cmsToken + ")";
        }
    }

    public OnDevicePasswordStorageSuccessResponse(boolean z14, List<BackButtonAtoWidget> list, LoyaltyMembershipInfo loyaltyMembershipInfo, Profile profile, RedirectionContext redirectionContext, List<OutcomeAnalytic> list2) {
        this.success = z14;
        this.backButtonAtoWidgets = list;
        this.loyaltyMembershipInfo = loyaltyMembershipInfo;
        this.profile = profile;
        this.redirectionContext = redirectionContext;
        this.outcomeAnalytics = list2;
    }

    /* renamed from: a */
    public final List<BackButtonAtoWidget> m68726a() {
        return this.backButtonAtoWidgets;
    }

    /* renamed from: b, reason: from getter */
    public final LoyaltyMembershipInfo getLoyaltyMembershipInfo() {
        return this.loyaltyMembershipInfo;
    }

    /* renamed from: c */
    public final List<OutcomeAnalytic> m68728c() {
        return this.outcomeAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* renamed from: e, reason: from getter */
    public final RedirectionContext getRedirectionContext() {
        return this.redirectionContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnDevicePasswordStorageSuccessResponse)) {
            return false;
        }
        OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse = (OnDevicePasswordStorageSuccessResponse) other;
        return this.success == onDevicePasswordStorageSuccessResponse.success && Intrinsics.m123810e(this.backButtonAtoWidgets, onDevicePasswordStorageSuccessResponse.backButtonAtoWidgets) && Intrinsics.m123810e(this.loyaltyMembershipInfo, onDevicePasswordStorageSuccessResponse.loyaltyMembershipInfo) && Intrinsics.m123810e(this.profile, onDevicePasswordStorageSuccessResponse.profile) && Intrinsics.m123810e(this.redirectionContext, onDevicePasswordStorageSuccessResponse.redirectionContext) && Intrinsics.m123810e(this.outcomeAnalytics, onDevicePasswordStorageSuccessResponse.outcomeAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        List<BackButtonAtoWidget> list = this.backButtonAtoWidgets;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        LoyaltyMembershipInfo loyaltyMembershipInfo = this.loyaltyMembershipInfo;
        int iHashCode3 = (iHashCode2 + (loyaltyMembershipInfo == null ? 0 : loyaltyMembershipInfo.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode4 = (iHashCode3 + (profile == null ? 0 : profile.hashCode())) * 31;
        RedirectionContext redirectionContext = this.redirectionContext;
        int iHashCode5 = (iHashCode4 + (redirectionContext == null ? 0 : redirectionContext.hashCode())) * 31;
        List<OutcomeAnalytic> list2 = this.outcomeAnalytics;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OnDevicePasswordStorageSuccessResponse(success=" + this.success + ", backButtonAtoWidgets=" + this.backButtonAtoWidgets + ", loyaltyMembershipInfo=" + this.loyaltyMembershipInfo + ", profile=" + this.profile + ", redirectionContext=" + this.redirectionContext + ", outcomeAnalytics=" + this.outcomeAnalytics + ")";
    }
}
