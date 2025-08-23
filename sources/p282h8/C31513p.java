package p282h8;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import ex3.C25966a;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: WebViewProviderFactoryAdapter.java */
/* renamed from: h8.p */
/* loaded from: classes12.dex */
public class C31513p implements InterfaceC31512o {

    /* renamed from: a */
    public final WebViewProviderFactoryBoundaryInterface f118162a;

    public C31513p(@NonNull WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f118162a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // p282h8.InterfaceC31512o
    @NonNull
    /* renamed from: a */
    public String[] mo93697a() {
        return this.f118162a.getSupportedFeatures();
    }

    @Override // p282h8.InterfaceC31512o
    @NonNull
    public WebViewProviderBoundaryInterface createWebView(@NonNull WebView webView) {
        return (WebViewProviderBoundaryInterface) C25966a.m76927a(WebViewProviderBoundaryInterface.class, this.f118162a.createWebView(webView));
    }

    @Override // p282h8.InterfaceC31512o
    @NonNull
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        return (DropDataContentProviderBoundaryInterface) C25966a.m76927a(DropDataContentProviderBoundaryInterface.class, this.f118162a.getDropDataProvider());
    }

    @Override // p282h8.InterfaceC31512o
    @NonNull
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) C25966a.m76927a(ProfileStoreBoundaryInterface.class, this.f118162a.getProfileStore());
    }

    @Override // p282h8.InterfaceC31512o
    @NonNull
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) C25966a.m76927a(StaticsBoundaryInterface.class, this.f118162a.getStatics());
    }

    @Override // p282h8.InterfaceC31512o
    @NonNull
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) C25966a.m76927a(WebkitToCompatConverterBoundaryInterface.class, this.f118162a.getWebkitToCompatConverter());
    }
}
