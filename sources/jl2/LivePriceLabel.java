package jl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItem.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, m122960d2 = {"Ljl2/d;", "Ljava/io/Serializable;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Ljl2/f;", "iconText", "styledText", "<init>", "(Ljava/lang/String;Ljl2/f;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljl2/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljl2/f;", PhoneLaunchActivity.TAG, "b", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LivePriceLabel implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LivePriceTextIcon iconText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String styledText;

    public LivePriceLabel() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final LivePriceTextIcon getIconText() {
        return this.iconText;
    }

    /* renamed from: b, reason: from getter */
    public final String getStyledText() {
        return this.styledText;
    }

    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivePriceLabel)) {
            return false;
        }
        LivePriceLabel livePriceLabel = (LivePriceLabel) other;
        return Intrinsics.m123810e(this.text, livePriceLabel.text) && Intrinsics.m123810e(this.iconText, livePriceLabel.iconText) && Intrinsics.m123810e(this.styledText, livePriceLabel.styledText);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LivePriceTextIcon livePriceTextIcon = this.iconText;
        int iHashCode2 = (iHashCode + (livePriceTextIcon == null ? 0 : livePriceTextIcon.hashCode())) * 31;
        String str2 = this.styledText;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LivePriceLabel(text=" + this.text + ", iconText=" + this.iconText + ", styledText=" + this.styledText + ")";
    }

    public LivePriceLabel(String str, LivePriceTextIcon livePriceTextIcon, String str2) {
        this.text = str;
        this.iconText = livePriceTextIcon;
        this.styledText = str2;
    }

    public /* synthetic */ LivePriceLabel(String str, LivePriceTextIcon livePriceTextIcon, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : livePriceTextIcon, (i14 & 4) != 0 ? null : str2);
    }
}
