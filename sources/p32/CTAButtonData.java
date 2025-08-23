package p32;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import md0.s11;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, m122960d2 = {"Lp32/i;", "", "", PillElement.JSON_PROPERTY_LABEL, "Lmd0/cl0;", "buttonStyle", "Lmd0/s11;", OTUXParamsKeys.OT_UX_WIDTH, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Lmd0/cl0;Lmd0/s11;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/cl0;", "()Lmd0/cl0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/s11;", "()Lmd0/s11;", "d", "getAccessibility", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CTAButtonData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final cl0 buttonStyle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final s11 width;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibility;

    public CTAButtonData(@NotNull String label, @NotNull cl0 buttonStyle, @NotNull s11 width, String str) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(width, "width");
        this.label = label;
        this.buttonStyle = buttonStyle;
        this.width = width;
        this.accessibility = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final cl0 getButtonStyle() {
        return this.buttonStyle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final s11 getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CTAButtonData)) {
            return false;
        }
        CTAButtonData cTAButtonData = (CTAButtonData) other;
        return Intrinsics.m123810e(this.label, cTAButtonData.label) && this.buttonStyle == cTAButtonData.buttonStyle && this.width == cTAButtonData.width && Intrinsics.m123810e(this.accessibility, cTAButtonData.accessibility);
    }

    public int hashCode() {
        int iHashCode = ((((this.label.hashCode() * 31) + this.buttonStyle.hashCode()) * 31) + this.width.hashCode()) * 31;
        String str = this.accessibility;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "CTAButtonData(label=" + this.label + ", buttonStyle=" + this.buttonStyle + ", width=" + this.width + ", accessibility=" + this.accessibility + ")";
    }

    public /* synthetic */ CTAButtonData(String str, cl0 cl0Var, s11 s11Var, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? cl0.f189242g : cl0Var, (i14 & 4) != 0 ? s11.f199553h : s11Var, (i14 & 8) != 0 ? null : str2);
    }
}
