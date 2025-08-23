package ie0;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ie0.InterfaceC34162n;
import java.io.InputStream;

/* compiled from: ResourceLoader.java */
/* renamed from: ie0.s */
/* loaded from: classes17.dex */
public class C34167s<Data> implements InterfaceC34162n<Integer, Data> {

    /* renamed from: a */
    public final InterfaceC34162n<Uri, Data> f129750a;

    /* renamed from: b */
    public final Resources f129751b;

    /* compiled from: ResourceLoader.java */
    /* renamed from: ie0.s$a */
    public static final class a implements InterfaceC34163o<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        public final Resources f129752a;

        public a(Resources resources) {
            this.f129752a = resources;
        }

        @Override // ie0.InterfaceC34163o
        /* renamed from: c */
        public InterfaceC34162n<Integer, AssetFileDescriptor> mo101740c(C34166r c34166r) {
            return new C34167s(this.f129752a, c34166r.m101806d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: ie0.s$b */
    public static class b implements InterfaceC34163o<Integer, InputStream> {

        /* renamed from: a */
        public final Resources f129753a;

        public b(Resources resources) {
            this.f129753a = resources;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Integer, InputStream> mo101740c(C34166r c34166r) {
            return new C34167s(this.f129753a, c34166r.m101806d(Uri.class, InputStream.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: ie0.s$c */
    public static class c implements InterfaceC34163o<Integer, Uri> {

        /* renamed from: a */
        public final Resources f129754a;

        public c(Resources resources) {
            this.f129754a = resources;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Integer, Uri> mo101740c(C34166r c34166r) {
            return new C34167s(this.f129754a, C34171w.m101826c());
        }
    }

    public C34167s(Resources resources, InterfaceC34162n<Uri, Data> interfaceC34162n) {
        this.f129751b = resources;
        this.f129750a = interfaceC34162n;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull Integer num, int i14, int i15, @NonNull C8015g c8015g) {
        Uri uriM101813d = m101813d(num);
        if (uriM101813d == null) {
            return null;
        }
        return this.f129750a.mo101736b(uriM101813d, i14, i15, c8015g);
    }

    /* renamed from: d */
    public final Uri m101813d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f129751b.getResourcePackageName(num.intValue()) + '/' + this.f129751b.getResourceTypeName(num.intValue()) + '/' + this.f129751b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e14) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e14);
            return null;
        }
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Integer num) {
        return true;
    }
}
