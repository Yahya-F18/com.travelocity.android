package ie0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ie0.InterfaceC34162n;
import we0.C79352d;

/* compiled from: UnitModelLoader.java */
/* renamed from: ie0.w */
/* loaded from: classes17.dex */
public class C34171w<Model> implements InterfaceC34162n<Model, Model> {

    /* renamed from: a */
    public static final C34171w<?> f129761a = new C34171w<>();

    /* compiled from: UnitModelLoader.java */
    /* renamed from: ie0.w$a */
    public static class a<Model> implements InterfaceC34163o<Model, Model> {

        /* renamed from: a */
        public static final a<?> f129762a = new a<>();

        @Deprecated
        public a() {
        }

        /* renamed from: a */
        public static <T> a<T> m101827a() {
            return (a<T>) f129762a;
        }

        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<Model, Model> mo101740c(C34166r c34166r) {
            return C34171w.m101826c();
        }
    }

    @Deprecated
    public C34171w() {
    }

    /* renamed from: c */
    public static <T> C34171w<T> m101826c() {
        return (C34171w<T>) f129761a;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: a */
    public boolean mo101735a(@NonNull Model model) {
        return true;
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: b */
    public InterfaceC34162n.a<Model> mo101736b(@NonNull Model model, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(model), new b(model));
    }

    /* compiled from: UnitModelLoader.java */
    /* renamed from: ie0.w$b */
    public static class b<Model> implements InterfaceC8797d<Model> {

        /* renamed from: d */
        public final Model f129763d;

        public b(Model model) {
            this.f129763d = model;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<Model> mo35259a() {
            return (Class<Model>) this.f129763d.getClass();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return EnumC8009a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super Model> aVar) {
            aVar.mo35270d(this.f129763d);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
        }
    }
}
