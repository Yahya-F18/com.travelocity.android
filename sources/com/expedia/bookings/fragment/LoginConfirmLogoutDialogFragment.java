package com.expedia.bookings.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import jr3.C37921a;

/* loaded from: classes4.dex */
public class LoginConfirmLogoutDialogFragment extends DialogInterfaceOnCancelListenerC4017l {
    private static final String ARG_MESSAGE = "ARG_MESSAGE";
    public static final String TAG = "LoginConfirmLogoutDialogFragment";
    private DoLogoutListener mListener;

    public interface DoLogoutListener {
        void doLogout();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.mListener = (DoLogoutListener) C10637Ui.findFragmentListener(this, DoLogoutListener.class, false);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    public Dialog onCreateDialog(Bundle bundle) {
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(getActivity());
        CharSequence charSequenceM113657b = C37921a.m113651c(getActivity(), C9869R.string.sign_out_confirmation_TEMPLATE).m113662l("brand", getString(C9869R.string.brand_name)).m113657b();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(ARG_MESSAGE)) {
            charSequenceM113657b = arguments.getString(ARG_MESSAGE);
        }
        uDSAlertDialogBuilder.setMessage(charSequenceM113657b);
        uDSAlertDialogBuilder.setCancelable(false);
        uDSAlertDialogBuilder.setPositiveButton(C9869R.string.sign_out, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.fragment.LoginConfirmLogoutDialogFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i14) {
                if (LoginConfirmLogoutDialogFragment.this.mListener != null) {
                    LoginConfirmLogoutDialogFragment.this.mListener.doLogout();
                }
            }
        });
        uDSAlertDialogBuilder.setNegativeButton(C10001R.string.cancel_button_text, new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.fragment.LoginConfirmLogoutDialogFragment.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i14) {
                LoginConfirmLogoutDialogFragment.this.dismiss();
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        dialogInterfaceC1561cCreate.setCanceledOnTouchOutside(false);
        return dialogInterfaceC1561cCreate;
    }
}
