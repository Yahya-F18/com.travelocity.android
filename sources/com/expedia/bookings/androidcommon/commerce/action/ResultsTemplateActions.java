package com.expedia.bookings.androidcommon.commerce.action;

import com.expedia.bookings.androidcommon.commerce.action.analytics.Analytics;
import com.expedia.flights.shared.FlightsConstants;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p43.EnumC59477f;

/* compiled from: ResultsTemplateActions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\t\nB\u001b\b\u0004\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "", "analytics", "", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Click;", "<init>", "(Ljava/util/Set;)V", "getAnalytics", "()Ljava/util/Set;", "FlightsStepIndicatorItemAction", "PackagesStepIndicatorItemAction", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$FlightsStepIndicatorItemAction;", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class ResultsTemplateActions {
    public static final int $stable = 8;
    private final Set<Analytics.Click> analytics;

    /* compiled from: ResultsTemplateActions.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$FlightsStepIndicatorItemAction;", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", FlightsConstants.LEG_NUMBER, "", "stepIndicatorJCID", "", "analytics", "", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Click;", "<init>", "(ILjava/lang/String;Ljava/util/Set;)V", "getLegNumber", "()I", "getStepIndicatorJCID", "()Ljava/lang/String;", "getAnalytics", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FlightsStepIndicatorItemAction extends ResultsTemplateActions {
        public static final int $stable = 8;

        @NotNull
        private final Set<Analytics.Click> analytics;
        private final int legNumber;

        @NotNull
        private final String stepIndicatorJCID;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlightsStepIndicatorItemAction(int i14, @NotNull String stepIndicatorJCID, @NotNull Set<Analytics.Click> analytics) {
            super(analytics, null);
            Intrinsics.checkNotNullParameter(stepIndicatorJCID, "stepIndicatorJCID");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.legNumber = i14;
            this.stepIndicatorJCID = stepIndicatorJCID;
            this.analytics = analytics;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FlightsStepIndicatorItemAction copy$default(FlightsStepIndicatorItemAction flightsStepIndicatorItemAction, int i14, String str, Set set, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = flightsStepIndicatorItemAction.legNumber;
            }
            if ((i15 & 2) != 0) {
                str = flightsStepIndicatorItemAction.stepIndicatorJCID;
            }
            if ((i15 & 4) != 0) {
                set = flightsStepIndicatorItemAction.analytics;
            }
            return flightsStepIndicatorItemAction.copy(i14, str, set);
        }

        /* renamed from: component1, reason: from getter */
        public final int getLegNumber() {
            return this.legNumber;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getStepIndicatorJCID() {
            return this.stepIndicatorJCID;
        }

        @NotNull
        public final Set<Analytics.Click> component3() {
            return this.analytics;
        }

        @NotNull
        public final FlightsStepIndicatorItemAction copy(int legNumber, @NotNull String stepIndicatorJCID, @NotNull Set<Analytics.Click> analytics) {
            Intrinsics.checkNotNullParameter(stepIndicatorJCID, "stepIndicatorJCID");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            return new FlightsStepIndicatorItemAction(legNumber, stepIndicatorJCID, analytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsStepIndicatorItemAction)) {
                return false;
            }
            FlightsStepIndicatorItemAction flightsStepIndicatorItemAction = (FlightsStepIndicatorItemAction) other;
            return this.legNumber == flightsStepIndicatorItemAction.legNumber && Intrinsics.m123810e(this.stepIndicatorJCID, flightsStepIndicatorItemAction.stepIndicatorJCID) && Intrinsics.m123810e(this.analytics, flightsStepIndicatorItemAction.analytics);
        }

        @Override // com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions
        @NotNull
        public Set<Analytics.Click> getAnalytics() {
            return this.analytics;
        }

        public final int getLegNumber() {
            return this.legNumber;
        }

        @NotNull
        public final String getStepIndicatorJCID() {
            return this.stepIndicatorJCID;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.legNumber) * 31) + this.stepIndicatorJCID.hashCode()) * 31) + this.analytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsStepIndicatorItemAction(legNumber=" + this.legNumber + ", stepIndicatorJCID=" + this.stepIndicatorJCID + ", analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: ResultsTemplateActions.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JX\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0012R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010)R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0016R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0018¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions;", "", FlightsConstants.LEG_NUMBER, "", "stepIndicatorJCID", "sessionId", "priceToken", "Lp43/f;", "stepScreen", "", "Lcom/expedia/bookings/androidcommon/commerce/action/analytics/Analytics$Click;", "analytics", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp43/f;Ljava/util/Set;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lp43/f;", "component6", "()Ljava/util/Set;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp43/f;Ljava/util/Set;)Lcom/expedia/bookings/androidcommon/commerce/action/ResultsTemplateActions$PackagesStepIndicatorItemAction;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getLegNumber", "Ljava/lang/String;", "getStepIndicatorJCID", "getSessionId", "getPriceToken", "setPriceToken", "(Ljava/lang/String;)V", "Lp43/f;", "getStepScreen", "Ljava/util/Set;", "getAnalytics", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PackagesStepIndicatorItemAction extends ResultsTemplateActions {
        public static final int $stable = 8;

        @NotNull
        private final Set<Analytics.Click> analytics;
        private final int legNumber;
        private String priceToken;
        private final String sessionId;
        private final String stepIndicatorJCID;

        @NotNull
        private final EnumC59477f stepScreen;

        public /* synthetic */ PackagesStepIndicatorItemAction(int i14, String str, String str2, String str3, EnumC59477f enumC59477f, Set set, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, str, str2, (i15 & 8) != 0 ? null : str3, enumC59477f, set);
        }

        public static /* synthetic */ PackagesStepIndicatorItemAction copy$default(PackagesStepIndicatorItemAction packagesStepIndicatorItemAction, int i14, String str, String str2, String str3, EnumC59477f enumC59477f, Set set, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = packagesStepIndicatorItemAction.legNumber;
            }
            if ((i15 & 2) != 0) {
                str = packagesStepIndicatorItemAction.stepIndicatorJCID;
            }
            if ((i15 & 4) != 0) {
                str2 = packagesStepIndicatorItemAction.sessionId;
            }
            if ((i15 & 8) != 0) {
                str3 = packagesStepIndicatorItemAction.priceToken;
            }
            if ((i15 & 16) != 0) {
                enumC59477f = packagesStepIndicatorItemAction.stepScreen;
            }
            if ((i15 & 32) != 0) {
                set = packagesStepIndicatorItemAction.analytics;
            }
            EnumC59477f enumC59477f2 = enumC59477f;
            Set set2 = set;
            return packagesStepIndicatorItemAction.copy(i14, str, str2, str3, enumC59477f2, set2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getLegNumber() {
            return this.legNumber;
        }

        /* renamed from: component2, reason: from getter */
        public final String getStepIndicatorJCID() {
            return this.stepIndicatorJCID;
        }

        /* renamed from: component3, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* renamed from: component4, reason: from getter */
        public final String getPriceToken() {
            return this.priceToken;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final EnumC59477f getStepScreen() {
            return this.stepScreen;
        }

        @NotNull
        public final Set<Analytics.Click> component6() {
            return this.analytics;
        }

        @NotNull
        public final PackagesStepIndicatorItemAction copy(int legNumber, String stepIndicatorJCID, String sessionId, String priceToken, @NotNull EnumC59477f stepScreen, @NotNull Set<Analytics.Click> analytics) {
            Intrinsics.checkNotNullParameter(stepScreen, "stepScreen");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            return new PackagesStepIndicatorItemAction(legNumber, stepIndicatorJCID, sessionId, priceToken, stepScreen, analytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackagesStepIndicatorItemAction)) {
                return false;
            }
            PackagesStepIndicatorItemAction packagesStepIndicatorItemAction = (PackagesStepIndicatorItemAction) other;
            return this.legNumber == packagesStepIndicatorItemAction.legNumber && Intrinsics.m123810e(this.stepIndicatorJCID, packagesStepIndicatorItemAction.stepIndicatorJCID) && Intrinsics.m123810e(this.sessionId, packagesStepIndicatorItemAction.sessionId) && Intrinsics.m123810e(this.priceToken, packagesStepIndicatorItemAction.priceToken) && this.stepScreen == packagesStepIndicatorItemAction.stepScreen && Intrinsics.m123810e(this.analytics, packagesStepIndicatorItemAction.analytics);
        }

        @Override // com.expedia.bookings.androidcommon.commerce.action.ResultsTemplateActions
        @NotNull
        public Set<Analytics.Click> getAnalytics() {
            return this.analytics;
        }

        public final int getLegNumber() {
            return this.legNumber;
        }

        public final String getPriceToken() {
            return this.priceToken;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getStepIndicatorJCID() {
            return this.stepIndicatorJCID;
        }

        @NotNull
        public final EnumC59477f getStepScreen() {
            return this.stepScreen;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.legNumber) * 31;
            String str = this.stepIndicatorJCID;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.sessionId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.priceToken;
            return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.stepScreen.hashCode()) * 31) + this.analytics.hashCode();
        }

        public final void setPriceToken(String str) {
            this.priceToken = str;
        }

        @NotNull
        public String toString() {
            return "PackagesStepIndicatorItemAction(legNumber=" + this.legNumber + ", stepIndicatorJCID=" + this.stepIndicatorJCID + ", sessionId=" + this.sessionId + ", priceToken=" + this.priceToken + ", stepScreen=" + this.stepScreen + ", analytics=" + this.analytics + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackagesStepIndicatorItemAction(int i14, String str, String str2, String str3, @NotNull EnumC59477f stepScreen, @NotNull Set<Analytics.Click> analytics) {
            super(analytics, null);
            Intrinsics.checkNotNullParameter(stepScreen, "stepScreen");
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.legNumber = i14;
            this.stepIndicatorJCID = str;
            this.sessionId = str2;
            this.priceToken = str3;
            this.stepScreen = stepScreen;
            this.analytics = analytics;
        }
    }

    public /* synthetic */ ResultsTemplateActions(Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(set);
    }

    public Set<Analytics.Click> getAnalytics() {
        return this.analytics;
    }

    private ResultsTemplateActions(Set<Analytics.Click> set) {
        this.analytics = set;
    }

    public /* synthetic */ ResultsTemplateActions(Set set, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : set, null);
    }
}
