package xb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSButtonSize.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lxb3/j;", "", "", "vertical", "horizontal", "tertiaryOffset", "<init>", "(IILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xb3.j, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSButtonSpacingDimens {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int vertical;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int horizontal;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer tertiaryOffset;

    public EGDSButtonSpacingDimens(int i14, int i15, Integer num) {
        this.vertical = i14;
        this.horizontal = i15;
        this.tertiaryOffset = num;
    }

    /* renamed from: a, reason: from getter */
    public final int getHorizontal() {
        return this.horizontal;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getTertiaryOffset() {
        return this.tertiaryOffset;
    }

    /* renamed from: c, reason: from getter */
    public final int getVertical() {
        return this.vertical;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSButtonSpacingDimens)) {
            return false;
        }
        EGDSButtonSpacingDimens eGDSButtonSpacingDimens = (EGDSButtonSpacingDimens) other;
        return this.vertical == eGDSButtonSpacingDimens.vertical && this.horizontal == eGDSButtonSpacingDimens.horizontal && Intrinsics.m123810e(this.tertiaryOffset, eGDSButtonSpacingDimens.tertiaryOffset);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.vertical) * 31) + Integer.hashCode(this.horizontal)) * 31;
        Integer num = this.tertiaryOffset;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSButtonSpacingDimens(vertical=" + this.vertical + ", horizontal=" + this.horizontal + ", tertiaryOffset=" + this.tertiaryOffset + ")";
    }

    public /* synthetic */ EGDSButtonSpacingDimens(int i14, int i15, Integer num, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, (i16 & 4) != 0 ? null : num);
    }
}
