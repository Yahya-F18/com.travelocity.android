package com.affirm.android;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.affirm.android.AffirmWebChromeClient;

/* loaded from: classes12.dex */
abstract class AffirmFragment extends Fragment implements AffirmWebChromeClient.Callbacks {
    protected static final String TAG_PREFIX = "AffirmFragment";
    private View progressIndicator;
    AffirmWebView webView;

    public static void addFragment(FragmentManager fragmentManager, int i14, @NonNull Fragment fragment, @NonNull String str) {
        fragmentManager.m18184r().m18380c(i14, fragment, str).mo18251j();
        fragmentManager.m18163j0();
    }

    @Override // com.affirm.android.AffirmWebChromeClient.Callbacks
    public void chromeLoadCompleted() {
        this.progressIndicator.setVisibility(8);
    }

    public abstract void initViews();

    public abstract void onAttached();

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(C8555R.layout.affirm_fragment_webview, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.webView.destroyWebView();
        this.webView = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.webView = (AffirmWebView) view.findViewById(C8555R.id.webview);
        this.progressIndicator = view.findViewById(C8555R.id.progressIndicator);
        AffirmUtils.debuggableWebView(getContext());
        initViews();
        onAttached();
    }

    public void removeFragment(@NonNull String str) {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            AffirmLog.m34690d("The fragment is getting detached from the Activity");
            return;
        }
        Fragment fragmentM18177o0 = fragmentManager.m18177o0(str);
        if (fragmentM18177o0 != null) {
            fragmentManager.m18184r().mo18257q(fragmentM18177o0).mo18251j();
        }
    }
}
