package p235fa;

import androidx.annotation.NonNull;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* compiled from: DefaultLottieNetworkFetcher.java */
/* renamed from: fa.b */
/* loaded from: classes12.dex */
public class C26633b implements InterfaceC26637f {
    @Override // p235fa.InterfaceC26637f
    @NonNull
    /* renamed from: a */
    public InterfaceC26635d mo78986a(@NonNull String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new C26632a(httpURLConnection);
    }
}
