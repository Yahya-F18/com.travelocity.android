package tr3;

import androidx.fragment.app.Fragment;
import androidx.view.C4095g1;
import androidx.view.ComponentActivity;
import java.util.Map;
import nr3.C55922a;
import sr3.InterfaceC69644f;
import xr3.C83895d;

/* compiled from: DefaultViewModelFactories.java */
/* renamed from: tr3.a */
/* loaded from: classes11.dex */
public final class C74081a {

    /* compiled from: DefaultViewModelFactories.java */
    /* renamed from: tr3.a$a */
    public interface a {
        c getHiltInternalFactoryFactory();
    }

    /* compiled from: DefaultViewModelFactories.java */
    /* renamed from: tr3.a$b */
    public interface b {
        c getHiltInternalFactoryFactory();
    }

    /* compiled from: DefaultViewModelFactories.java */
    /* renamed from: tr3.a$c */
    public static final class c {

        /* renamed from: a */
        public final Map<Class<?>, Boolean> f299365a;

        /* renamed from: b */
        public final InterfaceC69644f f299366b;

        public c(Map<Class<?>, Boolean> map, InterfaceC69644f interfaceC69644f) {
            this.f299365a = map;
            this.f299366b = interfaceC69644f;
        }

        /* renamed from: a */
        public C4095g1.c m233592a(ComponentActivity componentActivity, C4095g1.c cVar) {
            return m233594c(cVar);
        }

        /* renamed from: b */
        public C4095g1.c m233593b(Fragment fragment, C4095g1.c cVar) {
            return m233594c(cVar);
        }

        /* renamed from: c */
        public final C4095g1.c m233594c(C4095g1.c cVar) {
            return new C74083c(this.f299365a, (C4095g1.c) C83895d.m264095b(cVar), this.f299366b);
        }
    }

    /* renamed from: a */
    public static C4095g1.c m233590a(ComponentActivity componentActivity, C4095g1.c cVar) {
        return ((a) C55922a.m174487a(componentActivity, a.class)).getHiltInternalFactoryFactory().m233592a(componentActivity, cVar);
    }

    /* renamed from: b */
    public static C4095g1.c m233591b(Fragment fragment, C4095g1.c cVar) {
        return ((b) C55922a.m174487a(fragment, b.class)).getHiltInternalFactoryFactory().m233593b(fragment, cVar);
    }
}
