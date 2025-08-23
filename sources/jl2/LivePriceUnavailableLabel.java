package jl2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItem.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Ljl2/g;", "Ljl2/p0;", "Ljava/io/Serializable;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Ljl2/p;", IconElement.JSON_PROPERTY_ICON, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljl2/p;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Ljl2/p;", "b", "()Ljl2/p;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.g, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LivePriceUnavailableLabel extends C37102p0 implements Serializable {

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PriceInsightIcon icon;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePriceUnavailableLabel(@NotNull String text, PriceInsightIcon priceInsightIcon, @NotNull String accessibility) {
        super(text, priceInsightIcon, accessibility);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        this.text = text;
        this.icon = priceInsightIcon;
        this.accessibility = accessibility;
    }

    @Override // jl2.C37102p0
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getAccessibility() {
        return this.accessibility;
    }

    @Override // jl2.C37102p0
    /* renamed from: b, reason: from getter */
    public PriceInsightIcon getIcon() {
        return this.icon;
    }

    @Override // jl2.C37102p0
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivePriceUnavailableLabel)) {
            return false;
        }
        LivePriceUnavailableLabel livePriceUnavailableLabel = (LivePriceUnavailableLabel) other;
        return Intrinsics.m123810e(this.text, livePriceUnavailableLabel.text) && Intrinsics.m123810e(this.icon, livePriceUnavailableLabel.icon) && Intrinsics.m123810e(this.accessibility, livePriceUnavailableLabel.accessibility);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        PriceInsightIcon priceInsightIcon = this.icon;
        return ((iHashCode + (priceInsightIcon == null ? 0 : priceInsightIcon.hashCode())) * 31) + this.accessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "LivePriceUnavailableLabel(text=" + this.text + ", icon=" + this.icon + ", accessibility=" + this.accessibility + ")";
    }
}
