package com.expedia.universalloginv2.navigation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationActions.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/NavigationActions;", "", "<init>", "()V", "OpenWebView", "InitialAuthCloseClick", "ScreenStartForPerformanceTracking", "ScreenStartForInteraction", "Default", "Lcom/expedia/universalloginv2/navigation/NavigationActions$Default;", "Lcom/expedia/universalloginv2/navigation/NavigationActions$InitialAuthCloseClick;", "Lcom/expedia/universalloginv2/navigation/NavigationActions$OpenWebView;", "Lcom/expedia/universalloginv2/navigation/NavigationActions$ScreenStartForInteraction;", "Lcom/expedia/universalloginv2/navigation/NavigationActions$ScreenStartForPerformanceTracking;", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class NavigationActions {
    public static final int $stable = 0;

    /* compiled from: NavigationActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/NavigationActions$Default;", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Default extends NavigationActions {
        public static final int $stable = 0;

        @NotNull
        public static final Default INSTANCE = new Default();

        private Default() {
            super(null);
        }
    }

    /* compiled from: NavigationActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/NavigationActions$InitialAuthCloseClick;", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class InitialAuthCloseClick extends NavigationActions {
        public static final int $stable = 0;

        @NotNull
        public static final InitialAuthCloseClick INSTANCE = new InitialAuthCloseClick();

        private InitialAuthCloseClick() {
            super(null);
        }
    }

    /* compiled from: NavigationActions.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/NavigationActions$OpenWebView;", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "setUrl", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OpenWebView extends NavigationActions {
        public static final int $stable = 8;

        @NotNull
        private String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenWebView(@NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public static /* synthetic */ OpenWebView copy$default(OpenWebView openWebView, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = openWebView.url;
            }
            return openWebView.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final OpenWebView copy(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new OpenWebView(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenWebView) && Intrinsics.m123810e(this.url, ((OpenWebView) other).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public final void setUrl(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.url = str;
        }

        @NotNull
        public String toString() {
            return "OpenWebView(url=" + this.url + ")";
        }
    }

    /* compiled from: NavigationActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/NavigationActions$ScreenStartForInteraction;", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ScreenStartForInteraction extends NavigationActions {
        public static final int $stable = 0;

        @NotNull
        public static final ScreenStartForInteraction INSTANCE = new ScreenStartForInteraction();

        private ScreenStartForInteraction() {
            super(null);
        }
    }

    /* compiled from: NavigationActions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/universalloginv2/navigation/NavigationActions$ScreenStartForPerformanceTracking;", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "<init>", "()V", "universalloginv2_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ScreenStartForPerformanceTracking extends NavigationActions {
        public static final int $stable = 0;

        @NotNull
        public static final ScreenStartForPerformanceTracking INSTANCE = new ScreenStartForPerformanceTracking();

        private ScreenStartForPerformanceTracking() {
            super(null);
        }
    }

    public /* synthetic */ NavigationActions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private NavigationActions() {
    }
}
