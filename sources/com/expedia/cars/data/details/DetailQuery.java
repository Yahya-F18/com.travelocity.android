package com.expedia.cars.data.details;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: DetailQuery.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b?\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bõ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0017HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0017HÆ\u0003Jª\u0002\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u0017HÆ\u0001¢\u0006\u0002\u0010SJ\u0013\u0010T\u001a\u00020\u00172\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020WHÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010$\u001a\u0004\b&\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010$\u001a\u0004\b(\u0010#R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010 R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010 R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010 R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010 R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 R\u0011\u0010\u001c\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u00105¨\u0006Y"}, m122960d2 = {"Lcom/expedia/cars/data/details/DetailQuery;", "", "piid", "", "offerQualifiers", "totalPriceShown", "", "dailyPriceShown", "referenceTotalShown", "searchKey", "avgCatPR", "selSpEq", "date1", "date2", "dpln", "drid1", "locn", "loc2", "time1", "time2", "pwaDialog", "searchUrl", "needAncillaryBundles", "", CarSearchUrlQueryParams.PARAM_PICK_UP_LATITUDE, CarSearchUrlQueryParams.PARAM_PICK_UP_LONGITUDE, CarSearchUrlQueryParams.PARAM_DROP_OFF_LATITUDE, CarSearchUrlQueryParams.PARAM_DROP_OFF_LONGITUDE, "isOffAirport", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getPiid", "()Ljava/lang/String;", "getOfferQualifiers", "getTotalPriceShown", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDailyPriceShown", "getReferenceTotalShown", "getSearchKey", "getAvgCatPR", "getSelSpEq", "getDate1", "getDate2", "getDpln", "getDrid1", "getLocn", "getLoc2", "getTime1", "getTime2", "getPwaDialog", "getSearchUrl", "getNeedAncillaryBundles", "()Z", "getOlat", "getOlon", "getDlat", "getDlon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/expedia/cars/data/details/DetailQuery;", "equals", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DetailQuery {
    public static final int $stable = 0;
    private final Float avgCatPR;
    private final Float dailyPriceShown;
    private final String date1;
    private final String date2;
    private final String dlat;
    private final String dlon;
    private final String dpln;
    private final String drid1;
    private final boolean isOffAirport;
    private final String loc2;
    private final String locn;
    private final boolean needAncillaryBundles;
    private final String offerQualifiers;
    private final String olat;
    private final String olon;
    private final String piid;
    private final String pwaDialog;
    private final Float referenceTotalShown;
    private final String searchKey;
    private final String searchUrl;
    private final String selSpEq;
    private final String time1;
    private final String time2;
    private final Float totalPriceShown;

    public DetailQuery(String str, String str2, Float f14, Float f15, Float f16, String str3, Float f17, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z14, String str15, String str16, String str17, String str18, boolean z15) {
        this.piid = str;
        this.offerQualifiers = str2;
        this.totalPriceShown = f14;
        this.dailyPriceShown = f15;
        this.referenceTotalShown = f16;
        this.searchKey = str3;
        this.avgCatPR = f17;
        this.selSpEq = str4;
        this.date1 = str5;
        this.date2 = str6;
        this.dpln = str7;
        this.drid1 = str8;
        this.locn = str9;
        this.loc2 = str10;
        this.time1 = str11;
        this.time2 = str12;
        this.pwaDialog = str13;
        this.searchUrl = str14;
        this.needAncillaryBundles = z14;
        this.olat = str15;
        this.olon = str16;
        this.dlat = str17;
        this.dlon = str18;
        this.isOffAirport = z15;
    }

    public static /* synthetic */ DetailQuery copy$default(DetailQuery detailQuery, String str, String str2, Float f14, Float f15, Float f16, String str3, Float f17, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z14, String str15, String str16, String str17, String str18, boolean z15, int i14, Object obj) {
        boolean z16;
        String str19;
        String str20 = (i14 & 1) != 0 ? detailQuery.piid : str;
        String str21 = (i14 & 2) != 0 ? detailQuery.offerQualifiers : str2;
        Float f18 = (i14 & 4) != 0 ? detailQuery.totalPriceShown : f14;
        Float f19 = (i14 & 8) != 0 ? detailQuery.dailyPriceShown : f15;
        Float f24 = (i14 & 16) != 0 ? detailQuery.referenceTotalShown : f16;
        String str22 = (i14 & 32) != 0 ? detailQuery.searchKey : str3;
        Float f25 = (i14 & 64) != 0 ? detailQuery.avgCatPR : f17;
        String str23 = (i14 & 128) != 0 ? detailQuery.selSpEq : str4;
        String str24 = (i14 & 256) != 0 ? detailQuery.date1 : str5;
        String str25 = (i14 & 512) != 0 ? detailQuery.date2 : str6;
        String str26 = (i14 & 1024) != 0 ? detailQuery.dpln : str7;
        String str27 = (i14 & 2048) != 0 ? detailQuery.drid1 : str8;
        String str28 = (i14 & 4096) != 0 ? detailQuery.locn : str9;
        String str29 = (i14 & Segment.SIZE) != 0 ? detailQuery.loc2 : str10;
        String str30 = str20;
        String str31 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? detailQuery.time1 : str11;
        String str32 = (i14 & 32768) != 0 ? detailQuery.time2 : str12;
        String str33 = (i14 & 65536) != 0 ? detailQuery.pwaDialog : str13;
        String str34 = (i14 & 131072) != 0 ? detailQuery.searchUrl : str14;
        boolean z17 = (i14 & 262144) != 0 ? detailQuery.needAncillaryBundles : z14;
        String str35 = (i14 & 524288) != 0 ? detailQuery.olat : str15;
        String str36 = (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? detailQuery.olon : str16;
        String str37 = (i14 & 2097152) != 0 ? detailQuery.dlat : str17;
        String str38 = (i14 & 4194304) != 0 ? detailQuery.dlon : str18;
        if ((i14 & 8388608) != 0) {
            str19 = str38;
            z16 = detailQuery.isOffAirport;
        } else {
            z16 = z15;
            str19 = str38;
        }
        return detailQuery.copy(str30, str21, f18, f19, f24, str22, f25, str23, str24, str25, str26, str27, str28, str29, str31, str32, str33, str34, z17, str35, str36, str37, str19, z16);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPiid() {
        return this.piid;
    }

    /* renamed from: component10, reason: from getter */
    public final String getDate2() {
        return this.date2;
    }

    /* renamed from: component11, reason: from getter */
    public final String getDpln() {
        return this.dpln;
    }

    /* renamed from: component12, reason: from getter */
    public final String getDrid1() {
        return this.drid1;
    }

    /* renamed from: component13, reason: from getter */
    public final String getLocn() {
        return this.locn;
    }

    /* renamed from: component14, reason: from getter */
    public final String getLoc2() {
        return this.loc2;
    }

    /* renamed from: component15, reason: from getter */
    public final String getTime1() {
        return this.time1;
    }

    /* renamed from: component16, reason: from getter */
    public final String getTime2() {
        return this.time2;
    }

    /* renamed from: component17, reason: from getter */
    public final String getPwaDialog() {
        return this.pwaDialog;
    }

    /* renamed from: component18, reason: from getter */
    public final String getSearchUrl() {
        return this.searchUrl;
    }

    /* renamed from: component19, reason: from getter */
    public final boolean getNeedAncillaryBundles() {
        return this.needAncillaryBundles;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOfferQualifiers() {
        return this.offerQualifiers;
    }

    /* renamed from: component20, reason: from getter */
    public final String getOlat() {
        return this.olat;
    }

    /* renamed from: component21, reason: from getter */
    public final String getOlon() {
        return this.olon;
    }

    /* renamed from: component22, reason: from getter */
    public final String getDlat() {
        return this.dlat;
    }

    /* renamed from: component23, reason: from getter */
    public final String getDlon() {
        return this.dlon;
    }

    /* renamed from: component24, reason: from getter */
    public final boolean getIsOffAirport() {
        return this.isOffAirport;
    }

    /* renamed from: component3, reason: from getter */
    public final Float getTotalPriceShown() {
        return this.totalPriceShown;
    }

    /* renamed from: component4, reason: from getter */
    public final Float getDailyPriceShown() {
        return this.dailyPriceShown;
    }

    /* renamed from: component5, reason: from getter */
    public final Float getReferenceTotalShown() {
        return this.referenceTotalShown;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSearchKey() {
        return this.searchKey;
    }

    /* renamed from: component7, reason: from getter */
    public final Float getAvgCatPR() {
        return this.avgCatPR;
    }

    /* renamed from: component8, reason: from getter */
    public final String getSelSpEq() {
        return this.selSpEq;
    }

    /* renamed from: component9, reason: from getter */
    public final String getDate1() {
        return this.date1;
    }

    @NotNull
    public final DetailQuery copy(String piid, String offerQualifiers, Float totalPriceShown, Float dailyPriceShown, Float referenceTotalShown, String searchKey, Float avgCatPR, String selSpEq, String date1, String date2, String dpln, String drid1, String locn, String loc2, String time1, String time2, String pwaDialog, String searchUrl, boolean needAncillaryBundles, String olat, String olon, String dlat, String dlon, boolean isOffAirport) {
        return new DetailQuery(piid, offerQualifiers, totalPriceShown, dailyPriceShown, referenceTotalShown, searchKey, avgCatPR, selSpEq, date1, date2, dpln, drid1, locn, loc2, time1, time2, pwaDialog, searchUrl, needAncillaryBundles, olat, olon, dlat, dlon, isOffAirport);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailQuery)) {
            return false;
        }
        DetailQuery detailQuery = (DetailQuery) other;
        return Intrinsics.m123810e(this.piid, detailQuery.piid) && Intrinsics.m123810e(this.offerQualifiers, detailQuery.offerQualifiers) && Intrinsics.m123810e(this.totalPriceShown, detailQuery.totalPriceShown) && Intrinsics.m123810e(this.dailyPriceShown, detailQuery.dailyPriceShown) && Intrinsics.m123810e(this.referenceTotalShown, detailQuery.referenceTotalShown) && Intrinsics.m123810e(this.searchKey, detailQuery.searchKey) && Intrinsics.m123810e(this.avgCatPR, detailQuery.avgCatPR) && Intrinsics.m123810e(this.selSpEq, detailQuery.selSpEq) && Intrinsics.m123810e(this.date1, detailQuery.date1) && Intrinsics.m123810e(this.date2, detailQuery.date2) && Intrinsics.m123810e(this.dpln, detailQuery.dpln) && Intrinsics.m123810e(this.drid1, detailQuery.drid1) && Intrinsics.m123810e(this.locn, detailQuery.locn) && Intrinsics.m123810e(this.loc2, detailQuery.loc2) && Intrinsics.m123810e(this.time1, detailQuery.time1) && Intrinsics.m123810e(this.time2, detailQuery.time2) && Intrinsics.m123810e(this.pwaDialog, detailQuery.pwaDialog) && Intrinsics.m123810e(this.searchUrl, detailQuery.searchUrl) && this.needAncillaryBundles == detailQuery.needAncillaryBundles && Intrinsics.m123810e(this.olat, detailQuery.olat) && Intrinsics.m123810e(this.olon, detailQuery.olon) && Intrinsics.m123810e(this.dlat, detailQuery.dlat) && Intrinsics.m123810e(this.dlon, detailQuery.dlon) && this.isOffAirport == detailQuery.isOffAirport;
    }

    public final Float getAvgCatPR() {
        return this.avgCatPR;
    }

    public final Float getDailyPriceShown() {
        return this.dailyPriceShown;
    }

    public final String getDate1() {
        return this.date1;
    }

    public final String getDate2() {
        return this.date2;
    }

    public final String getDlat() {
        return this.dlat;
    }

    public final String getDlon() {
        return this.dlon;
    }

    public final String getDpln() {
        return this.dpln;
    }

    public final String getDrid1() {
        return this.drid1;
    }

    public final String getLoc2() {
        return this.loc2;
    }

    public final String getLocn() {
        return this.locn;
    }

    public final boolean getNeedAncillaryBundles() {
        return this.needAncillaryBundles;
    }

    public final String getOfferQualifiers() {
        return this.offerQualifiers;
    }

    public final String getOlat() {
        return this.olat;
    }

    public final String getOlon() {
        return this.olon;
    }

    public final String getPiid() {
        return this.piid;
    }

    public final String getPwaDialog() {
        return this.pwaDialog;
    }

    public final Float getReferenceTotalShown() {
        return this.referenceTotalShown;
    }

    public final String getSearchKey() {
        return this.searchKey;
    }

    public final String getSearchUrl() {
        return this.searchUrl;
    }

    public final String getSelSpEq() {
        return this.selSpEq;
    }

    public final String getTime1() {
        return this.time1;
    }

    public final String getTime2() {
        return this.time2;
    }

    public final Float getTotalPriceShown() {
        return this.totalPriceShown;
    }

    public int hashCode() {
        String str = this.piid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offerQualifiers;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f14 = this.totalPriceShown;
        int iHashCode3 = (iHashCode2 + (f14 == null ? 0 : f14.hashCode())) * 31;
        Float f15 = this.dailyPriceShown;
        int iHashCode4 = (iHashCode3 + (f15 == null ? 0 : f15.hashCode())) * 31;
        Float f16 = this.referenceTotalShown;
        int iHashCode5 = (iHashCode4 + (f16 == null ? 0 : f16.hashCode())) * 31;
        String str3 = this.searchKey;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f17 = this.avgCatPR;
        int iHashCode7 = (iHashCode6 + (f17 == null ? 0 : f17.hashCode())) * 31;
        String str4 = this.selSpEq;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.date1;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.date2;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dpln;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.drid1;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.locn;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.loc2;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.time1;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.time2;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.pwaDialog;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.searchUrl;
        int iHashCode18 = (((iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31) + Boolean.hashCode(this.needAncillaryBundles)) * 31;
        String str15 = this.olat;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.olon;
        int iHashCode20 = (iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.dlat;
        int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.dlon;
        return ((iHashCode21 + (str18 != null ? str18.hashCode() : 0)) * 31) + Boolean.hashCode(this.isOffAirport);
    }

    public final boolean isOffAirport() {
        return this.isOffAirport;
    }

    @NotNull
    public String toString() {
        return "DetailQuery(piid=" + this.piid + ", offerQualifiers=" + this.offerQualifiers + ", totalPriceShown=" + this.totalPriceShown + ", dailyPriceShown=" + this.dailyPriceShown + ", referenceTotalShown=" + this.referenceTotalShown + ", searchKey=" + this.searchKey + ", avgCatPR=" + this.avgCatPR + ", selSpEq=" + this.selSpEq + ", date1=" + this.date1 + ", date2=" + this.date2 + ", dpln=" + this.dpln + ", drid1=" + this.drid1 + ", locn=" + this.locn + ", loc2=" + this.loc2 + ", time1=" + this.time1 + ", time2=" + this.time2 + ", pwaDialog=" + this.pwaDialog + ", searchUrl=" + this.searchUrl + ", needAncillaryBundles=" + this.needAncillaryBundles + ", olat=" + this.olat + ", olon=" + this.olon + ", dlat=" + this.dlat + ", dlon=" + this.dlon + ", isOffAirport=" + this.isOffAirport + ")";
    }

    public /* synthetic */ DetailQuery(String str, String str2, Float f14, Float f15, Float f16, String str3, Float f17, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z14, String str15, String str16, String str17, String str18, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, f14, f15, f16, str3, f17, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, z14, str15, str16, str17, str18, z15);
    }
}
