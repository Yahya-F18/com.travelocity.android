package p311i6;

import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import java.io.IOException;
import p037b6.C6076i0;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6091q;
import p037b6.InterfaceC6093r;
import p037b6.InterfaceC6095s;
import p597s6.C67941k;
import p664v6.InterfaceC77309r;

/* compiled from: JpegMotionPhotoExtractor.java */
/* renamed from: i6.b */
/* loaded from: classes12.dex */
public final class C33695b implements InterfaceC6091q {

    /* renamed from: b */
    public InterfaceC6095s f127204b;

    /* renamed from: c */
    public int f127205c;

    /* renamed from: d */
    public int f127206d;

    /* renamed from: e */
    public int f127207e;

    /* renamed from: g */
    public MotionPhotoMetadata f127209g;

    /* renamed from: h */
    public InterfaceC6093r f127210h;

    /* renamed from: i */
    public C33697d f127211i;

    /* renamed from: j */
    public C67941k f127212j;

    /* renamed from: a */
    public final C4212y f127203a = new C4212y(6);

    /* renamed from: f */
    public long f127208f = -1;

    /* renamed from: h */
    public static MotionPhotoMetadata m99950h(String str, long j14) throws IOException {
        C33696c c33696cM99962a;
        if (j14 == -1 || (c33696cM99962a = C33699f.m99962a(str)) == null) {
            return null;
        }
        return c33696cM99962a.m99960a(j14);
    }

