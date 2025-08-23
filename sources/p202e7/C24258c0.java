package p202e7;

import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: SectionReader.java */
/* renamed from: e7.c0 */
/* loaded from: classes12.dex */
public final class C24258c0 implements InterfaceC24270i0 {

    /* renamed from: a */
    public final InterfaceC24256b0 f85814a;

    /* renamed from: b */
    public final C4212y f85815b = new C4212y(32);

    /* renamed from: c */
    public int f85816c;

    /* renamed from: d */
    public int f85817d;

    /* renamed from: e */
    public boolean f85818e;

    /* renamed from: f */
    public boolean f85819f;

    public C24258c0(InterfaceC24256b0 interfaceC24256b0) {
        this.f85814a = interfaceC24256b0;
    }

    @Override // p202e7.InterfaceC24270i0
    /* renamed from: a */
    public void mo71535a(C4212y c4212y, int i14) {
        boolean z14 = (i14 & 1) != 0;
        int iM19409f = z14 ? c4212y.m19409f() + c4212y.m19388H() : -1;
        if (this.f85819f) {
            if (!z14) {
                return;
            }
            this.f85819f = false;
            c4212y.m19401U(iM19409f);
            this.f85817d = 0;
        }
        while (c4212y.m19404a() > 0) {
            int i15 = this.f85817d;
            if (i15 < 3) {
                if (i15 == 0) {
                    int iM19388H = c4212y.m19388H();
                    c4212y.m19401U(c4212y.m19409f() - 1);
                    if (iM19388H == 255) {
                        this.f85819f = true;
                        return;
                    }
                }
                int iMin = Math.min(c4212y.m19404a(), 3 - this.f85817d);
                c4212y.m19415l(this.f85815b.m19408e(), this.f85817d, iMin);
                int i16 = this.f85817d + iMin;
                this.f85817d = i16;
                if (i16 == 3) {
                    this.f85815b.m19401U(0);
                    this.f85815b.m19400T(3);
                    this.f85815b.m19402V(1);
                    int iM19388H2 = this.f85815b.m19388H();
                    int iM19388H3 = this.f85815b.m19388H();
                    this.f85818e = (iM19388H2 & 128) != 0;
                    this.f85816c = (((iM19388H2 & 15) << 8) | iM19388H3) + 3;
                    int iM19405b = this.f85815b.m19405b();
                    int i17 = this.f85816c;
                    if (iM19405b < i17) {
                        this.f85815b.m19406c(Math.min(4098, Math.max(i17, this.f85815b.m19405b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(c4212y.m19404a(), this.f85816c - this.f85817d);
                c4212y.m19415l(this.f85815b.m19408e(), this.f85817d, iMin2);
                int i18 = this.f85817d + iMin2;
                this.f85817d = i18;
                int i19 = this.f85816c;
                if (i18 != i19) {
                    continue;
                } else {
                    if (!this.f85818e) {
                        this.f85815b.m19400T(i19);
                    } else {
                        if (C4197k0.m19305x(this.f85815b.m19408e(), 0, this.f85816c, -1) != 0) {
                            this.f85819f = true;
                            return;
                        }
                        this.f85815b.m19400T(this.f85816c - 4);
                    }
                    this.f85815b.m19401U(0);
                    this.f85814a.mo71525a(this.f85815b);
                    this.f85817d = 0;
                }
            }
        }
    }

    @Override // p202e7.InterfaceC24270i0
    /* renamed from: b */
    public void mo71536b() {
        this.f85819f = true;
    }

    @Override // p202e7.InterfaceC24270i0
    /* renamed from: c */
    public void mo71537c(C4185e0 c4185e0, InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        this.f85814a.mo71526c(c4185e0, interfaceC6095s, dVar);
        this.f85819f = true;
    }
}
