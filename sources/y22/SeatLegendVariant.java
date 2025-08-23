package y22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.pa1;
import org.jetbrains.annotations.NotNull;
import p714wr.EGDSStylizedTextFragment;
import re.IconFragment;

/* compiled from: LegendData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b\u0017\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b\u001e\u0010%¨\u0006&"}, m122960d2 = {"Ly22/s;", "", "", "legendText", "Lwr/h1;", "seatText", "contentDescription", "Lre/kx;", IconElement.JSON_PROPERTY_ICON, "Lmd0/pa1;", "cellTheme", "", "hasBorder", "<init>", "(Ljava/lang/String;Lwr/h1;Ljava/lang/String;Lre/kx;Lmd0/pa1;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lwr/h1;", PhoneLaunchActivity.TAG, "()Lwr/h1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lre/kx;", "()Lre/kx;", "Lmd0/pa1;", "()Lmd0/pa1;", "Z", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y22.s, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SeatLegendVariant {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String legendText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSStylizedTextFragment seatText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final IconFragment icon;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final pa1 cellTheme;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean hasBorder;

    public SeatLegendVariant(@NotNull String legendText, EGDSStylizedTextFragment eGDSStylizedTextFragment, String str, IconFragment iconFragment, pa1 pa1Var, boolean z14) {
        Intrinsics.checkNotNullParameter(legendText, "legendText");
        this.legendText = legendText;
        this.seatText = eGDSStylizedTextFragment;
        this.contentDescription = str;
        this.icon = iconFragment;
        this.cellTheme = pa1Var;
        this.hasBorder = z14;
    }

    /* renamed from: a, reason: from getter */
    public final pa1 getCellTheme() {
        return this.cellTheme;
    }

    /* renamed from: b, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getHasBorder() {
        return this.hasBorder;
    }

    /* renamed from: d, reason: from getter */
    public final IconFragment getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLegendText() {
        return this.legendText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatLegendVariant)) {
            return false;
        }
        SeatLegendVariant seatLegendVariant = (SeatLegendVariant) other;
        return Intrinsics.m123810e(this.legendText, seatLegendVariant.legendText) && Intrinsics.m123810e(this.seatText, seatLegendVariant.seatText) && Intrinsics.m123810e(this.contentDescription, seatLegendVariant.contentDescription) && Intrinsics.m123810e(this.icon, seatLegendVariant.icon) && this.cellTheme == seatLegendVariant.cellTheme && this.hasBorder == seatLegendVariant.hasBorder;
    }

    /* renamed from: f, reason: from getter */
    public final EGDSStylizedTextFragment getSeatText() {
        return this.seatText;
    }

    public int hashCode() {
        int iHashCode = this.legendText.hashCode() * 31;
        EGDSStylizedTextFragment eGDSStylizedTextFragment = this.seatText;
        int iHashCode2 = (iHashCode + (eGDSStylizedTextFragment == null ? 0 : eGDSStylizedTextFragment.hashCode())) * 31;
        String str = this.contentDescription;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        IconFragment iconFragment = this.icon;
        int iHashCode4 = (iHashCode3 + (iconFragment == null ? 0 : iconFragment.hashCode())) * 31;
        pa1 pa1Var = this.cellTheme;
        return ((iHashCode4 + (pa1Var != null ? pa1Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasBorder);
    }

    @NotNull
    public String toString() {
        return "SeatLegendVariant(legendText=" + this.legendText + ", seatText=" + this.seatText + ", contentDescription=" + this.contentDescription + ", icon=" + this.icon + ", cellTheme=" + this.cellTheme + ", hasBorder=" + this.hasBorder + ")";
    }
}
