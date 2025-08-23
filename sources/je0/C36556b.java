package je0;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import ce0.C8015g;
import de0.C21679b;
import de0.C21680c;
import ie0.C34166r;
import ie0.InterfaceC34162n;
import ie0.InterfaceC34163o;
import java.io.InputStream;
import we0.C79352d;

/* compiled from: MediaStoreImageThumbLoader.java */
/* renamed from: je0.b */
/* loaded from: classes17.dex */
public class C36556b implements InterfaceC34162n<Uri, InputStream> {

    /* renamed from: a */
    public final Context f140205a;

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* renamed from: je0.b$a */
    public static class a implements InterfaceC34163o<Uri, InputStream> {

        /* renamed from: a */
        public final Context f140206a;

        public a(Context context) {
            this.f140206a = context;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, InputStream> mo101740c(C34166r c34166r) {
            return new C36556b(this.f140206a);
        }
    }

    public C36556b(Context context) {
        this.f140205a = context.getApplicationContext();
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<InputStream> mo101736b(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        if (C21679b.m63710d(i14, i15)) {
            return new InterfaceC34162n.a<>(new C79352d(uri), C21680c.m63713e(this.f140205a, uri));
        }
        return null;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Uri uri) {
        return C21679b.m63707a(uri);
    }
}
