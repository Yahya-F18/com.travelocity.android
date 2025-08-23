package androidx.media3.exoplayer.drm;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.datasource.C4225c;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import java.util.Map;
import nm3.AbstractC55477b2;
import p200e5.C24023t;
import p440n5.InterfaceC53706q;
import qm3.C62655e;

/* compiled from: DefaultDrmSessionManagerProvider.java */
/* renamed from: androidx.media3.exoplayer.drm.a */
/* loaded from: classes.dex */
public final class C4326a implements InterfaceC53706q {

    /* renamed from: a */
    public final Object f23698a = new Object();

    /* renamed from: b */
    public C24023t.f f23699b;

    /* renamed from: c */
    public InterfaceC4328c f23700c;

    /* renamed from: d */
    public InterfaceC4223a.a f23701d;

    /* renamed from: e */
    public String f23702e;

    @Override // p440n5.InterfaceC53706q
    /* renamed from: a */
    public InterfaceC4328c mo20063a(C24023t c24023t) {
        InterfaceC4328c interfaceC4328c;
        C4176a.m19074e(c24023t.f84565b);
        C24023t.f fVar = c24023t.f84565b.f84663c;
        if (fVar == null || C4197k0.f23020a < 18) {
            return InterfaceC4328c.f23708a;
        }
        synchronized (this.f23698a) {
            try {
                if (!C4197k0.m19242c(fVar, this.f23699b)) {
                    this.f23699b = fVar;
                    this.f23700c = m20064b(fVar);
                }
                interfaceC4328c = (InterfaceC4328c) C4176a.m19074e(this.f23700c);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return interfaceC4328c;
    }

    /* renamed from: b */
    public final InterfaceC4328c m20064b(C24023t.f fVar) {
        InterfaceC4223a.a aVarM19474d = this.f23701d;
        if (aVarM19474d == null) {
            aVarM19474d = new C4225c.b().m19474d(this.f23702e);
        }
        Uri uri = fVar.f84618c;
        C4334i c4334i = new C4334i(uri == null ? null : uri.toString(), fVar.f84623h, aVarM19474d);
        AbstractC55477b2<Map.Entry<String, String>> it = fVar.f84620e.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            c4334i.m20133e(next.getKey(), next.getValue());
        }
        DefaultDrmSessionManager defaultDrmSessionManagerM20051a = new DefaultDrmSessionManager.C4320b().m20055e(fVar.f84616a, C4333h.f23717d).m20052b(fVar.f84621f).m20053c(fVar.f84622g).m20054d(C62655e.m194987k(fVar.f84625j)).m20051a(c4334i);
        defaultDrmSessionManagerM20051a.m20038F(0, fVar.m70707c());
        return defaultDrmSessionManagerM20051a;
    }
}
