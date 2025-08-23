package com.expedia.bookings.data;

import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UDSLinkAttrs.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJR\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0015\u0010\r¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/data/UDSLinkAttrs;", "", "leftIcon", "", "rightIcon", "iconSize", TextNodeElement.JSON_PROPERTY_TEXT, "", TextElement.JSON_PROPERTY_TEXT_SIZE, "paddingTop", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/CharSequence;ILjava/lang/Integer;)V", "getLeftIcon", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRightIcon", "getIconSize", "()I", "getText", "()Ljava/lang/CharSequence;", "getTextSize", "getPaddingTop", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/CharSequence;ILjava/lang/Integer;)Lcom/expedia/bookings/data/UDSLinkAttrs;", "equals", "", "other", "hashCode", "toString", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UDSLinkAttrs {
    private final int iconSize;
    private final Integer leftIcon;
    private final Integer paddingTop;
    private final Integer rightIcon;
    private final CharSequence text;
    private final int textSize;

    public UDSLinkAttrs(Integer num, Integer num2, int i14, CharSequence charSequence, int i15, Integer num3) {
        this.leftIcon = num;
        this.rightIcon = num2;
        this.iconSize = i14;
        this.text = charSequence;
        this.textSize = i15;
        this.paddingTop = num3;
    }

    public static /* synthetic */ UDSLinkAttrs copy$default(UDSLinkAttrs uDSLinkAttrs, Integer num, Integer num2, int i14, CharSequence charSequence, int i15, Integer num3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            num = uDSLinkAttrs.leftIcon;
        }
        if ((i16 & 2) != 0) {
            num2 = uDSLinkAttrs.rightIcon;
        }
        if ((i16 & 4) != 0) {
            i14 = uDSLinkAttrs.iconSize;
        }
        if ((i16 & 8) != 0) {
            charSequence = uDSLinkAttrs.text;
        }
        if ((i16 & 16) != 0) {
            i15 = uDSLinkAttrs.textSize;
        }
        if ((i16 & 32) != 0) {
            num3 = uDSLinkAttrs.paddingTop;
        }
        int i17 = i15;
        Integer num4 = num3;
        return uDSLinkAttrs.copy(num, num2, i14, charSequence, i17, num4);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getRightIcon() {
        return this.rightIcon;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIconSize() {
        return this.iconSize;
    }

    /* renamed from: component4, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTextSize() {
        return this.textSize;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getPaddingTop() {
        return this.paddingTop;
    }

    @NotNull
    public final UDSLinkAttrs copy(Integer leftIcon, Integer rightIcon, int iconSize, CharSequence text, int textSize, Integer paddingTop) {
        return new UDSLinkAttrs(leftIcon, rightIcon, iconSize, text, textSize, paddingTop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UDSLinkAttrs)) {
            return false;
        }
        UDSLinkAttrs uDSLinkAttrs = (UDSLinkAttrs) other;
        return Intrinsics.m123810e(this.leftIcon, uDSLinkAttrs.leftIcon) && Intrinsics.m123810e(this.rightIcon, uDSLinkAttrs.rightIcon) && this.iconSize == uDSLinkAttrs.iconSize && Intrinsics.m123810e(this.text, uDSLinkAttrs.text) && this.textSize == uDSLinkAttrs.textSize && Intrinsics.m123810e(this.paddingTop, uDSLinkAttrs.paddingTop);
    }

    public final int getIconSize() {
        return this.iconSize;
    }

    public final Integer getLeftIcon() {
        return this.leftIcon;
    }

    public final Integer getPaddingTop() {
        return this.paddingTop;
    }

    public final Integer getRightIcon() {
        return this.rightIcon;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final int getTextSize() {
        return this.textSize;
    }

    public int hashCode() {
        Integer num = this.leftIcon;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.rightIcon;
        int iHashCode2 = (((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + Integer.hashCode(this.iconSize)) * 31;
        CharSequence charSequence = this.text;
        int iHashCode3 = (((iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31) + Integer.hashCode(this.textSize)) * 31;
        Integer num3 = this.paddingTop;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        Integer num = this.leftIcon;
        Integer num2 = this.rightIcon;
        int i14 = this.iconSize;
        CharSequence charSequence = this.text;
        return "UDSLinkAttrs(leftIcon=" + num + ", rightIcon=" + num2 + ", iconSize=" + i14 + ", text=" + ((Object) charSequence) + ", textSize=" + this.textSize + ", paddingTop=" + this.paddingTop + ")";
    }

    public /* synthetic */ UDSLinkAttrs(Integer num, Integer num2, int i14, CharSequence charSequence, int i15, Integer num3, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? null : num, (i16 & 2) != 0 ? null : num2, i14, (i16 & 8) != 0 ? null : charSequence, i15, (i16 & 32) != 0 ? null : num3);
    }
}
