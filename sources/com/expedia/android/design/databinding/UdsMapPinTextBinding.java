package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsMapPinTextBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout clusteredStateContainer;

    @NonNull
    public final FrameLayout defaultStateContainer;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final LinearLayout savedSelectedStateContainer;

    @NonNull
    public final LinearLayout savedStateContainer;

    @NonNull
    public final FrameLayout selectedStateContainer;

    @NonNull
    public final TextView udsMapPinClusteredText;

    @NonNull
    public final TextView udsMapPinDefaultText;

    @NonNull
    public final TextView udsMapPinSavedSelectedText;

    @NonNull
    public final TextView udsMapPinSavedText;

    @NonNull
    public final TextView udsMapPinSelectedText;

    private UdsMapPinTextBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull FrameLayout frameLayout4, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.rootView = frameLayout;
        this.clusteredStateContainer = frameLayout2;
        this.defaultStateContainer = frameLayout3;
        this.savedSelectedStateContainer = linearLayout;
        this.savedStateContainer = linearLayout2;
        this.selectedStateContainer = frameLayout4;
        this.udsMapPinClusteredText = textView;
        this.udsMapPinDefaultText = textView2;
        this.udsMapPinSavedSelectedText = textView3;
        this.udsMapPinSavedText = textView4;
        this.udsMapPinSelectedText = textView5;
    }

    @NonNull
    public static UdsMapPinTextBinding bind(@NonNull View view) {
        int i14 = C9671R.id.clustered_state_container;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C9671R.id.default_state_container;
            FrameLayout frameLayout2 = (FrameLayout) C29071b.m86554a(view, i14);
            if (frameLayout2 != null) {
                i14 = C9671R.id.saved_selected_state_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C9671R.id.saved_state_container;
                    LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout2 != null) {
                        i14 = C9671R.id.selected_state_container;
                        FrameLayout frameLayout3 = (FrameLayout) C29071b.m86554a(view, i14);
                        if (frameLayout3 != null) {
                            i14 = C9671R.id.uds_map_pin_clustered_text;
                            TextView textView = (TextView) C29071b.m86554a(view, i14);
                            if (textView != null) {
                                i14 = C9671R.id.uds_map_pin_default_text;
                                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                if (textView2 != null) {
                                    i14 = C9671R.id.uds_map_pin_saved_selected_text;
                                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView3 != null) {
                                        i14 = C9671R.id.uds_map_pin_saved_text;
                                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView4 != null) {
                                            i14 = C9671R.id.uds_map_pin_selected_text;
                                            TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView5 != null) {
                                                return new UdsMapPinTextBinding((FrameLayout) view, frameLayout, frameLayout2, linearLayout, linearLayout2, frameLayout3, textView, textView2, textView3, textView4, textView5);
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
    public static UdsMapPinTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsMapPinTextBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_map_pin_text, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
