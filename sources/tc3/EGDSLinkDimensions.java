package tc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSLinkSize.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\r¨\u0006\u0017"}, m122960d2 = {"Ltc3/g;", "", "", OTUXParamsKeys.OT_UX_FONT_SIZE, "lineHeight", "iconSize", "iconSpacing", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.g, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSLinkDimensions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int fontSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int lineHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int iconSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int iconSpacing;

    public EGDSLinkDimensions(int i14, int i15, int i16, int i17) {
        this.fontSize = i14;
        this.lineHeight = i15;
        this.iconSize = i16;
        this.iconSpacing = i17;
    }

    /* renamed from: a, reason: from getter */
    public final int getFontSize() {
        return this.fontSize;
    }

    /* renamed from: b, reason: from getter */
    public final int getIconSize() {
        return this.iconSize;
    }

    /* renamed from: c, reason: from getter */
    public final int getIconSpacing() {
        return this.iconSpacing;
    }

    /* renamed from: d, reason: from getter */
    public final int getLineHeight() {
        return this.lineHeight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSLinkDimensions)) {
            return false;
        }
        EGDSLinkDimensions eGDSLinkDimensions = (EGDSLinkDimensions) other;
        return this.fontSize == eGDSLinkDimensions.fontSize && this.lineHeight == eGDSLinkDimensions.lineHeight && this.iconSize == eGDSLinkDimensions.iconSize && this.iconSpacing == eGDSLinkDimensions.iconSpacing;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.fontSize) * 31) + Integer.hashCode(this.lineHeight)) * 31) + Integer.hashCode(this.iconSize)) * 31) + Integer.hashCode(this.iconSpacing);
    }

    @NotNull
    public String toString() {
        return "EGDSLinkDimensions(fontSize=" + this.fontSize + ", lineHeight=" + this.lineHeight + ", iconSize=" + this.iconSize + ", iconSpacing=" + this.iconSpacing + ")";
    }
}
