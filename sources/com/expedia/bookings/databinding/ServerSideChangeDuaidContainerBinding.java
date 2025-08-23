package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ServerSideChangeDuaidContainerBinding implements InterfaceC29070a {

    @NonNull
    public final TextView Explanation1;

    @NonNull
    public final UDSButton changeDuaidButton;

    @NonNull
    public final UDSFormField duaidValue;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final View spacing;

    @NonNull
    public final TextView title;

    private ServerSideChangeDuaidContainerBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull UDSButton uDSButton, @NonNull UDSFormField uDSFormField, @NonNull View view, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.Explanation1 = textView;
        this.changeDuaidButton = uDSButton;
        this.duaidValue = uDSFormField;
        this.spacing = view;
        this.title = textView2;
    }

    @NonNull
    public static ServerSideChangeDuaidContainerBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C9869R.id.Explanation1;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.change_duaid_button;
            UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
            if (uDSButton != null) {
                i14 = C9869R.id.duaid_value;
                UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
                if (uDSFormField != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9869R.id.spacing))) != null) {
                    i14 = C9869R.id.title;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        return new ServerSideChangeDuaidContainerBinding((ConstraintLayout) view, textView, uDSButton, uDSFormField, viewM86554a, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ServerSideChangeDuaidContainerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ServerSideChangeDuaidContainerBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.server_side_change_duaid_container, viewGroup, false);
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
