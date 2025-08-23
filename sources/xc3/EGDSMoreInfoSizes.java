package xc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSMoreInfoTriggerSize.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"Lxc3/b;", "", "", OTUXParamsKeys.OT_UX_FONT_SIZE, "lineHeight", "spaceBetween", "iconSizing", "iconContainerHeight", "<init>", "(IIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getFontSize", "b", "getLineHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xc3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSMoreInfoSizes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int fontSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int lineHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int spaceBetween;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int iconSizing;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int iconContainerHeight;

    public EGDSMoreInfoSizes(int i14, int i15, int i16, int i17, int i18) {
        this.fontSize = i14;
        this.lineHeight = i15;
        this.spaceBetween = i16;
        this.iconSizing = i17;
        this.iconContainerHeight = i18;
    }

    /* renamed from: a, reason: from getter */
    public final int getIconContainerHeight() {
        return this.iconContainerHeight;
    }

    /* renamed from: b, reason: from getter */
    public final int getIconSizing() {
        return this.iconSizing;
    }

    /* renamed from: c, reason: from getter */
    public final int getSpaceBetween() {
        return this.spaceBetween;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSMoreInfoSizes)) {
            return false;
        }
        EGDSMoreInfoSizes eGDSMoreInfoSizes = (EGDSMoreInfoSizes) other;
        return this.fontSize == eGDSMoreInfoSizes.fontSize && this.lineHeight == eGDSMoreInfoSizes.lineHeight && this.spaceBetween == eGDSMoreInfoSizes.spaceBetween && this.iconSizing == eGDSMoreInfoSizes.iconSizing && this.iconContainerHeight == eGDSMoreInfoSizes.iconContainerHeight;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.fontSize) * 31) + Integer.hashCode(this.lineHeight)) * 31) + Integer.hashCode(this.spaceBetween)) * 31) + Integer.hashCode(this.iconSizing)) * 31) + Integer.hashCode(this.iconContainerHeight);
    }

    @NotNull
    public String toString() {
        return "EGDSMoreInfoSizes(fontSize=" + this.fontSize + ", lineHeight=" + this.lineHeight + ", spaceBetween=" + this.spaceBetween + ", iconSizing=" + this.iconSizing + ", iconContainerHeight=" + this.iconContainerHeight + ")";
    }
}
