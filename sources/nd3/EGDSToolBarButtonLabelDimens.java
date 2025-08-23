package nd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolBarButton.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lnd3/l;", "", "", OTUXParamsKeys.OT_UX_FONT_SIZE, "lineHeight", "fontWeight", "<init>", "(III)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getFontSize", "b", "getLineHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getFontWeight", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.l, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSToolBarButtonLabelDimens {

    /* renamed from: d */
    public static final int f217426d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int fontSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int lineHeight;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int fontWeight;

    public EGDSToolBarButtonLabelDimens(int i14, int i15, int i16) {
        this.fontSize = i14;
        this.lineHeight = i15;
        this.fontWeight = i16;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSToolBarButtonLabelDimens)) {
            return false;
        }
        EGDSToolBarButtonLabelDimens eGDSToolBarButtonLabelDimens = (EGDSToolBarButtonLabelDimens) other;
        return this.fontSize == eGDSToolBarButtonLabelDimens.fontSize && this.lineHeight == eGDSToolBarButtonLabelDimens.lineHeight && this.fontWeight == eGDSToolBarButtonLabelDimens.fontWeight;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.fontSize) * 31) + Integer.hashCode(this.lineHeight)) * 31) + Integer.hashCode(this.fontWeight);
    }

    @NotNull
    public String toString() {
        return "EGDSToolBarButtonLabelDimens(fontSize=" + this.fontSize + ", lineHeight=" + this.lineHeight + ", fontWeight=" + this.fontWeight + ")";
    }
}
