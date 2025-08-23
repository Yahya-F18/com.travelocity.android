package com.expedia.p125lx.infosite.price;

import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInfo.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/lx/infosite/price/PriceInfo;", "", "strikeOut", "", "lead", PillElement.JSON_PROPERTY_LABEL, "isVolumeBasedPricing", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getStrikeOut", "()Ljava/lang/String;", "getLead", "getLabel", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceInfo {
    public static final int $stable = 0;
    private final boolean isVolumeBasedPricing;

    @NotNull
    private final String label;

    @NotNull
    private final String lead;
    private final String strikeOut;

    public PriceInfo(String str, @NotNull String lead, @NotNull String label, boolean z14) {
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(label, "label");
        this.strikeOut = str;
        this.lead = lead;
        this.label = label;
        this.isVolumeBasedPricing = z14;
    }

    public static /* synthetic */ PriceInfo copy$default(PriceInfo priceInfo, String str, String str2, String str3, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceInfo.strikeOut;
        }
        if ((i14 & 2) != 0) {
            str2 = priceInfo.lead;
        }
        if ((i14 & 4) != 0) {
            str3 = priceInfo.label;
        }
        if ((i14 & 8) != 0) {
            z14 = priceInfo.isVolumeBasedPricing;
        }
        return priceInfo.copy(str, str2, str3, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStrikeOut() {
        return this.strikeOut;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLead() {
        return this.lead;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsVolumeBasedPricing() {
        return this.isVolumeBasedPricing;
    }

    @NotNull
    public final PriceInfo copy(String strikeOut, @NotNull String lead, @NotNull String label, boolean isVolumeBasedPricing) {
        Intrinsics.checkNotNullParameter(lead, "lead");
        Intrinsics.checkNotNullParameter(label, "label");
        return new PriceInfo(strikeOut, lead, label, isVolumeBasedPricing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceInfo)) {
            return false;
        }
        PriceInfo priceInfo = (PriceInfo) other;
        return Intrinsics.m123810e(this.strikeOut, priceInfo.strikeOut) && Intrinsics.m123810e(this.lead, priceInfo.lead) && Intrinsics.m123810e(this.label, priceInfo.label) && this.isVolumeBasedPricing == priceInfo.isVolumeBasedPricing;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final String getLead() {
        return this.lead;
    }

    public final String getStrikeOut() {
        return this.strikeOut;
    }

    public int hashCode() {
        String str = this.strikeOut;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.lead.hashCode()) * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.isVolumeBasedPricing);
    }

    public final boolean isVolumeBasedPricing() {
        return this.isVolumeBasedPricing;
    }

    @NotNull
    public String toString() {
        return "PriceInfo(strikeOut=" + this.strikeOut + ", lead=" + this.lead + ", label=" + this.label + ", isVolumeBasedPricing=" + this.isVolumeBasedPricing + ")";
    }
}
