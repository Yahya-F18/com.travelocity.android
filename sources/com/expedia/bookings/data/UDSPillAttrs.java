package com.expedia.bookings.data;

import com.expedia.android.design.component.UDSPillToggleListener;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSPillAttrs.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003JP\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0010¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/data/UDSPillAttrs;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "isSelected", "", "leftIcon", "", "rightIcon", "toggleListener", "Lcom/expedia/android/design/component/UDSPillToggleListener;", "isActivated", "<init>", "(Ljava/lang/CharSequence;ZLjava/lang/Integer;Ljava/lang/Integer;Lcom/expedia/android/design/component/UDSPillToggleListener;Z)V", "getText", "()Ljava/lang/CharSequence;", "()Z", "getLeftIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRightIcon", "getToggleListener", "()Lcom/expedia/android/design/component/UDSPillToggleListener;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/CharSequence;ZLjava/lang/Integer;Ljava/lang/Integer;Lcom/expedia/android/design/component/UDSPillToggleListener;Z)Lcom/expedia/bookings/data/UDSPillAttrs;", "equals", "other", "hashCode", "toString", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UDSPillAttrs {
    private final boolean isActivated;
    private final boolean isSelected;
    private final Integer leftIcon;
    private final Integer rightIcon;

    @NotNull
    private final CharSequence text;
    private final UDSPillToggleListener toggleListener;

    public UDSPillAttrs(@NotNull CharSequence text, boolean z14, Integer num, Integer num2, UDSPillToggleListener uDSPillToggleListener, boolean z15) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.isSelected = z14;
        this.leftIcon = num;
        this.rightIcon = num2;
        this.toggleListener = uDSPillToggleListener;
        this.isActivated = z15;
    }

    public static /* synthetic */ UDSPillAttrs copy$default(UDSPillAttrs uDSPillAttrs, CharSequence charSequence, boolean z14, Integer num, Integer num2, UDSPillToggleListener uDSPillToggleListener, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = uDSPillAttrs.text;
        }
        if ((i14 & 2) != 0) {
            z14 = uDSPillAttrs.isSelected;
        }
        if ((i14 & 4) != 0) {
            num = uDSPillAttrs.leftIcon;
        }
        if ((i14 & 8) != 0) {
            num2 = uDSPillAttrs.rightIcon;
        }
        if ((i14 & 16) != 0) {
            uDSPillToggleListener = uDSPillAttrs.toggleListener;
        }
        if ((i14 & 32) != 0) {
            z15 = uDSPillAttrs.isActivated;
        }
        UDSPillToggleListener uDSPillToggleListener2 = uDSPillToggleListener;
        boolean z16 = z15;
        return uDSPillAttrs.copy(charSequence, z14, num, num2, uDSPillToggleListener2, z16);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getRightIcon() {
        return this.rightIcon;
    }

    /* renamed from: component5, reason: from getter */
    public final UDSPillToggleListener getToggleListener() {
        return this.toggleListener;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsActivated() {
        return this.isActivated;
    }

    @NotNull
    public final UDSPillAttrs copy(@NotNull CharSequence text, boolean isSelected, Integer leftIcon, Integer rightIcon, UDSPillToggleListener toggleListener, boolean isActivated) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new UDSPillAttrs(text, isSelected, leftIcon, rightIcon, toggleListener, isActivated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UDSPillAttrs)) {
            return false;
        }
        UDSPillAttrs uDSPillAttrs = (UDSPillAttrs) other;
        return Intrinsics.m123810e(this.text, uDSPillAttrs.text) && this.isSelected == uDSPillAttrs.isSelected && Intrinsics.m123810e(this.leftIcon, uDSPillAttrs.leftIcon) && Intrinsics.m123810e(this.rightIcon, uDSPillAttrs.rightIcon) && Intrinsics.m123810e(this.toggleListener, uDSPillAttrs.toggleListener) && this.isActivated == uDSPillAttrs.isActivated;
    }

    public final Integer getLeftIcon() {
        return this.leftIcon;
    }

    public final Integer getRightIcon() {
        return this.rightIcon;
    }

    @NotNull
    public final CharSequence getText() {
        return this.text;
    }

    public final UDSPillToggleListener getToggleListener() {
        return this.toggleListener;
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31;
        Integer num = this.leftIcon;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.rightIcon;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        UDSPillToggleListener uDSPillToggleListener = this.toggleListener;
        return ((iHashCode3 + (uDSPillToggleListener != null ? uDSPillToggleListener.hashCode() : 0)) * 31) + Boolean.hashCode(this.isActivated);
    }

    public final boolean isActivated() {
        return this.isActivated;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.text;
        return "UDSPillAttrs(text=" + ((Object) charSequence) + ", isSelected=" + this.isSelected + ", leftIcon=" + this.leftIcon + ", rightIcon=" + this.rightIcon + ", toggleListener=" + this.toggleListener + ", isActivated=" + this.isActivated + ")";
    }

    public /* synthetic */ UDSPillAttrs(CharSequence charSequence, boolean z14, Integer num, Integer num2, UDSPillToggleListener uDSPillToggleListener, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, z14, num, num2, uDSPillToggleListener, (i14 & 32) != 0 ? false : z15);
    }
}
