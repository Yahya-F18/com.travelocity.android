package ie0;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import ce0.C8015g;
import com.bumptech.glide.load.data.C8794a;
import com.bumptech.glide.load.data.C8802i;
import com.bumptech.glide.load.data.C8807n;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ie0.InterfaceC34162n;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import we0.C79352d;

/* compiled from: UriLoader.java */
/* renamed from: ie0.x */
/* loaded from: classes17.dex */
public class C34172x<Data> implements InterfaceC34162n<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f129764b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* renamed from: a */
    public final c<Data> f129765a;

    /* compiled from: UriLoader.java */
    /* renamed from: ie0.x$a */
    public static final class a implements InterfaceC34163o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a */
        public final ContentResolver f129766a;

        public a(ContentResolver contentResolver) {
            this.f129766a = contentResolver;
        }

        @Override // ie0.C34172x.c
        /* renamed from: a */
        public InterfaceC8797d<AssetFileDescriptor> mo101830a(Uri uri) {
            return new C8794a(this.f129766a, uri);
        }

        @Override // ie0.InterfaceC34163o
        /* renamed from: c */
        public InterfaceC34162n<Uri, AssetFileDescriptor> mo101740c(C34166r c34166r) {
            return new C34172x(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: ie0.x$b */
    public static class b implements InterfaceC34163o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a */
        public final ContentResolver f129767a;

        public b(ContentResolver contentResolver) {
            this.f129767a = contentResolver;
        }

        @Override // ie0.C34172x.c
        /* renamed from: a */
        public InterfaceC8797d<ParcelFileDescriptor> mo101830a(Uri uri) {
            return new C8802i(this.f129767a, uri);
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, ParcelFileDescriptor> mo101740c(C34166r c34166r) {
            return new C34172x(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* renamed from: ie0.x$c */
    public interface c<Data> {
        /* renamed from: a */
        InterfaceC8797d<Data> mo101830a(Uri uri);
    }

    /* compiled from: UriLoader.java */
    /* renamed from: ie0.x$d */
    public static class d implements InterfaceC34163o<Uri, InputStream>, c<InputStream> {

        /* renamed from: a */
        public final ContentResolver f129768a;

        public d(ContentResolver contentResolver) {
            this.f129768a = contentResolver;
        }

        @Override // ie0.C34172x.c
        /* renamed from: a */
        public InterfaceC8797d<InputStream> mo101830a(Uri uri) {
            return new C8807n(this.f129768a, uri);
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, InputStream> mo101740c(C34166r c34166r) {
            return new C34172x(this);
        }
    }

    public C34172x(c<Data> cVar) {
        this.f129765a = cVar;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(uri), this.f129765a.mo101830a(uri));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Uri uri) {
        return f129764b.contains(uri.getScheme());
    }
}
