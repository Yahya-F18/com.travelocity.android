package com.expedia.packages.psr.search.p132vm.results;

import com.expedia.packages.common.ViewEvent;
import com.p063eg.clickstream.serde.Key;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.PackageSearchCardAction;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oj2.PackagesError;
import org.jetbrains.annotations.NotNull;
import p699wb.PackageSearchResultsQuery;

/* compiled from: PackagesSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "Lcom/expedia/packages/common/ViewEvent;", "<init>", "()V", "OpenSortAndFilter", "GoToPackageSearch", "GoToNativeDetailsPage", "ResetFiltersAction", "OnUserSignInStateChange", "PSRListingLoaded", "HandleLoadingState", "HandleErrorState", "PackageCardClick", "SendAnalytics", "SendSponsoredListingsAnalytics", "SendAdaptExEvent", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$GoToNativeDetailsPage;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$GoToPackageSearch;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$HandleErrorState;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$HandleLoadingState;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$OnUserSignInStateChange;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$OpenSortAndFilter;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$PSRListingLoaded;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$PackageCardClick;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$ResetFiltersAction;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendAdaptExEvent;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendAnalytics;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendSponsoredListingsAnalytics;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackagesSearchResultsEvent implements ViewEvent {
    public static final int $stable = 0;

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$GoToNativeDetailsPage;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class GoToNativeDetailsPage extends PackagesSearchResultsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final GoToNativeDetailsPage INSTANCE = new GoToNativeDetailsPage();

        private GoToNativeDetailsPage() {
            super(null);
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$GoToPackageSearch;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class GoToPackageSearch extends PackagesSearchResultsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final GoToPackageSearch INSTANCE = new GoToPackageSearch();

        private GoToPackageSearch() {
            super(null);
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$HandleErrorState;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "Loj2/i;", "data", "", "error", "<init>", "(Loj2/i;Ljava/lang/Throwable;)V", "component1", "()Loj2/i;", "component2", "()Ljava/lang/Throwable;", "copy", "(Loj2/i;Ljava/lang/Throwable;)Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$HandleErrorState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Loj2/i;", "getData", "Ljava/lang/Throwable;", "getError", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HandleErrorState extends PackagesSearchResultsEvent {
        public static final int $stable = 0;
        private final PackagesError data;

        @NotNull
        private final Throwable error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandleErrorState(PackagesError packagesError, @NotNull Throwable error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.data = packagesError;
            this.error = error;
        }

        public static /* synthetic */ HandleErrorState copy$default(HandleErrorState handleErrorState, PackagesError packagesError, Throwable th4, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                packagesError = handleErrorState.data;
            }
            if ((i14 & 2) != 0) {
                th4 = handleErrorState.error;
            }
            return handleErrorState.copy(packagesError, th4);
        }

        /* renamed from: component1, reason: from getter */
        public final PackagesError getData() {
            return this.data;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        public final HandleErrorState copy(PackagesError data, @NotNull Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new HandleErrorState(data, error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HandleErrorState)) {
                return false;
            }
            HandleErrorState handleErrorState = (HandleErrorState) other;
            return Intrinsics.m123810e(this.data, handleErrorState.data) && Intrinsics.m123810e(this.error, handleErrorState.error);
        }

        public final PackagesError getData() {
            return this.data;
        }

        @NotNull
        public final Throwable getError() {
            return this.error;
        }

        public int hashCode() {
            PackagesError packagesError = this.data;
            return ((packagesError == null ? 0 : packagesError.hashCode()) * 31) + this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "HandleErrorState(data=" + this.data + ", error=" + this.error + ")";
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$HandleLoadingState;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "isLoading", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HandleLoadingState extends PackagesSearchResultsEvent {
        public static final int $stable = 0;
        private final boolean isLoading;

        public HandleLoadingState(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        public static /* synthetic */ HandleLoadingState copy$default(HandleLoadingState handleLoadingState, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = handleLoadingState.isLoading;
            }
            return handleLoadingState.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        @NotNull
        public final HandleLoadingState copy(boolean isLoading) {
            return new HandleLoadingState(isLoading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HandleLoadingState) && this.isLoading == ((HandleLoadingState) other).isLoading;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isLoading);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        @NotNull
        public String toString() {
            return "HandleLoadingState(isLoading=" + this.isLoading + ")";
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$OnUserSignInStateChange;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OnUserSignInStateChange extends PackagesSearchResultsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final OnUserSignInStateChange INSTANCE = new OnUserSignInStateChange();

        private OnUserSignInStateChange() {
            super(null);
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$OpenSortAndFilter;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class OpenSortAndFilter extends PackagesSearchResultsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final OpenSortAndFilter INSTANCE = new OpenSortAndFilter();

        private OpenSortAndFilter() {
            super(null);
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$PSRListingLoaded;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "Lwb/t0$e;", "data", "<init>", "(Lwb/t0$e;)V", "Lwb/t0$e;", "getData", "()Lwb/t0$e;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PSRListingLoaded extends PackagesSearchResultsEvent {
        public static final int $stable = 0;

        @NotNull
        private final PackageSearchResultsQuery.Data data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PSRListingLoaded(@NotNull PackageSearchResultsQuery.Data data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        public final PackageSearchResultsQuery.Data getData() {
            return this.data;
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$PackageCardClick;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "Lke/l;", "analytics", "Ldh1/l;", "data", "<init>", "(Lke/l;Ldh1/l;)V", "component1", "()Lke/l;", "component2", "()Ldh1/l;", "copy", "(Lke/l;Ldh1/l;)Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$PackageCardClick;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lke/l;", "getAnalytics", "Ldh1/l;", "getData", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PackageCardClick extends PackagesSearchResultsEvent {
        public static final int $stable = 0;
        private final ClientSideAnalytics analytics;

        @NotNull
        private final PackageSearchCardAction data;

        public /* synthetic */ PackageCardClick(ClientSideAnalytics clientSideAnalytics, PackageSearchCardAction packageSearchCardAction, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : clientSideAnalytics, packageSearchCardAction);
        }

        public static /* synthetic */ PackageCardClick copy$default(PackageCardClick packageCardClick, ClientSideAnalytics clientSideAnalytics, PackageSearchCardAction packageSearchCardAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                clientSideAnalytics = packageCardClick.analytics;
            }
            if ((i14 & 2) != 0) {
                packageSearchCardAction = packageCardClick.data;
            }
            return packageCardClick.copy(clientSideAnalytics, packageSearchCardAction);
        }

        /* renamed from: component1, reason: from getter */
        public final ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PackageSearchCardAction getData() {
            return this.data;
        }

        @NotNull
        public final PackageCardClick copy(ClientSideAnalytics analytics, @NotNull PackageSearchCardAction data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new PackageCardClick(analytics, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackageCardClick)) {
                return false;
            }
            PackageCardClick packageCardClick = (PackageCardClick) other;
            return Intrinsics.m123810e(this.analytics, packageCardClick.analytics) && Intrinsics.m123810e(this.data, packageCardClick.data);
        }

        public final ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final PackageSearchCardAction getData() {
            return this.data;
        }

        public int hashCode() {
            ClientSideAnalytics clientSideAnalytics = this.analytics;
            return ((clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31) + this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageCardClick(analytics=" + this.analytics + ", data=" + this.data + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageCardClick(ClientSideAnalytics clientSideAnalytics, @NotNull PackageSearchCardAction data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.analytics = clientSideAnalytics;
            this.data = data;
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$ResetFiltersAction;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ResetFiltersAction extends PackagesSearchResultsEvent {
        public static final int $stable = 0;

        @NotNull
        public static final ResetFiltersAction INSTANCE = new ResetFiltersAction();

        private ResetFiltersAction() {
            super(null);
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J%\u0010\u000b\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendAdaptExEvent;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", Key.EVENTS, "", "Lkotlin/Pair;", "", "<init>", "(Ljava/util/List;)V", "getEvents", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SendAdaptExEvent extends PackagesSearchResultsEvent {
        public static final int $stable = 0;

        @NotNull
        private final List<Pair<String, String>> events;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendAdaptExEvent(@NotNull List<Pair<String, String>> events) {
            super(null);
            Intrinsics.checkNotNullParameter(events, "events");
            this.events = events;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SendAdaptExEvent copy$default(SendAdaptExEvent sendAdaptExEvent, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = sendAdaptExEvent.events;
            }
            return sendAdaptExEvent.copy(list);
        }

        @NotNull
        public final List<Pair<String, String>> component1() {
            return this.events;
        }

        @NotNull
        public final SendAdaptExEvent copy(@NotNull List<Pair<String, String>> events) {
            Intrinsics.checkNotNullParameter(events, "events");
            return new SendAdaptExEvent(events);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendAdaptExEvent) && Intrinsics.m123810e(this.events, ((SendAdaptExEvent) other).events);
        }

        @NotNull
        public final List<Pair<String, String>> getEvents() {
            return this.events;
        }

        public int hashCode() {
            return this.events.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendAdaptExEvent(events=" + this.events + ")";
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendAnalytics;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "Lke/l;", "analytics", "<init>", "(Lke/l;)V", "component1", "()Lke/l;", "copy", "(Lke/l;)Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendAnalytics;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lke/l;", "getAnalytics", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SendAnalytics extends PackagesSearchResultsEvent {
        public static final int $stable = 0;
        private final ClientSideAnalytics analytics;

        public SendAnalytics(ClientSideAnalytics clientSideAnalytics) {
            super(null);
            this.analytics = clientSideAnalytics;
        }

        public static /* synthetic */ SendAnalytics copy$default(SendAnalytics sendAnalytics, ClientSideAnalytics clientSideAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                clientSideAnalytics = sendAnalytics.analytics;
            }
            return sendAnalytics.copy(clientSideAnalytics);
        }

        /* renamed from: component1, reason: from getter */
        public final ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final SendAnalytics copy(ClientSideAnalytics analytics) {
            return new SendAnalytics(analytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendAnalytics) && Intrinsics.m123810e(this.analytics, ((SendAnalytics) other).analytics);
        }

        public final ClientSideAnalytics getAnalytics() {
            return this.analytics;
        }

        public int hashCode() {
            ClientSideAnalytics clientSideAnalytics = this.analytics;
            if (clientSideAnalytics == null) {
                return 0;
            }
            return clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendAnalytics(analytics=" + this.analytics + ")";
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent$SendSponsoredListingsAnalytics;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEvent;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SendSponsoredListingsAnalytics extends PackagesSearchResultsEvent {
        public static final int $stable = 0;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendSponsoredListingsAnalytics(@NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ SendSponsoredListingsAnalytics copy$default(SendSponsoredListingsAnalytics sendSponsoredListingsAnalytics, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = sendSponsoredListingsAnalytics.url;
            }
            return sendSponsoredListingsAnalytics.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final SendSponsoredListingsAnalytics copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new SendSponsoredListingsAnalytics(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendSponsoredListingsAnalytics) && Intrinsics.m123810e(this.url, ((SendSponsoredListingsAnalytics) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendSponsoredListingsAnalytics(url=" + this.url + ")";
        }
    }

    public /* synthetic */ PackagesSearchResultsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PackagesSearchResultsEvent() {
    }
}
