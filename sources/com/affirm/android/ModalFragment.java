package com.affirm.android;

import android.content.Context;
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
import com.affirm.android.ModalWebViewClient;
import com.affirm.android.exception.ConnectionException;
import com.expedia.bookings.utils.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class ModalFragment extends AffirmFragment implements ModalWebViewClient.Callbacks {
    private static final String MODAL = "Modal";
    private static final String TAG = "AffirmFragment.Modal";
    private Affirm.PrequalCallbacks listener;
    private HashMap<String, String> map;
    private ModalType type;

    public enum ModalType {
        PRODUCT(C8555R.raw.affirm_modal_template, AffirmTracker.TrackingEvent.PRODUCT_WEBVIEW_FAIL),
        SITE(C8555R.raw.affirm_modal_template, AffirmTracker.TrackingEvent.SITE_WEBVIEW_FAIL);

        final AffirmTracker.TrackingEvent failureEvent;
        final int templateRes;

        ModalType(int i14, AffirmTracker.TrackingEvent trackingEvent) {
            this.templateRes = i14;
            this.failureEvent = trackingEvent;
        }
    }

    private String initialHtml() throws IOException {
        InputStream inputStreamOpenRawResource = null;
        try {
            try {
                inputStreamOpenRawResource = getResources().openRawResource(this.type.templateRes);
                String inputStream = AffirmUtils.readInputStream(inputStreamOpenRawResource);
                AffirmUtils.closeInputStream(inputStreamOpenRawResource);
                return AffirmUtils.replacePlaceholders(inputStream, this.map);
            } catch (IOException e14) {
                throw new RuntimeException(e14);
            }
        } catch (Throwable th4) {
            AffirmUtils.closeInputStream(inputStreamOpenRawResource);
            throw th4;
        }
    }

    public static AffirmFragment newInstance(@NonNull AppCompatActivity appCompatActivity, int i14, @NonNull BigDecimal bigDecimal, @NonNull ModalType modalType, String str, String str2, String str3) {
        return newInstance(appCompatActivity.getSupportFragmentManager(), i14, bigDecimal, modalType, str, str2, str3);
    }

    @Override // com.affirm.android.AffirmFragment, com.affirm.android.AffirmWebChromeClient.Callbacks
    public /* bridge */ /* synthetic */ void chromeLoadCompleted() {
        super.chromeLoadCompleted();
    }

    @Override // com.affirm.android.AffirmFragment
    public void initViews() {
        this.webView.setWebViewClient(new ModalWebViewClient(this));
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
    public void onAttached() throws IOException {
        String strInitialHtml = initialHtml();
        this.webView.loadDataWithBaseURL(Constants.HTTPS_PREFIX + AffirmPlugins.get().promoUrl(), strInitialHtml, "text/html", "utf-8", null);
    }

    @Override // com.affirm.android.AffirmFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.map = (HashMap) getArguments().getSerializable("MAP_EXTRA");
        this.type = (ModalType) getArguments().getSerializable("TYPE_EXTRA");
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

    @Override // com.affirm.android.ModalWebViewClient.Callbacks
    public void onWebViewCancellation() {
        removeFragment(TAG);
        if (getActivity() == null || !(getActivity() instanceof ModalActivity)) {
            return;
        }
        getActivity().finish();
    }

    @Override // com.affirm.android.AffirmWebViewClient.WebViewClientCallbacks
    public void onWebViewError(@NonNull ConnectionException connectionException) {
        AffirmTracker.track(this.type.failureEvent, AffirmTracker.TrackingLevel.ERROR, AffirmTracker.createTrackingException(connectionException));
        removeFragment(TAG);
        Affirm.PrequalCallbacks prequalCallbacks = this.listener;
        if (prequalCallbacks != null) {
            prequalCallbacks.onAffirmPrequalError(connectionException.toString());
        }
    }

    public static ModalFragment newInstance(@NonNull Fragment fragment, int i14, @NonNull BigDecimal bigDecimal, @NonNull ModalType modalType, String str, String str2, String str3) {
        return newInstance(fragment.getChildFragmentManager(), i14, bigDecimal, modalType, str, str2, str3);
    }

    private static ModalFragment newInstance(@NonNull FragmentManager fragmentManager, int i14, @NonNull BigDecimal bigDecimal, @NonNull ModalType modalType, String str, String str2, String str3) {
        if (fragmentManager.m18177o0(TAG) != null) {
            return (ModalFragment) fragmentManager.m18177o0(TAG);
        }
        String strValueOf = String.valueOf(AffirmUtils.decimalDollarsToIntegerCents(bigDecimal));
        String str4 = Constants.HTTPS_PREFIX + AffirmPlugins.get().jsUrl() + "/js/v2/affirm.js";
        HashMap map = new HashMap();
        map.put("AMOUNT", strValueOf);
        map.put("API_KEY", AffirmPlugins.get().publicKey());
        map.put("JAVASCRIPT", str4);
        map.put("LOCALE", AffirmPlugins.get().locale());
        map.put("COUNTRY_CODE", AffirmPlugins.get().countryCode());
        map.put("CANCEL_URL", "affirm://checkout/cancelled");
        if (str == null) {
            str = "";
        }
        map.put("MODAL_ID", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("PAGE_TYPE", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("PROMO_ID", str3);
        ModalFragment modalFragment = new ModalFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("TYPE_EXTRA", modalType);
        bundle.putSerializable("MAP_EXTRA", map);
        modalFragment.setArguments(bundle);
        AffirmFragment.addFragment(fragmentManager, i14, modalFragment, TAG);
        return modalFragment;
    }
}
