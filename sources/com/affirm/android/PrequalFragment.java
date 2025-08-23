package com.affirm.android;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.affirm.android.Affirm;
import com.affirm.android.AffirmTracker;
import com.affirm.android.PrequalWebViewClient;
import com.affirm.android.exception.ConnectionException;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.math.BigDecimal;

/* loaded from: classes12.dex */
public final class PrequalFragment extends AffirmFragment implements PrequalWebViewClient.Callbacks {
    private static final String PREQUAL = "Prequal";
    private static final String TAG = "AffirmFragment.Prequal";
    private String amount;
    private Affirm.PrequalCallbacks listener;
    private String pageType;
    private String promoId;

    public static PrequalFragment newInstance(@NonNull AppCompatActivity appCompatActivity, int i14, @NonNull BigDecimal bigDecimal, String str, String str2) {
        return newInstance(appCompatActivity.getSupportFragmentManager(), i14, bigDecimal, str, str2);
    }

    @Override // com.affirm.android.AffirmFragment, com.affirm.android.AffirmWebChromeClient.Callbacks
    public /* bridge */ /* synthetic */ void chromeLoadCompleted() {
        super.chromeLoadCompleted();
    }

    @Override // com.affirm.android.AffirmFragment
    public void initViews() {
        this.webView.setWebViewClient(new PrequalWebViewClient(this));
        this.webView.setWebChromeClient(new AffirmWebChromeClient(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof Affirm.PrequalCallbacks) {
            this.listener = (Affirm.PrequalCallbacks) context;
        } else if (getParentFragment() instanceof Affirm.PrequalCallbacks) {
            this.listener = (Affirm.PrequalCallbacks) getParentFragment();
        }
    }

    @Override // com.affirm.android.AffirmFragment
    public void onAttached() {
        String strPublicKey = AffirmPlugins.get().publicKey();
        Uri.Builder builderBuildUpon = Uri.parse(Constants.HTTPS_PREFIX + AffirmPlugins.get().promoUrl() + "/apps/prequal").buildUpon();
        builderBuildUpon.appendQueryParameter("public_api_key", strPublicKey);
        builderBuildUpon.appendQueryParameter("unit_price", this.amount);
        builderBuildUpon.appendQueryParameter("use_promo", InterfaceC20301b.a.f69438p);
        builderBuildUpon.appendQueryParameter("referring_url", "https://androidsdk/");
        String str = this.promoId;
        if (str != null) {
            builderBuildUpon.appendQueryParameter("promo_external_id", str);
        }
        String str2 = this.pageType;
        if (str2 != null) {
            builderBuildUpon.appendQueryParameter("page_type", str2);
        }
        builderBuildUpon.appendQueryParameter(C20314k.a.f69542n, AffirmPlugins.get().locale());
        this.webView.loadUrl(builderBuildUpon.build().toString());
    }

    @Override // com.affirm.android.AffirmFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.amount = getArguments().getString("AMOUNT");
        this.promoId = getArguments().getString("PROMO_ID");
        this.pageType = getArguments().getString("PAGE_TYPE");
    }

    @Override // com.affirm.android.AffirmFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.affirm.android.AffirmFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.listener = null;
        super.onDetach();
    }

    @Override // com.affirm.android.AffirmFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    @Override // com.affirm.android.PrequalWebViewClient.Callbacks
    public void onWebViewConfirmation() {
        removeFragment(TAG);
        if (getActivity() == null || !(getActivity() instanceof PrequalActivity)) {
            return;
        }
        getActivity().finish();
    }

    @Override // com.affirm.android.AffirmWebViewClient.WebViewClientCallbacks
    public void onWebViewError(@NonNull ConnectionException connectionException) {
        AffirmTracker.track(AffirmTracker.TrackingEvent.PREQUAL_WEBVIEW_FAIL, AffirmTracker.TrackingLevel.ERROR, AffirmTracker.createTrackingException(connectionException));
        removeFragment(TAG);
        Affirm.PrequalCallbacks prequalCallbacks = this.listener;
        if (prequalCallbacks != null) {
            prequalCallbacks.onAffirmPrequalError(connectionException.toString());
        }
    }

    public static PrequalFragment newInstance(@NonNull Fragment fragment, int i14, @NonNull BigDecimal bigDecimal, String str, String str2) {
        return newInstance(fragment.getChildFragmentManager(), i14, bigDecimal, str, str2);
    }

    private static PrequalFragment newInstance(@NonNull FragmentManager fragmentManager, int i14, @NonNull BigDecimal bigDecimal, String str, String str2) {
        if (fragmentManager.m18177o0(TAG) != null) {
            return (PrequalFragment) fragmentManager.m18177o0(TAG);
        }
        String strValueOf = String.valueOf(AffirmUtils.decimalDollarsToIntegerCents(bigDecimal));
        PrequalFragment prequalFragment = new PrequalFragment();
        Bundle bundle = new Bundle();
        bundle.putString("AMOUNT", strValueOf);
        bundle.putString("PROMO_ID", str);
        bundle.putString("PAGE_TYPE", str2);
        prequalFragment.setArguments(bundle);
        AffirmFragment.addFragment(fragmentManager, i14, prequalFragment, TAG);
        return prequalFragment;
    }
}
