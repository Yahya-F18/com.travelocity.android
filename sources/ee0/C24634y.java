package ee0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.EnumC8009a;
import ce0.InterfaceC8012d;
import ce0.InterfaceC8013e;
import com.bumptech.glide.load.data.InterfaceC8797d;
import com.bumptech.glide.load.data.InterfaceC8798e;
import ee0.InterfaceC24615f;
import ge0.InterfaceC29710a;
import ie0.InterfaceC34162n;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import xe0.C82583g;

/* compiled from: SourceGenerator.java */
/* renamed from: ee0.y */
/* loaded from: classes17.dex */
public class C24634y implements InterfaceC24615f, InterfaceC24615f.a {

    /* renamed from: d */
    public final C24616g<?> f87948d;

    /* renamed from: e */
    public final InterfaceC24615f.a f87949e;

    /* renamed from: f */
    public volatile int f87950f;

    /* renamed from: g */
    public volatile C24612c f87951g;

    /* renamed from: h */
    public volatile Object f87952h;

    /* renamed from: i */
    public volatile InterfaceC34162n.a<?> f87953i;

    /* renamed from: j */
    public volatile C24613d f87954j;

    /* compiled from: SourceGenerator.java */
    /* renamed from: ee0.y$a */
    public class a implements InterfaceC8797d.a<Object> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC34162n.a f87955d;

        public a(InterfaceC34162n.a aVar) {
            this.f87955d = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d.a
        /* renamed from: d */
        public void mo35270d(Object obj) {
            if (C24634y.this.m72852f(this.f87955d)) {
                C24634y.this.m72853g(this.f87955d, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d.a
        /* renamed from: e */
        public void mo35271e(@NonNull Exception exc) {
            if (C24634y.this.m72852f(this.f87955d)) {
                C24634y.this.m72854h(this.f87955d, exc);
            }
        }
    }

    public C24634y(C24616g<?> c24616g, InterfaceC24615f.a aVar) {
        this.f87948d = c24616g;
        this.f87949e = aVar;
    }

    @Override // ee0.InterfaceC24615f.a
    /* renamed from: a */
    public void mo72715a(InterfaceC8013e interfaceC8013e, Exception exc, InterfaceC8797d<?> interfaceC8797d, EnumC8009a enumC8009a) {
        this.f87949e.mo72715a(interfaceC8013e, exc, interfaceC8797d, this.f87953i.f129727c.mo35264b());
    }

    @Override // ee0.InterfaceC24615f.a
    /* renamed from: b */
    public void mo72716b(InterfaceC8013e interfaceC8013e, Object obj, InterfaceC8797d<?> interfaceC8797d, EnumC8009a enumC8009a, InterfaceC8013e interfaceC8013e2) {
        this.f87949e.mo72716b(interfaceC8013e, obj, interfaceC8797d, this.f87953i.f129727c.mo35264b(), interfaceC8013e);
    }

    @Override // ee0.InterfaceC24615f
    /* renamed from: c */
    public boolean mo72713c() {
        if (this.f87952h != null) {
            Object obj = this.f87952h;
            this.f87952h = null;
            try {
                if (!m72850d(obj)) {
                    return true;
                }
            } catch (IOException e14) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e14);
                }
            }
        }
        if (this.f87951g != null && this.f87951g.mo72713c()) {
            return true;
        }
        this.f87951g = null;
        this.f87953i = null;
        boolean z14 = false;
        while (!z14 && m72851e()) {
            List<InterfaceC34162n.a<?>> listM72724g = this.f87948d.m72724g();
            int i14 = this.f87950f;
            this.f87950f = i14 + 1;
            this.f87953i = listM72724g.get(i14);
            if (this.f87953i != null && (this.f87948d.m72722e().mo72789c(this.f87953i.f129727c.mo35264b()) || this.f87948d.m72738u(this.f87953i.f129727c.mo35259a()))) {
                m72855i(this.f87953i);
                z14 = true;
            }
        }
        return z14;
    }

