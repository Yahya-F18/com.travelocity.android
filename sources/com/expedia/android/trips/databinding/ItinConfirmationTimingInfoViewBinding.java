package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationTimingInfoViewBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView centerArrow;

    @NonNull
    public final TextView itinConfirmationBookingInfo;

    @NonNull
    public final TextView itinEndDate;

    @NonNull
    public final LinearLayout itinEndDetails;

    @NonNull
    public final TextView itinEndTime;

    @NonNull
    public final TextView itinEndTimeRedEyeDays;

    @NonNull
    public final TextView itinEndTitle;

    @NonNull
    public final TextView itinStartDate;

    @NonNull
    public final LinearLayout itinStartDetails;

    @NonNull
    public final TextView itinStartTime;

    @NonNull
    public final TextView itinStartTitle;

    @NonNull
    public final TextView itinTimingsHeader;

    @NonNull
    private final ItinConfirmationTimingInfoView rootView;

    private ItinConfirmationTimingInfoViewBinding(@NonNull ItinConfirmationTimingInfoView itinConfirmationTimingInfoView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull LinearLayout linearLayout, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull LinearLayout linearLayout2, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9) {
        this.rootView = itinConfirmationTimingInfoView;
        this.centerArrow = imageView;
        this.itinConfirmationBookingInfo = textView;
        this.itinEndDate = textView2;
        this.itinEndDetails = linearLayout;
        this.itinEndTime = textView3;
        this.itinEndTimeRedEyeDays = textView4;
        this.itinEndTitle = textView5;
        this.itinStartDate = textView6;
        this.itinStartDetails = linearLayout2;
        this.itinStartTime = textView7;
        this.itinStartTitle = textView8;
        this.itinTimingsHeader = textView9;
    }

    @NonNull
    public static ItinConfirmationTimingInfoViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.center_arrow;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9867R.id.itin_confirmation_booking_info;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9867R.id.itin_end_date;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9867R.id.itin_end_details;
                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout != null) {
                        i14 = C9867R.id.itin_end_time;
                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                        if (textView3 != null) {
                            i14 = C9867R.id.itin_end_time_red_eye_days;
                            TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                            if (textView4 != null) {
                                i14 = C9867R.id.itin_end_title;
                                TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                if (textView5 != null) {
                                    i14 = C9867R.id.itin_start_date;
                                    TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView6 != null) {
                                        i14 = C9867R.id.itin_start_details;
                                        LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                                        if (linearLayout2 != null) {
                                            i14 = C9867R.id.itin_start_time;
                                            TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView7 != null) {
                                                i14 = C9867R.id.itin_start_title;
                                                TextView textView8 = (TextView) C29071b.m86554a(view, i14);
                                                if (textView8 != null) {
                                                    i14 = C9867R.id.itin_timings_header;
                                                    TextView textView9 = (TextView) C29071b.m86554a(view, i14);
                                                    if (textView9 != null) {
                                                        return new ItinConfirmationTimingInfoViewBinding((ItinConfirmationTimingInfoView) view, imageView, textView, textView2, linearLayout, textView3, textView4, textView5, textView6, linearLayout2, textView7, textView8, textView9);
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
    public static ItinConfirmationTimingInfoViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationTimingInfoViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_timing_info_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ItinConfirmationTimingInfoView getRoot() {
        return this.rootView;
    }
}
