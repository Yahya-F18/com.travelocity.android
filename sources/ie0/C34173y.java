package ie0;

import android.net.Uri;
import androidx.annotation.NonNull;
import ce0.C8015g;
import com.bumptech.glide.load.model.GlideUrl;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import ie0.InterfaceC34162n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: UrlUriLoader.java */
/* renamed from: ie0.y */
/* loaded from: classes17.dex */
public class C34173y<Data> implements InterfaceC34162n<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f129769b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", CarSearchUrlQueryParams.SCHEME_HTTPS)));

    /* renamed from: a */
    public final InterfaceC34162n<GlideUrl, Data> f129770a;

    /* compiled from: UrlUriLoader.java */
    /* renamed from: ie0.y$a */
    public static class a implements InterfaceC34163o<Uri, InputStream> {
        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, InputStream> mo101740c(C34166r c34166r) {
            return new C34173y(c34166r.m101806d(GlideUrl.class, InputStream.class));
        }
    }

    public C34173y(InterfaceC34162n<GlideUrl, Data> interfaceC34162n) {
        this.f129770a = interfaceC34162n;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        return this.f129770a.mo101736b(new GlideUrl(uri.toString()), i14, i15, c8015g);
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Uri uri) {
        return f129769b.contains(uri.getScheme());
    }
}
