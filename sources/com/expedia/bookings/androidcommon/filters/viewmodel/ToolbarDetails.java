package com.expedia.bookings.androidcommon.filters.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompositeFilterSectionViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToolbarDetails;", "", "title", "", "clearButton", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;", "cancelButton", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;)V", "getTitle", "()Ljava/lang/String;", "getClearButton", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/ButtonDetails;", "getCancelButton", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ToolbarDetails {
    public static final int $stable = 0;
    private final ButtonDetails cancelButton;
    private final ButtonDetails clearButton;
    private final String title;

    public ToolbarDetails(String str, ButtonDetails buttonDetails, ButtonDetails buttonDetails2) {
        this.title = str;
        this.clearButton = buttonDetails;
        this.cancelButton = buttonDetails2;
    }

    public static /* synthetic */ ToolbarDetails copy$default(ToolbarDetails toolbarDetails, String str, ButtonDetails buttonDetails, ButtonDetails buttonDetails2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = toolbarDetails.title;
        }
        if ((i14 & 2) != 0) {
            buttonDetails = toolbarDetails.clearButton;
        }
        if ((i14 & 4) != 0) {
            buttonDetails2 = toolbarDetails.cancelButton;
        }
        return toolbarDetails.copy(str, buttonDetails, buttonDetails2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final ButtonDetails getClearButton() {
        return this.clearButton;
    }

    /* renamed from: component3, reason: from getter */
    public final ButtonDetails getCancelButton() {
        return this.cancelButton;
    }

    @NotNull
    public final ToolbarDetails copy(String title, ButtonDetails clearButton, ButtonDetails cancelButton) {
        return new ToolbarDetails(title, clearButton, cancelButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToolbarDetails)) {
            return false;
        }
        ToolbarDetails toolbarDetails = (ToolbarDetails) other;
        return Intrinsics.m123810e(this.title, toolbarDetails.title) && Intrinsics.m123810e(this.clearButton, toolbarDetails.clearButton) && Intrinsics.m123810e(this.cancelButton, toolbarDetails.cancelButton);
    }

    public final ButtonDetails getCancelButton() {
        return this.cancelButton;
    }

    public final ButtonDetails getClearButton() {
        return this.clearButton;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ButtonDetails buttonDetails = this.clearButton;
        int iHashCode2 = (iHashCode + (buttonDetails == null ? 0 : buttonDetails.hashCode())) * 31;
        ButtonDetails buttonDetails2 = this.cancelButton;
        return iHashCode2 + (buttonDetails2 != null ? buttonDetails2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ToolbarDetails(title=" + this.title + ", clearButton=" + this.clearButton + ", cancelButton=" + this.cancelButton + ")";
    }

    public /* synthetic */ ToolbarDetails(String str, ButtonDetails buttonDetails, ButtonDetails buttonDetails2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, buttonDetails, (i14 & 4) != 0 ? null : buttonDetails2);
    }
}
