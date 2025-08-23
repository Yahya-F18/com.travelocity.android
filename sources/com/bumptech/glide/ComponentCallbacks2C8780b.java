package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.C8836r;
import com.bumptech.glide.manager.InterfaceC8822d;
import ee0.C24620k;
import fe0.InterfaceC27039b;
import fe0.InterfaceC27041d;
import ge0.InterfaceC29717h;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import re0.AbstractC65304a;
import re0.C65307d;
import re0.InterfaceC65305b;
import te0.C72488g;
import te0.InterfaceC72487f;
import ue0.C75549f;
import ue0.InterfaceC75551h;
import xe0.C82587k;
import xe0.C82588l;

/* compiled from: Glide.java */
/* renamed from: com.bumptech.glide.b */
/* loaded from: classes17.dex */
public class ComponentCallbacks2C8780b implements ComponentCallbacks2 {

    /* renamed from: n */
    public static volatile ComponentCallbacks2C8780b f43968n;

    /* renamed from: o */
    public static volatile boolean f43969o;

    /* renamed from: d */
    public final C24620k f43970d;

    /* renamed from: e */
    public final InterfaceC27041d f43971e;

    /* renamed from: f */
    public final InterfaceC29717h f43972f;

    /* renamed from: g */
    public final C8782d f43973g;

    /* renamed from: h */
    public final InterfaceC27039b f43974h;

    /* renamed from: i */
    public final C8836r f43975i;

    /* renamed from: j */
    public final InterfaceC8822d f43976j;

    /* renamed from: l */
    public final a f43978l;

    /* renamed from: k */
    public final List<ComponentCallbacks2C8789j> f43977k = new ArrayList();

    /* renamed from: m */
    public EnumC8784f f43979m = EnumC8784f.NORMAL;

    /* compiled from: Glide.java */
    /* renamed from: com.bumptech.glide.b$a */
    public interface a {
        @NonNull
        C72488g build();
    }

    public ComponentCallbacks2C8780b(@NonNull Context context, @NonNull C24620k c24620k, @NonNull InterfaceC29717h interfaceC29717h, @NonNull InterfaceC27041d interfaceC27041d, @NonNull InterfaceC27039b interfaceC27039b, @NonNull C8836r c8836r, @NonNull InterfaceC8822d interfaceC8822d, int i14, @NonNull a aVar, @NonNull Map<Class<?>, AbstractC8790k<?, ?>> map, @NonNull List<InterfaceC72487f<Object>> list, @NonNull List<InterfaceC65305b> list2, AbstractC65304a abstractC65304a, @NonNull C8783e c8783e) {
        this.f43970d = c24620k;
        this.f43971e = interfaceC27041d;
        this.f43974h = interfaceC27039b;
        this.f43972f = interfaceC29717h;
        this.f43975i = c8836r;
        this.f43976j = interfaceC8822d;
        this.f43978l = aVar;
        this.f43973g = new C8782d(context, interfaceC27039b, C8787h.m35193d(this, list2, abstractC65304a), new C75549f(), aVar, map, list, c24620k, c8783e, i14);
    }

