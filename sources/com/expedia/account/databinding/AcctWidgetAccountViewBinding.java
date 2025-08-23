package com.expedia.account.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.account.C9510R;
import com.expedia.account.SwipeDisabledViewPager;
import com.expedia.account.signin.CreateAccountLayout;
import com.expedia.account.signin.SignInLayout;
import com.expedia.account.view.FacebookLinkAccountsLayout;
import com.expedia.android.design.component.UDSTabs;
import com.expedia.android.design.component.UDSToolbar;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AcctWidgetAccountViewBinding implements InterfaceC29070a {

    @NonNull
    public final CreateAccountLayout accountCreateView;

    @NonNull
    public final FacebookLinkAccountsLayout accountFacebookLinkAccountsView;

    @NonNull
    public final FrameLayout accountLoadingView;

    @NonNull
    public final SignInLayout accountSigninView;

    @NonNull
    public final UDSTabs accountTabs;

    @NonNull
    public final UDSToolbar accountToolbar;

    @NonNull
    public final SwipeDisabledViewPager accountViewpager;

    @NonNull
    private final View rootView;

    private AcctWidgetAccountViewBinding(@NonNull View view, @NonNull CreateAccountLayout createAccountLayout, @NonNull FacebookLinkAccountsLayout facebookLinkAccountsLayout, @NonNull FrameLayout frameLayout, @NonNull SignInLayout signInLayout, @NonNull UDSTabs uDSTabs, @NonNull UDSToolbar uDSToolbar, @NonNull SwipeDisabledViewPager swipeDisabledViewPager) {
        this.rootView = view;
        this.accountCreateView = createAccountLayout;
        this.accountFacebookLinkAccountsView = facebookLinkAccountsLayout;
        this.accountLoadingView = frameLayout;
        this.accountSigninView = signInLayout;
        this.accountTabs = uDSTabs;
        this.accountToolbar = uDSToolbar;
        this.accountViewpager = swipeDisabledViewPager;
    }

    @NonNull
    public static AcctWidgetAccountViewBinding bind(@NonNull View view) {
        int i14 = C9510R.id.account_create_view;
        CreateAccountLayout createAccountLayout = (CreateAccountLayout) C29071b.m86554a(view, i14);
        if (createAccountLayout != null) {
            i14 = C9510R.id.account_facebook_link_accounts_view;
            FacebookLinkAccountsLayout facebookLinkAccountsLayout = (FacebookLinkAccountsLayout) C29071b.m86554a(view, i14);
            if (facebookLinkAccountsLayout != null) {
                i14 = C9510R.id.account_loading_view;
                FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                if (frameLayout != null) {
                    i14 = C9510R.id.account_signin_view;
                    SignInLayout signInLayout = (SignInLayout) C29071b.m86554a(view, i14);
                    if (signInLayout != null) {
                        i14 = C9510R.id.account_tabs;
                        UDSTabs uDSTabs = (UDSTabs) C29071b.m86554a(view, i14);
                        if (uDSTabs != null) {
                            i14 = C9510R.id.account_toolbar;
                            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                            if (uDSToolbar != null) {
                                i14 = C9510R.id.account_viewpager;
                                SwipeDisabledViewPager swipeDisabledViewPager = (SwipeDisabledViewPager) C29071b.m86554a(view, i14);
                                if (swipeDisabledViewPager != null) {
                                    return new AcctWidgetAccountViewBinding(view, createAccountLayout, facebookLinkAccountsLayout, frameLayout, signInLayout, uDSTabs, uDSToolbar, swipeDisabledViewPager);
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
    public static AcctWidgetAccountViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9510R.layout.acct__widget_account_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
