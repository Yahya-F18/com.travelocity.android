package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ActivityCleanlinessAndSafetyPracticesBinding implements InterfaceC29070a {

    @NonNull
    public final RecyclerView cleanlinessActivityRV;

    @NonNull
    private final RecyclerView rootView;

    private ActivityCleanlinessAndSafetyPracticesBinding(@NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2) {
        this.rootView = recyclerView;
        this.cleanlinessActivityRV = recyclerView2;
    }

    @NonNull
    public static ActivityCleanlinessAndSafetyPracticesBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        return new ActivityCleanlinessAndSafetyPracticesBinding(recyclerView, recyclerView);
    }

    @NonNull
    public static ActivityCleanlinessAndSafetyPracticesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityCleanlinessAndSafetyPracticesBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.activity_cleanliness_and_safety_practices, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RecyclerView getRoot() {
        return this.rootView;
    }
}
