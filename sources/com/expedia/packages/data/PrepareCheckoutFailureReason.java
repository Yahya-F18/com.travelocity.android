package com.expedia.packages.data;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrepareCheckoutData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/packages/data/PrepareCheckoutFailureReason;", "", "heading", "", GrowthMobileProviderImpl.MESSAGE, "retryButton", "Lcom/expedia/packages/data/Button;", "homeButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/packages/data/Button;Lcom/expedia/packages/data/Button;)V", "getHeading", "()Ljava/lang/String;", "getMessage", "getRetryButton", "()Lcom/expedia/packages/data/Button;", "getHomeButton", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PrepareCheckoutFailureReason {
    public static final int $stable = 0;

    @NotNull
    private final String heading;

    @NotNull
    private final Button homeButton;

    @NotNull
    private final String message;

    @NotNull
    private final Button retryButton;

    public PrepareCheckoutFailureReason(@NotNull String heading, @NotNull String message, @NotNull Button retryButton, @NotNull Button homeButton) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(retryButton, "retryButton");
        Intrinsics.checkNotNullParameter(homeButton, "homeButton");
        this.heading = heading;
        this.message = message;
        this.retryButton = retryButton;
        this.homeButton = homeButton;
    }

    public static /* synthetic */ PrepareCheckoutFailureReason copy$default(PrepareCheckoutFailureReason prepareCheckoutFailureReason, String str, String str2, Button button, Button button2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = prepareCheckoutFailureReason.heading;
        }
        if ((i14 & 2) != 0) {
            str2 = prepareCheckoutFailureReason.message;
        }
        if ((i14 & 4) != 0) {
            button = prepareCheckoutFailureReason.retryButton;
        }
        if ((i14 & 8) != 0) {
            button2 = prepareCheckoutFailureReason.homeButton;
        }
        return prepareCheckoutFailureReason.copy(str, str2, button, button2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Button getRetryButton() {
        return this.retryButton;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Button getHomeButton() {
        return this.homeButton;
    }

    @NotNull
    public final PrepareCheckoutFailureReason copy(@NotNull String heading, @NotNull String message, @NotNull Button retryButton, @NotNull Button homeButton) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(retryButton, "retryButton");
        Intrinsics.checkNotNullParameter(homeButton, "homeButton");
        return new PrepareCheckoutFailureReason(heading, message, retryButton, homeButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareCheckoutFailureReason)) {
            return false;
        }
        PrepareCheckoutFailureReason prepareCheckoutFailureReason = (PrepareCheckoutFailureReason) other;
        return Intrinsics.m123810e(this.heading, prepareCheckoutFailureReason.heading) && Intrinsics.m123810e(this.message, prepareCheckoutFailureReason.message) && Intrinsics.m123810e(this.retryButton, prepareCheckoutFailureReason.retryButton) && Intrinsics.m123810e(this.homeButton, prepareCheckoutFailureReason.homeButton);
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final Button getHomeButton() {
        return this.homeButton;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Button getRetryButton() {
        return this.retryButton;
    }

    public int hashCode() {
        return (((((this.heading.hashCode() * 31) + this.message.hashCode()) * 31) + this.retryButton.hashCode()) * 31) + this.homeButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrepareCheckoutFailureReason(heading=" + this.heading + ", message=" + this.message + ", retryButton=" + this.retryButton + ", homeButton=" + this.homeButton + ")";
    }
}
