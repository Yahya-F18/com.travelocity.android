package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class WidgetTravelerPickerBinding implements InterfaceC29070a {

    @NonNull
    public final TextView adult;

    @NonNull
    public final ImageButton adultsMinus;

    @NonNull
    public final ImageButton adultsPlus;

    @NonNull
    public final TextView childAgeLabel;

    @NonNull
    public final Spinner childSpinner1;

    @NonNull
    public final Spinner childSpinner2;

    @NonNull
    public final Spinner childSpinner3;

    @NonNull
    public final Spinner childSpinner4;

    @NonNull
    public final Spinner childSpinner5;

    @NonNull
    public final Spinner childSpinner6;

    @NonNull
    public final TextView children;

    @NonNull
    public final LinearLayout childrenAgesBottomContainer;

    @NonNull
    public final LinearLayout childrenAgesMiddleContainer;

    @NonNull
    public final ImageButton childrenMinus;

    @NonNull
    public final ImageButton childrenPlus;

    @NonNull
    private final View rootView;

    @NonNull
    public final ScrollView scrollContainer;

    private WidgetTravelerPickerBinding(@NonNull View view, @NonNull TextView textView, @NonNull ImageButton imageButton, @NonNull ImageButton imageButton2, @NonNull TextView textView2, @NonNull Spinner spinner, @NonNull Spinner spinner2, @NonNull Spinner spinner3, @NonNull Spinner spinner4, @NonNull Spinner spinner5, @NonNull Spinner spinner6, @NonNull TextView textView3, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull ImageButton imageButton3, @NonNull ImageButton imageButton4, @NonNull ScrollView scrollView) {
        this.rootView = view;
        this.adult = textView;
        this.adultsMinus = imageButton;
        this.adultsPlus = imageButton2;
        this.childAgeLabel = textView2;
        this.childSpinner1 = spinner;
        this.childSpinner2 = spinner2;
        this.childSpinner3 = spinner3;
        this.childSpinner4 = spinner4;
        this.childSpinner5 = spinner5;
        this.childSpinner6 = spinner6;
        this.children = textView3;
        this.childrenAgesBottomContainer = linearLayout;
        this.childrenAgesMiddleContainer = linearLayout2;
        this.childrenMinus = imageButton3;
        this.childrenPlus = imageButton4;
        this.scrollContainer = scrollView;
    }

    @NonNull
    public static WidgetTravelerPickerBinding bind(@NonNull View view) {
        int i14 = C9869R.id.adult;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.adults_minus;
            ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
            if (imageButton != null) {
                i14 = C9869R.id.adults_plus;
                ImageButton imageButton2 = (ImageButton) C29071b.m86554a(view, i14);
                if (imageButton2 != null) {
                    i14 = C9869R.id.child_age_label;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C9869R.id.child_spinner_1;
                        Spinner spinner = (Spinner) C29071b.m86554a(view, i14);
                        if (spinner != null) {
                            i14 = C9869R.id.child_spinner_2;
                            Spinner spinner2 = (Spinner) C29071b.m86554a(view, i14);
                            if (spinner2 != null) {
                                i14 = C9869R.id.child_spinner_3;
                                Spinner spinner3 = (Spinner) C29071b.m86554a(view, i14);
                                if (spinner3 != null) {
                                    i14 = C9869R.id.child_spinner_4;
                                    Spinner spinner4 = (Spinner) C29071b.m86554a(view, i14);
                                    if (spinner4 != null) {
                                        i14 = C9869R.id.child_spinner_5;
                                        Spinner spinner5 = (Spinner) C29071b.m86554a(view, i14);
                                        if (spinner5 != null) {
                                            i14 = C9869R.id.child_spinner_6;
                                            Spinner spinner6 = (Spinner) C29071b.m86554a(view, i14);
                                            if (spinner6 != null) {
                                                i14 = C9869R.id.children;
                                                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                                if (textView3 != null) {
                                                    i14 = C9869R.id.children_ages_bottom_container;
                                                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                                                    if (linearLayout != null) {
                                                        i14 = C9869R.id.children_ages_middle_container;
                                                        LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                                                        if (linearLayout2 != null) {
                                                            i14 = C9869R.id.children_minus;
                                                            ImageButton imageButton3 = (ImageButton) C29071b.m86554a(view, i14);
                                                            if (imageButton3 != null) {
                                                                i14 = C9869R.id.children_plus;
                                                                ImageButton imageButton4 = (ImageButton) C29071b.m86554a(view, i14);
                                                                if (imageButton4 != null) {
                                                                    i14 = C9869R.id.scroll_container;
                                                                    ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                                                                    if (scrollView != null) {
                                                                        return new WidgetTravelerPickerBinding(view, textView, imageButton, imageButton2, textView2, spinner, spinner2, spinner3, spinner4, spinner5, spinner6, textView3, linearLayout, linearLayout2, imageButton3, imageButton4, scrollView);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetTravelerPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9869R.layout.widget_traveler_picker, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
