package com.expedia.bookings.itin.utils;

import android.content.Context;
import android.widget.Toast;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.ClipboardUtils;
import com.expedia.bookings.utils.IToaster;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Toaster.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/Toaster;", "Lcom/expedia/bookings/utils/IToaster;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "toastContentLongAndCopy", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "toast", "toastAndCopy", GrowthMobileProviderImpl.MESSAGE, "", "stringRes", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Toaster implements IToaster {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public Toaster(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.expedia.bookings.utils.IToaster
    public void toast(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Toast.makeText(this.context, text, 0).show();
    }

    @Override // com.expedia.bookings.utils.IToaster
    public void toastAndCopy(@NotNull CharSequence message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.length() > 0) {
            ClipboardUtils.setText(this.context, message);
            Toast.makeText(this.context, C10001R.string.toast_copied_to_clipboard, 0).show();
        }
    }

    @Override // com.expedia.bookings.utils.IToaster
    public void toastContentLongAndCopy(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ClipboardUtils.setText(this.context, text);
        Toast.makeText(this.context, text, 1).show();
    }

    @Override // com.expedia.bookings.utils.IToaster
    public void toast(int stringRes) {
        Toast.makeText(this.context, stringRes, 0).show();
    }
}
