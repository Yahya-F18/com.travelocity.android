package p632u5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.source.InterfaceC4438p;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p037b6.C6075i;
import p037b6.C6076i0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p037b6.InterfaceC6098v;
import p200e5.InterfaceC24014k;
import p565r6.C63714f;

/* compiled from: BundledExtractorsAdapter.java */
/* renamed from: u5.a */
/* loaded from: classes.dex */
public final class C74771a implements InterfaceC4438p {

    /* renamed from: a */
    public final InterfaceC6098v f302331a;

    /* renamed from: b */
    public InterfaceC6091q f302332b;

    /* renamed from: c */
    public InterfaceC6093r f302333c;

    public C74771a(InterfaceC6098v interfaceC6098v) {
        this.f302331a = interfaceC6098v;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4438p
    /* renamed from: a */
    public void mo21206a(long j14, long j15) {
        ((InterfaceC6091q) C4176a.m19074e(this.f302332b)).mo21118a(j14, j15);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4438p
    /* renamed from: b */
    public int mo21207b(C6076i0 c6076i0) throws IOException {
        return ((InterfaceC6091q) C4176a.m19074e(this.f302332b)).mo21120e((InterfaceC6093r) C4176a.m19074e(this.f302333c), c6076i0);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4438p
    /* renamed from: c */
    public long mo21208c() {
        InterfaceC6093r interfaceC6093r = this.f302333c;
        if (interfaceC6093r != null) {
            return interfaceC6093r.getPosition();
        }
        return -1L;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4438p
    /* renamed from: d */
    public void mo21209d(InterfaceC24014k interfaceC24014k, Uri uri, Map<String, List<String>> map, long j14, long j15, InterfaceC6095s interfaceC6095s) throws IOException {
        C6075i c6075i = new C6075i(interfaceC24014k, j14, j15);
        this.f302333c = c6075i;
        if (this.f302332b != null) {
            return;
        }
        InterfaceC6091q[] interfaceC6091qArrMo27001c = this.f302331a.mo27001c(uri, map);
        if (interfaceC6091qArrMo27001c.length == 1) {
            this.f302332b = interfaceC6091qArrMo27001c[0];
        } else {
            int length = interfaceC6091qArrMo27001c.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    break;
                }
                InterfaceC6091q interfaceC6091q = interfaceC6091qArrMo27001c[i14];
                try {
                } catch (EOFException unused) {
                    if (this.f302332b != null || c6075i.getPosition() == j14) {
                    }
                } catch (Throwable th4) {
                    C4176a.m19076g(this.f302332b != null || c6075i.getPosition() == j14);
                    c6075i.mo26885j();
                    throw th4;
                }
                if (interfaceC6091q.mo21121g(c6075i)) {
                    this.f302332b = interfaceC6091q;
                    C4176a.m19076g(true);
                    c6075i.mo26885j();
                    break;
                } else {
                    boolean z14 = this.f302332b != null || c6075i.getPosition() == j14;
                    C4176a.m19076g(z14);
                    c6075i.mo26885j();
                    i14++;
                }
            }
            if (this.f302332b == null) {
                throw new UnrecognizedInputFormatException("None of the available extractors (" + C4197k0.m19218R(interfaceC6091qArrMo27001c) + ") could read the stream.", (Uri) C4176a.m19074e(uri));
            }
        }
        this.f302332b.mo21119b(interfaceC6095s);
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4438p
    /* renamed from: e */
    public void mo21210e() {
        InterfaceC6091q interfaceC6091q = this.f302332b;
        if (interfaceC6091q == null) {
            return;
        }
        InterfaceC6091q interfaceC6091qMo27036d = interfaceC6091q.mo27036d();
        if (interfaceC6091qMo27036d instanceof C63714f) {
            ((C63714f) interfaceC6091qMo27036d).m198307k();
        }
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4438p
    public void release() {
        InterfaceC6091q interfaceC6091q = this.f302332b;
        if (interfaceC6091q != null) {
            interfaceC6091q.release();
            this.f302332b = null;
        }
        this.f302333c = null;
    }
}
