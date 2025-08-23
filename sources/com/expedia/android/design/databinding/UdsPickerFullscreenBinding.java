package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSScrim;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsPickerFullscreenBinding implements InterfaceC29070a {

    @NonNull
    public final TextView bottomMessageTextView;

    @NonNull
    public final UDSScrim buttonScrim;

    @NonNull
    public final UDSButton confirmButton;

    @NonNull
    public final FrameLayout mtrlCalendarFrame;

    @NonNull
    public final ConstraintLayout positiveButtonContainer;

    @NonNull
    private final ConstraintLayout rootView;

    private UdsPickerFullscreenBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull UDSScrim uDSScrim, @NonNull UDSButton uDSButton, @NonNull FrameLayout frameLayout, @NonNull ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.bottomMessageTextView = textView;
        this.buttonScrim = uDSScrim;
        this.confirmButton = uDSButton;
        this.mtrlCalendarFrame = frameLayout;
        this.positiveButtonContainer = constraintLayout2;
    }

    @NonNull
    public static UdsPickerFullscreenBinding bind(@NonNull View view) {
        int i14 = C9671R.id.bottomMessageTextView;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9671R.id.buttonScrim;
            UDSScrim uDSScrim = (UDSScrim) C29071b.m86554a(view, i14);
            if (uDSScrim != null) {
                i14 = C9671R.id.confirmButton;
                UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                if (uDSButton != null) {
                    i14 = C9671R.id.mtrl_calendar_frame;
                    FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                    if (frameLayout != null) {
                        i14 = C9671R.id.positiveButtonContainer;
                        ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
                        if (constraintLayout != null) {
                            return new UdsPickerFullscreenBinding((ConstraintLayout) view, textView, uDSScrim, uDSButton, frameLayout, constraintLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsPickerFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsPickerFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_picker_fullscreen, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
