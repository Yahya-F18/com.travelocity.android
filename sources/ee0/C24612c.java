package ee0;

import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import ce0.InterfaceC8013e;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ee0.InterfaceC24615f;
import ie0.InterfaceC34162n;
import java.io.File;
import java.util.List;

/* compiled from: DataCacheGenerator.java */
/* renamed from: ee0.c */
/* loaded from: classes17.dex */
public class C24612c implements InterfaceC24615f, InterfaceC8797d.a<Object> {

    /* renamed from: d */
    public final List<InterfaceC8013e> f87745d;

    /* renamed from: e */
    public final C24616g<?> f87746e;

    /* renamed from: f */
    public final InterfaceC24615f.a f87747f;

    /* renamed from: g */
    public int f87748g;

    /* renamed from: h */
    public InterfaceC8013e f87749h;

    /* renamed from: i */
    public List<InterfaceC34162n<File, ?>> f87750i;

    /* renamed from: j */
    public int f87751j;

    /* renamed from: k */
    public volatile InterfaceC34162n.a<?> f87752k;

    /* renamed from: l */
    public File f87753l;

    public C24612c(C24616g<?> c24616g, InterfaceC24615f.a aVar) {
        this(c24616g.m72720c(), c24616g, aVar);
    }

    /* renamed from: a */
    private boolean m72712a() {
        return this.f87751j < this.f87750i.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (m72712a() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r0 = r7.f87750i;
        r3 = r7.f87751j;
        r7.f87751j = r3 + 1;
        r7.f87752k = r0.get(r3).mo101736b(r7.f87753l, r7.f87746e.m72737t(), r7.f87746e.m72723f(), r7.f87746e.m72728k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7.f87752k == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r7.f87746e.m72738u(r7.f87752k.f129727c.mo35259a()) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r7.f87752k.f129727c.mo35265c(r7.f87746e.m72729l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r7.f87752k = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r2 != false) goto L39;
     */
    @Override // ee0.InterfaceC24615f
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo72713c() {
        /*
            r7 = this;
            java.lang.String r0 = "DataCacheGenerator.startNext"
            ye0.C85319b.m268112a(r0)
        L5:
            java.util.List<ie0.n<java.io.File, ?>> r0 = r7.f87750i     // Catch: java.lang.Throwable -> Lae
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L6c
            boolean r0 = r7.m72712a()     // Catch: java.lang.Throwable -> Lae
            if (r0 != 0) goto L12
            goto L6c
        L12:
            r0 = 0
            r7.f87752k = r0     // Catch: java.lang.Throwable -> Lae
        L15:
            if (r2 != 0) goto L68
            boolean r0 = r7.m72712a()     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L68
            java.util.List<ie0.n<java.io.File, ?>> r0 = r7.f87750i     // Catch: java.lang.Throwable -> Lae
            int r3 = r7.f87751j     // Catch: java.lang.Throwable -> Lae
            int r4 = r3 + 1
            r7.f87751j = r4     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> Lae
            ie0.n r0 = (ie0.InterfaceC34162n) r0     // Catch: java.lang.Throwable -> Lae
            java.io.File r3 = r7.f87753l     // Catch: java.lang.Throwable -> Lae
            ee0.g<?> r4 = r7.f87746e     // Catch: java.lang.Throwable -> Lae
            int r4 = r4.m72737t()     // Catch: java.lang.Throwable -> Lae
            ee0.g<?> r5 = r7.f87746e     // Catch: java.lang.Throwable -> Lae
            int r5 = r5.m72723f()     // Catch: java.lang.Throwable -> Lae
            ee0.g<?> r6 = r7.f87746e     // Catch: java.lang.Throwable -> Lae
            ce0.g r6 = r6.m72728k()     // Catch: java.lang.Throwable -> Lae
            ie0.n$a r0 = r0.mo101736b(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lae
            r7.f87752k = r0     // Catch: java.lang.Throwable -> Lae
            ie0.n$a<?> r0 = r7.f87752k     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L15
            ee0.g<?> r0 = r7.f87746e     // Catch: java.lang.Throwable -> Lae
            ie0.n$a<?> r3 = r7.f87752k     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.data.d<Data> r3 = r3.f129727c     // Catch: java.lang.Throwable -> Lae
            java.lang.Class r3 = r3.mo35259a()     // Catch: java.lang.Throwable -> Lae
            boolean r0 = r0.m72738u(r3)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L15
            ie0.n$a<?> r0 = r7.f87752k     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.load.data.d<Data> r0 = r0.f129727c     // Catch: java.lang.Throwable -> Lae
            ee0.g<?> r2 = r7.f87746e     // Catch: java.lang.Throwable -> Lae
            com.bumptech.glide.g r2 = r2.m72729l()     // Catch: java.lang.Throwable -> Lae
            r0.mo35265c(r2, r7)     // Catch: java.lang.Throwable -> Lae
            r2 = r1
            goto L15
        L68:
            ye0.C85319b.m268116e()
            return r2
        L6c:
            int r0 = r7.f87748g     // Catch: java.lang.Throwable -> Lae
            int r0 = r0 + r1
            r7.f87748g = r0     // Catch: java.lang.Throwable -> Lae
            java.util.List<ce0.e> r1 = r7.f87745d     // Catch: java.lang.Throwable -> Lae
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lae
            if (r0 < r1) goto L7d
            ye0.C85319b.m268116e()
            return r2
        L7d:
            java.util.List<ce0.e> r0 = r7.f87745d     // Catch: java.lang.Throwable -> Lae
            int r1 = r7.f87748g     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> Lae
            ce0.e r0 = (ce0.InterfaceC8013e) r0     // Catch: java.lang.Throwable -> Lae
            ee0.d r1 = new ee0.d     // Catch: java.lang.Throwable -> Lae
            ee0.g<?> r3 = r7.f87746e     // Catch: java.lang.Throwable -> Lae
            ce0.e r3 = r3.m72733p()     // Catch: java.lang.Throwable -> Lae
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> Lae
            ee0.g<?> r3 = r7.f87746e     // Catch: java.lang.Throwable -> Lae
            ge0.a r3 = r3.m72721d()     // Catch: java.lang.Throwable -> Lae
            java.io.File r1 = r3.mo88591a(r1)     // Catch: java.lang.Throwable -> Lae
            r7.f87753l = r1     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto L5
            r7.f87749h = r0     // Catch: java.lang.Throwable -> Lae
            ee0.g<?> r0 = r7.f87746e     // Catch: java.lang.Throwable -> Lae
            java.util.List r0 = r0.m72727j(r1)     // Catch: java.lang.Throwable -> Lae
            r7.f87750i = r0     // Catch: java.lang.Throwable -> Lae
            r7.f87751j = r2     // Catch: java.lang.Throwable -> Lae
            goto L5
        Lae:
            r7 = move-exception
            ye0.C85319b.m268116e()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ee0.C24612c.mo72713c():boolean");
    }

    @Override // ee0.InterfaceC24615f
    public void cancel() {
        InterfaceC34162n.a<?> aVar = this.f87752k;
        if (aVar != null) {
            aVar.f129727c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d.a
    /* renamed from: d */
    public void mo35270d(Object obj) {
        this.f87747f.mo72716b(this.f87749h, obj, this.f87752k.f129727c, EnumC8009a.DATA_DISK_CACHE, this.f87749h);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d.a
    /* renamed from: e */
    public void mo35271e(@NonNull Exception exc) {
        this.f87747f.mo72715a(this.f87749h, exc, this.f87752k.f129727c, EnumC8009a.DATA_DISK_CACHE);
    }

    public C24612c(List<InterfaceC8013e> list, C24616g<?> c24616g, InterfaceC24615f.a aVar) {
        this.f87748g = -1;
        this.f87745d = list;
        this.f87746e = c24616g;
        this.f87747f = aVar;
    }
}
