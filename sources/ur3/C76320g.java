package ur3;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import nr3.C55922a;
import sr3.InterfaceC69641c;
import ur3.C76323j;
import xr3.C83895d;
import xr3.InterfaceC83893b;

/* compiled from: FragmentComponentManager.java */
/* renamed from: ur3.g */
/* loaded from: classes11.dex */
public class C76320g implements InterfaceC83893b<Object> {

    /* renamed from: d */
    public volatile Object f309549d;

    /* renamed from: e */
    public final Object f309550e = new Object();

    /* renamed from: f */
    public final Fragment f309551f;

    /* compiled from: FragmentComponentManager.java */
    /* renamed from: ur3.g$a */
    public interface a {
        InterfaceC69641c fragmentComponentBuilder();
    }

    public C76320g(Fragment fragment) {
        this.f309551f = fragment;
    }

    /* renamed from: a */
    private Object m239066a() {
        C83895d.m264096c(this.f309551f.getHost(), "Hilt Fragments must be attached before creating the component.");
        C83895d.m264097d(this.f309551f.getHost() instanceof InterfaceC83893b, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", this.f309551f.getHost().getClass());
        m239070e(this.f309551f);
        return ((a) C55922a.m174487a(this.f309551f.getHost(), a.class)).fragmentComponentBuilder().fragment(this.f309551f).build();
    }

    /* renamed from: b */
    public static ContextWrapper m239067b(Context context, Fragment fragment) {
        return new C76323j.a(context, fragment);
    }

    /* renamed from: c */
    public static ContextWrapper m239068c(LayoutInflater layoutInflater, Fragment fragment) {
        return new C76323j.a(layoutInflater, fragment);
    }

    /* renamed from: d */
    public static final Context m239069d(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    @Override // xr3.InterfaceC83893b
    public Object generatedComponent() {
        if (this.f309549d == null) {
            synchronized (this.f309550e) {
                try {
                    if (this.f309549d == null) {
                        this.f309549d = m239066a();
                    }
                } finally {
                }
            }
        }
        return this.f309549d;
    }

    /* renamed from: e */
    public void m239070e(Fragment fragment) {
    }
}
