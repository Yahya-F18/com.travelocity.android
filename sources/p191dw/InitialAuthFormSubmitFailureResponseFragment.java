package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityErrorSummaryBannerFragment;

/* compiled from: InitialAuthFormSubmitFailureResponseFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0018\u001c\u001fB1\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019¨\u0006 "}, m122960d2 = {"Ldw/z6;", "Lma/m0;", "", "Ldw/z6$a;", "accountTakeOverWidgets", "Ldw/z6$b;", "banner", "Ldw/z6$c;", "outcomeAnalytics", "<init>", "(Ljava/util/List;Ldw/z6$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ldw/z6$b;", "b", "()Ldw/z6$b;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.z6, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InitialAuthFormSubmitFailureResponseFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<AccountTakeOverWidget> accountTakeOverWidgets;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Banner banner;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<OutcomeAnalytic> outcomeAnalytics;

    /* compiled from: InitialAuthFormSubmitFailureResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/z6$a;", "", "", "__typename", "Lfw/s0;", "identityAccountTakeOverWidgetAction", "<init>", "(Ljava/lang/String;Lfw/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/s0;", "()Lfw/s0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.z6$a, reason: from toString */
    public static final /* data */ class AccountTakeOverWidget {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction;

        public AccountTakeOverWidget(@NotNull String __typename, @NotNull IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction) {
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
            if (!(other instanceof AccountTakeOverWidget)) {
                return false;
            }
            AccountTakeOverWidget accountTakeOverWidget = (AccountTakeOverWidget) other;
            return Intrinsics.m123810e(this.__typename, accountTakeOverWidget.__typename) && Intrinsics.m123810e(this.identityAccountTakeOverWidgetAction, accountTakeOverWidget.identityAccountTakeOverWidgetAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityAccountTakeOverWidgetAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "AccountTakeOverWidget(__typename=" + this.__typename + ", identityAccountTakeOverWidgetAction=" + this.identityAccountTakeOverWidgetAction + ")";
        }
    }

    /* compiled from: InitialAuthFormSubmitFailureResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/z6$b;", "", "", "__typename", "Lfw/c3;", "identityErrorSummaryBannerFragment", "<init>", "(Ljava/lang/String;Lfw/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/c3;", "()Lfw/c3;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.z6$b, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;

        public Banner(@NotNull String __typename, @NotNull IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(identityErrorSummaryBannerFragment, "identityErrorSummaryBannerFragment");
            this.__typename = __typename;
            this.identityErrorSummaryBannerFragment = identityErrorSummaryBannerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IdentityErrorSummaryBannerFragment getIdentityErrorSummaryBannerFragment() {
            return this.identityErrorSummaryBannerFragment;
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
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.__typename, banner.__typename) && Intrinsics.m123810e(this.identityErrorSummaryBannerFragment, banner.identityErrorSummaryBannerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.identityErrorSummaryBannerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(__typename=" + this.__typename + ", identityErrorSummaryBannerFragment=" + this.identityErrorSummaryBannerFragment + ")";
        }
    }

    /* compiled from: InitialAuthFormSubmitFailureResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/z6$c;", "", "", "__typename", "Lfw/u0;", "identityAnalyticsOutcomeEvent", "<init>", "(Ljava/lang/String;Lfw/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/u0;", "()Lfw/u0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.z6$c, reason: from toString */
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

    public InitialAuthFormSubmitFailureResponseFragment(List<AccountTakeOverWidget> list, Banner banner, List<OutcomeAnalytic> list2) {
        this.accountTakeOverWidgets = list;
        this.banner = banner;
        this.outcomeAnalytics = list2;
    }

    /* renamed from: a */
    public final List<AccountTakeOverWidget> m69309a() {
        return this.accountTakeOverWidgets;
    }

    /* renamed from: b, reason: from getter */
    public final Banner getBanner() {
        return this.banner;
    }

    /* renamed from: c */
    public final List<OutcomeAnalytic> m69311c() {
        return this.outcomeAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialAuthFormSubmitFailureResponseFragment)) {
            return false;
        }
        InitialAuthFormSubmitFailureResponseFragment initialAuthFormSubmitFailureResponseFragment = (InitialAuthFormSubmitFailureResponseFragment) other;
        return Intrinsics.m123810e(this.accountTakeOverWidgets, initialAuthFormSubmitFailureResponseFragment.accountTakeOverWidgets) && Intrinsics.m123810e(this.banner, initialAuthFormSubmitFailureResponseFragment.banner) && Intrinsics.m123810e(this.outcomeAnalytics, initialAuthFormSubmitFailureResponseFragment.outcomeAnalytics);
    }

    public int hashCode() {
        List<AccountTakeOverWidget> list = this.accountTakeOverWidgets;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Banner banner = this.banner;
        int iHashCode2 = (iHashCode + (banner == null ? 0 : banner.hashCode())) * 31;
        List<OutcomeAnalytic> list2 = this.outcomeAnalytics;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InitialAuthFormSubmitFailureResponseFragment(accountTakeOverWidgets=" + this.accountTakeOverWidgets + ", banner=" + this.banner + ", outcomeAnalytics=" + this.outcomeAnalytics + ")";
    }
}
