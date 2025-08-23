package com.expedia.bookings.metrics;

import android.content.Context;
import android.net.ConnectivityManager;
import com.expedia.android.maps.api.MapIdentifiable;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.utils.PermissionsUtils;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;

/* compiled from: CustomAttributesTracker.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/metrics/CustomAttributesTracker;", "", "Landroid/content/Context;", "context", "Landroid/net/ConnectivityManager;", "connectivityManager", "Ltj0/c0;", "rumTrackable", "<init>", "(Landroid/content/Context;Landroid/net/ConnectivityManager;Ltj0/c0;)V", "", "trackDeviceSettingsCustomAttributes", "()V", "trackApplicationInfoCustomAttributes", "Landroid/content/Context;", "Landroid/net/ConnectivityManager;", "Ltj0/c0;", "", "", "", "connectivityPermissions", "Ljava/util/Map;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CustomAttributesTracker {
    public static final int $stable = 8;

    @NotNull
    private final ConnectivityManager connectivityManager;

    @NotNull
    private final Map<Integer, String> connectivityPermissions;

    @NotNull
    private final Context context;

    @NotNull
    private final InterfaceC72640c0 rumTrackable;

    public CustomAttributesTracker(@NotNull Context context, @NotNull ConnectivityManager connectivityManager, @NotNull InterfaceC72640c0 rumTrackable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        this.context = context;
        this.connectivityManager = connectivityManager;
        this.rumTrackable = rumTrackable;
        this.connectivityPermissions = C41077t.m123594n(TuplesKt.m122991a(1, "RESTRICT_BACKGROUND_STATUS_DISABLED"), TuplesKt.m122991a(2, "RESTRICT_BACKGROUND_STATUS_WHITELISTED"), TuplesKt.m122991a(3, "RESTRICT_BACKGROUND_STATUS_ENABLED"));
    }

    public final void trackApplicationInfoCustomAttributes() {
        IPointOfSale pointOfSale = PointOfSale.getPointOfSale(this.context);
        Intrinsics.checkNotNullExpressionValue(pointOfSale, "getPointOfSale(...)");
        this.rumTrackable.addAttribute("application_info", C41077t.m123594n(TuplesKt.m122991a("site_id", Integer.valueOf(pointOfSale.getSiteId())), TuplesKt.m122991a("eapid", Integer.valueOf(pointOfSale.getEAPID())), TuplesKt.m122991a("tpid", Integer.valueOf(pointOfSale.getTpid())), TuplesKt.m122991a(C20314k.a.f69542n, pointOfSale.getLocaleIdentifier())));
    }

    public final void trackDeviceSettingsCustomAttributes() {
        PermissionsUtils permissionsUtils = PermissionsUtils.INSTANCE;
        this.rumTrackable.addAttribute("device_settings", C41077t.m123594n(TuplesKt.m122991a("location_permission", Boolean.valueOf(permissionsUtils.havePermissionToAccessLocation(this.context))), TuplesKt.m122991a("notification_permission", Boolean.valueOf(permissionsUtils.havePermissionToPostNotifications(this.context))), TuplesKt.m122991a(MapIdentifiable.DARK_MODE_LABEL, Boolean.valueOf(UtilsExtensionsKt.isDarkModeOn(this.context))), TuplesKt.m122991a("background_data_fetch", this.connectivityPermissions.get(Integer.valueOf(this.connectivityManager.getRestrictBackgroundStatus())))));
    }
}
