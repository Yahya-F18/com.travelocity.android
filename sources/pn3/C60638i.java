package pn3;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import kn3.C40948g;
import nn3.C55698i;
import pn3.C60637h;

/* compiled from: QueueFileLogStore.java */
/* renamed from: pn3.i */
/* loaded from: classes10.dex */
public class C60638i implements InterfaceC60633d {

    /* renamed from: d */
    public static final Charset f241066d = Charset.forName("UTF-8");

    /* renamed from: a */
    public final File f241067a;

    /* renamed from: b */
    public final int f241068b;

    /* renamed from: c */
    public C60637h f241069c;

    /* compiled from: QueueFileLogStore.java */
    /* renamed from: pn3.i$a */
    public class a implements C60637h.d {

        /* renamed from: a */
        public final /* synthetic */ byte[] f241070a;

        /* renamed from: b */
        public final /* synthetic */ int[] f241071b;

        public a(byte[] bArr, int[] iArr) {
            this.f241070a = bArr;
            this.f241071b = iArr;
        }

        @Override // pn3.C60637h.d
        /* renamed from: a */
        public void mo189388a(InputStream inputStream, int i14) throws IOException {
            try {
                inputStream.read(this.f241070a, this.f241071b[0], i14);
                int[] iArr = this.f241071b;
                iArr[0] = iArr[0] + i14;
            } finally {
                inputStream.close();
            }
        }
    }

    /* compiled from: QueueFileLogStore.java */
    /* renamed from: pn3.i$b */
    public static class b {

        /* renamed from: a */
        public final byte[] f241073a;

        /* renamed from: b */
        public final int f241074b;

        public b(byte[] bArr, int i14) {
            this.f241073a = bArr;
            this.f241074b = i14;
        }
    }

    public C60638i(File file, int i14) {
        this.f241067a = file;
        this.f241068b = i14;
    }

    @Override // pn3.InterfaceC60633d
    /* renamed from: a */
    public byte[] mo189326a() {
        b bVarM189390g = m189390g();
        if (bVarM189390g == null) {
            return null;
        }
        int i14 = bVarM189390g.f241074b;
        byte[] bArr = new byte[i14];
        System.arraycopy(bVarM189390g.f241073a, 0, bArr, 0, i14);
        return bArr;
    }

    @Override // pn3.InterfaceC60633d
    /* renamed from: b */
    public void mo189327b() throws IOException {
        mo189329d();
        this.f241067a.delete();
    }

    @Override // pn3.InterfaceC60633d
    /* renamed from: c */
    public void mo189328c(long j14, String str) {
        m189391h();
        m189389f(j14, str);
    }

    @Override // pn3.InterfaceC60633d
    /* renamed from: d */
    public void mo189329d() throws IOException {
        C55698i.m173737f(this.f241069c, "There was a problem closing the Crashlytics log file.");
        this.f241069c = null;
    }

    @Override // pn3.InterfaceC60633d
    /* renamed from: e */
    public String mo189330e() {
        byte[] bArrMo189326a = mo189326a();
        if (bArrMo189326a != null) {
            return new String(bArrMo189326a, f241066d);
        }
        return null;
    }

    /* renamed from: f */
    public final void m189389f(long j14, String str) {
        if (this.f241069c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i14 = this.f241068b / 4;
            if (str.length() > i14) {
                str = "..." + str.substring(str.length() - i14);
            }
            this.f241069c.m189380e(String.format(Locale.US, "%d %s%n", Long.valueOf(j14), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f241066d));
            while (!this.f241069c.m189384m() && this.f241069c.m189377Q() > this.f241068b) {
                this.f241069c.m189373A();
            }
        } catch (IOException e14) {
            C40948g.m122788f().m122793e("There was a problem writing to the Crashlytics log.", e14);
        }
    }

    /* renamed from: g */
    public final b m189390g() {
        if (!this.f241067a.exists()) {
            return null;
        }
        m189391h();
        C60637h c60637h = this.f241069c;
        if (c60637h == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[c60637h.m189377Q()];
        try {
            this.f241069c.m189383h(new a(bArr, iArr));
        } catch (IOException e14) {
            C40948g.m122788f().m122793e("A problem occurred while reading the Crashlytics log file.", e14);
        }
        return new b(bArr, iArr[0]);
    }

    /* renamed from: h */
    public final void m189391h() {
        if (this.f241069c == null) {
            try {
                this.f241069c = new C60637h(this.f241067a);
            } catch (IOException e14) {
                C40948g.m122788f().m122793e("Could not open log file: " + this.f241067a, e14);
            }
        }
    }
}
