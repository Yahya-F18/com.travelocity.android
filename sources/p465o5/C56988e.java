package p465o5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: FullSegmentEncryptionKeyCache.java */
/* renamed from: o5.e */
/* loaded from: classes.dex */
public final class C56988e {

    /* renamed from: a */
    public final LinkedHashMap<Uri, byte[]> f225773a;

    /* compiled from: FullSegmentEncryptionKeyCache.java */
    /* renamed from: o5.e$a */
    public class a extends LinkedHashMap<Uri, byte[]> {

        /* renamed from: d */
        public final /* synthetic */ int f225774d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, float f14, boolean z14, int i15) {
            super(i14, f14, z14);
            this.f225774d = i15;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Uri, byte[]> entry) {
            return size() > this.f225774d;
        }
    }

    public C56988e(int i14) {
        this.f225773a = new a(i14 + 1, 1.0f, false, i14);
    }

    /* renamed from: a */
    public byte[] m177674a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return this.f225773a.get(uri);
    }

    /* renamed from: b */
    public byte[] m177675b(Uri uri, byte[] bArr) {
        return this.f225773a.put((Uri) C4176a.m19074e(uri), (byte[]) C4176a.m19074e(bArr));
    }

    /* renamed from: c */
    public byte[] m177676c(Uri uri) {
        return this.f225773a.remove(C4176a.m19074e(uri));
    }
}
