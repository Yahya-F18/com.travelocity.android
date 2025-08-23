package com.expedia.flights.search.params;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: FlightsRateDetailsMetaParams.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/search/params/FlightsRateDetailsMetaParams;", "Lcom/expedia/flights/search/params/FlightsMetaParams;", "journeyIdentifier", "", AppsFlyerConstants.PRICE, "", "currencyCode", "piid", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;)V", "getJourneyIdentifier", "()Ljava/lang/String;", "setJourneyIdentifier", "(Ljava/lang/String;)V", "getPrice", "()Ljava/lang/Float;", "setPrice", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getCurrencyCode", "setCurrencyCode", "getPiid", "setPiid", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsRateDetailsMetaParams extends FlightsMetaParams {
    public static final int $stable = 8;
    private String currencyCode;
    private String journeyIdentifier;
    private String piid;
    private Float price;

    public FlightsRateDetailsMetaParams() {
        this(null, null, null, null, 15, null);
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getJourneyIdentifier() {
        return this.journeyIdentifier;
    }

    public final String getPiid() {
        return this.piid;
    }

    public final Float getPrice() {
        return this.price;
    }

    public final void setCurrencyCode(String str) {
        this.currencyCode = str;
    }

    public final void setJourneyIdentifier(String str) {
        this.journeyIdentifier = str;
    }

    public final void setPiid(String str) {
        this.piid = str;
    }

    public final void setPrice(Float f14) {
        this.price = f14;
    }

    public /* synthetic */ FlightsRateDetailsMetaParams(String str, Float f14, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : f14, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsRateDetailsMetaParams(String str, Float f14, String str2, String str3) {
        super(null, 1, 0 == true ? 1 : 0);
        this.journeyIdentifier = str;
        this.price = f14;
        this.currencyCode = str2;
        this.piid = str3;
    }
}
