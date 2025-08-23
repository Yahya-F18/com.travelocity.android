package ie0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import ce0.InterfaceC8013e;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import com.bumptech.glide.load.engine.GlideException;
import ie0.InterfaceC34162n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p397l3.InterfaceC42823f;
import xe0.C82587k;

/* compiled from: MultiModelLoader.java */
/* renamed from: ie0.q */
/* loaded from: classes17.dex */
public class C34165q<Model, Data> implements InterfaceC34162n<Model, Data> {

    /* renamed from: a */
    public final List<InterfaceC34162n<Model, Data>> f129732a;

    /* renamed from: b */
    public final InterfaceC42823f<List<Throwable>> f129733b;

    /* compiled from: MultiModelLoader.java */
    /* renamed from: ie0.q$a */
    public static class a<Data> implements InterfaceC8797d<Data>, InterfaceC8797d.a<Data> {

        /* renamed from: d */
        public final List<InterfaceC8797d<Data>> f129734d;

        /* renamed from: e */
        public final InterfaceC42823f<List<Throwable>> f129735e;

        /* renamed from: f */
        public int f129736f;

        /* renamed from: g */
        public EnumC8785g f129737g;

        /* renamed from: h */
        public InterfaceC8797d.a<? super Data> f129738h;

        /* renamed from: i */
        public List<Throwable> f129739i;

        /* renamed from: j */
        public boolean f129740j;

        public a(@NonNull List<InterfaceC8797d<Data>> list, @NonNull InterfaceC42823f<List<Throwable>> interfaceC42823f) {
            this.f129735e = interfaceC42823f;
            C82587k.m260875c(list);
            this.f129734d = list;
            this.f129736f = 0;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<Data> mo35259a() {
            return this.f129734d.get(0).mo35259a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return this.f129734d.get(0).mo35264b();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super Data> aVar) {
            this.f129737g = enumC8785g;
            this.f129738h = aVar;
            this.f129739i = this.f129735e.mo135051a();
            this.f129734d.get(this.f129736f).mo35265c(enumC8785g, this);
            if (this.f129740j) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
            this.f129740j = true;
            Iterator<InterfaceC8797d<Data>> it = this.f129734d.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
            List<Throwable> list = this.f129739i;
            if (list != null) {
                this.f129735e.mo135052b(list);
            }
            this.f129739i = null;
            Iterator<InterfaceC8797d<Data>> it = this.f129734d.iterator();
            while (it.hasNext()) {
                it.next().cleanup();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d.a
        /* renamed from: d */
        public void mo35270d(Data data) {
            if (data != null) {
                this.f129738h.mo35270d(data);
            } else {
                m101801f();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d.a
        /* renamed from: e */
        public void mo35271e(@NonNull Exception exc) {
            ((List) C82587k.m260876d(this.f129739i)).add(exc);
            m101801f();
        }

        /* renamed from: f */
        public final void m101801f() {
            if (this.f129740j) {
                return;
            }
            if (this.f129736f < this.f129734d.size() - 1) {
                this.f129736f++;
                mo35265c(this.f129737g, this.f129738h);
            } else {
                C82587k.m260876d(this.f129739i);
                this.f129738h.mo35271e(new GlideException("Fetch failed", new ArrayList(this.f129739i)));
            }
        }
    }

    public C34165q(@NonNull List<InterfaceC34162n<Model, Data>> list, @NonNull InterfaceC42823f<List<Throwable>> interfaceC42823f) {
        this.f129732a = list;
        this.f129733b = interfaceC42823f;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: a */
    public boolean mo101735a(@NonNull Model model) {
        Iterator<InterfaceC34162n<Model, Data>> it = this.f129732a.iterator();
        while (it.hasNext()) {
            if (it.next().mo101735a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: b */
    public InterfaceC34162n.a<Data> mo101736b(@NonNull Model model, int i14, int i15, @NonNull C8015g c8015g) {
        InterfaceC34162n.a<Data> aVarMo101736b;
        int size = this.f129732a.size();
        ArrayList arrayList = new ArrayList(size);
        InterfaceC8013e interfaceC8013e = null;
        for (int i16 = 0; i16 < size; i16++) {
            InterfaceC34162n<Model, Data> interfaceC34162n = this.f129732a.get(i16);
            if (interfaceC34162n.mo101735a(model) && (aVarMo101736b = interfaceC34162n.mo101736b(model, i14, i15, c8015g)) != null) {
                interfaceC8013e = aVarMo101736b.f129725a;
                arrayList.add(aVarMo101736b.f129727c);
            }
        }
        if (arrayList.isEmpty() || interfaceC8013e == null) {
            return null;
        }
        return new InterfaceC34162n.a<>(interfaceC8013e, new a(arrayList, this.f129733b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f129732a.toArray()) + '}';
    }
}
