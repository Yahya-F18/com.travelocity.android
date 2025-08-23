package com.expedia.cars.components.userFeedback;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserFeedbackState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/components/userFeedback/Selection;", "", "selectionState", "Lcom/expedia/cars/components/userFeedback/SelectionState;", "title", "", "hint", "<init>", "(Lcom/expedia/cars/components/userFeedback/SelectionState;Ljava/lang/String;Ljava/lang/String;)V", "getSelectionState", "()Lcom/expedia/cars/components/userFeedback/SelectionState;", "getTitle", "()Ljava/lang/String;", "getHint", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Selection {
    public static final int $stable = 0;
    private final String hint;

    @NotNull
    private final SelectionState selectionState;
    private final String title;

    public Selection() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ Selection copy$default(Selection selection, SelectionState selectionState, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            selectionState = selection.selectionState;
        }
        if ((i14 & 2) != 0) {
            str = selection.title;
        }
        if ((i14 & 4) != 0) {
            str2 = selection.hint;
        }
        return selection.copy(selectionState, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SelectionState getSelectionState() {
        return this.selectionState;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final String getHint() {
        return this.hint;
    }

    @NotNull
    public final Selection copy(@NotNull SelectionState selectionState, String title, String hint) {
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        return new Selection(selectionState, title, hint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Selection)) {
            return false;
        }
        Selection selection = (Selection) other;
        return this.selectionState == selection.selectionState && Intrinsics.m123810e(this.title, selection.title) && Intrinsics.m123810e(this.hint, selection.hint);
    }

    public final String getHint() {
        return this.hint;
    }

    @NotNull
    public final SelectionState getSelectionState() {
        return this.selectionState;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.selectionState.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.hint;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Selection(selectionState=" + this.selectionState + ", title=" + this.title + ", hint=" + this.hint + ")";
    }

    public Selection(@NotNull SelectionState selectionState, String str, String str2) {
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        this.selectionState = selectionState;
        this.title = str;
        this.hint = str2;
    }

    public /* synthetic */ Selection(SelectionState selectionState, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? SelectionState.IDLE : selectionState, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2);
    }
}
