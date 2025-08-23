package com.expedia.packages.psr.search.p132vm.results;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.packages.common.ViewEffect;
import com.expedia.packages.navigation.routing.ScreenRoute;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;", "Lcom/expedia/packages/common/ViewEffect;", "<init>", "()V", "Navigate", "ErrorToast", "GoToWebView", "GoToSearchWizard", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect$ErrorToast;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect$GoToSearchWizard;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect$GoToWebView;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect$Navigate;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackagesSearchResultsEffect implements ViewEffect {
    public static final int $stable = 0;

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect$ErrorToast;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ErrorToast extends PackagesSearchResultsEffect {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorToast(@NotNull String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        public static /* synthetic */ ErrorToast copy$default(ErrorToast errorToast, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = errorToast.message;
            }
            return errorToast.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final ErrorToast copy(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new ErrorToast(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorToast) && Intrinsics.m123810e(this.message, ((ErrorToast) other).message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorToast(message=" + this.message + ")";
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect$GoToSearchWizard;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;", "<init>", "()V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class GoToSearchWizard extends PackagesSearchResultsEffect {
        public static final int $stable = 0;

        @NotNull
        public static final GoToSearchWizard INSTANCE = new GoToSearchWizard();

        private GoToSearchWizard() {
            super(null);
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect$GoToWebView;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;", "url", "", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class GoToWebView extends PackagesSearchResultsEffect {
        public static final int $stable = 0;
        private final String title;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToWebView(@NotNull String url, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.title = str;
        }

        public static /* synthetic */ GoToWebView copy$default(GoToWebView goToWebView, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = goToWebView.url;
            }
            if ((i14 & 2) != 0) {
                str2 = goToWebView.title;
            }
            return goToWebView.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final GoToWebView copy(@NotNull String url, String title) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new GoToWebView(url, title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToWebView)) {
                return false;
            }
            GoToWebView goToWebView = (GoToWebView) other;
            return Intrinsics.m123810e(this.url, goToWebView.url) && Intrinsics.m123810e(this.title, goToWebView.title);
        }

        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.title;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "GoToWebView(url=" + this.url + ", title=" + this.title + ")";
        }

        public /* synthetic */ GoToWebView(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? null : str2);
        }
    }

    /* compiled from: PackagesSearchResultsState.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0018\u00010\u0005HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect$Navigate;", "Lcom/expedia/packages/psr/search/vm/results/PackagesSearchResultsEffect;", "router", "Lcom/expedia/packages/navigation/routing/ScreenRoute;", "args", "", "Lkotlin/Pair;", "", "", "<init>", "(Lcom/expedia/packages/navigation/routing/ScreenRoute;Ljava/util/List;)V", "getRouter", "()Lcom/expedia/packages/navigation/routing/ScreenRoute;", "getArgs", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Navigate extends PackagesSearchResultsEffect {
        public static final int $stable = 0;
        private final List<Pair<String, Object>> args;

        @NotNull
        private final ScreenRoute router;

        public /* synthetic */ Navigate(ScreenRoute screenRoute, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(screenRoute, (i14 & 2) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Navigate copy$default(Navigate navigate, ScreenRoute screenRoute, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                screenRoute = navigate.router;
            }
            if ((i14 & 2) != 0) {
                list = navigate.args;
            }
            return navigate.copy(screenRoute, list);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final ScreenRoute getRouter() {
            return this.router;
        }

        public final List<Pair<String, Object>> component2() {
            return this.args;
        }

        @NotNull
        public final Navigate copy(@NotNull ScreenRoute router, List<? extends Pair<String, ? extends Object>> args) {
            Intrinsics.checkNotNullParameter(router, "router");
            return new Navigate(router, args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigate)) {
                return false;
            }
            Navigate navigate = (Navigate) other;
            return Intrinsics.m123810e(this.router, navigate.router) && Intrinsics.m123810e(this.args, navigate.args);
        }

        public final List<Pair<String, Object>> getArgs() {
            return this.args;
        }

        @NotNull
        public final ScreenRoute getRouter() {
            return this.router;
        }

        public int hashCode() {
            int iHashCode = this.router.hashCode() * 31;
            List<Pair<String, Object>> list = this.args;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Navigate(router=" + this.router + ", args=" + this.args + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Navigate(@NotNull ScreenRoute router, List<? extends Pair<String, ? extends Object>> list) {
            super(null);
            Intrinsics.checkNotNullParameter(router, "router");
            this.router = router;
            this.args = list;
        }
    }

    public /* synthetic */ PackagesSearchResultsEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PackagesSearchResultsEffect() {
    }
}
