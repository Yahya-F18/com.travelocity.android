package com.expedia.cars.shared;

import com.expedia.cars.components.userFeedback.FeedbackState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsDetailSharedStateImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/shared/SharedDetailViewState;", "", "feedbackState", "Lcom/expedia/cars/components/userFeedback/FeedbackState;", "<init>", "(Lcom/expedia/cars/components/userFeedback/FeedbackState;)V", "getFeedbackState", "()Lcom/expedia/cars/components/userFeedback/FeedbackState;", "setFeedbackState", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SharedDetailViewState {
    public static final int $stable = 8;

    @NotNull
    private FeedbackState feedbackState;

    /* JADX WARN: Multi-variable type inference failed */
    public SharedDetailViewState() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SharedDetailViewState copy$default(SharedDetailViewState sharedDetailViewState, FeedbackState feedbackState, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            feedbackState = sharedDetailViewState.feedbackState;
        }
        return sharedDetailViewState.copy(feedbackState);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final FeedbackState getFeedbackState() {
        return this.feedbackState;
    }

    @NotNull
    public final SharedDetailViewState copy(@NotNull FeedbackState feedbackState) {
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        return new SharedDetailViewState(feedbackState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SharedDetailViewState) && Intrinsics.m123810e(this.feedbackState, ((SharedDetailViewState) other).feedbackState);
    }

    @NotNull
    public final FeedbackState getFeedbackState() {
        return this.feedbackState;
    }

    public int hashCode() {
        return this.feedbackState.hashCode();
    }

    public final void setFeedbackState(@NotNull FeedbackState feedbackState) {
        Intrinsics.checkNotNullParameter(feedbackState, "<set-?>");
        this.feedbackState = feedbackState;
    }

    @NotNull
    public String toString() {
        return "SharedDetailViewState(feedbackState=" + this.feedbackState + ")";
    }

    public SharedDetailViewState(@NotNull FeedbackState feedbackState) {
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        this.feedbackState = feedbackState;
    }

    public /* synthetic */ SharedDetailViewState(FeedbackState feedbackState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 1) != 0) {
            feedbackState = new FeedbackState(null, null, null, null, 15, null);
        }
        this(feedbackState);
    }
}
