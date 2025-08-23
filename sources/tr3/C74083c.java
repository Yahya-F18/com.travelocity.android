package tr3;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.C4142v0;
import java.io.Closeable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import nr3.C55922a;
import p692w4.AbstractC78835a;
import p695w7.InterfaceC78944e;
import pr3.InterfaceC60911f;
import sr3.InterfaceC69644f;
import xt3.InterfaceC83974a;

/* compiled from: HiltViewModelFactory.java */
/* renamed from: tr3.c */
/* loaded from: classes11.dex */
public final class C74083c implements C4095g1.c {

    /* renamed from: e */
    public static final AbstractC78835a.b<Function1<Object, AbstractC4086d1>> f299367e = new a();

    /* renamed from: b */
    public final Map<Class<?>, Boolean> f299368b;

    /* renamed from: c */
    public final C4095g1.c f299369c;

    /* renamed from: d */
    public final C4095g1.c f299370d;

    /* compiled from: HiltViewModelFactory.java */
    /* renamed from: tr3.c$a */
    public class a implements AbstractC78835a.b<Function1<Object, AbstractC4086d1>> {
    }

    /* compiled from: HiltViewModelFactory.java */
    /* renamed from: tr3.c$b */
    public class b implements C4095g1.c {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC69644f f299371b;

        public b(InterfaceC69644f interfaceC69644f) {
            this.f299371b = interfaceC69644f;
        }

        /* renamed from: a */
        public final <T extends AbstractC4086d1> T m233598a(@NonNull InterfaceC60911f interfaceC60911f, @NonNull Class<T> cls, @NonNull AbstractC78835a abstractC78835a) {
            InterfaceC83974a<AbstractC4086d1> interfaceC83974a = ((d) C55922a.m174487a(interfaceC60911f, d.class)).getHiltViewModelMap().get(cls);
            Function1 function1 = (Function1) abstractC78835a.mo247557a(C74083c.f299367e);
            Object obj = ((d) C55922a.m174487a(interfaceC60911f, d.class)).getHiltViewModelAssistedMap().get(cls);
            if (obj == null) {
                if (function1 != null) {
                    throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                }
                if (interfaceC83974a != null) {
                    return (T) interfaceC83974a.get();
                }
                throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
            }
            if (interfaceC83974a != null) {
                throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
            }
            if (function1 != null) {
                return (T) function1.invoke(obj);
            }
            throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
        }

        @Override // androidx.view.C4095g1.c
        @NonNull
        public <T extends AbstractC4086d1> T create(@NonNull Class<T> cls, @NonNull AbstractC78835a abstractC78835a) {
            final C74086f c74086f = new C74086f();
            T t14 = (T) m233598a(this.f299371b.savedStateHandle(C4142v0.m18787a(abstractC78835a)).viewModelLifecycle(c74086f).build(), cls, abstractC78835a);
            t14.addCloseable(new Closeable() { // from class: tr3.d
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    c74086f.m233599a();
                }
            });
            return t14;
        }
    }

    /* compiled from: HiltViewModelFactory.java */
    /* renamed from: tr3.c$c */
    public interface c {
        InterfaceC69644f getViewModelComponentBuilder();

        Map<Class<?>, Boolean> getViewModelKeys();
    }

    /* compiled from: HiltViewModelFactory.java */
    /* renamed from: tr3.c$d */
    public interface d {
        Map<Class<?>, Object> getHiltViewModelAssistedMap();

        Map<Class<?>, InterfaceC83974a<AbstractC4086d1>> getHiltViewModelMap();
    }

    public C74083c(@NonNull Map<Class<?>, Boolean> map, @NonNull C4095g1.c cVar, @NonNull InterfaceC69644f interfaceC69644f) {
        this.f299368b = map;
        this.f299369c = cVar;
        this.f299370d = new b(interfaceC69644f);
    }

    /* renamed from: a */
    public static C4095g1.c m233596a(@NonNull Activity activity, @NonNull C4095g1.c cVar) {
        c cVar2 = (c) C55922a.m174487a(activity, c.class);
        return new C74083c(cVar2.getViewModelKeys(), cVar, cVar2.getViewModelComponentBuilder());
    }

    /* renamed from: b */
    public static C4095g1.c m233597b(@NonNull Activity activity, @NonNull InterfaceC78944e interfaceC78944e, Bundle bundle, @NonNull C4095g1.c cVar) {
        return m233596a(activity, cVar);
    }

    @Override // androidx.view.C4095g1.c
    @NonNull
    public <T extends AbstractC4086d1> T create(@NonNull Class<T> cls, @NonNull AbstractC78835a abstractC78835a) {
        return this.f299368b.containsKey(cls) ? (T) this.f299370d.create(cls, abstractC78835a) : (T) this.f299369c.create(cls, abstractC78835a);
    }

    @Override // androidx.view.C4095g1.c
    @NonNull
    public <T extends AbstractC4086d1> T create(@NonNull Class<T> cls) {
        if (this.f299368b.containsKey(cls)) {
            return (T) this.f299370d.create(cls);
        }
        return (T) this.f299369c.create(cls);
    }
}
