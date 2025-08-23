package ur3;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import nr3.C55922a;
import rr3.C65912a;
import sr3.InterfaceC69643e;
import sr3.InterfaceC69645g;
import xr3.C83895d;
import xr3.InterfaceC83893b;

/* compiled from: ViewComponentManager.java */
/* renamed from: ur3.j */
/* loaded from: classes11.dex */
public final class C76323j implements InterfaceC83893b<Object> {

    /* renamed from: d */
    public volatile Object f309557d;

    /* renamed from: e */
    public final Object f309558e = new Object();

    /* renamed from: f */
    public final boolean f309559f;

    /* renamed from: g */
    public final View f309560g;

    /* compiled from: ViewComponentManager.java */
    /* renamed from: ur3.j$b */
    public interface b {
        InterfaceC69643e viewComponentBuilder();
    }

    /* compiled from: ViewComponentManager.java */
    /* renamed from: ur3.j$c */
    public interface c {
        InterfaceC69645g viewWithFragmentComponentBuilder();
    }

    public C76323j(View view, boolean z14) {
        this.f309560g = view;
        this.f309559f = z14;
    }

    /* renamed from: a */
    private Object m239075a() {
        InterfaceC83893b<?> interfaceC83893bM239077b = m239077b(false);
        return this.f309559f ? ((c) C55922a.m174487a(interfaceC83893bM239077b, c.class)).viewWithFragmentComponentBuilder().view(this.f309560g).build() : ((b) C55922a.m174487a(interfaceC83893bM239077b, b.class)).viewComponentBuilder().view(this.f309560g).build();
    }

    /* renamed from: d */
    public static Context m239076d(Context context, Class<?> cls) {
        while ((context instanceof ContextWrapper) && !cls.isInstance(context)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    /* renamed from: b */
    public final InterfaceC83893b<?> m239077b(boolean z14) {
        if (this.f309559f) {
            Context contextM239078c = m239078c(a.class, z14);
            if (contextM239078c instanceof a) {
                return (InterfaceC83893b) ((a) contextM239078c).m239082d();
            }
            if (z14) {
                return null;
            }
            C83895d.m264097d(!(r5 instanceof InterfaceC83893b), "%s, @WithFragmentBindings Hilt view must be attached to an @AndroidEntryPoint Fragment. Was attached to context %s", this.f309560g.getClass(), m239078c(InterfaceC83893b.class, z14).getClass().getName());
        } else {
            Object objM239078c = m239078c(InterfaceC83893b.class, z14);
            if (objM239078c instanceof InterfaceC83893b) {
                return (InterfaceC83893b) objM239078c;
            }
            if (z14) {
                return null;
            }
        }
        throw new IllegalStateException(String.format("%s, Hilt view must be attached to an @AndroidEntryPoint Fragment or Activity.", this.f309560g.getClass()));
    }

    /* renamed from: c */
    public final Context m239078c(Class<?> cls, boolean z14) {
        Context contextM239076d = m239076d(this.f309560g.getContext(), cls);
        if (contextM239076d != C65912a.m206905a(contextM239076d.getApplicationContext())) {
            return contextM239076d;
        }
        C83895d.m264097d(z14, "%s, Hilt view cannot be created using the application context. Use a Hilt Fragment or Activity context.", this.f309560g.getClass());
        return null;
    }

    @Override // xr3.InterfaceC83893b
    public Object generatedComponent() {
        if (this.f309557d == null) {
            synchronized (this.f309558e) {
                try {
                    if (this.f309557d == null) {
                        this.f309557d = m239075a();
                    }
                } finally {
                }
            }
        }
        return this.f309557d;
    }

    /* compiled from: ViewComponentManager.java */
    /* renamed from: ur3.j$a */
    public static final class a extends ContextWrapper {

        /* renamed from: a */
        public Fragment f309561a;

        /* renamed from: b */
        public LayoutInflater f309562b;

        /* renamed from: c */
        public LayoutInflater f309563c;

        /* renamed from: d */
        public final InterfaceC4139u f309564d;

        /* compiled from: ViewComponentManager.java */
        /* renamed from: ur3.j$a$a, reason: collision with other inner class name */
        public class C90196a implements InterfaceC4139u {
            public C90196a() {
            }

            @Override // androidx.view.InterfaceC4139u
            public void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                if (aVar == AbstractC4126q.a.ON_DESTROY) {
                    a.this.f309561a = null;
                    a.this.f309562b = null;
                    a.this.f309563c = null;
                }
            }
        }

        public a(Context context, Fragment fragment) {
            super((Context) C83895d.m264095b(context));
            C90196a c90196a = new C90196a();
            this.f309564d = c90196a;
            this.f309562b = null;
            Fragment fragment2 = (Fragment) C83895d.m264095b(fragment);
            this.f309561a = fragment2;
            fragment2.getLifecycle().mo18743a(c90196a);
        }

        /* renamed from: d */
        public Fragment m239082d() {
            C83895d.m264096c(this.f309561a, "The fragment has already been destroyed.");
            return this.f309561a;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if (!"layout_inflater".equals(str)) {
                return getBaseContext().getSystemService(str);
            }
            if (this.f309563c == null) {
                if (this.f309562b == null) {
                    this.f309562b = (LayoutInflater) getBaseContext().getSystemService("layout_inflater");
                }
                this.f309563c = this.f309562b.cloneInContext(this);
            }
            return this.f309563c;
        }

        public a(LayoutInflater layoutInflater, Fragment fragment) {
            super((Context) C83895d.m264095b(((LayoutInflater) C83895d.m264095b(layoutInflater)).getContext()));
            C90196a c90196a = new C90196a();
            this.f309564d = c90196a;
            this.f309562b = layoutInflater;
            Fragment fragment2 = (Fragment) C83895d.m264095b(fragment);
            this.f309561a = fragment2;
            fragment2.getLifecycle().mo18743a(c90196a);
        }
    }
}
