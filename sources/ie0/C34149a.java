package ie0;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import ce0.C8015g;
import com.bumptech.glide.load.data.C8801h;
import com.bumptech.glide.load.data.C8806m;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ie0.InterfaceC34162n;
import java.io.InputStream;
import we0.C79352d;

/* compiled from: AssetUriLoader.java */
/* renamed from: ie0.a */
/* loaded from: classes17.dex */
public class C34149a<Data> implements InterfaceC34162n<Uri, Data> {

    /* renamed from: c */
    public static final int f129672c = 22;

    /* renamed from: a */
    public final AssetManager f129673a;

    /* renamed from: b */
    public final a<Data> f129674b;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: ie0.a$a */
    public interface a<Data> {
        /* renamed from: a */
        InterfaceC8797d<Data> mo101739a(AssetManager assetManager, String str);
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: ie0.a$b */
    public static class b implements InterfaceC34163o<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {

        /* renamed from: a */
        public final AssetManager f129675a;

        public b(AssetManager assetManager) {
            this.f129675a = assetManager;
        }

        @Override // ie0.C34149a.a
        /* renamed from: a */
        public InterfaceC8797d<AssetFileDescriptor> mo101739a(AssetManager assetManager, String str) {
            return new C8801h(assetManager, str);
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, AssetFileDescriptor> mo101740c(C34166r c34166r) {
            return new C34149a(this.f129675a, this);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* renamed from: ie0.a$c */
    public static class c implements InterfaceC34163o<Uri, InputStream>, a<InputStream> {

        /* renamed from: a */
        public final AssetManager f129676a;

        public c(AssetManager assetManager) {
            this.f129676a = assetManager;
        }

        @Override // ie0.C34149a.a
        /* renamed from: a */
        public InterfaceC8797d<InputStream> mo101739a(AssetManager assetManager, String str) {
            return new C8806m(assetManager, str);
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, InputStream> mo101740c(C34166r c34166r) {
            return new C34149a(this.f129676a, this);
        }
    }

    public C34149a(AssetManager assetManager, a<Data> aVar) {
        this.f129673a = assetManager;
        this.f129674b = aVar;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(uri), this.f129674b.mo101739a(this.f129673a, uri.toString().substring(f129672c)));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
