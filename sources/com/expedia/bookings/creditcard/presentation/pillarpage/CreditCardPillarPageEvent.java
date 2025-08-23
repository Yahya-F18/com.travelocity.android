package com.expedia.bookings.creditcard.presentation.pillarpage;

import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.pa0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardPillarPageEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageEvent;", "", "NavigateToWebViewApplication", "Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageEvent$NavigateToWebViewApplication;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface CreditCardPillarPageEvent {

    /* compiled from: CreditCardPillarPageEvent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageEvent$NavigateToWebViewApplication;", "Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageEvent;", "", CreditCardApplicationActivity.LANDING_URL, "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "<init>", "(Ljava/lang/String;Lmd0/pa0;)V", "component1", "()Ljava/lang/String;", "component2", "()Lmd0/pa0;", "copy", "(Ljava/lang/String;Lmd0/pa0;)Lcom/expedia/bookings/creditcard/presentation/pillarpage/CreditCardPillarPageEvent$NavigateToWebViewApplication;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLandingUrl", "Lmd0/pa0;", "getCreditCardType", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToWebViewApplication implements CreditCardPillarPageEvent {
        public static final int $stable = 0;

        @NotNull
        private final pa0 creditCardType;

        @NotNull
        private final String landingUrl;

        public NavigateToWebViewApplication(@NotNull String landingUrl, @NotNull pa0 creditCardType) {
            Intrinsics.checkNotNullParameter(landingUrl, "landingUrl");
            Intrinsics.checkNotNullParameter(creditCardType, "creditCardType");
            this.landingUrl = landingUrl;
            this.creditCardType = creditCardType;
        }

        public static /* synthetic */ NavigateToWebViewApplication copy$default(NavigateToWebViewApplication navigateToWebViewApplication, String str, pa0 pa0Var, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = navigateToWebViewApplication.landingUrl;
            }
            if ((i14 & 2) != 0) {
                pa0Var = navigateToWebViewApplication.creditCardType;
            }
            return navigateToWebViewApplication.copy(str, pa0Var);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getLandingUrl() {
            return this.landingUrl;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final pa0 getCreditCardType() {
            return this.creditCardType;
        }

        @NotNull
        public final NavigateToWebViewApplication copy(@NotNull String landingUrl, @NotNull pa0 creditCardType) {
            Intrinsics.checkNotNullParameter(landingUrl, "landingUrl");
            Intrinsics.checkNotNullParameter(creditCardType, "creditCardType");
            return new NavigateToWebViewApplication(landingUrl, creditCardType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToWebViewApplication)) {
                return false;
            }
            NavigateToWebViewApplication navigateToWebViewApplication = (NavigateToWebViewApplication) other;
            return Intrinsics.m123810e(this.landingUrl, navigateToWebViewApplication.landingUrl) && this.creditCardType == navigateToWebViewApplication.creditCardType;
        }

        @NotNull
        public final pa0 getCreditCardType() {
            return this.creditCardType;
        }

        @NotNull
        public final String getLandingUrl() {
            return this.landingUrl;
        }

        public int hashCode() {
            return (this.landingUrl.hashCode() * 31) + this.creditCardType.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToWebViewApplication(landingUrl=" + this.landingUrl + ", creditCardType=" + this.creditCardType + ")";
        }
    }
}
