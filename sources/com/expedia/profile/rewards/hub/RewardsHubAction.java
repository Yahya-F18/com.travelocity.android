package com.expedia.profile.rewards.hub;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RewardsHubAction.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/RewardsHubAction;", "", "ShowError", "Reload", "OpenWebView", "OpenDeepLink", "NavigateBack", "Lcom/expedia/profile/rewards/hub/RewardsHubAction$NavigateBack;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction$OpenDeepLink;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction$OpenWebView;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction$Reload;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction$ShowError;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface RewardsHubAction {

    /* compiled from: RewardsHubAction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/RewardsHubAction$NavigateBack;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateBack implements RewardsHubAction {
        public static final int $stable = 8;

        @NotNull
        private final Context context;

        public NavigateBack(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        public static /* synthetic */ NavigateBack copy$default(NavigateBack navigateBack, Context context, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                context = navigateBack.context;
            }
            return navigateBack.copy(context);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final NavigateBack copy(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new NavigateBack(context);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NavigateBack) && Intrinsics.m123810e(this.context, ((NavigateBack) other).context);
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public int hashCode() {
            return this.context.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateBack(context=" + this.context + ")";
        }
    }

    /* compiled from: RewardsHubAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/RewardsHubAction$OpenWebView;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction;", "context", "Landroid/content/Context;", "url", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OpenWebView implements RewardsHubAction {
        public static final int $stable = 8;

        @NotNull
        private final Context context;

        @NotNull
        private final String url;

        public OpenWebView(@NotNull Context context, @NotNull String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            this.context = context;
            this.url = url;
        }

        public static /* synthetic */ OpenWebView copy$default(OpenWebView openWebView, Context context, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                context = openWebView.context;
            }
            if ((i14 & 2) != 0) {
                str = openWebView.url;
            }
            return openWebView.copy(context, str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final OpenWebView copy(@NotNull Context context, @NotNull String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(url, "url");
            return new OpenWebView(context, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenWebView)) {
                return false;
            }
            OpenWebView openWebView = (OpenWebView) other;
            return Intrinsics.m123810e(this.context, openWebView.context) && Intrinsics.m123810e(this.url, openWebView.url);
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (this.context.hashCode() * 31) + this.url.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenWebView(context=" + this.context + ", url=" + this.url + ")";
        }
    }

    /* compiled from: RewardsHubAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/RewardsHubAction$Reload;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Reload implements RewardsHubAction {
        public static final int $stable = 0;

        @NotNull
        public static final Reload INSTANCE = new Reload();

        private Reload() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Reload);
        }

        public int hashCode() {
            return -572308527;
        }

        @NotNull
        public String toString() {
            return "Reload";
        }
    }

    /* compiled from: RewardsHubAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/RewardsHubAction$ShowError;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction;", "isNetworkError", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ShowError implements RewardsHubAction {
        public static final int $stable = 0;
        private final boolean isNetworkError;

        public ShowError(boolean z14) {
            this.isNetworkError = z14;
        }

        public static /* synthetic */ ShowError copy$default(ShowError showError, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = showError.isNetworkError;
            }
            return showError.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsNetworkError() {
            return this.isNetworkError;
        }

        @NotNull
        public final ShowError copy(boolean isNetworkError) {
            return new ShowError(isNetworkError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowError) && this.isNetworkError == ((ShowError) other).isNetworkError;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isNetworkError);
        }

        public final boolean isNetworkError() {
            return this.isNetworkError;
        }

        @NotNull
        public String toString() {
            return "ShowError(isNetworkError=" + this.isNetworkError + ")";
        }
    }

    /* compiled from: RewardsHubAction.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/RewardsHubAction$OpenDeepLink;", "Lcom/expedia/profile/rewards/hub/RewardsHubAction;", "context", "Landroid/content/Context;", "uri", "", "openExternally", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;Z)V", "getContext", "()Landroid/content/Context;", "getUri", "()Ljava/lang/String;", "getOpenExternally", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OpenDeepLink implements RewardsHubAction {
        public static final int $stable = 8;

        @NotNull
        private final Context context;
        private final boolean openExternally;

        @NotNull
        private final String uri;

        public OpenDeepLink(@NotNull Context context, @NotNull String uri, boolean z14) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.context = context;
            this.uri = uri;
            this.openExternally = z14;
        }

        public static /* synthetic */ OpenDeepLink copy$default(OpenDeepLink openDeepLink, Context context, String str, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                context = openDeepLink.context;
            }
            if ((i14 & 2) != 0) {
                str = openDeepLink.uri;
            }
            if ((i14 & 4) != 0) {
                z14 = openDeepLink.openExternally;
            }
            return openDeepLink.copy(context, str, z14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getOpenExternally() {
            return this.openExternally;
        }

        @NotNull
        public final OpenDeepLink copy(@NotNull Context context, @NotNull String uri, boolean openExternally) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            return new OpenDeepLink(context, uri, openExternally);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenDeepLink)) {
                return false;
            }
            OpenDeepLink openDeepLink = (OpenDeepLink) other;
            return Intrinsics.m123810e(this.context, openDeepLink.context) && Intrinsics.m123810e(this.uri, openDeepLink.uri) && this.openExternally == openDeepLink.openExternally;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        public final boolean getOpenExternally() {
            return this.openExternally;
        }

        @NotNull
        public final String getUri() {
            return this.uri;
        }

        public int hashCode() {
            return (((this.context.hashCode() * 31) + this.uri.hashCode()) * 31) + Boolean.hashCode(this.openExternally);
        }

        @NotNull
        public String toString() {
            return "OpenDeepLink(context=" + this.context + ", uri=" + this.uri + ", openExternally=" + this.openExternally + ")";
        }

        public /* synthetic */ OpenDeepLink(Context context, String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, str, (i14 & 4) != 0 ? false : z14);
        }
    }
}