    @Override // ee0.InterfaceC24615f
    public void cancel() {
        InterfaceC34162n.a<?> aVar = this.f87953i;
        if (aVar != null) {
            aVar.f129727c.cancel();
        }
    }

    /* renamed from: d */
    public final boolean m72850d(Object obj) throws Throwable {
        Throwable th4;
        long jM260862b = C82583g.m260862b();
        boolean z14 = false;
        try {
            InterfaceC8798e<T> interfaceC8798eM72732o = this.f87948d.m72732o(obj);
            Object objMo35254a = interfaceC8798eM72732o.mo35254a();
            InterfaceC8012d<X> interfaceC8012dM72734q = this.f87948d.m72734q(objMo35254a);
            C24614e c24614e = new C24614e(interfaceC8012dM72734q, objMo35254a, this.f87948d.m72728k());
            C24613d c24613d = new C24613d(this.f87953i.f129725a, this.f87948d.m72733p());
            InterfaceC29710a interfaceC29710aM72721d = this.f87948d.m72721d();
            interfaceC29710aM72721d.mo88592b(c24613d, c24614e);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + c24613d + ", data: " + obj + ", encoder: " + interfaceC8012dM72734q + ", duration: " + C82583g.m260861a(jM260862b));
            }
            if (interfaceC29710aM72721d.mo88591a(c24613d) != null) {
                this.f87954j = c24613d;
                this.f87951g = new C24612c(Collections.singletonList(this.f87953i.f129725a), this.f87948d, this);
                this.f87953i.f129727c.cleanup();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f87954j + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f87949e.mo72716b(this.f87953i.f129725a, interfaceC8798eM72732o.mo35254a(), this.f87953i.f129727c, this.f87953i.f129727c.mo35264b(), this.f87953i.f129725a);
                return false;
            } catch (Throwable th5) {
                th4 = th5;
                z14 = true;
                if (z14) {
                    throw th4;
                }
                this.f87953i.f129727c.cleanup();
                throw th4;
            }
        } catch (Throwable th6) {
            th4 = th6;
        }
    }

    /* renamed from: e */
    public final boolean m72851e() {
        return this.f87950f < this.f87948d.m72724g().size();
    }

    /* renamed from: f */
    public boolean m72852f(InterfaceC34162n.a<?> aVar) {
        InterfaceC34162n.a<?> aVar2 = this.f87953i;
        return aVar2 != null && aVar2 == aVar;
    }

    /* renamed from: g */
    public void m72853g(InterfaceC34162n.a<?> aVar, Object obj) {
        AbstractC24619j abstractC24619jM72722e = this.f87948d.m72722e();
        if (obj != null && abstractC24619jM72722e.mo72789c(aVar.f129727c.mo35264b())) {
            this.f87952h = obj;
            this.f87949e.mo72717k();
        } else {
            InterfaceC24615f.a aVar2 = this.f87949e;
            InterfaceC8013e interfaceC8013e = aVar.f129725a;
            InterfaceC8797d<?> interfaceC8797d = aVar.f129727c;
            aVar2.mo72716b(interfaceC8013e, obj, interfaceC8797d, interfaceC8797d.mo35264b(), this.f87954j);
        }
    }

    /* renamed from: h */
    public void m72854h(InterfaceC34162n.a<?> aVar, @NonNull Exception exc) {
        InterfaceC24615f.a aVar2 = this.f87949e;
        C24613d c24613d = this.f87954j;
        InterfaceC8797d<?> interfaceC8797d = aVar.f129727c;
        aVar2.mo72715a(c24613d, exc, interfaceC8797d, interfaceC8797d.mo35264b());
    }

    /* renamed from: i */
    public final void m72855i(InterfaceC34162n.a<?> aVar) {
        this.f87953i.f129727c.mo35265c(this.f87948d.m72729l(), new a(aVar));
    }

    @Override // ee0.InterfaceC24615f.a
    /* renamed from: k */
    public void mo72717k() {
        throw new UnsupportedOperationException();
    }
}
