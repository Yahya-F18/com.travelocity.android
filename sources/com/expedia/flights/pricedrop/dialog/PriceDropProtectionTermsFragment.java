package com.expedia.flights.pricedrop.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.flights.databinding.PriceDropProtectionTermsBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;

/* compiled from: PriceDropProtectionTermsFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/dialog/PriceDropProtectionTermsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "binding", "Lcom/expedia/flights/databinding/PriceDropProtectionTermsBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onBackPressed", "", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceDropProtectionTermsFragment extends Fragment implements FragmentBackPress {

    @NotNull
    public static final String KEY_DIALOG_TERMS_URL = "url";

    @NotNull
    public static final String KEY_EXIT_FULLY_ON_BACK = "back";
    private PriceDropProtectionTermsBinding binding;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2$lambda$1(PriceDropProtectionTermsFragment priceDropProtectionTermsFragment, View view) {
        C38792d.m115975a(priceDropProtectionTermsFragment).m100283f0();
    }

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return !(C38792d.m115975a(this).m100283f0() ^ (getArguments() != null ? r0.getBoolean(KEY_EXIT_FULLY_ON_BACK, true) : true));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PriceDropProtectionTermsBinding priceDropProtectionTermsBindingInflate = PriceDropProtectionTermsBinding.inflate(inflater, container, false);
        this.binding = priceDropProtectionTermsBindingInflate;
        if (priceDropProtectionTermsBindingInflate == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionTermsBindingInflate = null;
        }
        return priceDropProtectionTermsBindingInflate.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        PriceDropProtectionTermsBinding priceDropProtectionTermsBinding = this.binding;
        PriceDropProtectionTermsBinding priceDropProtectionTermsBinding2 = null;
        if (priceDropProtectionTermsBinding == null) {
            Intrinsics.m123828w("binding");
            priceDropProtectionTermsBinding = null;
        }
        WebView webView = priceDropProtectionTermsBinding.webView;
        webView.setWebViewClient(new WebViewClient());
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("url") : null;
        if (string == null) {
            string = "";
        }
        webView.loadUrl(string);
        PriceDropProtectionTermsBinding priceDropProtectionTermsBinding3 = this.binding;
        if (priceDropProtectionTermsBinding3 == null) {
            Intrinsics.m123828w("binding");
        } else {
            priceDropProtectionTermsBinding2 = priceDropProtectionTermsBinding3;
        }
        priceDropProtectionTermsBinding2.toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.flights.pricedrop.dialog.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PriceDropProtectionTermsFragment.onViewCreated$lambda$2$lambda$1(this.f52018d, view2);
            }
        });
    }
}
