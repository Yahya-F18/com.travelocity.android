package com.expedia.bookings.shaketoreport;

import android.content.SharedPreferences;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;

/* compiled from: FeatureEnabledController.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR0\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/FeatureEnabledController;", "", "Landroid/content/SharedPreferences;", "sharedPreferences", "", "isDebug", "<init>", "(Landroid/content/SharedPreferences;Z)V", "", "enableShakeToReportFromDeeplink", "()V", "Landroid/content/SharedPreferences;", "Law3/e0;", "value", "isEnabled", "Law3/e0;", "()Law3/e0;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FeatureEnabledController {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC5597e0<Boolean> isEnabled;

    @NotNull
    private final SharedPreferences sharedPreferences;

    public FeatureEnabledController(@NotNull SharedPreferences sharedPreferences, boolean z14) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
        this.isEnabled = C5629u0.m25784a(Boolean.FALSE);
        if (sharedPreferences.getBoolean("isEnabled", false)) {
            C78546a.INSTANCE.mo246636a("SHAKE: Enable Shake to report because deeplink already used!", new Object[0]);
            this.isEnabled.setValue(Boolean.TRUE);
        }
        if (z14) {
            C78546a.INSTANCE.mo246636a("SHAKE: Enable Shake to report because debug build used!", new Object[0]);
            this.isEnabled.setValue(Boolean.TRUE);
        }
    }

    public final void enableShakeToReportFromDeeplink() {
        C78546a.INSTANCE.mo246636a("SHAKE: EnableFromDeeplink", new Object[0]);
        this.isEnabled.setValue(Boolean.TRUE);
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putBoolean("isEnabled", true);
        editorEdit.apply();
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> isEnabled() {
        return this.isEnabled;
    }
}
