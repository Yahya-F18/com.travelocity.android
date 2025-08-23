package com.expedia.profile.mobilenumberverification;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MobileNumberVerificationEvent.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent;", "", "<init>", "()V", "Close", "Back", "OpenWebView", "NavigateTo", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent$Back;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent$Close;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent$NavigateTo;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent$OpenWebView;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class MobileNumberVerificationEvent {
    public static final int $stable = 0;

    /* compiled from: MobileNumberVerificationEvent.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent$Back;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Back extends MobileNumberVerificationEvent {
        public static final int $stable = 0;

        @NotNull
        public static final Back INSTANCE = new Back();

        private Back() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Back);
        }

        public int hashCode() {
            return -1616658243;
        }

        @NotNull
        public String toString() {
            return "Back";
        }
    }

    /* compiled from: MobileNumberVerificationEvent.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent$Close;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Close extends MobileNumberVerificationEvent {
        public static final int $stable = 0;

        @NotNull
        public static final Close INSTANCE = new Close();

        private Close() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Close);
        }

        public int hashCode() {
            return 1424465122;
        }

        @NotNull
        public String toString() {
            return "Close";
        }
    }

    /* compiled from: MobileNumberVerificationEvent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent$NavigateTo;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent;", PlaceTypes.ROUTE, "", "shouldReplaceCurrentDestination", "", "<init>", "(Ljava/lang/String;Z)V", "getRoute", "()Ljava/lang/String;", "getShouldReplaceCurrentDestination", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateTo extends MobileNumberVerificationEvent {
        public static final int $stable = 0;

        @NotNull
        private final String route;
        private final boolean shouldReplaceCurrentDestination;

        public /* synthetic */ NavigateTo(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? false : z14);
        }

        public static /* synthetic */ NavigateTo copy$default(NavigateTo navigateTo, String str, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = navigateTo.route;
            }
            if ((i14 & 2) != 0) {
                z14 = navigateTo.shouldReplaceCurrentDestination;
            }
            return navigateTo.copy(str, z14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getRoute() {
            return this.route;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getShouldReplaceCurrentDestination() {
            return this.shouldReplaceCurrentDestination;
        }

        @NotNull
        public final NavigateTo copy(@NotNull String route, boolean shouldReplaceCurrentDestination) {
            Intrinsics.checkNotNullParameter(route, "route");
            return new NavigateTo(route, shouldReplaceCurrentDestination);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateTo)) {
                return false;
            }
            NavigateTo navigateTo = (NavigateTo) other;
            return Intrinsics.m123810e(this.route, navigateTo.route) && this.shouldReplaceCurrentDestination == navigateTo.shouldReplaceCurrentDestination;
        }

        @NotNull
        public final String getRoute() {
            return this.route;
        }

        public final boolean getShouldReplaceCurrentDestination() {
            return this.shouldReplaceCurrentDestination;
        }

        public int hashCode() {
            return (this.route.hashCode() * 31) + Boolean.hashCode(this.shouldReplaceCurrentDestination);
        }

        @NotNull
        public String toString() {
            return "NavigateTo(route=" + this.route + ", shouldReplaceCurrentDestination=" + this.shouldReplaceCurrentDestination + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateTo(@NotNull String route, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(route, "route");
            this.route = route;
            this.shouldReplaceCurrentDestination = z14;
        }
    }

    /* compiled from: MobileNumberVerificationEvent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent$OpenWebView;", "Lcom/expedia/profile/mobilenumberverification/MobileNumberVerificationEvent;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OpenWebView extends MobileNumberVerificationEvent {
        public static final int $stable = 0;

        @NotNull
        private final String url;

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

        @NotNull
        public String toString() {
            return "OpenWebView(url=" + this.url + ")";
        }
    }

    public /* synthetic */ MobileNumberVerificationEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MobileNumberVerificationEvent() {
    }
}
