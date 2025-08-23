package com.expedia.shopping.flights.search.p146vm;

import android.os.Bundle;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionLink;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchEffect.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect;", "", "BackPress", "NavigateToResultsFragment", "NavigateToPackages", "OpenDeepLink", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect$BackPress;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect$NavigateToPackages;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect$NavigateToResultsFragment;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect$OpenDeepLink;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface FlightSearchEffect {

    /* compiled from: FlightSearchEffect.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect$BackPress;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class BackPress implements FlightSearchEffect {
        public static final int $stable = 0;

        @NotNull
        public static final BackPress INSTANCE = new BackPress();

        private BackPress() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof BackPress);
        }

        public int hashCode() {
            return 640490034;
        }

        @NotNull
        public String toString() {
            return "BackPress";
        }
    }

    /* compiled from: FlightSearchEffect.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect$NavigateToPackages;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect;", "bundle", "Landroid/os/Bundle;", "<init>", "(Landroid/os/Bundle;)V", "getBundle", "()Landroid/os/Bundle;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToPackages implements FlightSearchEffect {
        public static final int $stable = 8;

        @NotNull
        private final Bundle bundle;

        public NavigateToPackages(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.bundle = bundle;
        }

        public static /* synthetic */ NavigateToPackages copy$default(NavigateToPackages navigateToPackages, Bundle bundle, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                bundle = navigateToPackages.bundle;
            }
            return navigateToPackages.copy(bundle);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Bundle getBundle() {
            return this.bundle;
        }

        @NotNull
        public final NavigateToPackages copy(@NotNull Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            return new NavigateToPackages(bundle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToPackages) && Intrinsics.m123810e(this.bundle, ((NavigateToPackages) other).bundle);
        }

        @NotNull
        public final Bundle getBundle() {
            return this.bundle;
        }

        public int hashCode() {
            return this.bundle.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToPackages(bundle=" + this.bundle + ")";
        }
    }

    /* compiled from: FlightSearchEffect.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect$NavigateToResultsFragment;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect;", "shouldNavigateToOverview", "", "<init>", "(Z)V", "getShouldNavigateToOverview", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToResultsFragment implements FlightSearchEffect {
        public static final int $stable = 0;
        private final boolean shouldNavigateToOverview;

        public NavigateToResultsFragment(boolean z14) {
            this.shouldNavigateToOverview = z14;
        }

        public static /* synthetic */ NavigateToResultsFragment copy$default(NavigateToResultsFragment navigateToResultsFragment, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = navigateToResultsFragment.shouldNavigateToOverview;
            }
            return navigateToResultsFragment.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShouldNavigateToOverview() {
            return this.shouldNavigateToOverview;
        }

        @NotNull
        public final NavigateToResultsFragment copy(boolean shouldNavigateToOverview) {
            return new NavigateToResultsFragment(shouldNavigateToOverview);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateToResultsFragment) && this.shouldNavigateToOverview == ((NavigateToResultsFragment) other).shouldNavigateToOverview;
        }

        public final boolean getShouldNavigateToOverview() {
            return this.shouldNavigateToOverview;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shouldNavigateToOverview);
        }

        @NotNull
        public String toString() {
            return "NavigateToResultsFragment(shouldNavigateToOverview=" + this.shouldNavigateToOverview + ")";
        }
    }

    /* compiled from: FlightSearchEffect.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect$OpenDeepLink;", "Lcom/expedia/shopping/flights/search/vm/FlightSearchEffect;", "deepLink", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionLink;", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionLink;)V", "getDeepLink", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionLink;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OpenDeepLink implements FlightSearchEffect {
        public static final int $stable = SuggestionLink.$stable;

        @NotNull
        private final SuggestionLink deepLink;

        public OpenDeepLink(@NotNull SuggestionLink deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            this.deepLink = deepLink;
        }

        public static /* synthetic */ OpenDeepLink copy$default(OpenDeepLink openDeepLink, SuggestionLink suggestionLink, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                suggestionLink = openDeepLink.deepLink;
            }
            return openDeepLink.copy(suggestionLink);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SuggestionLink getDeepLink() {
            return this.deepLink;
        }

        @NotNull
        public final OpenDeepLink copy(@NotNull SuggestionLink deepLink) {
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            return new OpenDeepLink(deepLink);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenDeepLink) && Intrinsics.m123810e(this.deepLink, ((OpenDeepLink) other).deepLink);
        }

        @NotNull
        public final SuggestionLink getDeepLink() {
            return this.deepLink;
        }

        public int hashCode() {
            return this.deepLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenDeepLink(deepLink=" + this.deepLink + ")";
        }
    }
}
