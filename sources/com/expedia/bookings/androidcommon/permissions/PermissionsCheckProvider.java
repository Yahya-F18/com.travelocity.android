package com.expedia.bookings.androidcommon.permissions;

import android.content.Context;
import android.os.Build;
import androidx.core.app.C3747q;
import com.expedia.bookings.androidcommon.app.AppState;
import com.expedia.bookings.androidcommon.app.ObserveAppState;
import com.expedia.bookings.androidcommon.utils.NotificationsEnabled;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import ws3.AbstractC80849q;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88527q;

/* compiled from: PermissionsCheckProvider.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0019\u0010\u0013J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001c\u001a\u00020\nH\u0017¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u001f\u0010\"\u001a\r\u0012\t\u0012\u00070 ¢\u0006\u0002\b!0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckProvider;", "Lcom/expedia/bookings/androidcommon/permissions/PermissionsCheckSource;", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/app/ObserveAppState;", "observeAppState", "Landroidx/core/app/q;", "notificationManagerCompat", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/app/ObserveAppState;Landroidx/core/app/q;)V", "", "isPermissionEnabled", "(Landroid/content/Context;)Z", "isPostNotificationPermissionEnabled", "Lws3/q;", "Lcom/expedia/bookings/androidcommon/utils/NotificationsEnabled;", "observeNotificationsEnabled", "()Lws3/q;", "checkPostNotificationsPermission", "()Z", "Lcom/expedia/bookings/androidcommon/permissions/LocationPermission;", "observeLocationPermission", "getLocationPermission", "()Lcom/expedia/bookings/androidcommon/permissions/LocationPermission;", "checkLocationPermission", "versionReturn", "observeCalendarPermission", "havePermissionToAccessCalendar", "checkBasicReadPermission", "checkTelephonyRadioAccessPermission", "Landroid/content/Context;", "Landroidx/core/app/q;", "Lcom/expedia/bookings/androidcommon/app/AppState;", "Lkotlin/jvm/internal/EnhancedNullability;", "observeAppResumed", "Lws3/q;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PermissionsCheckProvider implements PermissionsCheckSource {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final C3747q notificationManagerCompat;

    @NotNull
    private final AbstractC80849q<AppState> observeAppResumed;

    public PermissionsCheckProvider(@NotNull Context context, @NotNull ObserveAppState observeAppState, @NotNull C3747q notificationManagerCompat) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(observeAppState, "observeAppState");
        Intrinsics.checkNotNullParameter(notificationManagerCompat, "notificationManagerCompat");
        this.context = context;
        this.notificationManagerCompat = notificationManagerCompat;
        AbstractC80849q<AppState> abstractC80849qStartWithItem = observeAppState.invoke().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider$observeAppResumed$1
            @Override // zs3.InterfaceC88527q
            public final boolean test(AppState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it == AppState.RESUMED;
            }
        }).startWithItem(AppState.RESUMED);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qStartWithItem, "startWithItem(...)");
        this.observeAppResumed = abstractC80849qStartWithItem;
    }

    private final boolean isPermissionEnabled(Context context) {
        return C0149a.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || C0149a.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    private final boolean isPostNotificationPermissionEnabled(Context context) {
        return !versionReturn() || C0149a.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    public boolean checkBasicReadPermission() {
        return C0149a.checkSelfPermission(this.context, "android.permission.READ_BASIC_PHONE_STATE") == 0;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    public boolean checkLocationPermission() {
        return isPermissionEnabled(this.context);
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    public boolean checkPostNotificationsPermission() {
        return isPostNotificationPermissionEnabled(this.context);
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    public boolean checkTelephonyRadioAccessPermission() {
        return versionReturn() && C0149a.checkSelfPermission(this.context, "android.hardware.telephony.radio.access") == 0;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    @NotNull
    public LocationPermission getLocationPermission() {
        return checkLocationPermission() ? LocationPermission.FOREGROUND : LocationPermission.REVOKED;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    public boolean havePermissionToAccessCalendar() {
        return C0149a.checkSelfPermission(this.context, "android.permission.WRITE_CALENDAR") == 0 && C0149a.checkSelfPermission(this.context, "android.permission.READ_CALENDAR") == 0;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    @NotNull
    public AbstractC80849q<Boolean> observeCalendarPermission() {
        AbstractC80849q<Boolean> abstractC80849qDistinctUntilChanged = this.observeAppResumed.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider.observeCalendarPermission.1
            @Override // zs3.InterfaceC88525o
            public final Boolean apply(AppState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(PermissionsCheckProvider.this.havePermissionToAccessCalendar());
            }
        }).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged, "distinctUntilChanged(...)");
        return abstractC80849qDistinctUntilChanged;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    @NotNull
    public AbstractC80849q<LocationPermission> observeLocationPermission() {
        AbstractC80849q<LocationPermission> abstractC80849qDistinctUntilChanged = this.observeAppResumed.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider.observeLocationPermission.1
            @Override // zs3.InterfaceC88525o
            public final LocationPermission apply(AppState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return PermissionsCheckProvider.this.getLocationPermission();
            }
        }).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged, "distinctUntilChanged(...)");
        return abstractC80849qDistinctUntilChanged;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    @NotNull
    public AbstractC80849q<NotificationsEnabled> observeNotificationsEnabled() {
        AbstractC80849q<NotificationsEnabled> abstractC80849qDistinctUntilChanged = this.observeAppResumed.map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider.observeNotificationsEnabled.1
            @Override // zs3.InterfaceC88525o
            public final NotificationsEnabled apply(AppState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new NotificationsEnabled(PermissionsCheckProvider.this.notificationManagerCompat.m16421a());
            }
        }).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(abstractC80849qDistinctUntilChanged, "distinctUntilChanged(...)");
        return abstractC80849qDistinctUntilChanged;
    }

    @Override // com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource
    public boolean versionReturn() {
        return Build.VERSION.SDK_INT >= 33;
    }
}
