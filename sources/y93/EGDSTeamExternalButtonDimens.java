package y93;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamExternalButtonSize.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001a¨\u0006%"}, m122960d2 = {"Ly93/d;", "", "", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "Ly93/f;", "spacing", "touchTargetSize", "cornerRadius", "elevation", "<init>", "(ILjava/lang/Integer;Ly93/f;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/Integer;", "getWidth", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly93/f;", "getSpacing", "()Ly93/f;", "d", "getTouchTargetSize", "e", "getCornerRadius", PhoneLaunchActivity.TAG, "getElevation", "checkout_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: y93.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTeamExternalButtonDimens {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int height;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer width;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSTeamExternalButtonSpacing spacing;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer touchTargetSize;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer cornerRadius;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer elevation;

    public EGDSTeamExternalButtonDimens(int i14, Integer num, EGDSTeamExternalButtonSpacing eGDSTeamExternalButtonSpacing, Integer num2, Integer num3, Integer num4) {
        this.height = i14;
        this.width = num;
        this.spacing = eGDSTeamExternalButtonSpacing;
        this.touchTargetSize = num2;
        this.cornerRadius = num3;
        this.elevation = num4;
    }

    /* renamed from: a, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamExternalButtonDimens)) {
            return false;
        }
        EGDSTeamExternalButtonDimens eGDSTeamExternalButtonDimens = (EGDSTeamExternalButtonDimens) other;
        return this.height == eGDSTeamExternalButtonDimens.height && Intrinsics.m123810e(this.width, eGDSTeamExternalButtonDimens.width) && Intrinsics.m123810e(this.spacing, eGDSTeamExternalButtonDimens.spacing) && Intrinsics.m123810e(this.touchTargetSize, eGDSTeamExternalButtonDimens.touchTargetSize) && Intrinsics.m123810e(this.cornerRadius, eGDSTeamExternalButtonDimens.cornerRadius) && Intrinsics.m123810e(this.elevation, eGDSTeamExternalButtonDimens.elevation);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.height) * 31;
        Integer num = this.width;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        EGDSTeamExternalButtonSpacing eGDSTeamExternalButtonSpacing = this.spacing;
        int iHashCode3 = (iHashCode2 + (eGDSTeamExternalButtonSpacing == null ? 0 : eGDSTeamExternalButtonSpacing.hashCode())) * 31;
        Integer num2 = this.touchTargetSize;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.cornerRadius;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.elevation;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamExternalButtonDimens(height=" + this.height + ", width=" + this.width + ", spacing=" + this.spacing + ", touchTargetSize=" + this.touchTargetSize + ", cornerRadius=" + this.cornerRadius + ", elevation=" + this.elevation + ")";
    }

    public /* synthetic */ EGDSTeamExternalButtonDimens(int i14, Integer num, EGDSTeamExternalButtonSpacing eGDSTeamExternalButtonSpacing, Integer num2, Integer num3, Integer num4, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? null : num, (i15 & 4) != 0 ? null : eGDSTeamExternalButtonSpacing, (i15 & 8) != 0 ? null : num2, (i15 & 16) != 0 ? null : num3, (i15 & 32) != 0 ? null : num4);
    }
}
