package com.expedia.bookings.itin.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.widget.Toast;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.androidcommon.utils.SocialUtils;
import com.expedia.bookings.utils.ClipboardUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PhoneCallUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/PhoneCallUtilImpl;", "Lcom/expedia/bookings/androidcommon/utils/PhoneCallUtil;", "packageManager", "Landroid/content/pm/PackageManager;", "<init>", "(Landroid/content/pm/PackageManager;)V", "getPackageManager", "()Landroid/content/pm/PackageManager;", "makePhoneCall", "", "context", "Landroid/content/Context;", "phoneNumber", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PhoneCallUtilImpl implements PhoneCallUtil {
    public static final int $stable = 8;

    @NotNull
    private final PackageManager packageManager;

    public PhoneCallUtilImpl(@NotNull PackageManager packageManager) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        this.packageManager = packageManager;
    }

    @NotNull
    public final PackageManager getPackageManager() {
        return this.packageManager;
    }

    @Override // com.expedia.bookings.androidcommon.utils.PhoneCallUtil
    public void makePhoneCall(@NotNull Context context, @NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        if (this.packageManager.hasSystemFeature("android.hardware.telephony") && phoneNumber.length() > 0) {
            SocialUtils.call(context, phoneNumber);
        } else {
            ClipboardUtils.setText(context, phoneNumber);
            Toast.makeText(context, C10001R.string.toast_copied_to_clipboard, 0).show();
        }
    }
}
