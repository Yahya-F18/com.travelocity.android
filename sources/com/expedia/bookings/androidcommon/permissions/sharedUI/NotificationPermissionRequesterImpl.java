package com.expedia.bookings.androidcommon.permissions.sharedUI;

import android.content.Context;
import android.os.Build;
import androidx.core.app.C3747q;
import com.expedia.bookings.androidcommon.communicationCenter.PushNotificationPermissionState;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sz2.InterfaceC71247a;

/* compiled from: NotificationPermissionRequesterImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/sharedUI/NotificationPermissionRequesterImpl;", "Lsz2/a;", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "persistenceSource", "<init>", "(Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;)V", "", "onPermissionAccepted", "()V", "onPermissionDeclined", "checkIfPermissionRequestedBefore", "Lsz2/a$a;", "source", "onPermissionRequested", "(Lsz2/a$a;)V", "Landroid/content/Context;", "context", "", "isNotificationPermissionEnabled", "(Landroid/content/Context;)Z", "isGranted", "onPermissionResult", "(Landroid/content/Context;ZLsz2/a$a;)V", "shouldShowPermission", "setPermissionAskedBefore", "Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PushNotificationPersistenceSource;", "Ln0/i1;", "shouldRequestPermission", "Ln0/i1;", "permissionAskedBefore", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NotificationPermissionRequesterImpl implements InterfaceC71247a {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53449i1<Boolean> permissionAskedBefore;

    @NotNull
    private final PushNotificationPersistenceSource persistenceSource;

    @NotNull
    private final InterfaceC53449i1<Boolean> shouldRequestPermission;

    public NotificationPermissionRequesterImpl(@NotNull PushNotificationPersistenceSource persistenceSource) {
        Intrinsics.checkNotNullParameter(persistenceSource, "persistenceSource");
        this.persistenceSource = persistenceSource;
        Boolean bool = Boolean.FALSE;
        this.shouldRequestPermission = C53513x2.m167685f(bool, null, 2, null);
        this.permissionAskedBefore = C53513x2.m167685f(bool, null, 2, null);
    }

    private final void checkIfPermissionRequestedBefore() {
        PushNotificationPermissionState pushNotificationPermissionState = this.persistenceSource.getPushNotificationPermissionState();
        this.shouldRequestPermission.setValue(Boolean.valueOf((pushNotificationPermissionState == PushNotificationPermissionState.SHOULD_NOT_REQUEST || pushNotificationPermissionState == PushNotificationPermissionState.UNKNOWN) ? false : true));
        this.permissionAskedBefore.setValue(Boolean.valueOf(this.persistenceSource.getPushNotificationsPermissionAskedBefore()));
    }

    private final void onPermissionAccepted() {
        setPermissionAskedBefore();
        this.persistenceSource.setPushNotificationPermissionState(PushNotificationPermissionState.SHOULD_REQUEST);
        this.shouldRequestPermission.setValue(Boolean.TRUE);
    }

    private final void onPermissionDeclined() {
        if (!this.persistenceSource.getPushNotificationsPermissionAskedBefore()) {
            setPermissionAskedBefore();
        }
        this.persistenceSource.setPushNotificationPermissionState(PushNotificationPermissionState.SHOULD_NOT_REQUEST);
        this.shouldRequestPermission.setValue(Boolean.FALSE);
    }

    public boolean isNotificationPermissionEnabled(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C3747q.m16418c(context).m16421a();
    }

    @Override // sz2.InterfaceC71247a
    public void onPermissionRequested(@NotNull InterfaceC71247a.a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        setPermissionAskedBefore();
        this.persistenceSource.setPushPromptSource(source);
    }

    @Override // sz2.InterfaceC71247a
    public void onPermissionResult(@NotNull Context context, boolean isGranted, @NotNull InterfaceC71247a.a source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        if (isGranted) {
            onPermissionAccepted();
        } else {
            if (UtilsExtensionsKt.shouldShowRequestPermissionRationale(context) || !this.permissionAskedBefore.getValue().booleanValue()) {
                return;
            }
            onPermissionDeclined();
        }
    }

    public final void setPermissionAskedBefore() {
        this.persistenceSource.setPushNotificationsPermissionAskedBefore(true);
        this.permissionAskedBefore.setValue(Boolean.TRUE);
    }

    @Override // sz2.InterfaceC71247a
    public boolean shouldShowPermission(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        checkIfPermissionRequestedBefore();
        return Build.VERSION.SDK_INT >= 33 && UtilsExtensionsKt.shouldShowRequestPermissionRationale(context) && this.shouldRequestPermission.getValue().booleanValue();
    }
}
