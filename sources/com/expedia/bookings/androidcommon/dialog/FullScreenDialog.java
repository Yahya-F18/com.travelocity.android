package com.expedia.bookings.androidcommon.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.DialogC1574p;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.systemui.WindowDecorExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullScreenDialog.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dialog/FullScreenDialog;", "Landroidx/appcompat/app/p;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FullScreenDialog extends DialogC1574p {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenDialog(@NotNull Context context) {
        super(context, C10001R.style.Theme_App_FullScreenDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        supportRequestWindowFeature(1);
    }

    @Override // androidx.appcompat.app.DialogC1574p, androidx.view.DialogC1512k, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            WindowDecorExtensionsKt.setOpaqueStatusBar(window);
            WindowDecorExtensionsKt.statusBarContrastEnforced(window, true);
            window.setLayout(-1, -1);
        }
    }
}
