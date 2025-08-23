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
import le0.C43684a0;
import we0.C79352d;

/* compiled from: MediaStoreVideoThumbLoader.java */
/* renamed from: je0.c */
/* loaded from: classes17.dex */
public class C36557c implements InterfaceC34162n<Uri, InputStream> {

    /* renamed from: a */
    public final Context f140207a;

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* renamed from: je0.c$a */
    public static class a implements InterfaceC34163o<Uri, InputStream> {

        /* renamed from: a */
        public final Context f140208a;

        public a(Context context) {
            this.f140208a = context;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Uri, InputStream> mo101740c(C34166r c34166r) {
            return new C36557c(this.f140208a);
        }
    }

    public C36557c(Context context) {
        this.f140207a = context.getApplicationContext();
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<InputStream> mo101736b(@NonNull Uri uri, int i14, int i15, @NonNull C8015g c8015g) {
        if (C21679b.m63710d(i14, i15) && m109196e(c8015g)) {
            return new InterfaceC34162n.a<>(new C79352d(uri), C21680c.m63714f(this.f140207a, uri));
        }
        return null;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull Uri uri) {
        return C21679b.m63709c(uri);
    }

    /* renamed from: e */
    public final boolean m109196e(C8015g c8015g) {
        Long l14 = (Long) c8015g.m33020c(C43684a0.f174901d);
        return l14 != null && l14.longValue() == -1;
    }
}
