package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.flights.C14424R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class UpsellShowMoreDialogBinding implements InterfaceC29070a {

    @NonNull
    public final TextView airlineNameHeading;

    @NonNull
    public final RecyclerView basicAmenity;

    @NonNull
    public final TextView cabinClass;

    @NonNull
    public final TextView fareFamilyHeading;

    @NonNull
    public final RecyclerView includedAmenity;

    @NonNull
    public final TextView includedListHeading;

    @NonNull
    public final RecyclerView notIncludedAmenity;

    @NonNull
    public final TextView notIncludedListHeading;

    @NonNull
    public final RecyclerView paidAmenity;

    @NonNull
    public final TextView paidListHeading;

    @NonNull
    private final NestedScrollView rootView;

    private UpsellShowMoreDialogBinding(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull RecyclerView recyclerView2, @NonNull TextView textView4, @NonNull RecyclerView recyclerView3, @NonNull TextView textView5, @NonNull RecyclerView recyclerView4, @NonNull TextView textView6) {
        this.rootView = nestedScrollView;
        this.airlineNameHeading = textView;
        this.basicAmenity = recyclerView;
        this.cabinClass = textView2;
        this.fareFamilyHeading = textView3;
        this.includedAmenity = recyclerView2;
        this.includedListHeading = textView4;
        this.notIncludedAmenity = recyclerView3;
        this.notIncludedListHeading = textView5;
        this.paidAmenity = recyclerView4;
        this.paidListHeading = textView6;
    }

    @NonNull
    public static UpsellShowMoreDialogBinding bind(@NonNull View view) {
        int i14 = C14424R.id.airline_name_heading;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C14424R.id.basic_amenity;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
            if (recyclerView != null) {
                i14 = C14424R.id.cabin_class;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C14424R.id.fare_family_heading;
                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                    if (textView3 != null) {
                        i14 = C14424R.id.included_amenity;
                        RecyclerView recyclerView2 = (RecyclerView) C29071b.m86554a(view, i14);
                        if (recyclerView2 != null) {
                            i14 = C14424R.id.included_list_heading;
                            TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                            if (textView4 != null) {
                                i14 = C14424R.id.not_included_amenity;
                                RecyclerView recyclerView3 = (RecyclerView) C29071b.m86554a(view, i14);
                                if (recyclerView3 != null) {
                                    i14 = C14424R.id.not_included_list_heading;
                                    TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView5 != null) {
                                        i14 = C14424R.id.paid_amenity;
                                        RecyclerView recyclerView4 = (RecyclerView) C29071b.m86554a(view, i14);
                                        if (recyclerView4 != null) {
                                            i14 = C14424R.id.paid_list_heading;
                                            TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView6 != null) {
                                                return new UpsellShowMoreDialogBinding((NestedScrollView) view, textView, recyclerView, textView2, textView3, recyclerView2, textView4, recyclerView3, textView5, recyclerView4, textView6);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UpsellShowMoreDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UpsellShowMoreDialogBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.upsell_show_more_dialog, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
