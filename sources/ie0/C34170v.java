package ie0;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ie0.InterfaceC34162n;
import java.io.File;
import java.io.InputStream;

/* compiled from: StringLoader.java */
/* renamed from: ie0.v */
/* loaded from: classes17.dex */
public class C34170v<Data> implements InterfaceC34162n<String, Data> {

    /* renamed from: a */
    public final InterfaceC34162n<Uri, Data> f129760a;

    /* compiled from: StringLoader.java */
    /* renamed from: ie0.v$a */
    public static final class a implements InterfaceC34163o<String, AssetFileDescriptor> {
        @Override // ie0.InterfaceC34163o
        /* renamed from: c */
        public InterfaceC34162n<String, AssetFileDescriptor> mo101740c(@NonNull C34166r c34166r) {
            return new C34170v(c34166r.m101806d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: ie0.v$b */
    public static class b implements InterfaceC34163o<String, ParcelFileDescriptor> {
        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<String, ParcelFileDescriptor> mo101740c(@NonNull C34166r c34166r) {
            return new C34170v(c34166r.m101806d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: ie0.v$c */
    public static class c implements InterfaceC34163o<String, InputStream> {
        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<String, InputStream> mo101740c(@NonNull C34166r c34166r) {
            return new C34170v(c34166r.m101806d(Uri.class, InputStream.class));
        }
    }

    public C34170v(InterfaceC34162n<Uri, Data> interfaceC34162n) {
        this.f129760a = interfaceC34162n;
    }

    /* renamed from: e */
    public static Uri m101822e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m101823f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? m101823f(str) : uri;
    }

    /* renamed from: f */
    public static Uri m101823f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull String str, int i14, int i15, @NonNull C8015g c8015g) {
        Uri uriM101822e = m101822e(str);
        if (uriM101822e == null || !this.f129760a.mo101735a(uriM101822e)) {
            return null;
        }
        return this.f129760a.mo101736b(uriM101822e, i14, i15, c8015g);
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull String str) {
        return true;
    }
}
