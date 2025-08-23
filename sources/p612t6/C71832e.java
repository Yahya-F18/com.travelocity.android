package p612t6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import java.io.IOException;
import java.util.Arrays;
import p037b6.C6096t;
import p037b6.InterfaceC6093r;

/* compiled from: OggPacket.java */
/* renamed from: t6.e */
/* loaded from: classes12.dex */
public final class C71832e {

    /* renamed from: a */
    public final C71833f f287939a = new C71833f();

    /* renamed from: b */
    public final C4212y f287940b = new C4212y(new byte[65025], 0);

    /* renamed from: c */
    public int f287941c = -1;

    /* renamed from: d */
    public int f287942d;

    /* renamed from: e */
    public boolean f287943e;

    /* renamed from: a */
    public final int m224210a(int i14) {
        int i15;
        int i16 = 0;
        this.f287942d = 0;
        do {
            int i17 = this.f287942d;
            int i18 = i14 + i17;
            C71833f c71833f = this.f287939a;
            if (i18 >= c71833f.f287950g) {
                break;
            }
            int[] iArr = c71833f.f287953j;
            this.f287942d = i17 + 1;
            i15 = iArr[i17 + i14];
            i16 += i15;
        } while (i15 == 255);
        return i16;
    }

    /* renamed from: b */
    public C71833f m224211b() {
        return this.f287939a;
    }

    /* renamed from: c */
    public C4212y m224212c() {
        return this.f287940b;
    }

    /* renamed from: d */
    public boolean m224213d(InterfaceC6093r interfaceC6093r) throws IOException {
        int i14;
        C4176a.m19076g(interfaceC6093r != null);
        if (this.f287943e) {
            this.f287943e = false;
            this.f287940b.m19397Q(0);
        }
        while (!this.f287943e) {
            if (this.f287941c < 0) {
                if (!this.f287939a.m224218c(interfaceC6093r) || !this.f287939a.m224216a(interfaceC6093r, true)) {
                    return false;
                }
                C71833f c71833f = this.f287939a;
                int iM224210a = c71833f.f287951h;
                if ((c71833f.f287945b & 1) == 1 && this.f287940b.m19410g() == 0) {
                    iM224210a += m224210a(0);
                    i14 = this.f287942d;
                } else {
                    i14 = 0;
                }
                if (!C6096t.m27057e(interfaceC6093r, iM224210a)) {
                    return false;
                }
                this.f287941c = i14;
            }
            int iM224210a2 = m224210a(this.f287941c);
            int i15 = this.f287941c + this.f287942d;
            if (iM224210a2 > 0) {
                C4212y c4212y = this.f287940b;
                c4212y.m19406c(c4212y.m19410g() + iM224210a2);
                if (!C6096t.m27056d(interfaceC6093r, this.f287940b.m19408e(), this.f287940b.m19410g(), iM224210a2)) {
                    return false;
                }
                C4212y c4212y2 = this.f287940b;
                c4212y2.m19400T(c4212y2.m19410g() + iM224210a2);
                this.f287943e = this.f287939a.f287953j[i15 + (-1)] != 255;
            }
            if (i15 == this.f287939a.f287950g) {
                i15 = -1;
            }
            this.f287941c = i15;
        }
        return true;
    }

    /* renamed from: e */
    public void m224214e() {
        this.f287939a.m224217b();
        this.f287940b.m19397Q(0);
        this.f287941c = -1;
        this.f287943e = false;
    }

    /* renamed from: f */
    public void m224215f() {
        if (this.f287940b.m19408e().length == 65025) {
            return;
        }
        C4212y c4212y = this.f287940b;
        c4212y.m19399S(Arrays.copyOf(c4212y.m19408e(), Math.max(65025, this.f287940b.m19410g())), this.f287940b.m19410g());
    }
}
