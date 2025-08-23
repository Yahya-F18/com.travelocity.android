package je0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import com.bumptech.glide.load.model.GlideUrl;
import ie0.C34166r;
import ie0.InterfaceC34162n;
import ie0.InterfaceC34163o;
import java.io.InputStream;
import java.net.URL;

/* compiled from: UrlLoader.java */
/* renamed from: je0.e */
/* loaded from: classes17.dex */
public class C36559e implements InterfaceC34162n<URL, InputStream> {

    /* renamed from: a */
    public final InterfaceC34162n<GlideUrl, InputStream> f140226a;

    /* compiled from: UrlLoader.java */
    /* renamed from: je0.e$a */
    public static class a implements InterfaceC34163o<URL, InputStream> {
        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<URL, InputStream> mo101740c(C34166r c34166r) {
            return new C36559e(c34166r.m101806d(GlideUrl.class, InputStream.class));
        }
    }

    public C36559e(InterfaceC34162n<GlideUrl, InputStream> interfaceC34162n) {
        this.f140226a = interfaceC34162n;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<InputStream> mo101736b(@NonNull URL url, int i14, int i15, @NonNull C8015g c8015g) {
        return this.f140226a.mo101736b(new GlideUrl(url), i14, i15, c8015g);
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull URL url) {
        return true;
    }
}
