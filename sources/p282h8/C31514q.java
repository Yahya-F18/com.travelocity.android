package p282h8;

import android.webkit.CookieManager;
import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import ex3.C25966a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: WebkitToCompatConverter.java */
/* renamed from: h8.q */
/* loaded from: classes12.dex */
public class C31514q {

    /* renamed from: a */
    public final WebkitToCompatConverterBoundaryInterface f118163a;

    public C31514q(@NonNull WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f118163a = webkitToCompatConverterBoundaryInterface;
    }

    @NonNull
    /* renamed from: a */
    public C31503f m93710a(@NonNull CookieManager cookieManager) {
        return new C31503f((WebViewCookieManagerBoundaryInterface) C25966a.m76927a(WebViewCookieManagerBoundaryInterface.class, this.f118163a.convertCookieManager(cookieManager)));
    }

    @NonNull
    /* renamed from: b */
    public C31508k m93711b(@NonNull WebSettings webSettings) {
        return new C31508k((WebSettingsBoundaryInterface) C25966a.m76927a(WebSettingsBoundaryInterface.class, this.f118163a.convertSettings(webSettings)));
    }
}
