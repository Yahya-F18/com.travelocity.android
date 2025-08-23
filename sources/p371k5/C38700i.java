package p371k5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ContentMetadataMutations.java */
/* renamed from: k5.i */
/* loaded from: classes.dex */
public class C38700i {

    /* renamed from: a */
    public final Map<String, Object> f149662a = new HashMap();

    /* renamed from: b */
    public final List<String> f149663b = new ArrayList();

    /* renamed from: g */
    public static C38700i m115741g(C38700i c38700i, long j14) {
        return c38700i.m115747e("exo_len", j14);
    }

    /* renamed from: h */
    public static C38700i m115742h(C38700i c38700i, Uri uri) {
        return uri == null ? c38700i.m115746d("exo_redir") : c38700i.m115748f("exo_redir", uri.toString());
    }

    /* renamed from: a */
    public final C38700i m115743a(String str, Object obj) {
        this.f149662a.put((String) C4176a.m19074e(str), C4176a.m19074e(obj));
        this.f149663b.remove(str);
        return this;
    }

    /* renamed from: b */
    public Map<String, Object> m115744b() {
        HashMap map = new HashMap(this.f149662a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    /* renamed from: c */
    public List<String> m115745c() {
        return Collections.unmodifiableList(new ArrayList(this.f149663b));
    }

    /* renamed from: d */
    public C38700i m115746d(String str) {
        this.f149663b.add(str);
        this.f149662a.remove(str);
        return this;
    }

    /* renamed from: e */
    public C38700i m115747e(String str, long j14) {
        return m115743a(str, Long.valueOf(j14));
    }

    /* renamed from: f */
    public C38700i m115748f(String str, String str2) {
        return m115743a(str, str2);
    }
}
