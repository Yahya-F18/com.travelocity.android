package com.expedia.cars.components.userFeedback;

import com.expedia.cars.common.ViewEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: UserFeedbackState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/cars/components/userFeedback/FeedbackEvent;", "Lcom/expedia/cars/common/ViewEvent;", "<init>", "()V", "UpdateSelection", "SendAnalytics", "UpdateState", "UpdateUserInput", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent$SendAnalytics;", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent$UpdateSelection;", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent$UpdateState;", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent$UpdateUserInput;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FeedbackEvent implements ViewEvent {
    public static final int $stable = 0;

    /* compiled from: UserFeedbackState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/cars/components/userFeedback/FeedbackEvent$SendAnalytics;", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent;", "Ltl/j;", "carAnalytics", "<init>", "(Ltl/j;)V", "component1", "()Ltl/j;", "copy", "(Ltl/j;)Lcom/expedia/cars/components/userFeedback/FeedbackEvent$SendAnalytics;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ltl/j;", "getCarAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SendAnalytics extends FeedbackEvent {
        public static final int $stable = CarAnalytics.f294720g;

        @NotNull
        private final CarAnalytics carAnalytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendAnalytics(@NotNull CarAnalytics carAnalytics) {
            super(null);
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.carAnalytics = carAnalytics;
        }

        public static /* synthetic */ SendAnalytics copy$default(SendAnalytics sendAnalytics, CarAnalytics carAnalytics, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                carAnalytics = sendAnalytics.carAnalytics;
            }
            return sendAnalytics.copy(carAnalytics);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        @NotNull
        public final SendAnalytics copy(@NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            return new SendAnalytics(carAnalytics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SendAnalytics) && Intrinsics.m123810e(this.carAnalytics, ((SendAnalytics) other).carAnalytics);
        }

        @NotNull
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
        }

        public int hashCode() {
            return this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendAnalytics(carAnalytics=" + this.carAnalytics + ")";
        }
    }

    /* compiled from: UserFeedbackState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/components/userFeedback/FeedbackEvent$UpdateSelection;", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent;", "selection", "Lcom/expedia/cars/components/userFeedback/Selection;", "<init>", "(Lcom/expedia/cars/components/userFeedback/Selection;)V", "getSelection", "()Lcom/expedia/cars/components/userFeedback/Selection;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdateSelection extends FeedbackEvent {
        public static final int $stable = 0;

        @NotNull
        private final Selection selection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateSelection(@NotNull Selection selection) {
            super(null);
            Intrinsics.checkNotNullParameter(selection, "selection");
            this.selection = selection;
        }

        public static /* synthetic */ UpdateSelection copy$default(UpdateSelection updateSelection, Selection selection, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                selection = updateSelection.selection;
            }
            return updateSelection.copy(selection);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Selection getSelection() {
            return this.selection;
        }

        @NotNull
        public final UpdateSelection copy(@NotNull Selection selection) {
            Intrinsics.checkNotNullParameter(selection, "selection");
            return new UpdateSelection(selection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateSelection) && Intrinsics.m123810e(this.selection, ((UpdateSelection) other).selection);
        }

        @NotNull
        public final Selection getSelection() {
            return this.selection;
        }

        public int hashCode() {
            return this.selection.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateSelection(selection=" + this.selection + ")";
        }
    }

    /* compiled from: UserFeedbackState.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/components/userFeedback/FeedbackEvent$UpdateState;", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent;", "selection", "Lcom/expedia/cars/components/userFeedback/SelectionState;", "<init>", "(Lcom/expedia/cars/components/userFeedback/SelectionState;)V", "getSelection", "()Lcom/expedia/cars/components/userFeedback/SelectionState;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdateState extends FeedbackEvent {
        public static final int $stable = 0;

        @NotNull
        private final SelectionState selection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateState(@NotNull SelectionState selection) {
            super(null);
            Intrinsics.checkNotNullParameter(selection, "selection");
            this.selection = selection;
        }

        public static /* synthetic */ UpdateState copy$default(UpdateState updateState, SelectionState selectionState, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                selectionState = updateState.selection;
            }
            return updateState.copy(selectionState);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SelectionState getSelection() {
            return this.selection;
        }

        @NotNull
        public final UpdateState copy(@NotNull SelectionState selection) {
            Intrinsics.checkNotNullParameter(selection, "selection");
            return new UpdateState(selection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateState) && this.selection == ((UpdateState) other).selection;
        }

        @NotNull
        public final SelectionState getSelection() {
            return this.selection;
        }

        public int hashCode() {
            return this.selection.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateState(selection=" + this.selection + ")";
        }
    }

    /* compiled from: UserFeedbackState.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/components/userFeedback/FeedbackEvent$UpdateUserInput;", "Lcom/expedia/cars/components/userFeedback/FeedbackEvent;", "input", "", "<init>", "(Ljava/lang/String;)V", "getInput", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdateUserInput extends FeedbackEvent {
        public static final int $stable = 0;

        @NotNull
        private final String input;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateUserInput(@NotNull String input) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
        }

        public static /* synthetic */ UpdateUserInput copy$default(UpdateUserInput updateUserInput, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = updateUserInput.input;
            }
            return updateUserInput.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getInput() {
            return this.input;
        }

        @NotNull
        public final UpdateUserInput copy(@NotNull String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return new UpdateUserInput(input);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateUserInput) && Intrinsics.m123810e(this.input, ((UpdateUserInput) other).input);
        }

        @NotNull
        public final String getInput() {
            return this.input;
        }

        public int hashCode() {
            return this.input.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateUserInput(input=" + this.input + ")";
        }
    }

    public /* synthetic */ FeedbackEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FeedbackEvent() {
    }
}
