package com.expedia.bookings.androidcommon.fragments;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.bookings.androidcommon.C10001R;

@TargetApi(11)
/* loaded from: classes3.dex */
public class SimpleDialogFragment extends DialogInterfaceOnCancelListenerC4017l {
    private static final String MESSAGE = "MESSAGE";
    private static final String TITLE = "TITLE";

    public static SimpleDialogFragment newInstance(String str, String str2) {
        SimpleDialogFragment simpleDialogFragment = new SimpleDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString(TITLE, str);
        bundle.putString("MESSAGE", str2);
        simpleDialogFragment.setArguments(bundle);
        return simpleDialogFragment;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(getArguments().getString(TITLE));
        builder.setMessage(getArguments().getString("MESSAGE"));
        builder.setNeutralButton(C10001R.string.button_text_ok, (DialogInterface.OnClickListener) null);
        return builder.create();
    }
}
