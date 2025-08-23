package com.expedia.bookings.launch.customernotification;

import com.expedia.bookings.androidcommon.utils.LaunchDataItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchDataItemCustomerNotificationArgs.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/launch/customernotification/LaunchDataItemCustomerNotificationArgs;", "", "notificationBanner", "Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "couponBanner", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;)V", "getNotificationBanner", "()Lcom/expedia/bookings/androidcommon/utils/LaunchDataItem;", "getCouponBanner", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class LaunchDataItemCustomerNotificationArgs {
    public static final int $stable = LaunchDataItem.$stable;
    private final LaunchDataItem couponBanner;
    private final LaunchDataItem notificationBanner;

    public LaunchDataItemCustomerNotificationArgs(LaunchDataItem launchDataItem, LaunchDataItem launchDataItem2) {
        this.notificationBanner = launchDataItem;
        this.couponBanner = launchDataItem2;
    }

    public static /* synthetic */ LaunchDataItemCustomerNotificationArgs copy$default(LaunchDataItemCustomerNotificationArgs launchDataItemCustomerNotificationArgs, LaunchDataItem launchDataItem, LaunchDataItem launchDataItem2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            launchDataItem = launchDataItemCustomerNotificationArgs.notificationBanner;
        }
        if ((i14 & 2) != 0) {
            launchDataItem2 = launchDataItemCustomerNotificationArgs.couponBanner;
        }
        return launchDataItemCustomerNotificationArgs.copy(launchDataItem, launchDataItem2);
    }

    /* renamed from: component1, reason: from getter */
    public final LaunchDataItem getNotificationBanner() {
        return this.notificationBanner;
    }

    /* renamed from: component2, reason: from getter */
    public final LaunchDataItem getCouponBanner() {
        return this.couponBanner;
    }

    @NotNull
    public final LaunchDataItemCustomerNotificationArgs copy(LaunchDataItem notificationBanner, LaunchDataItem couponBanner) {
        return new LaunchDataItemCustomerNotificationArgs(notificationBanner, couponBanner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchDataItemCustomerNotificationArgs)) {
            return false;
        }
        LaunchDataItemCustomerNotificationArgs launchDataItemCustomerNotificationArgs = (LaunchDataItemCustomerNotificationArgs) other;
        return Intrinsics.m123810e(this.notificationBanner, launchDataItemCustomerNotificationArgs.notificationBanner) && Intrinsics.m123810e(this.couponBanner, launchDataItemCustomerNotificationArgs.couponBanner);
    }

    public final LaunchDataItem getCouponBanner() {
        return this.couponBanner;
    }

    public final LaunchDataItem getNotificationBanner() {
        return this.notificationBanner;
    }

    public int hashCode() {
        LaunchDataItem launchDataItem = this.notificationBanner;
        int iHashCode = (launchDataItem == null ? 0 : launchDataItem.hashCode()) * 31;
        LaunchDataItem launchDataItem2 = this.couponBanner;
        return iHashCode + (launchDataItem2 != null ? launchDataItem2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LaunchDataItemCustomerNotificationArgs(notificationBanner=" + this.notificationBanner + ", couponBanner=" + this.couponBanner + ")";
    }
}
