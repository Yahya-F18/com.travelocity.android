package com.expedia.creditcard.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardTrackingEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent;", "", "pageName", "", "getPageName", "()Ljava/lang/String;", "LandingViewed", "WalletSelected", "Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent$LandingViewed;", "Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent$WalletSelected;", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CreditCardTrackingEvent {

    /* compiled from: CreditCardTrackingEvent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent$LandingViewed;", "Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent;", "eventCategory", "", "pageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEventCategory", "()Ljava/lang/String;", "getPageName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LandingViewed implements CreditCardTrackingEvent {
        public static final int $stable = 0;

        @NotNull
        private final String eventCategory;

        @NotNull
        private final String pageName;

        public LandingViewed(@NotNull String eventCategory, @NotNull String pageName) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            this.eventCategory = eventCategory;
            this.pageName = pageName;
        }

        public static /* synthetic */ LandingViewed copy$default(LandingViewed landingViewed, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = landingViewed.eventCategory;
            }
            if ((i14 & 2) != 0) {
                str2 = landingViewed.pageName;
            }
            return landingViewed.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getEventCategory() {
            return this.eventCategory;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        public final LandingViewed copy(@NotNull String eventCategory, @NotNull String pageName) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            return new LandingViewed(eventCategory, pageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LandingViewed)) {
                return false;
            }
            LandingViewed landingViewed = (LandingViewed) other;
            return Intrinsics.m123810e(this.eventCategory, landingViewed.eventCategory) && Intrinsics.m123810e(this.pageName, landingViewed.pageName);
        }

        @NotNull
        public final String getEventCategory() {
            return this.eventCategory;
        }

        @Override // com.expedia.creditcard.analytics.CreditCardTrackingEvent
        @NotNull
        public String getPageName() {
            return this.pageName;
        }

        public int hashCode() {
            return (this.eventCategory.hashCode() * 31) + this.pageName.hashCode();
        }

        @NotNull
        public String toString() {
            return "LandingViewed(eventCategory=" + this.eventCategory + ", pageName=" + this.pageName + ")";
        }
    }

    /* compiled from: CreditCardTrackingEvent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent$WalletSelected;", "Lcom/expedia/creditcard/analytics/CreditCardTrackingEvent;", "componentName", "", "pageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getComponentName", "()Ljava/lang/String;", "getPageName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class WalletSelected implements CreditCardTrackingEvent {
        public static final int $stable = 0;

        @NotNull
        private final String componentName;

        @NotNull
        private final String pageName;

        public WalletSelected(@NotNull String componentName, @NotNull String pageName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            this.componentName = componentName;
            this.pageName = pageName;
        }

        public static /* synthetic */ WalletSelected copy$default(WalletSelected walletSelected, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = walletSelected.componentName;
            }
            if ((i14 & 2) != 0) {
                str2 = walletSelected.pageName;
            }
            return walletSelected.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getComponentName() {
            return this.componentName;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        public final WalletSelected copy(@NotNull String componentName, @NotNull String pageName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            return new WalletSelected(componentName, pageName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WalletSelected)) {
                return false;
            }
            WalletSelected walletSelected = (WalletSelected) other;
            return Intrinsics.m123810e(this.componentName, walletSelected.componentName) && Intrinsics.m123810e(this.pageName, walletSelected.pageName);
        }

        @NotNull
        public final String getComponentName() {
            return this.componentName;
        }

        @Override // com.expedia.creditcard.analytics.CreditCardTrackingEvent
        @NotNull
        public String getPageName() {
            return this.pageName;
        }

        public int hashCode() {
            return (this.componentName.hashCode() * 31) + this.pageName.hashCode();
        }

        @NotNull
        public String toString() {
            return "WalletSelected(componentName=" + this.componentName + ", pageName=" + this.pageName + ")";
        }
    }

    @NotNull
    String getPageName();
}
