package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.drm.InterfaceC4332g;
import io.ably.lib.http.HttpConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import nm3.AbstractC55510m0;
import p200e5.C24011i;
import p336j5.C36135d;
import p336j5.C36137f;
import p336j5.C36144m;

/* compiled from: HttpMediaDrmCallback.java */
/* renamed from: androidx.media3.exoplayer.drm.i */
/* loaded from: classes.dex */
public final class C4334i implements InterfaceC4335j {

    /* renamed from: a */
    public final InterfaceC4223a.a f23721a;

    /* renamed from: b */
    public final String f23722b;

    /* renamed from: c */
    public final boolean f23723c;

    /* renamed from: d */
    public final Map<String, String> f23724d;

    public C4334i(String str, boolean z14, InterfaceC4223a.a aVar) {
        C4176a.m19070a((z14 && TextUtils.isEmpty(str)) ? false : true);
        this.f23721a = aVar;
        this.f23722b = str;
        this.f23723c = z14;
        this.f23724d = new HashMap();
    }

    /* renamed from: c */
    public static byte[] m20129c(InterfaceC4223a.a aVar, String str, byte[] bArr, Map<String, String> map) throws MediaDrmCallbackException {
        C36144m c36144m = new C36144m(aVar.mo19446a());
        C36137f c36137fM108191a = new C36137f.b().m108200j(str).m108195e(map).m108194d(2).m108193c(bArr).m108192b(1).m108191a();
        int i14 = 0;
        C36137f c36137fM108191a2 = c36137fM108191a;
        while (true) {
            try {
                C36135d c36135d = new C36135d(c36144m, c36137fM108191a2);
                try {
                    return C4197k0.m19286q1(c36135d);
                } catch (HttpDataSource$InvalidResponseCodeException e14) {
                    try {
                        String strM20130d = m20130d(e14, i14);
                        if (strM20130d == null) {
                            throw e14;
                        }
                        i14++;
                        c36137fM108191a2 = c36137fM108191a2.m108186a().m108200j(strM20130d).m108191a();
                        C4197k0.m19272m(c36135d);
                    } finally {
                        C4197k0.m19272m(c36135d);
                    }
                }
            } catch (Exception e15) {
                throw new MediaDrmCallbackException(c36137fM108191a, (Uri) C4176a.m19074e(c36144m.m108207p()), c36144m.mo19451c(), c36144m.m108206o(), e15);
            }
        }
    }

    /* renamed from: d */
    public static String m20130d(HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException, int i14) {
        Map<String, List<String>> map;
        List<String> list;
        int i15 = httpDataSource$InvalidResponseCodeException.f23108g;
        if ((i15 != 307 && i15 != 308) || i14 >= 5 || (map = httpDataSource$InvalidResponseCodeException.f23110i) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4335j
    /* renamed from: a */
    public byte[] mo20131a(UUID uuid, InterfaceC4332g.a aVar) throws MediaDrmCallbackException {
        String strM20109b = aVar.m20109b();
        if (this.f23723c || TextUtils.isEmpty(strM20109b)) {
            strM20109b = this.f23722b;
        }
        if (TextUtils.isEmpty(strM20109b)) {
            C36137f.b bVar = new C36137f.b();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(bVar.m108199i(uri).m108191a(), uri, AbstractC55510m0.m172918o(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = C24011i.f84495e;
        map.put(HttpConstants.Headers.CONTENT_TYPE, uuid2.equals(uuid) ? "text/xml" : C24011i.f84493c.equals(uuid) ? HttpConstants.ContentTypes.JSON : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f23724d) {
            map.putAll(this.f23724d);
        }
        return m20129c(this.f23721a, strM20109b, aVar.m20108a(), map);
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC4335j
    /* renamed from: b */
    public byte[] mo20132b(UUID uuid, InterfaceC4332g.d dVar) throws MediaDrmCallbackException {
        return m20129c(this.f23721a, dVar.m20112b() + "&signedRequest=" + C4197k0.m19198H(dVar.m20111a()), null, Collections.EMPTY_MAP);
    }

    /* renamed from: e */
    public void m20133e(String str, String str2) {
        C4176a.m19074e(str);
        C4176a.m19074e(str2);
        synchronized (this.f23724d) {
            this.f23724d.put(str, str2);
        }
    }
}
