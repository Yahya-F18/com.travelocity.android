package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageFee.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/BaggageInfoAirlineUrl;", "", "hyperlinkText", "", "hyperlinkValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHyperlinkText", "()Ljava/lang/String;", "getHyperlinkValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BaggageInfoAirlineUrl {
    private final String hyperlinkText;
    private final String hyperlinkValue;

    public BaggageInfoAirlineUrl(String str, String str2) {
        this.hyperlinkText = str;
        this.hyperlinkValue = str2;
    }

    public static /* synthetic */ BaggageInfoAirlineUrl copy$default(BaggageInfoAirlineUrl baggageInfoAirlineUrl, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = baggageInfoAirlineUrl.hyperlinkText;
        }
        if ((i14 & 2) != 0) {
            str2 = baggageInfoAirlineUrl.hyperlinkValue;
        }
        return baggageInfoAirlineUrl.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHyperlinkText() {
        return this.hyperlinkText;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHyperlinkValue() {
        return this.hyperlinkValue;
    }

    @NotNull
    public final BaggageInfoAirlineUrl copy(String hyperlinkText, String hyperlinkValue) {
        return new BaggageInfoAirlineUrl(hyperlinkText, hyperlinkValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaggageInfoAirlineUrl)) {
            return false;
        }
        BaggageInfoAirlineUrl baggageInfoAirlineUrl = (BaggageInfoAirlineUrl) other;
        return Intrinsics.m123810e(this.hyperlinkText, baggageInfoAirlineUrl.hyperlinkText) && Intrinsics.m123810e(this.hyperlinkValue, baggageInfoAirlineUrl.hyperlinkValue);
    }

    public final String getHyperlinkText() {
        return this.hyperlinkText;
    }

    public final String getHyperlinkValue() {
        return this.hyperlinkValue;
    }

    public int hashCode() {
        String str = this.hyperlinkText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hyperlinkValue;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BaggageInfoAirlineUrl(hyperlinkText=" + this.hyperlinkText + ", hyperlinkValue=" + this.hyperlinkValue + ")";
    }
}
