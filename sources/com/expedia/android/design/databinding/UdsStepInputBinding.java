package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsStepInputBinding implements InterfaceC29070a {

    @NonNull
    public final ImageButton decrementIcon;

    @NonNull
    public final ImageButton incrementIcon;

    @NonNull
    public final TextView label;

    @NonNull
    public final TextView labelCaption;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView stepValue;

    private UdsStepInputBinding(@NonNull LinearLayout linearLayout, @NonNull ImageButton imageButton, @NonNull ImageButton imageButton2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = linearLayout;
        this.decrementIcon = imageButton;
        this.incrementIcon = imageButton2;
        this.label = textView;
        this.labelCaption = textView2;
        this.stepValue = textView3;
    }

    @NonNull
    public static UdsStepInputBinding bind(@NonNull View view) {
        int i14 = C9671R.id.decrement_icon;
        ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
        if (imageButton != null) {
            i14 = C9671R.id.increment_icon;
            ImageButton imageButton2 = (ImageButton) C29071b.m86554a(view, i14);
            if (imageButton2 != null) {
                i14 = C9671R.id.label;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C9671R.id.label_caption;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C9671R.id.step_value;
                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                        if (textView3 != null) {
                            return new UdsStepInputBinding((LinearLayout) view, imageButton, imageButton2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsStepInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsStepInputBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_step_input, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
