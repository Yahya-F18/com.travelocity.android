package com.expedia.bookings.androidcommon.permissions.sharedUI;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.C3731a;
import com.expedia.bookings.androidcommon.utils.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zk2.InterfaceC87968d;

/* compiled from: PermissionRequesterHandlerImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\b*\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\b*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ'\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR(\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PermissionRequesterHandlerImpl;", "Lzk2/d;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "", "permission", "", "onPermissionGranted", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onPermissionDeclined", "(Ljava/lang/String;Landroid/content/Context;)V", "resetPermission", "", "declinedBefore", "(Ljava/lang/String;)I", "newValue", "setDeclinedBefore", "(Ljava/lang/String;I)V", "onPermissionRequested", "", "isGranted", "onPermissionResult", "(Ljava/lang/String;ZLandroid/content/Context;)V", "shouldShowPermissionPrompt", "(Ljava/lang/String;Landroid/content/Context;)Z", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "preRequestRationale", "Z", "getPreRequestRationale", "()Z", "setPreRequestRationale", "(Z)V", "getPreRequestRationale$annotations", "()V", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PermissionRequesterHandlerImpl implements InterfaceC87968d {

    @NotNull
    private static final String DECLINED_BEFORE = "DECLINED_BEFORE_";

    @NotNull
    private final PersistenceProvider persistenceProvider;
    private boolean preRequestRationale;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PermissionRequesterHandlerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u0019\u0010\b\u001a\u00020\t*\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/sharedUI/PermissionRequesterHandlerImpl$Companion;", "", "<init>", "()V", "DECLINED_BEFORE", "", "declinedBeforeKey", "permission", "shouldRequestPermissionRationale", "", "context", "Landroid/content/Context;", "shouldRequestPermissionRationale$AndroidCommon_release", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String declinedBeforeKey(String permission) {
            return PermissionRequesterHandlerImpl.DECLINED_BEFORE + permission;
        }

        public final boolean shouldRequestPermissionRationale$AndroidCommon_release(@NotNull String str, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(context, "context");
            AppCompatActivity appCompatActivityFindActivity = ContextExtensionsKt.findActivity(context);
            if (appCompatActivityFindActivity != null) {
                return C3731a.m16212j(appCompatActivityFindActivity, str);
            }
            return false;
        }

        private Companion() {
        }
    }

    public PermissionRequesterHandlerImpl(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        this.persistenceProvider = persistenceProvider;
    }

    private final int declinedBefore(String str) {
        return this.persistenceProvider.getInt(INSTANCE.declinedBeforeKey(str), 0);
    }

    private final void onPermissionDeclined(String permission, Context context) {
        boolean zShouldRequestPermissionRationale$AndroidCommon_release = INSTANCE.shouldRequestPermissionRationale$AndroidCommon_release(permission, context);
        boolean z14 = this.preRequestRationale;
        if (z14 || zShouldRequestPermissionRationale$AndroidCommon_release) {
            if (!z14 && zShouldRequestPermissionRationale$AndroidCommon_release) {
                setDeclinedBefore(permission, 1);
            } else {
                if (!z14 || zShouldRequestPermissionRationale$AndroidCommon_release) {
                    return;
                }
                setDeclinedBefore(permission, 2);
            }
        }
    }

    private final void onPermissionGranted(String permission) {
        resetPermission(permission);
        this.preRequestRationale = false;
    }

    private final void resetPermission(String str) {
        setDeclinedBefore(str, 0);
    }

    private final void setDeclinedBefore(String str, int i14) {
        this.persistenceProvider.putInt(INSTANCE.declinedBeforeKey(str), i14);
    }

    public final boolean getPreRequestRationale() {
        return this.preRequestRationale;
    }

    @Override // zk2.InterfaceC87968d
    public void onPermissionRequested(@NotNull String permission, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zShouldRequestPermissionRationale$AndroidCommon_release = INSTANCE.shouldRequestPermissionRationale$AndroidCommon_release(permission, context);
        this.preRequestRationale = zShouldRequestPermissionRationale$AndroidCommon_release;
        if (zShouldRequestPermissionRationale$AndroidCommon_release) {
            setDeclinedBefore(permission, 1);
        }
    }

    @Override // zk2.InterfaceC87968d
    public void onPermissionResult(@NotNull String permission, boolean isGranted, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(context, "context");
        if (isGranted) {
            onPermissionGranted(permission);
        } else {
            onPermissionDeclined(permission, context);
        }
    }

    public final void setPreRequestRationale(boolean z14) {
        this.preRequestRationale = z14;
    }

    @Override // zk2.InterfaceC87968d
    public boolean shouldShowPermissionPrompt(@NotNull String permission, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.shouldRequestPermissionRationale$AndroidCommon_release(permission, context) || declinedBefore(permission) <= 0;
    }

    public static /* synthetic */ void getPreRequestRationale$annotations() {
    }
}
