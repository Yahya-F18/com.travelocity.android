package com.expedia.bookings.androidcommon.permissions;

import com.expedia.bookings.androidcommon.utils.NotificationsEnabled;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: PermissionsCheckSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bH&¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH&¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H'¢\u0006\u0004\b\u000e\u0010\u0004J\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\bH&¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "", "", "checkLocationPermission", "()Z", "Lcom/expedia/bookings/androidcommon/permissions/LocationPermission;", "getLocationPermission", "()Lcom/expedia/bookings/androidcommon/permissions/LocationPermission;", "Lws3/q;", "observeLocationPermission", "()Lws3/q;", "Lcom/expedia/bookings/androidcommon/utils/NotificationsEnabled;", "observeNotificationsEnabled", "checkPostNotificationsPermission", "versionReturn", "observeCalendarPermission", "havePermissionToAccessCalendar", "checkBasicReadPermission", "checkTelephonyRadioAccessPermission", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PermissionsCheckSource {
    boolean checkBasicReadPermission();

    boolean checkLocationPermission();

    boolean checkPostNotificationsPermission();

    boolean checkTelephonyRadioAccessPermission();

    @NotNull
    LocationPermission getLocationPermission();

    boolean havePermissionToAccessCalendar();

    @NotNull
    AbstractC80849q<Boolean> observeCalendarPermission();

    @NotNull
    AbstractC80849q<LocationPermission> observeLocationPermission();

    @NotNull
    AbstractC80849q<NotificationsEnabled> observeNotificationsEnabled();

    boolean versionReturn();
}
