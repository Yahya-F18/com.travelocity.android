package dl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;

/* compiled from: PriceDetailsLineItemStyle.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ldl2/t;", "", "Lpc3/a;", "iconSize", "Ldl2/l2;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "<init>", "(Lpc3/a;Ldl2/l2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lpc3/a;", "()Lpc3/a;", "b", "Ldl2/l2;", "()Ldl2/l2;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.t, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PriceDetailsLineElementStyle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC59867a iconSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC22351l2 textStyle;

    public PriceDetailsLineElementStyle(@NotNull EnumC59867a iconSize, @NotNull AbstractC22351l2 textStyle) {
        Intrinsics.checkNotNullParameter(iconSize, "iconSize");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        this.iconSize = iconSize;
        this.textStyle = textStyle;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC59867a getIconSize() {
        return this.iconSize;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC22351l2 getTextStyle() {
        return this.textStyle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDetailsLineElementStyle)) {
            return false;
        }
        PriceDetailsLineElementStyle priceDetailsLineElementStyle = (PriceDetailsLineElementStyle) other;
        return this.iconSize == priceDetailsLineElementStyle.iconSize && Intrinsics.m123810e(this.textStyle, priceDetailsLineElementStyle.textStyle);
    }

    public int hashCode() {
        return (this.iconSize.hashCode() * 31) + this.textStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceDetailsLineElementStyle(iconSize=" + this.iconSize + ", textStyle=" + this.textStyle + ")";
    }
}
