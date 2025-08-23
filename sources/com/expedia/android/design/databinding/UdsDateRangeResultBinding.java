package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.C9671R;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsDateRangeResultBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout dateRangeContentContainer;

    @NonNull
    public final EGDSSkeleton dateRangeLoadingSkeleton;

    @NonNull
    public final TextView dateRangeResultDate;

    @NonNull
    public final TextView dateRangeResultPrice;

    @NonNull
    private final ConstraintLayout rootView;

    private UdsDateRangeResultBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull EGDSSkeleton eGDSSkeleton, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = constraintLayout;
        this.dateRangeContentContainer = linearLayout;
        this.dateRangeLoadingSkeleton = eGDSSkeleton;
        this.dateRangeResultDate = textView;
        this.dateRangeResultPrice = textView2;
    }

    @NonNull
    public static UdsDateRangeResultBinding bind(@NonNull View view) {
        int i14 = C9671R.id.date_range_content_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C9671R.id.date_range_loading_skeleton;
            EGDSSkeleton eGDSSkeleton = (EGDSSkeleton) C29071b.m86554a(view, i14);
            if (eGDSSkeleton != null) {
                i14 = C9671R.id.date_range_result_date;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C9671R.id.date_range_result_price;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        return new UdsDateRangeResultBinding((ConstraintLayout) view, linearLayout, eGDSSkeleton, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsDateRangeResultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsDateRangeResultBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_date_range_result, viewGroup, false);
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
