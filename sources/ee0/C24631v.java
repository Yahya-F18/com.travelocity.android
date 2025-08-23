package ee0;

import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import ce0.InterfaceC8013e;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ee0.InterfaceC24615f;
import ie0.InterfaceC34162n;
import java.io.File;
import java.util.List;
import ye0.C85319b;

/* compiled from: ResourceCacheGenerator.java */
/* renamed from: ee0.v */
/* loaded from: classes17.dex */
public class C24631v implements InterfaceC24615f, InterfaceC8797d.a<Object> {

    /* renamed from: d */
    public final InterfaceC24615f.a f87927d;

    /* renamed from: e */
    public final C24616g<?> f87928e;

    /* renamed from: f */
    public int f87929f;

    /* renamed from: g */
    public int f87930g = -1;

    /* renamed from: h */
    public InterfaceC8013e f87931h;

    /* renamed from: i */
    public List<InterfaceC34162n<File, ?>> f87932i;

    /* renamed from: j */
    public int f87933j;

    /* renamed from: k */
    public volatile InterfaceC34162n.a<?> f87934k;

    /* renamed from: l */
    public File f87935l;

    /* renamed from: m */
    public C24632w f87936m;

    public C24631v(C24616g<?> c24616g, InterfaceC24615f.a aVar) {
        this.f87928e = c24616g;
        this.f87927d = aVar;
    }

    /* renamed from: a */
    private boolean m72847a() {
        return this.f87933j < this.f87932i.size();
    }

    @Override // ee0.InterfaceC24615f
    /* renamed from: c */
    public boolean mo72713c() {
        C85319b.m268112a("ResourceCacheGenerator.startNext");
        try {
            List<InterfaceC8013e> listM72720c = this.f87928e.m72720c();
            boolean z14 = false;
            if (listM72720c.isEmpty()) {
                return false;
            }
            List<Class<?>> listM72730m = this.f87928e.m72730m();
            if (listM72730m.isEmpty()) {
                if (File.class.equals(this.f87928e.m72735r())) {
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f87928e.m72726i() + " to " + this.f87928e.m72735r());
            }
            while (true) {
                if (this.f87932i != null && m72847a()) {
                    this.f87934k = null;
                    while (!z14 && m72847a()) {
                        List<InterfaceC34162n<File, ?>> list = this.f87932i;
                        int i14 = this.f87933j;
                        this.f87933j = i14 + 1;
                        this.f87934k = list.get(i14).mo101736b(this.f87935l, this.f87928e.m72737t(), this.f87928e.m72723f(), this.f87928e.m72728k());
                        if (this.f87934k != null && this.f87928e.m72738u(this.f87934k.f129727c.mo35259a())) {
                            this.f87934k.f129727c.mo35265c(this.f87928e.m72729l(), this);
                            z14 = true;
                        }
                    }
                    return z14;
                }
                int i15 = this.f87930g + 1;
                this.f87930g = i15;
                if (i15 >= listM72730m.size()) {
                    int i16 = this.f87929f + 1;
                    this.f87929f = i16;
                    if (i16 >= listM72720c.size()) {
                        return false;
                    }
                    this.f87930g = 0;
                }
                InterfaceC8013e interfaceC8013e = listM72720c.get(this.f87929f);
                Class<?> cls = listM72730m.get(this.f87930g);
                this.f87936m = new C24632w(this.f87928e.m72719b(), interfaceC8013e, this.f87928e.m72733p(), this.f87928e.m72737t(), this.f87928e.m72723f(), this.f87928e.m72736s(cls), cls, this.f87928e.m72728k());
                File fileMo88591a = this.f87928e.m72721d().mo88591a(this.f87936m);
                this.f87935l = fileMo88591a;
                if (fileMo88591a != null) {
                    this.f87931h = interfaceC8013e;
                    this.f87932i = this.f87928e.m72727j(fileMo88591a);
                    this.f87933j = 0;
                }
            }
        } finally {
            C85319b.m268116e();
        }
    }

    @Override // ee0.InterfaceC24615f
    public void cancel() {
        InterfaceC34162n.a<?> aVar = this.f87934k;
        if (aVar != null) {
            aVar.f129727c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d.a
    /* renamed from: d */
    public void mo35270d(Object obj) {
        this.f87927d.mo72716b(this.f87931h, obj, this.f87934k.f129727c, EnumC8009a.RESOURCE_DISK_CACHE, this.f87936m);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8797d.a
    /* renamed from: e */
    public void mo35271e(@NonNull Exception exc) {
        this.f87927d.mo72715a(this.f87936m, exc, this.f87934k.f129727c, EnumC8009a.RESOURCE_DISK_CACHE);
    }
}
