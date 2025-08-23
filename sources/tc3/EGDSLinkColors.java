package tc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSLinkType.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m122960d2 = {"Ltc3/f;", "", "", OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_ICON_COLOR, "inlineTextColor", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: tc3.f, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSLinkColors {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int textColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int iconColor;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int inlineTextColor;

    public EGDSLinkColors(int i14, int i15, int i16) {
        this.textColor = i14;
        this.iconColor = i15;
        this.inlineTextColor = i16;
    }

    /* renamed from: a, reason: from getter */
    public final int getIconColor() {
        return this.iconColor;
    }

    /* renamed from: b, reason: from getter */
    public final int getInlineTextColor() {
        return this.inlineTextColor;
    }

    /* renamed from: c, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSLinkColors)) {
            return false;
        }
        EGDSLinkColors eGDSLinkColors = (EGDSLinkColors) other;
        return this.textColor == eGDSLinkColors.textColor && this.iconColor == eGDSLinkColors.iconColor && this.inlineTextColor == eGDSLinkColors.inlineTextColor;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.textColor) * 31) + Integer.hashCode(this.iconColor)) * 31) + Integer.hashCode(this.inlineTextColor);
    }

    @NotNull
    public String toString() {
        return "EGDSLinkColors(textColor=" + this.textColor + ", iconColor=" + this.iconColor + ", inlineTextColor=" + this.inlineTextColor + ")";
    }
}
