package com.expedia.packages.udp.backFlow;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.packages.C16389R;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.udp.backFlow.BackNavigationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BackNavigationDialog.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/packages/udp/backFlow/BackNavigationDialog;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isPackageUDPBackButtonEnable", "Lkotlin/Function0;", "", "onStartOver", "Landroidx/appcompat/app/c;", "getDialog", "(ZLkotlin/jvm/functions/Function0;)Landroidx/appcompat/app/c;", "Landroid/content/DialogInterface;", "dialog", "cancelClicked", "(Landroid/content/DialogInterface;)V", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "navigationSource", "setup", "(Lcom/expedia/packages/shared/PackagesNavigationSource;ZLkotlin/jvm/functions/Function0;)V", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class BackNavigationDialog extends View {
    public static final int $stable = 8;
    private PackagesNavigationSource navigationSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackNavigationDialog(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void cancelClicked(DialogInterface dialog) {
        dialog.dismiss();
    }

    private final DialogInterfaceC1561c getDialog(final boolean isPackageUDPBackButtonEnable, final Function0<Unit> onStartOver) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        if (!isPackageUDPBackButtonEnable) {
            uDSAlertDialogBuilder.setTitle(C16389R.string.package_checkout_close_dialog_title);
        }
        uDSAlertDialogBuilder.setMessage(isPackageUDPBackButtonEnable ? C16389R.string.package_checkout_back_button_dialog_message : C16389R.string.package_checkout_close_button_dialog_message);
        uDSAlertDialogBuilder.setNegativeButton((CharSequence) getContext().getString(C10001R.string.cancel_button_text), new DialogInterface.OnClickListener() { // from class: p83.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                BackNavigationDialog.getDialog$lambda$0(this.f237210d, dialogInterface, i14);
            }
        });
        uDSAlertDialogBuilder.setPositiveButton((CharSequence) getContext().getString(isPackageUDPBackButtonEnable ? C16389R.string.go_back : C16389R.string.start_again), new DialogInterface.OnClickListener() { // from class: p83.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                BackNavigationDialog.getDialog$lambda$1(onStartOver, isPackageUDPBackButtonEnable, this, dialogInterface, i14);
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        return dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDialog$lambda$0(BackNavigationDialog backNavigationDialog, DialogInterface dialogInterface, int i14) {
        Intrinsics.m123812g(dialogInterface);
        backNavigationDialog.cancelClicked(dialogInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDialog$lambda$1(Function0 function0, boolean z14, BackNavigationDialog backNavigationDialog, DialogInterface dialogInterface, int i14) {
        function0.invoke();
        PackagesNavigationSource packagesNavigationSource = null;
        if (z14) {
            PackagesNavigationSource packagesNavigationSource2 = backNavigationDialog.navigationSource;
            if (packagesNavigationSource2 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                packagesNavigationSource = packagesNavigationSource2;
            }
            packagesNavigationSource.navigateUp();
            return;
        }
        PackagesNavigationSource packagesNavigationSource3 = backNavigationDialog.navigationSource;
        if (packagesNavigationSource3 == null) {
            Intrinsics.m123828w("navigationSource");
        } else {
            packagesNavigationSource = packagesNavigationSource3;
        }
        packagesNavigationSource.navigateToSearch();
    }

    public final void setup(@NotNull PackagesNavigationSource navigationSource, boolean isPackageUDPBackButtonEnable, @NotNull Function0<Unit> onStartOver) {
        Intrinsics.checkNotNullParameter(navigationSource, "navigationSource");
        Intrinsics.checkNotNullParameter(onStartOver, "onStartOver");
        this.navigationSource = navigationSource;
        getDialog(isPackageUDPBackButtonEnable, onStartOver).show();
    }
}
