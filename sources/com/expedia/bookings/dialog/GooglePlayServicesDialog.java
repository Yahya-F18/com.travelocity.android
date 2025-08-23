package com.expedia.bookings.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.google.android.gms.common.GoogleApiAvailability;

/* loaded from: classes4.dex */
public class GooglePlayServicesDialog {
    private Activity mActivity;
    private final DialogInterface.OnCancelListener mGooglePlayServicesOnCancelListener = new DialogInterface.OnCancelListener() { // from class: com.expedia.bookings.dialog.GooglePlayServicesDialog.1
        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            Log.m40551d("Google Play Services: onCancel");
            GooglePlayServicesDialog.this.startChecking();
        }
    };
    private final DialogInterface.OnKeyListener mGooglePlayServicesOnKeyListener = new DialogInterface.OnKeyListener() { // from class: com.expedia.bookings.dialog.GooglePlayServicesDialog.2
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
            Log.m40551d("Google Play Services: onKey");
            if (i14 != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            GooglePlayServicesDialog.this.mActivity.finish();
            return true;
        }
    };
    private final DialogInterface.OnClickListener mGooglePlayServicesOnClickListener = new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.dialog.GooglePlayServicesDialog.3
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i14) {
            Log.m40551d("Google Play Services: onClick");
            GooglePlayServicesDialog.this.mActivity.finish();
        }
    };

    public GooglePlayServicesDialog(Activity activity) {
        this.mActivity = activity;
    }

    public void startChecking() {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(this.mActivity);
        if (iIsGooglePlayServicesAvailable == 0) {
            Log.m40551d("Google Play Services: Everything fine, proceeding");
            return;
        }
        if (iIsGooglePlayServicesAvailable == 1 || iIsGooglePlayServicesAvailable == 2 || iIsGooglePlayServicesAvailable == 3 || iIsGooglePlayServicesAvailable == 9 || iIsGooglePlayServicesAvailable == 18) {
            Log.m40551d("Google Play Services: Raising dialog for user recoverable error " + iIsGooglePlayServicesAvailable);
            Dialog errorDialog = googleApiAvailability.getErrorDialog(this.mActivity, iIsGooglePlayServicesAvailable, 0);
            errorDialog.setOnCancelListener(this.mGooglePlayServicesOnCancelListener);
            errorDialog.setOnKeyListener(this.mGooglePlayServicesOnKeyListener);
            errorDialog.show();
            return;
        }
        Log.m40551d("Google Play Services: Raising dialog for unrecoverable error " + iIsGooglePlayServicesAvailable);
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(this.mActivity);
        uDSAlertDialogBuilder.setMessage(C9869R.string.google_play_services_unrecoverable_error);
        uDSAlertDialogBuilder.setNeutralButton(C10001R.string.button_text_ok, this.mGooglePlayServicesOnClickListener);
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        dialogInterfaceC1561cCreate.setOnCancelListener(this.mGooglePlayServicesOnCancelListener);
        dialogInterfaceC1561cCreate.setOnKeyListener(this.mGooglePlayServicesOnKeyListener);
        dialogInterfaceC1561cCreate.show();
    }
}
