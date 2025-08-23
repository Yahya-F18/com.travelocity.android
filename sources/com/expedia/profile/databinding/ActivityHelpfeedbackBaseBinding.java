package com.expedia.profile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentContainerView;
import com.expedia.profile.C17494R;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class ActivityHelpfeedbackBaseBinding implements InterfaceC29070a {

    @NonNull
    public final FragmentContainerView navHostFragment;

    @NonNull
    private final FragmentContainerView rootView;

    private ActivityHelpfeedbackBaseBinding(@NonNull FragmentContainerView fragmentContainerView, @NonNull FragmentContainerView fragmentContainerView2) {
        this.rootView = fragmentContainerView;
        this.navHostFragment = fragmentContainerView2;
    }

    @NonNull
    public static ActivityHelpfeedbackBaseBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
        return new ActivityHelpfeedbackBaseBinding(fragmentContainerView, fragmentContainerView);
    }

    @NonNull
    public static ActivityHelpfeedbackBaseBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityHelpfeedbackBaseBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C17494R.layout.activity_helpfeedback_base, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FragmentContainerView getRoot() {
        return this.rootView;
    }
}
