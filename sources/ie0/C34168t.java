package ie0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ie0.InterfaceC34162n;
import java.io.InputStream;
import java.util.List;

/* compiled from: ResourceUriLoader.java */
/* renamed from: ie0.t */
/* loaded from: classes17.dex */
public final class C34168t<DataT> implements InterfaceC34162n<Uri, DataT> {

    /* renamed from: a */
    public final Context f129755a;

    /* renamed from: b */
    public final InterfaceC34162n<Integer, DataT> f129756b;

    /* compiled from: ResourceUriLoader.java */
    /* renamed from: ie0.t$a */
    public static final class a implements InterfaceC34163o<Uri, AssetFileDescriptor> {

        /* renamed from: a */
        public final Context f129757a;

        public a(Context context) {
            this.f129757a = context;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, AssetFileDescriptor> mo101740c(@NonNull C34166r c34166r) {
            return new C34168t(this.f129757a, c34166r.m101806d(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: ResourceUriLoader.java */
    /* renamed from: ie0.t$b */
    public static final class b implements InterfaceC34163o<Uri, InputStream> {

        /* renamed from: a */
        public final Context f129758a;

        public b(Context context) {
            this.f129758a = context;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, InputStream> mo101740c(@NonNull C34166r c34166r) {
            return new C34168t(this.f129758a, c34166r.m101806d(Integer.class, InputStream.class));
        }
    }

    public C34168t(Context context, InterfaceC34162n<Integer, DataT> interfaceC34162n) {
        this.f129755a = context.getApplicationContext();
        this.f129756b = interfaceC34162n;
    }

    /* renamed from: e */
    public static InterfaceC34163o<Uri, AssetFileDescriptor> m101815e(Context context) {
        return new a(context);
    }

    /* renamed from: f */
    public static InterfaceC34163o<Uri, InputStream> m101816f(Context context) {
        return new b(context);
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<DataT> mo101736b(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return m101819g(uri, i14, i15, c8015g);
        }
        if (pathSegments.size() == 2) {
            return m101820h(uri, i14, i15, c8015g);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f129755a.getPackageName().equals(uri.getAuthority());
    }

    /* renamed from: g */
    public final InterfaceC34162n.a<DataT> m101819g(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) throws NumberFormatException {
        try {
            int i16 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i16 != 0) {
                return this.f129756b.mo101736b(Integer.valueOf(i16), i14, i15, c8015g);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e14) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e14);
            }
            return null;
        }
    }

    /* renamed from: h */
    public final InterfaceC34162n.a<DataT> m101820h(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f129755a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f129755a.getPackageName());
        if (identifier != 0) {
            return this.f129756b.mo101736b(Integer.valueOf(identifier), i14, i15, c8015g);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }
}
