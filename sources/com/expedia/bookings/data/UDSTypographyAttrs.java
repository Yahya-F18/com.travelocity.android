package com.expedia.bookings.data;

import com.expedia.bookings.enums.ListContentType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSTypographyAttrs.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00106\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010<\u001a\u00020\u0014HÆ\u0003J\t\u0010=\u001a\u00020\u0014HÆ\u0003JÆ\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\u00142\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0006HÖ\u0001J\t\u0010C\u001a\u00020DHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b#\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b&\u0010\u001fR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b'\u0010\u001fR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b(\u0010\u001fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010 \u001a\u0004\b*\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0015\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,¨\u0006E"}, m122960d2 = {"Lcom/expedia/bookings/data/UDSTypographyAttrs;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "contentDescription", "style", "", "color", "paddingTop", "maxLines", IconElement.JSON_PROPERTY_ICON, "iconSize", "listContentType", "Lcom/expedia/bookings/enums/ListContentType;", "iconRightPadding", "lineHeight", "listPosition", "iconContentDescription", "gravity", "accessibilityHeading", "", "textSelectable", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/expedia/bookings/enums/ListContentType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;ZZ)V", "getText", "()Ljava/lang/CharSequence;", "getContentDescription", "getStyle", "()I", "getColor", "getPaddingTop", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxLines", "getIcon", "getIconSize", "getListContentType", "()Lcom/expedia/bookings/enums/ListContentType;", "getIconRightPadding", "getLineHeight", "getListPosition", "getIconContentDescription", "getGravity", "getAccessibilityHeading", "()Z", "getTextSelectable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/expedia/bookings/enums/ListContentType;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;ZZ)Lcom/expedia/bookings/data/UDSTypographyAttrs;", "equals", "other", "hashCode", "toString", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UDSTypographyAttrs {
    private final boolean accessibilityHeading;
    private final int color;
    private final CharSequence contentDescription;
    private final Integer gravity;
    private final Integer icon;
    private final CharSequence iconContentDescription;
    private final Integer iconRightPadding;
    private final Integer iconSize;
    private final Integer lineHeight;
    private final ListContentType listContentType;
    private final Integer listPosition;
    private final Integer maxLines;
    private final Integer paddingTop;
    private final int style;
    private final CharSequence text;
    private final boolean textSelectable;

    public UDSTypographyAttrs(CharSequence charSequence, CharSequence charSequence2, int i14, int i15, Integer num, Integer num2, Integer num3, Integer num4, ListContentType listContentType, Integer num5, Integer num6, Integer num7, CharSequence charSequence3, Integer num8, boolean z14, boolean z15) {
        this.text = charSequence;
        this.contentDescription = charSequence2;
        this.style = i14;
        this.color = i15;
        this.paddingTop = num;
        this.maxLines = num2;
        this.icon = num3;
        this.iconSize = num4;
        this.listContentType = listContentType;
        this.iconRightPadding = num5;
        this.lineHeight = num6;
        this.listPosition = num7;
        this.iconContentDescription = charSequence3;
        this.gravity = num8;
        this.accessibilityHeading = z14;
        this.textSelectable = z15;
    }

    /* renamed from: component1, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: component10, reason: from getter */
    public final Integer getIconRightPadding() {
        return this.iconRightPadding;
    }

    /* renamed from: component11, reason: from getter */
    public final Integer getLineHeight() {
        return this.lineHeight;
    }

    /* renamed from: component12, reason: from getter */
    public final Integer getListPosition() {
        return this.listPosition;
    }

    /* renamed from: component13, reason: from getter */
    public final CharSequence getIconContentDescription() {
        return this.iconContentDescription;
    }

    /* renamed from: component14, reason: from getter */
    public final Integer getGravity() {
        return this.gravity;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getAccessibilityHeading() {
        return this.accessibilityHeading;
    }

    /* renamed from: component16, reason: from getter */
    public final boolean getTextSelectable() {
        return this.textSelectable;
    }

    /* renamed from: component2, reason: from getter */
    public final CharSequence getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: component3, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    /* renamed from: component4, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getPaddingTop() {
        return this.paddingTop;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getMaxLines() {
        return this.maxLines;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    /* renamed from: component8, reason: from getter */
    public final Integer getIconSize() {
        return this.iconSize;
    }

    /* renamed from: component9, reason: from getter */
    public final ListContentType getListContentType() {
        return this.listContentType;
    }

    @NotNull
    public final UDSTypographyAttrs copy(CharSequence text, CharSequence contentDescription, int style, int color, Integer paddingTop, Integer maxLines, Integer icon, Integer iconSize, ListContentType listContentType, Integer iconRightPadding, Integer lineHeight, Integer listPosition, CharSequence iconContentDescription, Integer gravity, boolean accessibilityHeading, boolean textSelectable) {
        return new UDSTypographyAttrs(text, contentDescription, style, color, paddingTop, maxLines, icon, iconSize, listContentType, iconRightPadding, lineHeight, listPosition, iconContentDescription, gravity, accessibilityHeading, textSelectable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UDSTypographyAttrs)) {
            return false;
        }
        UDSTypographyAttrs uDSTypographyAttrs = (UDSTypographyAttrs) other;
        return Intrinsics.m123810e(this.text, uDSTypographyAttrs.text) && Intrinsics.m123810e(this.contentDescription, uDSTypographyAttrs.contentDescription) && this.style == uDSTypographyAttrs.style && this.color == uDSTypographyAttrs.color && Intrinsics.m123810e(this.paddingTop, uDSTypographyAttrs.paddingTop) && Intrinsics.m123810e(this.maxLines, uDSTypographyAttrs.maxLines) && Intrinsics.m123810e(this.icon, uDSTypographyAttrs.icon) && Intrinsics.m123810e(this.iconSize, uDSTypographyAttrs.iconSize) && this.listContentType == uDSTypographyAttrs.listContentType && Intrinsics.m123810e(this.iconRightPadding, uDSTypographyAttrs.iconRightPadding) && Intrinsics.m123810e(this.lineHeight, uDSTypographyAttrs.lineHeight) && Intrinsics.m123810e(this.listPosition, uDSTypographyAttrs.listPosition) && Intrinsics.m123810e(this.iconContentDescription, uDSTypographyAttrs.iconContentDescription) && Intrinsics.m123810e(this.gravity, uDSTypographyAttrs.gravity) && this.accessibilityHeading == uDSTypographyAttrs.accessibilityHeading && this.textSelectable == uDSTypographyAttrs.textSelectable;
    }

    public final boolean getAccessibilityHeading() {
        return this.accessibilityHeading;
    }

    public final int getColor() {
        return this.color;
    }

    public final CharSequence getContentDescription() {
        return this.contentDescription;
    }

    public final Integer getGravity() {
        return this.gravity;
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final CharSequence getIconContentDescription() {
        return this.iconContentDescription;
    }

    public final Integer getIconRightPadding() {
        return this.iconRightPadding;
    }

    public final Integer getIconSize() {
        return this.iconSize;
    }

    public final Integer getLineHeight() {
        return this.lineHeight;
    }

    public final ListContentType getListContentType() {
        return this.listContentType;
    }

    public final Integer getListPosition() {
        return this.listPosition;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final Integer getPaddingTop() {
        return this.paddingTop;
    }

    public final int getStyle() {
        return this.style;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final boolean getTextSelectable() {
        return this.textSelectable;
    }

    public int hashCode() {
        CharSequence charSequence = this.text;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.contentDescription;
        int iHashCode2 = (((((iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + Integer.hashCode(this.style)) * 31) + Integer.hashCode(this.color)) * 31;
        Integer num = this.paddingTop;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxLines;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.icon;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.iconSize;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        ListContentType listContentType = this.listContentType;
        int iHashCode7 = (iHashCode6 + (listContentType == null ? 0 : listContentType.hashCode())) * 31;
        Integer num5 = this.iconRightPadding;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.lineHeight;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.listPosition;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        CharSequence charSequence3 = this.iconContentDescription;
        int iHashCode11 = (iHashCode10 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        Integer num8 = this.gravity;
        return ((((iHashCode11 + (num8 != null ? num8.hashCode() : 0)) * 31) + Boolean.hashCode(this.accessibilityHeading)) * 31) + Boolean.hashCode(this.textSelectable);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.text;
        CharSequence charSequence2 = this.contentDescription;
        int i14 = this.style;
        int i15 = this.color;
        Integer num = this.paddingTop;
        Integer num2 = this.maxLines;
        Integer num3 = this.icon;
        Integer num4 = this.iconSize;
        ListContentType listContentType = this.listContentType;
        Integer num5 = this.iconRightPadding;
        Integer num6 = this.lineHeight;
        Integer num7 = this.listPosition;
        CharSequence charSequence3 = this.iconContentDescription;
        return "UDSTypographyAttrs(text=" + ((Object) charSequence) + ", contentDescription=" + ((Object) charSequence2) + ", style=" + i14 + ", color=" + i15 + ", paddingTop=" + num + ", maxLines=" + num2 + ", icon=" + num3 + ", iconSize=" + num4 + ", listContentType=" + listContentType + ", iconRightPadding=" + num5 + ", lineHeight=" + num6 + ", listPosition=" + num7 + ", iconContentDescription=" + ((Object) charSequence3) + ", gravity=" + this.gravity + ", accessibilityHeading=" + this.accessibilityHeading + ", textSelectable=" + this.textSelectable + ")";
    }

    public /* synthetic */ UDSTypographyAttrs(CharSequence charSequence, CharSequence charSequence2, int i14, int i15, Integer num, Integer num2, Integer num3, Integer num4, ListContentType listContentType, Integer num5, Integer num6, Integer num7, CharSequence charSequence3, Integer num8, boolean z14, boolean z15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? null : charSequence, (i16 & 2) != 0 ? null : charSequence2, i14, i15, (i16 & 16) != 0 ? null : num, (i16 & 32) != 0 ? null : num2, (i16 & 64) != 0 ? null : num3, (i16 & 128) != 0 ? null : num4, (i16 & 256) != 0 ? null : listContentType, (i16 & 512) != 0 ? null : num5, (i16 & 1024) != 0 ? null : num6, (i16 & 2048) != 0 ? null : num7, (i16 & 4096) != 0 ? null : charSequence3, (i16 & Segment.SIZE) != 0 ? null : num8, (i16 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? false : z14, (i16 & 32768) != 0 ? false : z15);
    }
}
