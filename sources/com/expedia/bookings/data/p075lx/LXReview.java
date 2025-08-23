package com.expedia.bookings.data.p075lx;

import com.expedia.bookings.data.hotels.IBaseReview;
import com.expedia.bookings.utils.ApiDateUtils;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: LXReview.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020\u001aH\u0016J\b\u0010!\u001a\u00020\u0005H\u0016J\n\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0005H\u0016J\b\u0010%\u001a\u00020\u0005H\u0016J\b\u0010&\u001a\u00020\u0005H\u0016J\b\u0010'\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXReview;", "Lcom/expedia/bookings/data/hotels/IBaseReview;", "<init>", "()V", TextNodeElement.JSON_PROPERTY_TEXT, "", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "createDate", "getCreateDate", "setCreateDate", "id", "getId", "setId", "name", "getName", "setName", C20314k.a.f69542n, "getLocale", "setLocale", "locationDisplay", "getLocationDisplay", "setLocationDisplay", "reviewScore", "", "getReviewScore", "()I", "setReviewScore", "(I)V", "titleText", "overallRating", "description", "reviewPostedTime", "Lorg/joda/time/DateTime;", "userDisplayNameText", "userLocationText", "reviewId", "contentLocaleText", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXReview implements IBaseReview {
    private int reviewScore;

    @NotNull
    private String text = "";

    @NotNull
    private String createDate = "";

    @NotNull
    private String id = "";

    @NotNull
    private String name = "";

    @NotNull
    private String locale = "";

    @NotNull
    private String locationDisplay = "";

    @Override // com.expedia.bookings.data.hotels.IBaseReview
    @NotNull
    /* renamed from: contentLocaleText, reason: from getter */
    public String getLocale() {
        return this.locale;
    }

    @Override // com.expedia.bookings.data.hotels.IBaseReview
    @NotNull
    public String description() {
        return StringsKt.m130352t1(this.text).toString();
    }

    @NotNull
    public final String getCreateDate() {
        return this.createDate;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    public final String getLocationDisplay() {
        return this.locationDisplay;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getReviewScore() {
        return this.reviewScore;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Override // com.expedia.bookings.data.hotels.IBaseReview
    public int overallRating() {
        return this.reviewScore;
    }

    @Override // com.expedia.bookings.data.hotels.IBaseReview
    @NotNull
    public String reviewId() {
        return this.id;
    }

    @Override // com.expedia.bookings.data.hotels.IBaseReview
    public DateTime reviewPostedTime() {
        return ApiDateUtils.mmmddYYYYToDateTime(this.createDate);
    }

    public final void setCreateDate(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.createDate = str;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setLocale(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.locale = str;
    }

    public final void setLocationDisplay(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.locationDisplay = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setReviewScore(int i14) {
        this.reviewScore = i14;
    }

    public final void setText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    @Override // com.expedia.bookings.data.hotels.IBaseReview
    @NotNull
    public String titleText() {
        return "";
    }

    @Override // com.expedia.bookings.data.hotels.IBaseReview
    @NotNull
    public String userDisplayNameText() {
        return this.name;
    }

    @Override // com.expedia.bookings.data.hotels.IBaseReview
    @NotNull
    public String userLocationText() {
        return this.locationDisplay;
    }
}
