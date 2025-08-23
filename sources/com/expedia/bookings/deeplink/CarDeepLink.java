package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import org.joda.time.DateTime;

/* compiled from: CarDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CarDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "<init>", "()V", "pickupDateTime", "Lorg/joda/time/DateTime;", "getPickupDateTime", "()Lorg/joda/time/DateTime;", "setPickupDateTime", "(Lorg/joda/time/DateTime;)V", "dropoffDateTime", "getDropoffDateTime", "setDropoffDateTime", "pickupLocation", "", "getPickupLocation", "()Ljava/lang/String;", "setPickupLocation", "(Ljava/lang/String;)V", "pickupLocationLat", "getPickupLocationLat", "setPickupLocationLat", "pickupLocationLng", "getPickupLocationLng", "setPickupLocationLng", "originDescription", "getOriginDescription", "setOriginDescription", "carKind", "getCarKind", "setCarKind", "url", "getUrl", "setUrl", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarDeepLink implements DeepLink {
    private String carKind;
    private DateTime dropoffDateTime;
    private String originDescription;
    private DateTime pickupDateTime;
    private String pickupLocation;
    private String pickupLocationLat;
    private String pickupLocationLng;
    private String url;

    public final String getCarKind() {
        return this.carKind;
    }

    public final DateTime getDropoffDateTime() {
        return this.dropoffDateTime;
    }

    public final String getOriginDescription() {
        return this.originDescription;
    }

    public final DateTime getPickupDateTime() {
        return this.pickupDateTime;
    }

    public final String getPickupLocation() {
        return this.pickupLocation;
    }

    public final String getPickupLocationLat() {
        return this.pickupLocationLat;
    }

    public final String getPickupLocationLng() {
        return this.pickupLocationLng;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setCarKind(String str) {
        this.carKind = str;
    }

    public final void setDropoffDateTime(DateTime dateTime) {
        this.dropoffDateTime = dateTime;
    }

    public final void setOriginDescription(String str) {
        this.originDescription = str;
    }

    public final void setPickupDateTime(DateTime dateTime) {
        this.pickupDateTime = dateTime;
    }

    public final void setPickupLocation(String str) {
        this.pickupLocation = str;
    }

    public final void setPickupLocationLat(String str) {
        this.pickupLocationLat = str;
    }

    public final void setPickupLocationLng(String str) {
        this.pickupLocationLng = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }
}
