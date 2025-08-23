package com.expedia.android.design.component.typography;

import android.view.View;
import com.expedia.bookings.data.UDSTypographyAttrs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "", "typographyAttributes", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "clickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/expedia/bookings/data/UDSTypographyAttrs;Landroid/view/View$OnClickListener;)V", "getTypographyAttributes", "()Lcom/expedia/bookings/data/UDSTypographyAttrs;", "getClickListener", "()Landroid/view/View$OnClickListener;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UDSTypographyViewModel {
    private final View.OnClickListener clickListener;

    @NotNull
    private final UDSTypographyAttrs typographyAttributes;

    public UDSTypographyViewModel(@NotNull UDSTypographyAttrs typographyAttributes, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(typographyAttributes, "typographyAttributes");
        this.typographyAttributes = typographyAttributes;
        this.clickListener = onClickListener;
    }

    public static /* synthetic */ UDSTypographyViewModel copy$default(UDSTypographyViewModel uDSTypographyViewModel, UDSTypographyAttrs uDSTypographyAttrs, View.OnClickListener onClickListener, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uDSTypographyAttrs = uDSTypographyViewModel.typographyAttributes;
        }
        if ((i14 & 2) != 0) {
            onClickListener = uDSTypographyViewModel.clickListener;
        }
        return uDSTypographyViewModel.copy(uDSTypographyAttrs, onClickListener);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final UDSTypographyAttrs getTypographyAttributes() {
        return this.typographyAttributes;
    }

    /* renamed from: component2, reason: from getter */
    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    @NotNull
    public final UDSTypographyViewModel copy(@NotNull UDSTypographyAttrs typographyAttributes, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(typographyAttributes, "typographyAttributes");
        return new UDSTypographyViewModel(typographyAttributes, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UDSTypographyViewModel)) {
            return false;
        }
        UDSTypographyViewModel uDSTypographyViewModel = (UDSTypographyViewModel) other;
        return Intrinsics.m123810e(this.typographyAttributes, uDSTypographyViewModel.typographyAttributes) && Intrinsics.m123810e(this.clickListener, uDSTypographyViewModel.clickListener);
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    @NotNull
    public final UDSTypographyAttrs getTypographyAttributes() {
        return this.typographyAttributes;
    }

    public int hashCode() {
        int iHashCode = this.typographyAttributes.hashCode() * 31;
        View.OnClickListener onClickListener = this.clickListener;
        return iHashCode + (onClickListener == null ? 0 : onClickListener.hashCode());
    }

    @NotNull
    public String toString() {
        return "UDSTypographyViewModel(typographyAttributes=" + this.typographyAttributes + ", clickListener=" + this.clickListener + ")";
    }

    public /* synthetic */ UDSTypographyViewModel(UDSTypographyAttrs uDSTypographyAttrs, View.OnClickListener onClickListener, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(uDSTypographyAttrs, (i14 & 2) != 0 ? null : onClickListener);
    }
}
