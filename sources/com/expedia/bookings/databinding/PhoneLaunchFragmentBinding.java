package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.C9869R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class PhoneLaunchFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final FloatingActionButton chatBotFab;

    @NonNull
    public final SectionLaunchErrorBinding launchError;

    @NonNull
    public final RecyclerView launchListWidget;

    @NonNull
    private final CoordinatorLayout rootView;

    private PhoneLaunchFragmentBinding(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull SectionLaunchErrorBinding sectionLaunchErrorBinding, @NonNull RecyclerView recyclerView) {
        this.rootView = coordinatorLayout;
        this.chatBotFab = floatingActionButton;
        this.launchError = sectionLaunchErrorBinding;
        this.launchListWidget = recyclerView;
    }

    @NonNull
    public static PhoneLaunchFragmentBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C9869R.id.chat_bot_fab;
        FloatingActionButton floatingActionButton = (FloatingActionButton) C29071b.m86554a(view, i14);
        if (floatingActionButton != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9869R.id.launch_error))) != null) {
            SectionLaunchErrorBinding sectionLaunchErrorBindingBind = SectionLaunchErrorBinding.bind(viewM86554a);
            int i15 = C9869R.id.launch_list_widget;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i15);
            if (recyclerView != null) {
                return new PhoneLaunchFragmentBinding((CoordinatorLayout) view, floatingActionButton, sectionLaunchErrorBindingBind, recyclerView);
            }
            i14 = i15;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PhoneLaunchFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PhoneLaunchFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.phone_launch_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
