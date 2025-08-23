package com.expedia.bookings.androidcommon.dialog;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.DialogC1574p;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.systemui.WindowDecorExtensionsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DimDialog.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dialog/DimDialog;", "Landroidx/appcompat/app/p;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "content", LayoutFlexElement.JSON_PROPERTY_WRAP, "(Landroid/view/View;)Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "view", "setContentView", "(Landroid/view/View;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class DimDialog extends DialogC1574p {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DimDialog(@NotNull Context context) {
        super(context, C10001R.style.Theme_App_LoadingDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        supportRequestWindowFeature(1);
    }

    private final View wrap(View content) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(content, layoutParams);
        frameLayout.setBackground(new ColorDrawable(frameLayout.getResources().getColor(C18515R.color.scrim__base_fill__background_color, frameLayout.getContext().getTheme())));
        return frameLayout;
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

    @Override // androidx.appcompat.app.DialogC1574p, androidx.view.DialogC1512k, android.app.Dialog
    public void setContentView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrap(view));
    }
}
