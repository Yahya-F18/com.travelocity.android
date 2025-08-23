package com.expedia.account.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.account.C9510R;
import com.expedia.account.signin.CreateAccountConsentView;
import com.expedia.account.singlepage.SinglePageEmailNamePasswordLayout;
import com.expedia.android.design.component.UDSButton;
import com.expediagroup.egds.components.core.views.EGDSLink;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AcctWidgetCreateAccountViewBinding implements InterfaceC29070a {

    @NonNull
    public final CheckBox agreeToSpamCheckbox;

    @NonNull
    public final LinearLayout agreeToSpamLayout;

    @NonNull
    public final TextView agreeToSpamText;

    @NonNull
    public final FrameLayout composableContainer;

    @NonNull
    public final EGDSLink contactUsText;

    @NonNull
    public final UDSButton createAccountButton;

    @NonNull
    public final CreateAccountConsentView createAccountConsentView;

    @NonNull
    public final SinglePageEmailNamePasswordLayout createAccountEmailNamePasswordLayout;

    @NonNull
    public final TextView createAccountTermsText;

    @NonNull
    public final EGDSLink deleteDataText;

    @NonNull
    public final Space expandSpace1;

    @NonNull
    public final Flow flow;

    @NonNull
    public final ConstraintLayout parentFooterLayout;

    @NonNull
    private final View rootView;

    @NonNull
    public final EGDSLink traderInfoText;

    private AcctWidgetCreateAccountViewBinding(@NonNull View view, @NonNull CheckBox checkBox, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull FrameLayout frameLayout, @NonNull EGDSLink eGDSLink, @NonNull UDSButton uDSButton, @NonNull CreateAccountConsentView createAccountConsentView, @NonNull SinglePageEmailNamePasswordLayout singlePageEmailNamePasswordLayout, @NonNull TextView textView2, @NonNull EGDSLink eGDSLink2, @NonNull Space space, @NonNull Flow flow, @NonNull ConstraintLayout constraintLayout, @NonNull EGDSLink eGDSLink3) {
        this.rootView = view;
        this.agreeToSpamCheckbox = checkBox;
        this.agreeToSpamLayout = linearLayout;
        this.agreeToSpamText = textView;
        this.composableContainer = frameLayout;
        this.contactUsText = eGDSLink;
        this.createAccountButton = uDSButton;
        this.createAccountConsentView = createAccountConsentView;
        this.createAccountEmailNamePasswordLayout = singlePageEmailNamePasswordLayout;
        this.createAccountTermsText = textView2;
        this.deleteDataText = eGDSLink2;
        this.expandSpace1 = space;
        this.flow = flow;
        this.parentFooterLayout = constraintLayout;
        this.traderInfoText = eGDSLink3;
    }

    @NonNull
    public static AcctWidgetCreateAccountViewBinding bind(@NonNull View view) {
        int i14 = C9510R.id.agree_to_spam_checkbox;
        CheckBox checkBox = (CheckBox) C29071b.m86554a(view, i14);
        if (checkBox != null) {
            i14 = C9510R.id.agree_to_spam_layout;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C9510R.id.agree_to_spam_text;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C9510R.id.composable_container;
                    FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                    if (frameLayout != null) {
                        i14 = C9510R.id.contact_us_text;
                        EGDSLink eGDSLink = (EGDSLink) C29071b.m86554a(view, i14);
                        if (eGDSLink != null) {
                            i14 = C9510R.id.create_account_button;
                            UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                            if (uDSButton != null) {
                                i14 = C9510R.id.create_account_consent_view;
                                CreateAccountConsentView createAccountConsentView = (CreateAccountConsentView) C29071b.m86554a(view, i14);
                                if (createAccountConsentView != null) {
                                    i14 = C9510R.id.create_account_email_name_password_layout;
                                    SinglePageEmailNamePasswordLayout singlePageEmailNamePasswordLayout = (SinglePageEmailNamePasswordLayout) C29071b.m86554a(view, i14);
                                    if (singlePageEmailNamePasswordLayout != null) {
                                        i14 = C9510R.id.create_account_terms_text;
                                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView2 != null) {
                                            i14 = C9510R.id.delete_data_text;
                                            EGDSLink eGDSLink2 = (EGDSLink) C29071b.m86554a(view, i14);
                                            if (eGDSLink2 != null) {
                                                i14 = C9510R.id.expand_space1;
                                                Space space = (Space) C29071b.m86554a(view, i14);
                                                if (space != null) {
                                                    i14 = C9510R.id.flow;
                                                    Flow flow = (Flow) C29071b.m86554a(view, i14);
                                                    if (flow != null) {
                                                        i14 = C9510R.id.parent_footer_layout;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
                                                        if (constraintLayout != null) {
                                                            i14 = C9510R.id.trader_info_text;
                                                            EGDSLink eGDSLink3 = (EGDSLink) C29071b.m86554a(view, i14);
                                                            if (eGDSLink3 != null) {
                                                                return new AcctWidgetCreateAccountViewBinding(view, checkBox, linearLayout, textView, frameLayout, eGDSLink, uDSButton, createAccountConsentView, singlePageEmailNamePasswordLayout, textView2, eGDSLink2, space, flow, constraintLayout, eGDSLink3);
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
    public static AcctWidgetCreateAccountViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9510R.layout.acct__widget_create_account_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
