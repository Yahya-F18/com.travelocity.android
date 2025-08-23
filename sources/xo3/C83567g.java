package xo3;

import ap3.C5067k;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import vo3.C78152h;

/* compiled from: InstrumentOkHttpEnqueueCallback.java */
/* renamed from: xo3.g */
/* loaded from: classes10.dex */
public class C83567g implements Callback {

    /* renamed from: d */
    public final Callback f344553d;

    /* renamed from: e */
    public final C78152h f344554e;

    /* renamed from: f */
    public final Timer f344555f;

    /* renamed from: g */
    public final long f344556g;

    public C83567g(Callback callback, C5067k c5067k, Timer timer, long j14) {
        this.f344553d = callback;
        this.f344554e = C78152h.m245503c(c5067k);
        this.f344556g = j14;
        this.f344555f = timer;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        Request request = call.request();
        if (request != null) {
            HttpUrl httpUrlUrl = request.url();
            if (httpUrlUrl != null) {
                this.f344554e.m245507B(httpUrlUrl.url().toString());
            }
            if (request.method() != null) {
                this.f344554e.m245515n(request.method());
            }
        }
        this.f344554e.m245520s(this.f344556g);
        this.f344554e.m245524x(this.f344555f.m53718c());
        C83568h.m263423d(this.f344554e);
        this.f344553d.onFailure(call, iOException);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws IOException {
        FirebasePerfOkHttpClient.m53693a(response, this.f344554e, this.f344556g, this.f344555f.m53718c());
        this.f344553d.onResponse(call, response);
    }
}
