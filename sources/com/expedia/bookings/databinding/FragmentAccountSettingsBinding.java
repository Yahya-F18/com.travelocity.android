package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class FragmentAccountSettingsBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton accountSignIn;

    @NonNull
    public final UDSToolbar accountToolbar;

    @NonNull
    public final ComposeView clickstreamDebuggerSheetComposeView;

    @NonNull
    public final FrameLayout debugSection;

    @NonNull
    public final FrameLayout fragmentViewGroupContainer;

    @NonNull
    public final ComposeView inlineNotificationBanner;

    @NonNull
    private final RelativeLayout rootView;

    @NonNull
    public final ScrollView scrollContainer;

    @NonNull
    public final FrameLayout sectionAccount;

    @NonNull
    public final FrameLayout sectionAppSettings;

    @NonNull
    public final FrameLayout sectionCommunicate;

    @NonNull
    public final FrameLayout sectionContactUs;

    @NonNull
    public final FrameLayout sectionCopyright;

    @NonNull
    public final FrameLayout sectionDeleteAccount;

    @NonNull
    public final FrameLayout sectionLegal;

    @NonNull
    public final FrameLayout sectionSearchHistory;

    @NonNull
    public final UDSButton signOutButton;

    private FragmentAccountSettingsBinding(@NonNull RelativeLayout relativeLayout, @NonNull UDSButton uDSButton, @NonNull UDSToolbar uDSToolbar, @NonNull ComposeView composeView, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull ComposeView composeView2, @NonNull ScrollView scrollView, @NonNull FrameLayout frameLayout3, @NonNull FrameLayout frameLayout4, @NonNull FrameLayout frameLayout5, @NonNull FrameLayout frameLayout6, @NonNull FrameLayout frameLayout7, @NonNull FrameLayout frameLayout8, @NonNull FrameLayout frameLayout9, @NonNull FrameLayout frameLayout10, @NonNull UDSButton uDSButton2) {
        this.rootView = relativeLayout;
        this.accountSignIn = uDSButton;
        this.accountToolbar = uDSToolbar;
        this.clickstreamDebuggerSheetComposeView = composeView;
        this.debugSection = frameLayout;
        this.fragmentViewGroupContainer = frameLayout2;
        this.inlineNotificationBanner = composeView2;
        this.scrollContainer = scrollView;
        this.sectionAccount = frameLayout3;
        this.sectionAppSettings = frameLayout4;
        this.sectionCommunicate = frameLayout5;
        this.sectionContactUs = frameLayout6;
        this.sectionCopyright = frameLayout7;
        this.sectionDeleteAccount = frameLayout8;
        this.sectionLegal = frameLayout9;
        this.sectionSearchHistory = frameLayout10;
        this.signOutButton = uDSButton2;
    }

    @NonNull
    public static FragmentAccountSettingsBinding bind(@NonNull View view) {
        int i14 = C9869R.id.account_sign_in;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C9869R.id.account_toolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
            if (uDSToolbar != null) {
                i14 = C9869R.id.clickstream_debugger_sheet_compose_view;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    i14 = C9869R.id.debug_section;
                    FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                    if (frameLayout != null) {
                        i14 = C9869R.id.fragment_view_group_container;
                        FrameLayout frameLayout2 = (FrameLayout) C29071b.m86554a(view, i14);
                        if (frameLayout2 != null) {
                            i14 = C9869R.id.inline_notification_banner;
                            ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                            if (composeView2 != null) {
                                i14 = C9869R.id.scroll_container;
                                ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                                if (scrollView != null) {
                                    i14 = C9869R.id.section_account;
                                    FrameLayout frameLayout3 = (FrameLayout) C29071b.m86554a(view, i14);
                                    if (frameLayout3 != null) {
                                        i14 = C9869R.id.section_app_settings;
                                        FrameLayout frameLayout4 = (FrameLayout) C29071b.m86554a(view, i14);
                                        if (frameLayout4 != null) {
                                            i14 = C9869R.id.section_communicate;
                                            FrameLayout frameLayout5 = (FrameLayout) C29071b.m86554a(view, i14);
                                            if (frameLayout5 != null) {
                                                i14 = C9869R.id.section_contact_us;
                                                FrameLayout frameLayout6 = (FrameLayout) C29071b.m86554a(view, i14);
                                                if (frameLayout6 != null) {
                                                    i14 = C9869R.id.section_copyright;
                                                    FrameLayout frameLayout7 = (FrameLayout) C29071b.m86554a(view, i14);
                                                    if (frameLayout7 != null) {
                                                        i14 = C9869R.id.section_delete_account;
                                                        FrameLayout frameLayout8 = (FrameLayout) C29071b.m86554a(view, i14);
                                                        if (frameLayout8 != null) {
                                                            i14 = C9869R.id.section_legal;
                                                            FrameLayout frameLayout9 = (FrameLayout) C29071b.m86554a(view, i14);
                                                            if (frameLayout9 != null) {
                                                                i14 = C9869R.id.section_search_history;
                                                                FrameLayout frameLayout10 = (FrameLayout) C29071b.m86554a(view, i14);
                                                                if (frameLayout10 != null) {
                                                                    i14 = C9869R.id.sign_out_button;
                                                                    UDSButton uDSButton2 = (UDSButton) C29071b.m86554a(view, i14);
                                                                    if (uDSButton2 != null) {
                                                                        return new FragmentAccountSettingsBinding((RelativeLayout) view, uDSButton, uDSToolbar, composeView, frameLayout, frameLayout2, composeView2, scrollView, frameLayout3, frameLayout4, frameLayout5, frameLayout6, frameLayout7, frameLayout8, frameLayout9, frameLayout10, uDSButton2);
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
    public static FragmentAccountSettingsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentAccountSettingsBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.fragment_account_settings, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
