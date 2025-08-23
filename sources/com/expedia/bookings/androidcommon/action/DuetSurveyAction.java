package com.expedia.bookings.androidcommon.action;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DuetSurveyAction.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/DuetSurveyAction;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DuetSurveyAction implements StorefrontAction {
    public static final int $stable = 0;

    @NotNull
    public static final DuetSurveyAction INSTANCE = new DuetSurveyAction();

    private DuetSurveyAction() {
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof DuetSurveyAction);
    }

    public int hashCode() {
        return 2053501511;
    }

    @NotNull
    public String toString() {
        return "DuetSurveyAction";
    }
}
