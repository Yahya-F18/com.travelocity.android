package xo3;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import org.apache.http.client.ResponseHandler;
import vo3.C78152h;
import zw3.InterfaceC88834d;

/* compiled from: InstrumentApacheHttpResponseHandler.java */
/* renamed from: xo3.f */
/* loaded from: classes10.dex */
public class C83566f<T> implements ResponseHandler<T> {

    /* renamed from: a */
    public final ResponseHandler<? extends T> f344550a;

    /* renamed from: b */
    public final Timer f344551b;

    /* renamed from: c */
    public final C78152h f344552c;

    public C83566f(ResponseHandler<? extends T> responseHandler, Timer timer, C78152h c78152h) {
        this.f344550a = responseHandler;
        this.f344551b = timer;
        this.f344552c = c78152h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public T m263419a(InterfaceC88834d interfaceC88834d) throws IOException {
        this.f344552c.m245524x(this.f344551b.m53718c());
        this.f344552c.m245516o(interfaceC88834d.m279192a().getStatusCode());
        Long lM263420a = C83568h.m263420a(interfaceC88834d);
        if (lM263420a != null) {
            this.f344552c.m245522u(lM263420a.longValue());
        }
        String strM263421b = C83568h.m263421b(interfaceC88834d);
        if (strM263421b != null) {
            this.f344552c.m245521t(strM263421b);
        }
        this.f344552c.m245509b();
        return this.f344550a.handleResponse(interfaceC88834d);
    }
}
