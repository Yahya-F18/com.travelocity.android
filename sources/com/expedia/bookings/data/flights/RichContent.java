package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContent;", "", "<init>", "()V", "legId", "", "getLegId", "()Ljava/lang/String;", "setLegId", "(Ljava/lang/String;)V", "score", "", "getScore", "()F", "setScore", "(F)V", "scoreExpression", "getScoreExpression", "setScoreExpression", "legAmenities", "Lcom/expedia/bookings/data/flights/RichContent$RichContentAmenity;", "getLegAmenities", "()Lcom/expedia/bookings/data/flights/RichContent$RichContentAmenity;", "setLegAmenities", "(Lcom/expedia/bookings/data/flights/RichContent$RichContentAmenity;)V", "segmentAmenitiesList", "", "getSegmentAmenitiesList", "()Ljava/util/List;", "setSegmentAmenitiesList", "(Ljava/util/List;)V", "RichContentAmenity", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContent {
    private RichContentAmenity legAmenities;
    private float score;

    @NotNull
    private String legId = "";

    @InterfaceC55851c("superlative")
    @NotNull
    private String scoreExpression = "";

    @NotNull
    private List<RichContentAmenity> segmentAmenitiesList = C41063f.m123527n();

    /* compiled from: RichContent.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContent$RichContentAmenity;", "", "<init>", "()V", "wifi", "", "getWifi", "()Z", "setWifi", "(Z)V", "entertainment", "getEntertainment", "setEntertainment", "power", "getPower", "setPower", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RichContentAmenity {
        private boolean entertainment;
        private boolean power;
        private boolean wifi;

        public final boolean getEntertainment() {
            return this.entertainment;
        }

        public final boolean getPower() {
            return this.power;
        }

        public final boolean getWifi() {
            return this.wifi;
        }

        public final void setEntertainment(boolean z14) {
            this.entertainment = z14;
        }

        public final void setPower(boolean z14) {
            this.power = z14;
        }

        public final void setWifi(boolean z14) {
            this.wifi = z14;
        }
    }

    public final RichContentAmenity getLegAmenities() {
        return this.legAmenities;
    }

    @NotNull
    public final String getLegId() {
        return this.legId;
    }

    public final float getScore() {
        return this.score;
    }

    @NotNull
    public final String getScoreExpression() {
        return this.scoreExpression;
    }

    @NotNull
    public final List<RichContentAmenity> getSegmentAmenitiesList() {
        return this.segmentAmenitiesList;
    }

    public final void setLegAmenities(RichContentAmenity richContentAmenity) {
        this.legAmenities = richContentAmenity;
    }

    public final void setLegId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.legId = str;
    }

    public final void setScore(float f14) {
        this.score = f14;
    }

    public final void setScoreExpression(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scoreExpression = str;
    }

    public final void setSegmentAmenitiesList(@NotNull List<RichContentAmenity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.segmentAmenitiesList = list;
    }
}
