package com.expedia.cars.data.details;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/cars/data/details/ShareFeedbackAction;", "", "button", "Lcom/expedia/cars/data/details/Button;", TextNodeElement.JSON_PROPERTY_TEXT, "", "<init>", "(Lcom/expedia/cars/data/details/Button;Ljava/lang/String;)V", "getButton", "()Lcom/expedia/cars/data/details/Button;", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ShareFeedbackAction {
    public static final int $stable = 8;

    @NotNull
    private final Button button;

    @NotNull
    private final String text;

    public ShareFeedbackAction(@NotNull Button button, @NotNull String text) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(text, "text");
        this.button = button;
        this.text = text;
    }

    public static /* synthetic */ ShareFeedbackAction copy$default(ShareFeedbackAction shareFeedbackAction, Button button, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            button = shareFeedbackAction.button;
        }
        if ((i14 & 2) != 0) {
            str = shareFeedbackAction.text;
        }
        return shareFeedbackAction.copy(button, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final ShareFeedbackAction copy(@NotNull Button button, @NotNull String text) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(text, "text");
        return new ShareFeedbackAction(button, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareFeedbackAction)) {
            return false;
        }
        ShareFeedbackAction shareFeedbackAction = (ShareFeedbackAction) other;
        return Intrinsics.m123810e(this.button, shareFeedbackAction.button) && Intrinsics.m123810e(this.text, shareFeedbackAction.text);
    }

    @NotNull
    public final Button getButton() {
        return this.button;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.button.hashCode() * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShareFeedbackAction(button=" + this.button + ", text=" + this.text + ")";
    }
}
