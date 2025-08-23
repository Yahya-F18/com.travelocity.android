package xe3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lxe3/e;", "", "Lmd3/a;", "egdsTextStyle", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lmd3/a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd3/a;", "()Lmd3/a;", "b", "Ljava/lang/String;", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.e, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class LegendLabel {

    /* renamed from: c */
    public static final int f341242c = AbstractC52073a.f208120e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a egdsTextStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    public LegendLabel(@NotNull AbstractC52073a egdsTextStyle, @NotNull String text) {
        Intrinsics.checkNotNullParameter(egdsTextStyle, "egdsTextStyle");
        Intrinsics.checkNotNullParameter(text, "text");
        this.egdsTextStyle = egdsTextStyle;
        this.text = text;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC52073a getEgdsTextStyle() {
        return this.egdsTextStyle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegendLabel)) {
            return false;
        }
        LegendLabel legendLabel = (LegendLabel) other;
        return Intrinsics.m123810e(this.egdsTextStyle, legendLabel.egdsTextStyle) && Intrinsics.m123810e(this.text, legendLabel.text);
    }

    public int hashCode() {
        return (this.egdsTextStyle.hashCode() * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "LegendLabel(egdsTextStyle=" + this.egdsTextStyle + ", text=" + this.text + ")";
    }
}
