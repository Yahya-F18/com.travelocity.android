package com.expedia.cars.data.feedback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserFeedback.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/data/feedback/Option;", "", "inputHeading", "", "inputTextPlaceholder", "option", "Lcom/expedia/cars/data/feedback/FeedbackOption;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/cars/data/feedback/FeedbackOption;)V", "getInputHeading", "()Ljava/lang/String;", "getInputTextPlaceholder", "getOption", "()Lcom/expedia/cars/data/feedback/FeedbackOption;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Option {
    public static final int $stable = 8;

    @NotNull
    private final String inputHeading;

    @NotNull
    private final String inputTextPlaceholder;

    @NotNull
    private final FeedbackOption option;

    public Option(@NotNull String inputHeading, @NotNull String inputTextPlaceholder, @NotNull FeedbackOption option) {
        Intrinsics.checkNotNullParameter(inputHeading, "inputHeading");
        Intrinsics.checkNotNullParameter(inputTextPlaceholder, "inputTextPlaceholder");
        Intrinsics.checkNotNullParameter(option, "option");
        this.inputHeading = inputHeading;
        this.inputTextPlaceholder = inputTextPlaceholder;
        this.option = option;
    }

    public static /* synthetic */ Option copy$default(Option option, String str, String str2, FeedbackOption feedbackOption, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = option.inputHeading;
        }
        if ((i14 & 2) != 0) {
            str2 = option.inputTextPlaceholder;
        }
        if ((i14 & 4) != 0) {
            feedbackOption = option.option;
        }
        return option.copy(str, str2, feedbackOption);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getInputHeading() {
        return this.inputHeading;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getInputTextPlaceholder() {
        return this.inputTextPlaceholder;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final FeedbackOption getOption() {
        return this.option;
    }

    @NotNull
    public final Option copy(@NotNull String inputHeading, @NotNull String inputTextPlaceholder, @NotNull FeedbackOption option) {
        Intrinsics.checkNotNullParameter(inputHeading, "inputHeading");
        Intrinsics.checkNotNullParameter(inputTextPlaceholder, "inputTextPlaceholder");
        Intrinsics.checkNotNullParameter(option, "option");
        return new Option(inputHeading, inputTextPlaceholder, option);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Option)) {
            return false;
        }
        Option option = (Option) other;
        return Intrinsics.m123810e(this.inputHeading, option.inputHeading) && Intrinsics.m123810e(this.inputTextPlaceholder, option.inputTextPlaceholder) && Intrinsics.m123810e(this.option, option.option);
    }

    @NotNull
    public final String getInputHeading() {
        return this.inputHeading;
    }

    @NotNull
    public final String getInputTextPlaceholder() {
        return this.inputTextPlaceholder;
    }

    @NotNull
    public final FeedbackOption getOption() {
        return this.option;
    }

    public int hashCode() {
        return (((this.inputHeading.hashCode() * 31) + this.inputTextPlaceholder.hashCode()) * 31) + this.option.hashCode();
    }

    @NotNull
    public String toString() {
        return "Option(inputHeading=" + this.inputHeading + ", inputTextPlaceholder=" + this.inputTextPlaceholder + ", option=" + this.option + ")";
    }
}
