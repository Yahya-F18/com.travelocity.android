package qr1;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rr1.IconVO;

/* compiled from: IconRatingVO.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lqr1/i;", "", "", "ratingValue", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "useAlternateIcon", "Lrr1/c;", "iconVO", "<init>", "(Ljava/lang/Float;Ljava/lang/String;ZLrr1/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Float;", "b", "()Ljava/lang/Float;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "d", "Lrr1/c;", "getIconVO", "()Lrr1/c;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qr1.i, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class IconRatingVO {

    /* renamed from: e */
    public static final int f251162e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Float ratingValue;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean useAlternateIcon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final IconVO iconVO;

    public IconRatingVO() {
        this(null, null, false, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Float getRatingValue() {
        return this.ratingValue;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getUseAlternateIcon() {
        return this.useAlternateIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconRatingVO)) {
            return false;
        }
        IconRatingVO iconRatingVO = (IconRatingVO) other;
        return Intrinsics.m123810e(this.ratingValue, iconRatingVO.ratingValue) && Intrinsics.m123810e(this.accessibility, iconRatingVO.accessibility) && this.useAlternateIcon == iconRatingVO.useAlternateIcon && Intrinsics.m123810e(this.iconVO, iconRatingVO.iconVO);
    }

    public int hashCode() {
        Float f14 = this.ratingValue;
        int iHashCode = (f14 == null ? 0 : f14.hashCode()) * 31;
        String str = this.accessibility;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.useAlternateIcon)) * 31;
        IconVO iconVO = this.iconVO;
        return iHashCode2 + (iconVO != null ? iconVO.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IconRatingVO(ratingValue=" + this.ratingValue + ", accessibility=" + this.accessibility + ", useAlternateIcon=" + this.useAlternateIcon + ", iconVO=" + this.iconVO + ")";
    }

    public IconRatingVO(Float f14, String str, boolean z14, IconVO iconVO) {
        this.ratingValue = f14;
        this.accessibility = str;
        this.useAlternateIcon = z14;
        this.iconVO = iconVO;
    }

    public /* synthetic */ IconRatingVO(Float f14, String str, boolean z14, IconVO iconVO, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : f14, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : iconVO);
    }
}
