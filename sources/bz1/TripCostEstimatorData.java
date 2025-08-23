package bz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJÎ\u0001\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010*\u001a\u0004\b+\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b.\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b;\u00108\u001a\u0004\b;\u0010:R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b7\u0010>R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b-\u0010=\u001a\u0004\b?\u0010>R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b@\u0010>R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b9\u0010B\u001a\u0004\bE\u0010DR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b.\u0010B\u001a\u0004\bF\u0010DR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b@\u0010G\u001a\u0004\b/\u0010HR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bC\u0010I\u001a\u0004\b<\u0010JR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bF\u0010K\u001a\u0004\b3\u0010LR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bE\u0010M\u001a\u0004\bA\u0010N¨\u0006O"}, m122960d2 = {"Lbz1/i0;", "", "", "analytics", "heading", "subheading", "Lbz1/a;", "destinationTypeAhead", "Lbz1/c;", "sourceTypeAhead", "Lbz1/h0;", "srcTypeAhead", "destTypeAhead", "Lbz1/e0;", "daysStepIndicator", "roomsStepIndicator", "travelersStepIndicator", "Lbz1/d;", "viewEstimateButton", "viewPackageButton", "viewHotelsButton", "Lbz1/e;", "calendarComponentData", "Lbz1/y;", "estimatedResult", "Lbz1/x;", "costEstimates", "Lbz1/d0;", "serverError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbz1/a;Lbz1/c;Lbz1/h0;Lbz1/h0;Lbz1/e0;Lbz1/e0;Lbz1/e0;Lbz1/d;Lbz1/d;Lbz1/d;Lbz1/e;Lbz1/y;Lbz1/x;Lbz1/d0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbz1/a;Lbz1/c;Lbz1/h0;Lbz1/h0;Lbz1/e0;Lbz1/e0;Lbz1/e0;Lbz1/d;Lbz1/d;Lbz1/d;Lbz1/e;Lbz1/y;Lbz1/x;Lbz1/d0;)Lbz1/i0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "i", "m", "d", "Lbz1/a;", "getDestinationTypeAhead", "()Lbz1/a;", "e", "Lbz1/c;", "getSourceTypeAhead", "()Lbz1/c;", PhoneLaunchActivity.TAG, "Lbz1/h0;", "l", "()Lbz1/h0;", "g", "h", "Lbz1/e0;", "()Lbz1/e0;", "j", "n", "k", "Lbz1/d;", "o", "()Lbz1/d;", "q", "p", "Lbz1/e;", "()Lbz1/e;", "Lbz1/y;", "()Lbz1/y;", "Lbz1/x;", "()Lbz1/x;", "Lbz1/d0;", "()Lbz1/d0;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.i0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TripCostEstimatorData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String analytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subheading;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final DestinationTypeAheadField destinationTypeAhead;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SourceTypeAheadField sourceTypeAhead;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final TCETypeAheadData srcTypeAhead;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final TCETypeAheadData destTypeAhead;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TCEStepIndicator daysStepIndicator;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final TCEStepIndicator roomsStepIndicator;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TCEStepIndicator travelersStepIndicator;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TCEButton viewEstimateButton;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TCEButton viewPackageButton;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TCEButton viewHotelsButton;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final TCECalendarComponentData calendarComponentData;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final TCEEstimatedResult estimatedResult;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final TCECostEstimates costEstimates;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final TCEServerError serverError;

    public TripCostEstimatorData(@NotNull String analytics, @NotNull String heading, @NotNull String subheading, @NotNull DestinationTypeAheadField destinationTypeAhead, @NotNull SourceTypeAheadField sourceTypeAhead, @NotNull TCETypeAheadData srcTypeAhead, @NotNull TCETypeAheadData destTypeAhead, TCEStepIndicator tCEStepIndicator, TCEStepIndicator tCEStepIndicator2, TCEStepIndicator tCEStepIndicator3, TCEButton tCEButton, TCEButton tCEButton2, TCEButton tCEButton3, TCECalendarComponentData tCECalendarComponentData, TCEEstimatedResult tCEEstimatedResult, TCECostEstimates tCECostEstimates, TCEServerError tCEServerError) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(subheading, "subheading");
        Intrinsics.checkNotNullParameter(destinationTypeAhead, "destinationTypeAhead");
        Intrinsics.checkNotNullParameter(sourceTypeAhead, "sourceTypeAhead");
        Intrinsics.checkNotNullParameter(srcTypeAhead, "srcTypeAhead");
        Intrinsics.checkNotNullParameter(destTypeAhead, "destTypeAhead");
        this.analytics = analytics;
        this.heading = heading;
        this.subheading = subheading;
        this.destinationTypeAhead = destinationTypeAhead;
        this.sourceTypeAhead = sourceTypeAhead;
        this.srcTypeAhead = srcTypeAhead;
        this.destTypeAhead = destTypeAhead;
        this.daysStepIndicator = tCEStepIndicator;
        this.roomsStepIndicator = tCEStepIndicator2;
        this.travelersStepIndicator = tCEStepIndicator3;
        this.viewEstimateButton = tCEButton;
        this.viewPackageButton = tCEButton2;
        this.viewHotelsButton = tCEButton3;
        this.calendarComponentData = tCECalendarComponentData;
        this.estimatedResult = tCEEstimatedResult;
        this.costEstimates = tCECostEstimates;
        this.serverError = tCEServerError;
    }

    /* renamed from: b */
    public static /* synthetic */ TripCostEstimatorData m30611b(TripCostEstimatorData tripCostEstimatorData, String str, String str2, String str3, DestinationTypeAheadField destinationTypeAheadField, SourceTypeAheadField sourceTypeAheadField, TCETypeAheadData tCETypeAheadData, TCETypeAheadData tCETypeAheadData2, TCEStepIndicator tCEStepIndicator, TCEStepIndicator tCEStepIndicator2, TCEStepIndicator tCEStepIndicator3, TCEButton tCEButton, TCEButton tCEButton2, TCEButton tCEButton3, TCECalendarComponentData tCECalendarComponentData, TCEEstimatedResult tCEEstimatedResult, TCECostEstimates tCECostEstimates, TCEServerError tCEServerError, int i14, Object obj) {
        TCEServerError tCEServerError2;
        TCECostEstimates tCECostEstimates2;
        String str4;
        TripCostEstimatorData tripCostEstimatorData2;
        TCEEstimatedResult tCEEstimatedResult2;
        String str5;
        String str6;
        DestinationTypeAheadField destinationTypeAheadField2;
        SourceTypeAheadField sourceTypeAheadField2;
        TCETypeAheadData tCETypeAheadData3;
        TCETypeAheadData tCETypeAheadData4;
        TCEStepIndicator tCEStepIndicator4;
        TCEStepIndicator tCEStepIndicator5;
        TCEStepIndicator tCEStepIndicator6;
        TCEButton tCEButton4;
        TCEButton tCEButton5;
        TCEButton tCEButton6;
        TCECalendarComponentData tCECalendarComponentData2;
        String str7 = (i14 & 1) != 0 ? tripCostEstimatorData.analytics : str;
        String str8 = (i14 & 2) != 0 ? tripCostEstimatorData.heading : str2;
        String str9 = (i14 & 4) != 0 ? tripCostEstimatorData.subheading : str3;
        DestinationTypeAheadField destinationTypeAheadField3 = (i14 & 8) != 0 ? tripCostEstimatorData.destinationTypeAhead : destinationTypeAheadField;
        SourceTypeAheadField sourceTypeAheadField3 = (i14 & 16) != 0 ? tripCostEstimatorData.sourceTypeAhead : sourceTypeAheadField;
        TCETypeAheadData tCETypeAheadData5 = (i14 & 32) != 0 ? tripCostEstimatorData.srcTypeAhead : tCETypeAheadData;
        TCETypeAheadData tCETypeAheadData6 = (i14 & 64) != 0 ? tripCostEstimatorData.destTypeAhead : tCETypeAheadData2;
        TCEStepIndicator tCEStepIndicator7 = (i14 & 128) != 0 ? tripCostEstimatorData.daysStepIndicator : tCEStepIndicator;
        TCEStepIndicator tCEStepIndicator8 = (i14 & 256) != 0 ? tripCostEstimatorData.roomsStepIndicator : tCEStepIndicator2;
        TCEStepIndicator tCEStepIndicator9 = (i14 & 512) != 0 ? tripCostEstimatorData.travelersStepIndicator : tCEStepIndicator3;
        TCEButton tCEButton7 = (i14 & 1024) != 0 ? tripCostEstimatorData.viewEstimateButton : tCEButton;
        TCEButton tCEButton8 = (i14 & 2048) != 0 ? tripCostEstimatorData.viewPackageButton : tCEButton2;
        TCEButton tCEButton9 = (i14 & 4096) != 0 ? tripCostEstimatorData.viewHotelsButton : tCEButton3;
        TCECalendarComponentData tCECalendarComponentData3 = (i14 & Segment.SIZE) != 0 ? tripCostEstimatorData.calendarComponentData : tCECalendarComponentData;
        String str10 = str7;
        TCEEstimatedResult tCEEstimatedResult3 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? tripCostEstimatorData.estimatedResult : tCEEstimatedResult;
        TCECostEstimates tCECostEstimates3 = (i14 & 32768) != 0 ? tripCostEstimatorData.costEstimates : tCECostEstimates;
        if ((i14 & 65536) != 0) {
            tCECostEstimates2 = tCECostEstimates3;
            tCEServerError2 = tripCostEstimatorData.serverError;
            tCEEstimatedResult2 = tCEEstimatedResult3;
            str5 = str8;
            str6 = str9;
            destinationTypeAheadField2 = destinationTypeAheadField3;
            sourceTypeAheadField2 = sourceTypeAheadField3;
            tCETypeAheadData3 = tCETypeAheadData5;
            tCETypeAheadData4 = tCETypeAheadData6;
            tCEStepIndicator4 = tCEStepIndicator7;
            tCEStepIndicator5 = tCEStepIndicator8;
            tCEStepIndicator6 = tCEStepIndicator9;
            tCEButton4 = tCEButton7;
            tCEButton5 = tCEButton8;
            tCEButton6 = tCEButton9;
            tCECalendarComponentData2 = tCECalendarComponentData3;
            str4 = str10;
            tripCostEstimatorData2 = tripCostEstimatorData;
        } else {
            tCEServerError2 = tCEServerError;
            tCECostEstimates2 = tCECostEstimates3;
            str4 = str10;
            tripCostEstimatorData2 = tripCostEstimatorData;
            tCEEstimatedResult2 = tCEEstimatedResult3;
            str5 = str8;
            str6 = str9;
            destinationTypeAheadField2 = destinationTypeAheadField3;
            sourceTypeAheadField2 = sourceTypeAheadField3;
            tCETypeAheadData3 = tCETypeAheadData5;
            tCETypeAheadData4 = tCETypeAheadData6;
            tCEStepIndicator4 = tCEStepIndicator7;
            tCEStepIndicator5 = tCEStepIndicator8;
            tCEStepIndicator6 = tCEStepIndicator9;
            tCEButton4 = tCEButton7;
            tCEButton5 = tCEButton8;
            tCEButton6 = tCEButton9;
            tCECalendarComponentData2 = tCECalendarComponentData3;
        }
        return tripCostEstimatorData2.m30612a(str4, str5, str6, destinationTypeAheadField2, sourceTypeAheadField2, tCETypeAheadData3, tCETypeAheadData4, tCEStepIndicator4, tCEStepIndicator5, tCEStepIndicator6, tCEButton4, tCEButton5, tCEButton6, tCECalendarComponentData2, tCEEstimatedResult2, tCECostEstimates2, tCEServerError2);
    }

    @NotNull
    /* renamed from: a */
    public final TripCostEstimatorData m30612a(@NotNull String analytics, @NotNull String heading, @NotNull String subheading, @NotNull DestinationTypeAheadField destinationTypeAhead, @NotNull SourceTypeAheadField sourceTypeAhead, @NotNull TCETypeAheadData srcTypeAhead, @NotNull TCETypeAheadData destTypeAhead, TCEStepIndicator daysStepIndicator, TCEStepIndicator roomsStepIndicator, TCEStepIndicator travelersStepIndicator, TCEButton viewEstimateButton, TCEButton viewPackageButton, TCEButton viewHotelsButton, TCECalendarComponentData calendarComponentData, TCEEstimatedResult estimatedResult, TCECostEstimates costEstimates, TCEServerError serverError) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(subheading, "subheading");
        Intrinsics.checkNotNullParameter(destinationTypeAhead, "destinationTypeAhead");
        Intrinsics.checkNotNullParameter(sourceTypeAhead, "sourceTypeAhead");
        Intrinsics.checkNotNullParameter(srcTypeAhead, "srcTypeAhead");
        Intrinsics.checkNotNullParameter(destTypeAhead, "destTypeAhead");
        return new TripCostEstimatorData(analytics, heading, subheading, destinationTypeAhead, sourceTypeAhead, srcTypeAhead, destTypeAhead, daysStepIndicator, roomsStepIndicator, travelersStepIndicator, viewEstimateButton, viewPackageButton, viewHotelsButton, calendarComponentData, estimatedResult, costEstimates, serverError);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getAnalytics() {
        return this.analytics;
    }

    /* renamed from: d, reason: from getter */
    public final TCECalendarComponentData getCalendarComponentData() {
        return this.calendarComponentData;
    }

    /* renamed from: e, reason: from getter */
    public final TCECostEstimates getCostEstimates() {
        return this.costEstimates;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripCostEstimatorData)) {
            return false;
        }
        TripCostEstimatorData tripCostEstimatorData = (TripCostEstimatorData) other;
        return Intrinsics.m123810e(this.analytics, tripCostEstimatorData.analytics) && Intrinsics.m123810e(this.heading, tripCostEstimatorData.heading) && Intrinsics.m123810e(this.subheading, tripCostEstimatorData.subheading) && Intrinsics.m123810e(this.destinationTypeAhead, tripCostEstimatorData.destinationTypeAhead) && Intrinsics.m123810e(this.sourceTypeAhead, tripCostEstimatorData.sourceTypeAhead) && Intrinsics.m123810e(this.srcTypeAhead, tripCostEstimatorData.srcTypeAhead) && Intrinsics.m123810e(this.destTypeAhead, tripCostEstimatorData.destTypeAhead) && Intrinsics.m123810e(this.daysStepIndicator, tripCostEstimatorData.daysStepIndicator) && Intrinsics.m123810e(this.roomsStepIndicator, tripCostEstimatorData.roomsStepIndicator) && Intrinsics.m123810e(this.travelersStepIndicator, tripCostEstimatorData.travelersStepIndicator) && Intrinsics.m123810e(this.viewEstimateButton, tripCostEstimatorData.viewEstimateButton) && Intrinsics.m123810e(this.viewPackageButton, tripCostEstimatorData.viewPackageButton) && Intrinsics.m123810e(this.viewHotelsButton, tripCostEstimatorData.viewHotelsButton) && Intrinsics.m123810e(this.calendarComponentData, tripCostEstimatorData.calendarComponentData) && Intrinsics.m123810e(this.estimatedResult, tripCostEstimatorData.estimatedResult) && Intrinsics.m123810e(this.costEstimates, tripCostEstimatorData.costEstimates) && Intrinsics.m123810e(this.serverError, tripCostEstimatorData.serverError);
    }

    /* renamed from: f, reason: from getter */
    public final TCEStepIndicator getDaysStepIndicator() {
        return this.daysStepIndicator;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TCETypeAheadData getDestTypeAhead() {
        return this.destTypeAhead;
    }

    /* renamed from: h, reason: from getter */
    public final TCEEstimatedResult getEstimatedResult() {
        return this.estimatedResult;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.analytics.hashCode() * 31) + this.heading.hashCode()) * 31) + this.subheading.hashCode()) * 31) + this.destinationTypeAhead.hashCode()) * 31) + this.sourceTypeAhead.hashCode()) * 31) + this.srcTypeAhead.hashCode()) * 31) + this.destTypeAhead.hashCode()) * 31;
        TCEStepIndicator tCEStepIndicator = this.daysStepIndicator;
        int iHashCode2 = (iHashCode + (tCEStepIndicator == null ? 0 : tCEStepIndicator.hashCode())) * 31;
        TCEStepIndicator tCEStepIndicator2 = this.roomsStepIndicator;
        int iHashCode3 = (iHashCode2 + (tCEStepIndicator2 == null ? 0 : tCEStepIndicator2.hashCode())) * 31;
        TCEStepIndicator tCEStepIndicator3 = this.travelersStepIndicator;
        int iHashCode4 = (iHashCode3 + (tCEStepIndicator3 == null ? 0 : tCEStepIndicator3.hashCode())) * 31;
        TCEButton tCEButton = this.viewEstimateButton;
        int iHashCode5 = (iHashCode4 + (tCEButton == null ? 0 : tCEButton.hashCode())) * 31;
        TCEButton tCEButton2 = this.viewPackageButton;
        int iHashCode6 = (iHashCode5 + (tCEButton2 == null ? 0 : tCEButton2.hashCode())) * 31;
        TCEButton tCEButton3 = this.viewHotelsButton;
        int iHashCode7 = (iHashCode6 + (tCEButton3 == null ? 0 : tCEButton3.hashCode())) * 31;
        TCECalendarComponentData tCECalendarComponentData = this.calendarComponentData;
        int iHashCode8 = (iHashCode7 + (tCECalendarComponentData == null ? 0 : tCECalendarComponentData.hashCode())) * 31;
        TCEEstimatedResult tCEEstimatedResult = this.estimatedResult;
        int iHashCode9 = (iHashCode8 + (tCEEstimatedResult == null ? 0 : tCEEstimatedResult.hashCode())) * 31;
        TCECostEstimates tCECostEstimates = this.costEstimates;
        int iHashCode10 = (iHashCode9 + (tCECostEstimates == null ? 0 : tCECostEstimates.hashCode())) * 31;
        TCEServerError tCEServerError = this.serverError;
        return iHashCode10 + (tCEServerError != null ? tCEServerError.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: j, reason: from getter */
    public final TCEStepIndicator getRoomsStepIndicator() {
        return this.roomsStepIndicator;
    }

    /* renamed from: k, reason: from getter */
    public final TCEServerError getServerError() {
        return this.serverError;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TCETypeAheadData getSrcTypeAhead() {
        return this.srcTypeAhead;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getSubheading() {
        return this.subheading;
    }

    /* renamed from: n, reason: from getter */
    public final TCEStepIndicator getTravelersStepIndicator() {
        return this.travelersStepIndicator;
    }

    /* renamed from: o, reason: from getter */
    public final TCEButton getViewEstimateButton() {
        return this.viewEstimateButton;
    }

    /* renamed from: p, reason: from getter */
    public final TCEButton getViewHotelsButton() {
        return this.viewHotelsButton;
    }

    /* renamed from: q, reason: from getter */
    public final TCEButton getViewPackageButton() {
        return this.viewPackageButton;
    }

    @NotNull
    public String toString() {
        return "TripCostEstimatorData(analytics=" + this.analytics + ", heading=" + this.heading + ", subheading=" + this.subheading + ", destinationTypeAhead=" + this.destinationTypeAhead + ", sourceTypeAhead=" + this.sourceTypeAhead + ", srcTypeAhead=" + this.srcTypeAhead + ", destTypeAhead=" + this.destTypeAhead + ", daysStepIndicator=" + this.daysStepIndicator + ", roomsStepIndicator=" + this.roomsStepIndicator + ", travelersStepIndicator=" + this.travelersStepIndicator + ", viewEstimateButton=" + this.viewEstimateButton + ", viewPackageButton=" + this.viewPackageButton + ", viewHotelsButton=" + this.viewHotelsButton + ", calendarComponentData=" + this.calendarComponentData + ", estimatedResult=" + this.estimatedResult + ", costEstimates=" + this.costEstimates + ", serverError=" + this.serverError + ")";
    }
}
