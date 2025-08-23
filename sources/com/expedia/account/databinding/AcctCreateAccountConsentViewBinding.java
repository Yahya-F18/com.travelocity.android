package com.expedia.account.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.account.C9510R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class AcctCreateAccountConsentViewBinding implements InterfaceC29070a {

    @NonNull
    public final CheckBox agreeToAllCheckbox;

    @NonNull
    public final TextView agreeToAllText;

    @NonNull
    public final LinearLayout createAccountConsentLayout;

    @NonNull
    public final CheckBox informationCollectionCheckbox;

    @NonNull
    public final CheckBox informationProvisionCheckbox;

    @NonNull
    public final TextView informationProvisionText;

    @NonNull
    public final TextView personalInformationCollectionText;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final CheckBox termsOfUseCheckbox;

    @NonNull
    public final TextView termsOfUseText;

    private AcctCreateAccountConsentViewBinding(@NonNull LinearLayout linearLayout, @NonNull CheckBox checkBox, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull CheckBox checkBox2, @NonNull CheckBox checkBox3, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull CheckBox checkBox4, @NonNull TextView textView4) {
        this.rootView = linearLayout;
        this.agreeToAllCheckbox = checkBox;
        this.agreeToAllText = textView;
        this.createAccountConsentLayout = linearLayout2;
        this.informationCollectionCheckbox = checkBox2;
        this.informationProvisionCheckbox = checkBox3;
        this.informationProvisionText = textView2;
        this.personalInformationCollectionText = textView3;
        this.termsOfUseCheckbox = checkBox4;
        this.termsOfUseText = textView4;
    }

    @NonNull
    public static AcctCreateAccountConsentViewBinding bind(@NonNull View view) {
        int i14 = C9510R.id.agree_to_all_checkbox;
        CheckBox checkBox = (CheckBox) C29071b.m86554a(view, i14);
        if (checkBox != null) {
            i14 = C9510R.id.agree_to_all_text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i14 = C9510R.id.information_collection_checkbox;
                CheckBox checkBox2 = (CheckBox) C29071b.m86554a(view, i14);
                if (checkBox2 != null) {
                    i14 = C9510R.id.information_provision_checkbox;
                    CheckBox checkBox3 = (CheckBox) C29071b.m86554a(view, i14);
                    if (checkBox3 != null) {
                        i14 = C9510R.id.information_provision_text;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            i14 = C9510R.id.personal_information_collection_text;
                            TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                            if (textView3 != null) {
                                i14 = C9510R.id.terms_of_use_checkbox;
                                CheckBox checkBox4 = (CheckBox) C29071b.m86554a(view, i14);
                                if (checkBox4 != null) {
                                    i14 = C9510R.id.terms_of_use_text;
                                    TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView4 != null) {
                                        return new AcctCreateAccountConsentViewBinding(linearLayout, checkBox, textView, linearLayout, checkBox2, checkBox3, textView2, textView3, checkBox4, textView4);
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
    public static AcctCreateAccountConsentViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AcctCreateAccountConsentViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9510R.layout.acct__create_account_consent_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
