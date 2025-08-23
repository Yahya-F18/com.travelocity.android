package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.component.typography.UDSTypographyView;
import com.expedia.android.trips.C9867R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class RightChevronListItemBinding implements InterfaceC29070a {

    @NonNull
    public final UDSCardView cardView;

    @NonNull
    private final UDSCardView rootView;

    @NonNull
    public final TextView subtitle;

    @NonNull
    public final UDSTypographyView title;

    private RightChevronListItemBinding(@NonNull UDSCardView uDSCardView, @NonNull UDSCardView uDSCardView2, @NonNull TextView textView, @NonNull UDSTypographyView uDSTypographyView) {
        this.rootView = uDSCardView;
        this.cardView = uDSCardView2;
        this.subtitle = textView;
        this.title = uDSTypographyView;
    }

    @NonNull
    public static RightChevronListItemBinding bind(@NonNull View view) {
        UDSCardView uDSCardView = (UDSCardView) view;
        int i14 = C9867R.id.subtitle;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9867R.id.title;
            UDSTypographyView uDSTypographyView = (UDSTypographyView) C29071b.m86554a(view, i14);
            if (uDSTypographyView != null) {
                return new RightChevronListItemBinding(uDSCardView, uDSCardView, textView, uDSTypographyView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static RightChevronListItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static RightChevronListItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.right_chevron_list_item, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSCardView getRoot() {
        return this.rootView;
    }
}
