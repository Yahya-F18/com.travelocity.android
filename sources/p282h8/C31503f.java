package p282h8;

import androidx.annotation.NonNull;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;

/* compiled from: CookieManagerAdapter.java */
/* renamed from: h8.f */
/* loaded from: classes12.dex */
public class C31503f {

    /* renamed from: a */
    public final WebViewCookieManagerBoundaryInterface f118088a;

    public C31503f(@NonNull WebViewCookieManagerBoundaryInterface webViewCookieManagerBoundaryInterface) {
        this.f118088a = webViewCookieManagerBoundaryInterface;
    }

    @NonNull
    /* renamed from: a */
    public List<String> m93696a(@NonNull String str) {
        return this.f118088a.getCookieInfo(str);
    }
}
