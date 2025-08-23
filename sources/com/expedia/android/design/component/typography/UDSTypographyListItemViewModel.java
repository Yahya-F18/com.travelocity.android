package com.expedia.android.design.component.typography;

import android.view.View;
import com.expedia.bookings.data.UDSTypographyAttrs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyListItemViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/android/design/component/typography/UDSTypographyListItemViewModel;", "", "typographyAttributes", "Lcom/expedia/bookings/data/UDSTypographyAttrs;", "clickListener", "Landroid/view/View$OnClickListener;", "<init>", "(Lcom/expedia/bookings/data/UDSTypographyAttrs;Landroid/view/View$OnClickListener;)V", "getTypographyAttributes", "()Lcom/expedia/bookings/data/UDSTypographyAttrs;", "getClickListener", "()Landroid/view/View$OnClickListener;", "getTypographyViewModel", "Lcom/expedia/android/design/component/typography/UDSTypographyViewModel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UDSTypographyListItemViewModel {
    private final View.OnClickListener clickListener;

    @NotNull
    private final UDSTypographyAttrs typographyAttributes;

    public UDSTypographyListItemViewModel(@NotNull UDSTypographyAttrs typographyAttributes, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(typographyAttributes, "typographyAttributes");
        this.typographyAttributes = typographyAttributes;
        this.clickListener = onClickListener;
    }

    public static /* synthetic */ UDSTypographyListItemViewModel copy$default(UDSTypographyListItemViewModel uDSTypographyListItemViewModel, UDSTypographyAttrs uDSTypographyAttrs, View.OnClickListener onClickListener, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uDSTypographyAttrs = uDSTypographyListItemViewModel.typographyAttributes;
        }
        if ((i14 & 2) != 0) {
            onClickListener = uDSTypographyListItemViewModel.clickListener;
        }
        return uDSTypographyListItemViewModel.copy(uDSTypographyAttrs, onClickListener);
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
    public final UDSTypographyListItemViewModel copy(@NotNull UDSTypographyAttrs typographyAttributes, View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(typographyAttributes, "typographyAttributes");
        return new UDSTypographyListItemViewModel(typographyAttributes, clickListener);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UDSTypographyListItemViewModel)) {
            return false;
        }
        UDSTypographyListItemViewModel uDSTypographyListItemViewModel = (UDSTypographyListItemViewModel) other;
        return Intrinsics.m123810e(this.typographyAttributes, uDSTypographyListItemViewModel.typographyAttributes) && Intrinsics.m123810e(this.clickListener, uDSTypographyListItemViewModel.clickListener);
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    @NotNull
    public final UDSTypographyAttrs getTypographyAttributes() {
        return this.typographyAttributes;
    }

    @NotNull
    public final UDSTypographyViewModel getTypographyViewModel() {
        UDSTypographyAttrs uDSTypographyAttrs = this.typographyAttributes;
        return new UDSTypographyViewModel(uDSTypographyAttrs.copy((49103 & 1) != 0 ? uDSTypographyAttrs.text : null, (49103 & 2) != 0 ? uDSTypographyAttrs.contentDescription : null, (49103 & 4) != 0 ? uDSTypographyAttrs.style : 0, (49103 & 8) != 0 ? uDSTypographyAttrs.color : 0, (49103 & 16) != 0 ? uDSTypographyAttrs.paddingTop : null, (49103 & 32) != 0 ? uDSTypographyAttrs.maxLines : null, (49103 & 64) != 0 ? uDSTypographyAttrs.icon : null, (49103 & 128) != 0 ? uDSTypographyAttrs.iconSize : null, (49103 & 256) != 0 ? uDSTypographyAttrs.listContentType : null, (49103 & 512) != 0 ? uDSTypographyAttrs.iconRightPadding : null, (49103 & 1024) != 0 ? uDSTypographyAttrs.lineHeight : null, (49103 & 2048) != 0 ? uDSTypographyAttrs.listPosition : null, (49103 & 4096) != 0 ? uDSTypographyAttrs.iconContentDescription : null, (49103 & Segment.SIZE) != 0 ? uDSTypographyAttrs.gravity : null, (49103 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? uDSTypographyAttrs.accessibilityHeading : false, (49103 & 32768) != 0 ? uDSTypographyAttrs.textSelectable : false), this.clickListener);
    }

    public int hashCode() {
        int iHashCode = this.typographyAttributes.hashCode() * 31;
        View.OnClickListener onClickListener = this.clickListener;
        return iHashCode + (onClickListener == null ? 0 : onClickListener.hashCode());
    }

    @NotNull
    public String toString() {
        return "UDSTypographyListItemViewModel(typographyAttributes=" + this.typographyAttributes + ", clickListener=" + this.clickListener + ")";
    }

    public /* synthetic */ UDSTypographyListItemViewModel(UDSTypographyAttrs uDSTypographyAttrs, View.OnClickListener onClickListener, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(uDSTypographyAttrs, (i14 & 2) != 0 ? null : onClickListener);
    }
}
