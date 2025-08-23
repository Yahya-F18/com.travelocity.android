package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ActivityInviteFriendBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView bottomSnackBar;

    @NonNull
    public final UDSButton btnInvite;

    @NonNull
    public final UDSButton btnInviteFooter;

    @NonNull
    public final UDSToolbar inviteFriendToolbar;

    @NonNull
    public final LinearLayout llContainer;

    @NonNull
    public final ProgressBar pbInviteFriendLoading;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final TextView tvBookHotelHeading;

    @NonNull
    public final TextView tvBookHotelText;

    @NonNull
    public final TextView tvHowItWorks;

    @NonNull
    public final TextView tvSaveOnHotelWhenInvite;

    @NonNull
    public final TextView tvShareInvitationHeading;

    @NonNull
    public final TextView tvShareInvitationText;

    @NonNull
    public final TextView tvTNC;

    @NonNull
    public final TextView tvTNCFooter;

    @NonNull
    public final TextView tvTermsConditionsFooter;

    @NonNull
    public final TextView tvYouSave;

    @NonNull
    public final TextView tvYouSaveText;

    private ActivityInviteFriendBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ComposeView composeView, @NonNull UDSButton uDSButton, @NonNull UDSButton uDSButton2, @NonNull UDSToolbar uDSToolbar, @NonNull LinearLayout linearLayout, @NonNull ProgressBar progressBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11) {
        this.rootView = constraintLayout;
        this.bottomSnackBar = composeView;
        this.btnInvite = uDSButton;
        this.btnInviteFooter = uDSButton2;
        this.inviteFriendToolbar = uDSToolbar;
        this.llContainer = linearLayout;
        this.pbInviteFriendLoading = progressBar;
        this.tvBookHotelHeading = textView;
        this.tvBookHotelText = textView2;
        this.tvHowItWorks = textView3;
        this.tvSaveOnHotelWhenInvite = textView4;
        this.tvShareInvitationHeading = textView5;
        this.tvShareInvitationText = textView6;
        this.tvTNC = textView7;
        this.tvTNCFooter = textView8;
        this.tvTermsConditionsFooter = textView9;
        this.tvYouSave = textView10;
        this.tvYouSaveText = textView11;
    }

    @NonNull
    public static ActivityInviteFriendBinding bind(@NonNull View view) {
        int i14 = C9869R.id.bottom_snack_bar;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C9869R.id.btn_invite;
            UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
            if (uDSButton != null) {
                i14 = C9869R.id.btn_invite_footer;
                UDSButton uDSButton2 = (UDSButton) C29071b.m86554a(view, i14);
                if (uDSButton2 != null) {
                    i14 = C9869R.id.invite_friend_toolbar;
                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                    if (uDSToolbar != null) {
                        i14 = C9869R.id.ll_container;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            i14 = C9869R.id.pb_invite_friend_loading;
                            ProgressBar progressBar = (ProgressBar) C29071b.m86554a(view, i14);
                            if (progressBar != null) {
                                i14 = C9869R.id.tv_book_hotel_heading;
                                TextView textView = (TextView) C29071b.m86554a(view, i14);
                                if (textView != null) {
                                    i14 = C9869R.id.tv_book_hotel_text;
                                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView2 != null) {
                                        i14 = C9869R.id.tv_how_it_works;
                                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView3 != null) {
                                            i14 = C9869R.id.tv_save_on_hotel_when_invite;
                                            TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView4 != null) {
                                                i14 = C9869R.id.tv_share_invitation_heading;
                                                TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                                if (textView5 != null) {
                                                    i14 = C9869R.id.tv_share_invitation_text;
                                                    TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                                    if (textView6 != null) {
                                                        i14 = C9869R.id.tv_t_n_c;
                                                        TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                                        if (textView7 != null) {
                                                            i14 = C9869R.id.tv_t_n_c_footer;
                                                            TextView textView8 = (TextView) C29071b.m86554a(view, i14);
                                                            if (textView8 != null) {
                                                                i14 = C9869R.id.tv_terms_conditions_footer;
                                                                TextView textView9 = (TextView) C29071b.m86554a(view, i14);
                                                                if (textView9 != null) {
                                                                    i14 = C9869R.id.tv_you_save;
                                                                    TextView textView10 = (TextView) C29071b.m86554a(view, i14);
                                                                    if (textView10 != null) {
                                                                        i14 = C9869R.id.tv_you_save_text;
                                                                        TextView textView11 = (TextView) C29071b.m86554a(view, i14);
                                                                        if (textView11 != null) {
                                                                            return new ActivityInviteFriendBinding((ConstraintLayout) view, composeView, uDSButton, uDSButton2, uDSToolbar, linearLayout, progressBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityInviteFriendBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityInviteFriendBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.activity_invite_friend, viewGroup, false);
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