    /* renamed from: l */
    private void m99951l(InterfaceC6093r interfaceC6093r) throws IOException {
        String strM19382B;
        if (this.f127206d == 65505) {
            C4212y c4212y = new C4212y(this.f127207e);
            interfaceC6093r.readFully(c4212y.m19408e(), 0, this.f127207e);
            if (this.f127209g == null && "http://ns.adobe.com/xap/1.0/".equals(c4212y.m19382B()) && (strM19382B = c4212y.m19382B()) != null) {
                MotionPhotoMetadata motionPhotoMetadataM99950h = m99950h(strM19382B, interfaceC6093r.getLength());
                this.f127209g = motionPhotoMetadataM99950h;
                if (motionPhotoMetadataM99950h != null) {
                    this.f127208f = motionPhotoMetadataM99950h.f25118g;
                }
            }
        } else {
            interfaceC6093r.mo26888m(this.f127207e);
        }
        this.f127205c = 0;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: a */
    public void mo21118a(long j14, long j15) {
        if (j14 == 0) {
            this.f127205c = 0;
            this.f127212j = null;
        } else if (this.f127205c == 5) {
            ((C67941k) C4176a.m19074e(this.f127212j)).mo21118a(j14, j15);
        }
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: b */
    public void mo21119b(InterfaceC6095s interfaceC6095s) {
        this.f127204b = interfaceC6095s;
    }

    /* renamed from: c */
    public final void m99952c(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f127203a.m19397Q(2);
        interfaceC6093r.mo26883h(this.f127203a.m19408e(), 0, 2);
        interfaceC6093r.mo26887l(this.f127203a.m19394N() - 2);
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: e */
    public int mo21120e(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        int i14 = this.f127205c;
        if (i14 == 0) {
            m99956k(interfaceC6093r);
            return 0;
        }
        if (i14 == 1) {
            m99957m(interfaceC6093r);
            return 0;
        }
        if (i14 == 2) {
            m99951l(interfaceC6093r);
            return 0;
        }
        if (i14 == 4) {
            long position = interfaceC6093r.getPosition();
            long j14 = this.f127208f;
            if (position != j14) {
                c6076i0.f31821a = j14;
                return 1;
            }
            m99958n(interfaceC6093r);
            return 0;
        }
        if (i14 != 5) {
            if (i14 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f127211i == null || interfaceC6093r != this.f127210h) {
            this.f127210h = interfaceC6093r;
            this.f127211i = new C33697d(interfaceC6093r, this.f127208f);
        }
        int iMo21120e = ((C67941k) C4176a.m19074e(this.f127212j)).mo21120e(this.f127211i, c6076i0);
        if (iMo21120e == 1) {
            c6076i0.f31821a += this.f127208f;
        }
        return iMo21120e;
    }

    /* renamed from: f */
    public final void m99953f() {
        ((InterfaceC6095s) C4176a.m19074e(this.f127204b)).mo21254k();
        this.f127204b.mo21244a(new InterfaceC6078j0.b(-9223372036854775807L));
        this.f127205c = 6;
    }

    @Override // p037b6.InterfaceC6091q
    /* renamed from: g */
    public boolean mo21121g(InterfaceC6093r interfaceC6093r) throws IOException {
        if (m99955j(interfaceC6093r) != 65496) {
            return false;
        }
        int iM99955j = m99955j(interfaceC6093r);
        this.f127206d = iM99955j;
        if (iM99955j == 65504) {
            m99952c(interfaceC6093r);
            this.f127206d = m99955j(interfaceC6093r);
        }
        if (this.f127206d != 65505) {
            return false;
        }
        interfaceC6093r.mo26887l(2);
        this.f127203a.m19397Q(6);
        interfaceC6093r.mo26883h(this.f127203a.m19408e(), 0, 6);
        return this.f127203a.m19390J() == 1165519206 && this.f127203a.m19394N() == 0;
    }

    /* renamed from: i */
    public final void m99954i(MotionPhotoMetadata motionPhotoMetadata) {
        ((InterfaceC6095s) C4176a.m19074e(this.f127204b)).mo21255m(1024, 4).mo21330f(new C4165a.b().m18910N("image/jpeg").m18924b0(new Metadata(motionPhotoMetadata)).m18904H());
    }

    /* renamed from: j */
    public final int m99955j(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f127203a.m19397Q(2);
        interfaceC6093r.mo26883h(this.f127203a.m19408e(), 0, 2);
        return this.f127203a.m19394N();
    }

    /* renamed from: k */
    public final void m99956k(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f127203a.m19397Q(2);
        interfaceC6093r.readFully(this.f127203a.m19408e(), 0, 2);
        int iM19394N = this.f127203a.m19394N();
        this.f127206d = iM19394N;
        if (iM19394N == 65498) {
            if (this.f127208f != -1) {
                this.f127205c = 4;
                return;
            } else {
                m99953f();
                return;
            }
        }
        if ((iM19394N < 65488 || iM19394N > 65497) && iM19394N != 65281) {
            this.f127205c = 1;
        }
    }

    /* renamed from: m */
    public final void m99957m(InterfaceC6093r interfaceC6093r) throws IOException {
        this.f127203a.m19397Q(2);
        interfaceC6093r.readFully(this.f127203a.m19408e(), 0, 2);
        this.f127207e = this.f127203a.m19394N() - 2;
        this.f127205c = 2;
    }

    /* renamed from: n */
    public final void m99958n(InterfaceC6093r interfaceC6093r) throws IOException {
        if (!interfaceC6093r.mo26884i(this.f127203a.m19408e(), 0, 1, true)) {
            m99953f();
            return;
        }
        interfaceC6093r.mo26885j();
        if (this.f127212j == null) {
            this.f127212j = new C67941k(InterfaceC77309r.a.f314111a, 8);
        }
        C33697d c33697d = new C33697d(interfaceC6093r, this.f127208f);
        this.f127211i = c33697d;
        if (!this.f127212j.mo21121g(c33697d)) {
            m99953f();
        } else {
            this.f127212j.mo21119b(new C33698e(this.f127208f, (InterfaceC6095s) C4176a.m19074e(this.f127204b)));
            m99959o();
        }
    }

    /* renamed from: o */
    public final void m99959o() {
        m99954i((MotionPhotoMetadata) C4176a.m19074e(this.f127209g));
        this.f127205c = 5;
    }

    @Override // p037b6.InterfaceC6091q
    public void release() {
        C67941k c67941k = this.f127212j;
        if (c67941k != null) {
            c67941k.release();
        }
    }
}