    /* renamed from: a */
    public static void m35155a(@NonNull Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f43969o) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        f43969o = true;
        try {
            m35159m(context, generatedAppGlideModule);
        } finally {
            f43969o = false;
        }
    }

    @NonNull
    /* renamed from: c */
    public static ComponentCallbacks2C8780b m35156c(@NonNull Context context) {
        if (f43968n == null) {
            GeneratedAppGlideModule generatedAppGlideModuleM35157d = m35157d(context.getApplicationContext());
            synchronized (ComponentCallbacks2C8780b.class) {
                try {
                    if (f43968n == null) {
                        m35155a(context, generatedAppGlideModuleM35157d);
                    }
                } finally {
                }
            }
        }
        return f43968n;
    }

    /* renamed from: d */
    public static GeneratedAppGlideModule m35157d(Context context) {
        try {
            int i14 = GeneratedAppGlideModuleImpl.f43954b;
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e14) {
            m35161q(e14);
            return null;
        } catch (InstantiationException e15) {
            m35161q(e15);
            return null;
        } catch (NoSuchMethodException e16) {
            m35161q(e16);
            return null;
        } catch (InvocationTargetException e17) {
            m35161q(e17);
            return null;
        }
    }

    @NonNull
    /* renamed from: l */
    public static C8836r m35158l(Context context) {
        C82587k.m260877e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m35156c(context).m35171k();
    }

    /* renamed from: m */
    public static void m35159m(@NonNull Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        m35160n(context, new C8781c(), generatedAppGlideModule);
    }

    /* renamed from: n */
    public static void m35160n(@NonNull Context context, @NonNull C8781c c8781c, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<InterfaceC65305b> listM204319b = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo35136c()) {
            listM204319b = new C65307d(applicationContext).m204319b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.m35132d().isEmpty()) {
            Set<Class<?>> setM35132d = generatedAppGlideModule.m35132d();
            Iterator<InterfaceC65305b> it = listM204319b.iterator();
            while (it.hasNext()) {
                InterfaceC65305b next = it.next();
                if (setM35132d.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<InterfaceC65305b> it4 = listM204319b.iterator();
            while (it4.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it4.next().getClass());
            }
        }
        c8781c.m35177b(generatedAppGlideModule != null ? generatedAppGlideModule.m35133e() : null);
        Iterator<InterfaceC65305b> it5 = listM204319b.iterator();
        while (it5.hasNext()) {
            it5.next().m204314a(applicationContext, c8781c);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo35135b(applicationContext, c8781c);
        }
        ComponentCallbacks2C8780b componentCallbacks2C8780bM35176a = c8781c.m35176a(applicationContext, listM204319b, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(componentCallbacks2C8780bM35176a);
        f43968n = componentCallbacks2C8780bM35176a;
    }

    /* renamed from: q */
    public static void m35161q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    /* renamed from: t */
    public static ComponentCallbacks2C8789j m35162t(@NonNull Context context) {
        return m35158l(context).m35414k(context);
    }

    @NonNull
    /* renamed from: u */
    public static ComponentCallbacks2C8789j m35163u(@NonNull View view) {
        return m35158l(view.getContext()).m35415l(view);
    }

    /* renamed from: b */
    public void m35164b() {
        C82588l.m260878a();
        this.f43972f.m88608b();
        this.f43971e.mo80242b();
        this.f43974h.mo80235b();
    }

    @NonNull
    /* renamed from: e */
    public InterfaceC27039b m35165e() {
        return this.f43974h;
    }

    @NonNull
    /* renamed from: f */
    public InterfaceC27041d m35166f() {
        return this.f43971e;
    }

    /* renamed from: g */
    public InterfaceC8822d m35167g() {
        return this.f43976j;
    }

    @NonNull
    /* renamed from: h */
    public Context m35168h() {
        return this.f43973g.getBaseContext();
    }

    @NonNull
    /* renamed from: i */
    public C8782d m35169i() {
        return this.f43973g;
    }

    @NonNull
    /* renamed from: j */
    public Registry m35170j() {
        return this.f43973g.m35186i();
    }

    @NonNull
    /* renamed from: k */
    public C8836r m35171k() {
        return this.f43975i;
    }

    /* renamed from: o */
    public void m35172o(ComponentCallbacks2C8789j componentCallbacks2C8789j) {
        synchronized (this.f43977k) {
            try {
                if (this.f43977k.contains(componentCallbacks2C8789j)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f43977k.add(componentCallbacks2C8789j);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        m35164b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i14) {
        m35174r(i14);
    }

    /* renamed from: p */
    public boolean m35173p(@NonNull InterfaceC75551h<?> interfaceC75551h) {
        synchronized (this.f43977k) {
            try {
                Iterator<ComponentCallbacks2C8789j> it = this.f43977k.iterator();
                while (it.hasNext()) {
                    if (it.next().m35234y(interfaceC75551h)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: r */
    public void m35174r(int i14) {
        C82588l.m260878a();
        synchronized (this.f43977k) {
            try {
                Iterator<ComponentCallbacks2C8789j> it = this.f43977k.iterator();
                while (it.hasNext()) {
                    it.next().onTrimMemory(i14);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.f43972f.mo88600a(i14);
        this.f43971e.mo80241a(i14);
        this.f43974h.mo80234a(i14);
    }

    /* renamed from: s */
    public void m35175s(ComponentCallbacks2C8789j componentCallbacks2C8789j) {
        synchronized (this.f43977k) {
            try {
                if (!this.f43977k.contains(componentCallbacks2C8789j)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f43977k.remove(componentCallbacks2C8789j);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
