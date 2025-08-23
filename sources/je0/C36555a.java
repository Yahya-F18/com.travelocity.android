package je0;

import androidx.annotation.NonNull;
import ce0.C8014f;
import ce0.C8015g;
import com.bumptech.glide.load.data.C8803j;
import com.bumptech.glide.load.model.GlideUrl;
import ie0.C34161m;
import ie0.C34166r;
import ie0.InterfaceC34162n;
import ie0.InterfaceC34163o;
import java.io.InputStream;

/* compiled from: HttpGlideUrlLoader.java */
/* renamed from: je0.a */
/* loaded from: classes17.dex */
public class C36555a implements InterfaceC34162n<GlideUrl, InputStream> {

    /* renamed from: b */
    public static final C8014f<Integer> f140202b = C8014f.m33014f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* renamed from: a */
    public final C34161m<GlideUrl, GlideUrl> f140203a;

    /* compiled from: HttpGlideUrlLoader.java */
    /* renamed from: je0.a$a */
    public static class a implements InterfaceC34163o<GlideUrl, InputStream> {

        /* renamed from: a */
        public final C34161m<GlideUrl, GlideUrl> f140204a = new C34161m<>(500);

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<GlideUrl, InputStream> mo101740c(C34166r c34166r) {
            return new C36555a(this.f140204a);
        }
    }

    public C36555a(C34161m<GlideUrl, GlideUrl> c34161m) {
        this.f140203a = c34161m;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<InputStream> mo101736b(@NonNull GlideUrl glideUrl, int i14, int i15, @NonNull C8015g c8015g) {
        C34161m<GlideUrl, GlideUrl> c34161m = this.f140203a;
        if (c34161m != null) {
            GlideUrl glideUrlM101787a = c34161m.m101787a(glideUrl, 0, 0);
            if (glideUrlM101787a == null) {
                this.f140203a.m101788b(glideUrl, 0, 0, glideUrl);
            } else {
                glideUrl = glideUrlM101787a;
            }
        }
        return new InterfaceC34162n.a<>(glideUrl, new C8803j(glideUrl, ((Integer) c8015g.m33020c(f140202b)).intValue()));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull GlideUrl glideUrl) {
        return true;
    }
}
