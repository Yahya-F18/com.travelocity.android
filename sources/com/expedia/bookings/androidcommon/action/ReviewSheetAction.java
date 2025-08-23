package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewSheetAction.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/ReviewSheetAction;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "type", "Lcom/expedia/bookings/androidcommon/action/ReviewSheetActionType;", "<init>", "(Lcom/expedia/bookings/androidcommon/action/ReviewSheetActionType;)V", "getType", "()Lcom/expedia/bookings/androidcommon/action/ReviewSheetActionType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ReviewSheetAction implements StorefrontAction {
    public static final int $stable = 0;

    @NotNull
    private final ReviewSheetActionType type;

    public ReviewSheetAction(@NotNull ReviewSheetActionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public static /* synthetic */ ReviewSheetAction copy$default(ReviewSheetAction reviewSheetAction, ReviewSheetActionType reviewSheetActionType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            reviewSheetActionType = reviewSheetAction.type;
        }
        return reviewSheetAction.copy(reviewSheetActionType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ReviewSheetActionType getType() {
        return this.type;
    }

    @NotNull
    public final ReviewSheetAction copy(@NotNull ReviewSheetActionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ReviewSheetAction(type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ReviewSheetAction) && this.type == ((ReviewSheetAction) other).type;
    }

    @NotNull
    public final ReviewSheetActionType getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReviewSheetAction(type=" + this.type + ")";
    }
}
