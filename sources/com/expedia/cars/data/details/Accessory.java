package com.expedia.cars.data.details;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC52003zu;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010Jf\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b+\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0018R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b.\u0010\u0010¨\u0006/"}, m122960d2 = {"Lcom/expedia/cars/data/details/Accessory;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ltl/j;", "analytics", "id", "name", AppsFlyerConstants.PRICE, "pricePeriod", "Lmd0/zu;", "selectionState", "token", "<init>", "(Ljava/lang/String;Ltl/j;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/zu;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ltl/j;", "component3", "component4", "component5", "component6", "component7", "()Lmd0/zu;", "component8", "copy", "(Ljava/lang/String;Ltl/j;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/zu;Ljava/lang/String;)Lcom/expedia/cars/data/details/Accessory;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "Ltl/j;", "getAnalytics", "getId", "getName", "getPrice", "getPricePeriod", "Lmd0/zu;", "getSelectionState", "getToken", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Accessory {
    public static final int $stable = CarAnalytics.f294720g;

    @NotNull
    private final String accessibility;

    @NotNull
    private final CarAnalytics analytics;

    @NotNull
    private final String id;

    @NotNull
    private final String name;
    private final String price;
    private final String pricePeriod;

    @NotNull
    private final EnumC52003zu selectionState;
    private final String token;

    public Accessory(@NotNull String accessibility, @NotNull CarAnalytics analytics, @NotNull String id4, @NotNull String name, String str, String str2, @NotNull EnumC52003zu selectionState, String str3) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        this.accessibility = accessibility;
        this.analytics = analytics;
        this.id = id4;
        this.name = name;
        this.price = str;
        this.pricePeriod = str2;
        this.selectionState = selectionState;
        this.token = str3;
    }

    public static /* synthetic */ Accessory copy$default(Accessory accessory, String str, CarAnalytics carAnalytics, String str2, String str3, String str4, String str5, EnumC52003zu enumC52003zu, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = accessory.accessibility;
        }
        if ((i14 & 2) != 0) {
            carAnalytics = accessory.analytics;
        }
        if ((i14 & 4) != 0) {
            str2 = accessory.id;
        }
        if ((i14 & 8) != 0) {
            str3 = accessory.name;
        }
        if ((i14 & 16) != 0) {
            str4 = accessory.price;
        }
        if ((i14 & 32) != 0) {
            str5 = accessory.pricePeriod;
        }
        if ((i14 & 64) != 0) {
            enumC52003zu = accessory.selectionState;
        }
        if ((i14 & 128) != 0) {
            str6 = accessory.token;
        }
        EnumC52003zu enumC52003zu2 = enumC52003zu;
        String str7 = str6;
        String str8 = str4;
        String str9 = str5;
        return accessory.copy(str, carAnalytics, str2, str3, str8, str9, enumC52003zu2, str7);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPricePeriod() {
        return this.pricePeriod;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final EnumC52003zu getSelectionState() {
        return this.selectionState;
    }

    /* renamed from: component8, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final Accessory copy(@NotNull String accessibility, @NotNull CarAnalytics analytics, @NotNull String id4, @NotNull String name, String price, String pricePeriod, @NotNull EnumC52003zu selectionState, String token) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(selectionState, "selectionState");
        return new Accessory(accessibility, analytics, id4, name, price, pricePeriod, selectionState, token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Accessory)) {
            return false;
        }
        Accessory accessory = (Accessory) other;
        return Intrinsics.m123810e(this.accessibility, accessory.accessibility) && Intrinsics.m123810e(this.analytics, accessory.analytics) && Intrinsics.m123810e(this.id, accessory.id) && Intrinsics.m123810e(this.name, accessory.name) && Intrinsics.m123810e(this.price, accessory.price) && Intrinsics.m123810e(this.pricePeriod, accessory.pricePeriod) && this.selectionState == accessory.selectionState && Intrinsics.m123810e(this.token, accessory.token);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final CarAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getPricePeriod() {
        return this.pricePeriod;
    }

    @NotNull
    public final EnumC52003zu getSelectionState() {
        return this.selectionState;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        int iHashCode = ((((((this.accessibility.hashCode() * 31) + this.analytics.hashCode()) * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str = this.price;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pricePeriod;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.selectionState.hashCode()) * 31;
        String str3 = this.token;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Accessory(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", id=" + this.id + ", name=" + this.name + ", price=" + this.price + ", pricePeriod=" + this.pricePeriod + ", selectionState=" + this.selectionState + ", token=" + this.token + ")";
    }
}
