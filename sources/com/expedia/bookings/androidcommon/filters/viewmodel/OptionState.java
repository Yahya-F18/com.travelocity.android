package com.expedia.bookings.androidcommon.filters.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropdownFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionState;", "", "option", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "isClickEvent", "", "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;Z)V", "getOption", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class OptionState {
    public static final int $stable = 8;
    private final boolean isClickEvent;

    @NotNull
    private final Option option;

    public OptionState(@NotNull Option option, boolean z14) {
        Intrinsics.checkNotNullParameter(option, "option");
        this.option = option;
        this.isClickEvent = z14;
    }

    public static /* synthetic */ OptionState copy$default(OptionState optionState, Option option, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            option = optionState.option;
        }
        if ((i14 & 2) != 0) {
            z14 = optionState.isClickEvent;
        }
        return optionState.copy(option, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Option getOption() {
        return this.option;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsClickEvent() {
        return this.isClickEvent;
    }

    @NotNull
    public final OptionState copy(@NotNull Option option, boolean isClickEvent) {
        Intrinsics.checkNotNullParameter(option, "option");
        return new OptionState(option, isClickEvent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionState)) {
            return false;
        }
        OptionState optionState = (OptionState) other;
        return Intrinsics.m123810e(this.option, optionState.option) && this.isClickEvent == optionState.isClickEvent;
    }

    @NotNull
    public final Option getOption() {
        return this.option;
    }

    public int hashCode() {
        return (this.option.hashCode() * 31) + Boolean.hashCode(this.isClickEvent);
    }

    public final boolean isClickEvent() {
        return this.isClickEvent;
    }

    @NotNull
    public String toString() {
        return "OptionState(option=" + this.option + ", isClickEvent=" + this.isClickEvent + ")";
    }
}
