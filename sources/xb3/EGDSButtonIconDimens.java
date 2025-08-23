package xb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSButtonSize.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lxb3/e;", "", "", "iconSize", "iconSpacing", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xb3.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSButtonIconDimens {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int iconSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer iconSpacing;

    public EGDSButtonIconDimens(int i14, Integer num) {
        this.iconSize = i14;
        this.iconSpacing = num;
    }

    /* renamed from: a, reason: from getter */
    public final int getIconSize() {
        return this.iconSize;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getIconSpacing() {
        return this.iconSpacing;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSButtonIconDimens)) {
            return false;
        }
        EGDSButtonIconDimens eGDSButtonIconDimens = (EGDSButtonIconDimens) other;
        return this.iconSize == eGDSButtonIconDimens.iconSize && Intrinsics.m123810e(this.iconSpacing, eGDSButtonIconDimens.iconSpacing);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.iconSize) * 31;
        Integer num = this.iconSpacing;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSButtonIconDimens(iconSize=" + this.iconSize + ", iconSpacing=" + this.iconSpacing + ")";
    }

    public /* synthetic */ EGDSButtonIconDimens(int i14, Integer num, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? null : num);
    }
}
