package xc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSMoreInfoTriggerTheme.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Lxc3/a;", "", "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "iconFillColor", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSMoreInfoColors {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int textColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int iconFillColor;

    public EGDSMoreInfoColors(int i14, int i15) {
        this.textColor = i14;
        this.iconFillColor = i15;
    }

    /* renamed from: a, reason: from getter */
    public final int getIconFillColor() {
        return this.iconFillColor;
    }

    /* renamed from: b, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSMoreInfoColors)) {
            return false;
        }
        EGDSMoreInfoColors eGDSMoreInfoColors = (EGDSMoreInfoColors) other;
        return this.textColor == eGDSMoreInfoColors.textColor && this.iconFillColor == eGDSMoreInfoColors.iconFillColor;
    }

    public int hashCode() {
        return (Integer.hashCode(this.textColor) * 31) + Integer.hashCode(this.iconFillColor);
    }

    @NotNull
    public String toString() {
        return "EGDSMoreInfoColors(textColor=" + this.textColor + ", iconFillColor=" + this.iconFillColor + ")";
    }
}
