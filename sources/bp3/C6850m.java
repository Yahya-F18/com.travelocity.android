package bp3;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* compiled from: URLWrapper.java */
/* renamed from: bp3.m */
/* loaded from: classes10.dex */
public class C6850m {

    /* renamed from: a */
    public final URL f35771a;

    public C6850m(URL url) {
        this.f35771a = url;
    }

    /* renamed from: a */
    public URLConnection m29493a() throws IOException {
        return this.f35771a.openConnection();
    }

    public String toString() {
        return this.f35771a.toString();
    }
}
