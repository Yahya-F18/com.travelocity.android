package com.expedia.bookings.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogBuilder.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ=\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/dialog/DialogBuilder;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "isContextValidActivity", "(Landroid/content/Context;)Z", "", GrowthMobileProviderImpl.MESSAGE, "Lkotlin/Function0;", "", "retryFun", "cancelFun", "showRetryCancelDialog", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "action", "Landroidx/appcompat/app/c;", "createErrorDialog", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;)Landroidx/appcompat/app/c;", "showTimeoutDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "showNoInternetRetryDialog", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DialogBuilder {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public DialogBuilder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createErrorDialog$lambda$0(Function0 function0, DialogInterface dialogInterface, int i14) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    private final boolean isContextValidActivity(Context context) {
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showNoInternetRetryDialog$default(DialogBuilder dialogBuilder, Function0 function0, Function0 function02, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function0 = null;
        }
        dialogBuilder.showNoInternetRetryDialog(function0, function02);
    }

    private final void showRetryCancelDialog(Context context, String message, final Function0<Unit> retryFun, final Function0<Unit> cancelFun) {
        if (isContextValidActivity(context)) {
            UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
            uDSAlertDialogBuilder.setMessage((CharSequence) message).setNegativeButton((CharSequence) context.getResources().getString(C10001R.string.cancel_button_text), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.dialog.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i14) {
                    DialogBuilder.showRetryCancelDialog$lambda$1(cancelFun, dialogInterface, i14);
                }
            }).setCancelable(false);
            if (retryFun != null) {
                uDSAlertDialogBuilder.setPositiveButton((CharSequence) context.getResources().getString(C10001R.string.retry), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.dialog.b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i14) {
                        DialogBuilder.showRetryCancelDialog$lambda$3$lambda$2(retryFun, dialogInterface, i14);
                    }
                });
            }
            uDSAlertDialogBuilder.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRetryCancelDialog$lambda$1(Function0 function0, DialogInterface dialogInterface, int i14) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRetryCancelDialog$lambda$3$lambda$2(Function0 function0, DialogInterface dialogInterface, int i14) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    @NotNull
    public final DialogInterfaceC1561c createErrorDialog(@NotNull final Function0<Unit> action, @NotNull String message) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(message, "message");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(this.context);
        uDSAlertDialogBuilder.setMessage((CharSequence) message);
        uDSAlertDialogBuilder.setCancelable(false);
        uDSAlertDialogBuilder.setPositiveButton((CharSequence) this.context.getString(C10001R.string.error_popup_okay_label), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.dialog.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                DialogBuilder.createErrorDialog$lambda$0(action, dialogInterface, i14);
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        return dialogInterfaceC1561cCreate;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final void showNoInternetRetryDialog(Function0<Unit> retryFun, @NotNull Function0<Unit> cancelFun) {
        Intrinsics.checkNotNullParameter(cancelFun, "cancelFun");
        Context context = this.context;
        String string = context.getString(C10001R.string.error_no_internet);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showRetryCancelDialog(context, string, retryFun, cancelFun);
    }

    public final void showTimeoutDialog(@NotNull Function0<Unit> retryFun, @NotNull Function0<Unit> cancelFun) {
        Intrinsics.checkNotNullParameter(retryFun, "retryFun");
        Intrinsics.checkNotNullParameter(cancelFun, "cancelFun");
        String string = this.context.getString(C9869R.string.brand_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        showRetryCancelDialog(this.context, C37921a.m113651c(this.context, C10001R.string.error_server_TEMPLATE).m113662l("brand", string).m113657b().toString(), retryFun, cancelFun);
    }
}
