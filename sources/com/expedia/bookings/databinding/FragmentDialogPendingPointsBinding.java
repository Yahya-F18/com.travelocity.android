package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import android.widget.TableRow;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class FragmentDialogPendingPointsBinding implements InterfaceC29070a {

    @NonNull
    public final TextView activitiesDays;

    @NonNull
    public final TableRow activitiesPointsRow;

    @NonNull
    public final TableRow bundlesPointsRow;

    @NonNull
    public final TextView carsDays;

    @NonNull
    public final TableRow carsPointsRow;

    @NonNull
    public final TextView cruisesDays;

    @NonNull
    public final TableRow cruisesPointsRow;

    @NonNull
    public final TableRow flightPointsRow;

    @NonNull
    public final TextView flightsDays;

    @NonNull
    public final TextView hotelsDays;

    @NonNull
    public final TableRow hotelsPointsRow;

    @NonNull
    public final TextView packagesDays;

    @NonNull
    public final TextView packagesPp;

    @NonNull
    private final TableLayout rootView;

    private FragmentDialogPendingPointsBinding(@NonNull TableLayout tableLayout, @NonNull TextView textView, @NonNull TableRow tableRow, @NonNull TableRow tableRow2, @NonNull TextView textView2, @NonNull TableRow tableRow3, @NonNull TextView textView3, @NonNull TableRow tableRow4, @NonNull TableRow tableRow5, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TableRow tableRow6, @NonNull TextView textView6, @NonNull TextView textView7) {
        this.rootView = tableLayout;
        this.activitiesDays = textView;
        this.activitiesPointsRow = tableRow;
        this.bundlesPointsRow = tableRow2;
        this.carsDays = textView2;
        this.carsPointsRow = tableRow3;
        this.cruisesDays = textView3;
        this.cruisesPointsRow = tableRow4;
        this.flightPointsRow = tableRow5;
        this.flightsDays = textView4;
        this.hotelsDays = textView5;
        this.hotelsPointsRow = tableRow6;
        this.packagesDays = textView6;
        this.packagesPp = textView7;
    }

    @NonNull
    public static FragmentDialogPendingPointsBinding bind(@NonNull View view) {
        int i14 = C9869R.id.activities_days;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.activities_points_row;
            TableRow tableRow = (TableRow) C29071b.m86554a(view, i14);
            if (tableRow != null) {
                i14 = C9869R.id.bundles_points_row;
                TableRow tableRow2 = (TableRow) C29071b.m86554a(view, i14);
                if (tableRow2 != null) {
                    i14 = C9869R.id.cars_days;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C9869R.id.cars_points_row;
                        TableRow tableRow3 = (TableRow) C29071b.m86554a(view, i14);
                        if (tableRow3 != null) {
                            i14 = C9869R.id.cruises_days;
                            TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                            if (textView3 != null) {
                                i14 = C9869R.id.cruises_points_row;
                                TableRow tableRow4 = (TableRow) C29071b.m86554a(view, i14);
                                if (tableRow4 != null) {
                                    i14 = C9869R.id.flight_points_row;
                                    TableRow tableRow5 = (TableRow) C29071b.m86554a(view, i14);
                                    if (tableRow5 != null) {
                                        i14 = C9869R.id.flights_days;
                                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView4 != null) {
                                            i14 = C9869R.id.hotels_days;
                                            TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView5 != null) {
                                                i14 = C9869R.id.hotels_points_row;
                                                TableRow tableRow6 = (TableRow) C29071b.m86554a(view, i14);
                                                if (tableRow6 != null) {
                                                    i14 = C9869R.id.packages_days;
                                                    TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                                    if (textView6 != null) {
                                                        i14 = C9869R.id.packages_pp;
                                                        TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                                        if (textView7 != null) {
                                                            return new FragmentDialogPendingPointsBinding((TableLayout) view, textView, tableRow, tableRow2, textView2, tableRow3, textView3, tableRow4, tableRow5, textView4, textView5, tableRow6, textView6, textView7);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static FragmentDialogPendingPointsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentDialogPendingPointsBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.fragment_dialog_pending_points, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public TableLayout getRoot() {
        return this.rootView;
    }
}
