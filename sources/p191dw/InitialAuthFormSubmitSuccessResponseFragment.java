package p191dw;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC49068lm;
import md0.d73;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.IdentityAnalyticsOutcomeEvent;

/* compiled from: InitialAuthFormSubmitSuccessResponseFragment.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001b\u001fBE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b\u0019\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001d\u0010\u0010¨\u0006("}, m122960d2 = {"Ldw/g7;", "Lma/m0;", "Lmd0/lm;", "authenticationFlowVariant", "", "Ldw/g7$a;", "backButtonATOWidgets", "Lmd0/d73;", "flowScenario", "Ldw/g7$b;", "outcomeAnalytics", "", "redirectURL", "<init>", "(Lmd0/lm;Ljava/util/List;Lmd0/d73;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/lm;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/lm;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lmd0/d73;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/d73;", "g", "h", "Ljava/lang/String;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.g7, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class InitialAuthFormSubmitSuccessResponseFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC49068lm authenticationFlowVariant;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<BackButtonATOWidget> backButtonATOWidgets;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final d73 flowScenario;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<OutcomeAnalytic> outcomeAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String redirectURL;

    /* compiled from: InitialAuthFormSubmitSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/g7$a;", "", "", "__typename", "Lfw/s0;", "identityAccountTakeOverWidgetAction", "<init>", "(Ljava/lang/String;Lfw/s0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/s0;", "()Lfw/s0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.g7$a, reason: from toString */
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

    /* compiled from: InitialAuthFormSubmitSuccessResponseFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ldw/g7$b;", "", "", "__typename", "Lfw/u0;", "identityAnalyticsOutcomeEvent", "<init>", "(Ljava/lang/String;Lfw/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfw/u0;", "()Lfw/u0;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dw.g7$b, reason: from toString */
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

    public InitialAuthFormSubmitSuccessResponseFragment(EnumC49068lm enumC49068lm, List<BackButtonATOWidget> list, d73 d73Var, List<OutcomeAnalytic> list2, String str) {
        this.authenticationFlowVariant = enumC49068lm;
        this.backButtonATOWidgets = list;
        this.flowScenario = d73Var;
        this.outcomeAnalytics = list2;
        this.redirectURL = str;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC49068lm getAuthenticationFlowVariant() {
        return this.authenticationFlowVariant;
    }

    /* renamed from: b */
    public final List<BackButtonATOWidget> m68547b() {
        return this.backButtonATOWidgets;
    }

    /* renamed from: c, reason: from getter */
    public final d73 getFlowScenario() {
        return this.flowScenario;
    }

    /* renamed from: d */
    public final List<OutcomeAnalytic> m68549d() {
        return this.outcomeAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final String getRedirectURL() {
        return this.redirectURL;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitialAuthFormSubmitSuccessResponseFragment)) {
            return false;
        }
        InitialAuthFormSubmitSuccessResponseFragment initialAuthFormSubmitSuccessResponseFragment = (InitialAuthFormSubmitSuccessResponseFragment) other;
        return this.authenticationFlowVariant == initialAuthFormSubmitSuccessResponseFragment.authenticationFlowVariant && Intrinsics.m123810e(this.backButtonATOWidgets, initialAuthFormSubmitSuccessResponseFragment.backButtonATOWidgets) && this.flowScenario == initialAuthFormSubmitSuccessResponseFragment.flowScenario && Intrinsics.m123810e(this.outcomeAnalytics, initialAuthFormSubmitSuccessResponseFragment.outcomeAnalytics) && Intrinsics.m123810e(this.redirectURL, initialAuthFormSubmitSuccessResponseFragment.redirectURL);
    }

    public int hashCode() {
        EnumC49068lm enumC49068lm = this.authenticationFlowVariant;
        int iHashCode = (enumC49068lm == null ? 0 : enumC49068lm.hashCode()) * 31;
        List<BackButtonATOWidget> list = this.backButtonATOWidgets;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        d73 d73Var = this.flowScenario;
        int iHashCode3 = (iHashCode2 + (d73Var == null ? 0 : d73Var.hashCode())) * 31;
        List<OutcomeAnalytic> list2 = this.outcomeAnalytics;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.redirectURL;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InitialAuthFormSubmitSuccessResponseFragment(authenticationFlowVariant=" + this.authenticationFlowVariant + ", backButtonATOWidgets=" + this.backButtonATOWidgets + ", flowScenario=" + this.flowScenario + ", outcomeAnalytics=" + this.outcomeAnalytics + ", redirectURL=" + this.redirectURL + ")";
    }
}
