package p037b6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4212y;
import java.io.EOFException;
import p441n6.C53725b;

/* compiled from: Id3Peeker.java */
/* renamed from: b6.e0 */
/* loaded from: classes12.dex */
public final class C6068e0 {

    /* renamed from: a */
    public final C4212y f31782a = new C4212y(10);

    /* renamed from: a */
    public Metadata m26954a(InterfaceC6093r interfaceC6093r, C53725b.a aVar) throws Throwable {
        Metadata metadataM168408e = null;
        int i14 = 0;
        while (true) {
            try {
                interfaceC6093r.mo26883h(this.f31782a.m19408e(), 0, 10);
                this.f31782a.m19401U(0);
                if (this.f31782a.m19391K() != 4801587) {
                    break;
                }
                this.f31782a.m19402V(3);
                int iM19387G = this.f31782a.m19387G();
                int i15 = iM19387G + 10;
                if (metadataM168408e == null) {
                    byte[] bArr = new byte[i15];
                    System.arraycopy(this.f31782a.m19408e(), 0, bArr, 0, 10);
                    interfaceC6093r.mo26883h(bArr, 10, iM19387G);
                    metadataM168408e = new C53725b(aVar).m168408e(bArr, i15);
                } else {
                    interfaceC6093r.mo26887l(iM19387G);
                }
                i14 += i15;
            } catch (EOFException unused) {
            }
        }
        interfaceC6093r.mo26885j();
        interfaceC6093r.mo26887l(i14);
        return metadataM168408e;
    }
}
