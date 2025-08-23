package com.expedia.packages.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrepareCheckoutData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/packages/data/Button;", "", "displayText", "", "clickAnalytics", "Lcom/expedia/packages/data/ClickAnalytics;", "<init>", "(Ljava/lang/String;Lcom/expedia/packages/data/ClickAnalytics;)V", "getDisplayText", "()Ljava/lang/String;", "getClickAnalytics", "()Lcom/expedia/packages/data/ClickAnalytics;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class Button {
    public static final int $stable = 0;

    @NotNull
    private final ClickAnalytics clickAnalytics;

    @NotNull
    private final String displayText;

    public Button(@NotNull String displayText, @NotNull ClickAnalytics clickAnalytics) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        this.displayText = displayText;
        this.clickAnalytics = clickAnalytics;
    }

    public static /* synthetic */ Button copy$default(Button button, String str, ClickAnalytics clickAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = button.displayText;
        }
        if ((i14 & 2) != 0) {
            clickAnalytics = button.clickAnalytics;
        }
        return button.copy(str, clickAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDisplayText() {
        return this.displayText;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ClickAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    public final Button copy(@NotNull String displayText, @NotNull ClickAnalytics clickAnalytics) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        return new Button(displayText, clickAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Button)) {
            return false;
        }
        Button button = (Button) other;
        return Intrinsics.m123810e(this.displayText, button.displayText) && Intrinsics.m123810e(this.clickAnalytics, button.clickAnalytics);
    }

    @NotNull
    public final ClickAnalytics getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    public final String getDisplayText() {
        return this.displayText;
    }

    public int hashCode() {
        return (this.displayText.hashCode() * 31) + this.clickAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "Button(displayText=" + this.displayText + ", clickAnalytics=" + this.clickAnalytics + ")";
    }
}
