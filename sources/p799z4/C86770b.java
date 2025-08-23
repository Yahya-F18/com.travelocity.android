package p799z4;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.C1742b1;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4103j0;
import androidx.view.InterfaceC4106k0;
import androidx.view.InterfaceC4149x;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import p007a5.C0242b;
import p799z4.AbstractC86769a;

/* compiled from: LoaderManagerImpl.java */
/* renamed from: z4.b */
/* loaded from: classes.dex */
public class C86770b extends AbstractC86769a {

    /* renamed from: c */
    public static boolean f358218c = false;

    /* renamed from: a */
    @NonNull
    public final InterfaceC4149x f358219a;

    /* renamed from: b */
    @NonNull
    public final c f358220b;

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: z4.b$a */
    public static class a<D> extends C4103j0<D> implements C0242b.b<D> {

        /* renamed from: l */
        public final int f358221l;

        /* renamed from: m */
        public final Bundle f358222m;

        /* renamed from: n */
        @NonNull
        public final C0242b<D> f358223n;

        /* renamed from: o */
        public InterfaceC4149x f358224o;

        /* renamed from: p */
        public b<D> f358225p;

        /* renamed from: q */
        public C0242b<D> f358226q;

        public a(int i14, Bundle bundle, @NonNull C0242b<D> c0242b, C0242b<D> c0242b2) {
            this.f358221l = i14;
            this.f358222m = bundle;
            this.f358223n = c0242b;
            this.f358226q = c0242b2;
            c0242b.registerListener(i14, this);
        }

        @Override // p007a5.C0242b.b
        /* renamed from: a */
        public void mo709a(@NonNull C0242b<D> c0242b, D d14) {
            if (C86770b.f358218c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo18675p(d14);
                return;
            }
            if (C86770b.f358218c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo18673n(d14);
        }

        @Override // androidx.view.AbstractC4088e0
        /* renamed from: l */
        public void mo18671l() {
            if (C86770b.f358218c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f358223n.startLoading();
        }

        @Override // androidx.view.AbstractC4088e0
        /* renamed from: m */
        public void mo18672m() {
            if (C86770b.f358218c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f358223n.stopLoading();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.view.AbstractC4088e0
        /* renamed from: o */
        public void mo18674o(@NonNull InterfaceC4106k0<? super D> interfaceC4106k0) {
            super.mo18674o(interfaceC4106k0);
            this.f358224o = null;
            this.f358225p = null;
        }

        @Override // androidx.view.C4103j0, androidx.view.AbstractC4088e0
        /* renamed from: p */
        public void mo18675p(D d14) {
            super.mo18675p(d14);
            C0242b<D> c0242b = this.f358226q;
            if (c0242b != null) {
                c0242b.reset();
                this.f358226q = null;
            }
        }

        /* renamed from: q */
        public C0242b<D> m272413q(boolean z14) {
            if (C86770b.f358218c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f358223n.cancelLoad();
            this.f358223n.abandon();
            b<D> bVar = this.f358225p;
            if (bVar != null) {
                mo18674o(bVar);
                if (z14) {
                    bVar.m272420c();
                }
            }
            this.f358223n.unregisterListener(this);
            if ((bVar == null || bVar.m272419b()) && !z14) {
                return this.f358223n;
            }
            this.f358223n.reset();
            return this.f358226q;
        }

        /* renamed from: r */
        public void m272414r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f358221l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f358222m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f358223n);
            this.f358223n.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f358225p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f358225p);
                this.f358225p.m272418a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m272415s().dataToString(m18665f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m18667h());
        }

        @NonNull
        /* renamed from: s */
        public C0242b<D> m272415s() {
            return this.f358223n;
        }

        /* renamed from: t */
        public void m272416t() {
            InterfaceC4149x interfaceC4149x = this.f358224o;
            b<D> bVar = this.f358225p;
            if (interfaceC4149x == null || bVar == null) {
                return;
            }
            super.mo18674o(bVar);
            m18669j(interfaceC4149x, bVar);
        }

        @NonNull
        public String toString() {
            StringBuilder sb4 = new StringBuilder(64);
            sb4.append("LoaderInfo{");
            sb4.append(Integer.toHexString(System.identityHashCode(this)));
            sb4.append(" #");
            sb4.append(this.f358221l);
            sb4.append(" : ");
            Class<?> cls = this.f358223n.getClass();
            sb4.append(cls.getSimpleName());
            sb4.append("{");
            sb4.append(Integer.toHexString(System.identityHashCode(cls)));
            sb4.append("}}");
            return sb4.toString();
        }

        @NonNull
        /* renamed from: u */
        public C0242b<D> m272417u(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC86769a.a<D> aVar) {
            b<D> bVar = new b<>(this.f358223n, aVar);
            m18669j(interfaceC4149x, bVar);
            b<D> bVar2 = this.f358225p;
            if (bVar2 != null) {
                mo18674o(bVar2);
            }
            this.f358224o = interfaceC4149x;
            this.f358225p = bVar;
            return this.f358223n;
        }
    }

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: z4.b$b */
    public static class b<D> implements InterfaceC4106k0<D> {

        /* renamed from: d */
        @NonNull
        public final C0242b<D> f358227d;

        /* renamed from: e */
        @NonNull
        public final AbstractC86769a.a<D> f358228e;

        /* renamed from: f */
        public boolean f358229f = false;

        public b(@NonNull C0242b<D> c0242b, @NonNull AbstractC86769a.a<D> aVar) {
            this.f358227d = c0242b;
            this.f358228e = aVar;
        }

        /* renamed from: a */
        public void m272418a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f358229f);
        }

        /* renamed from: b */
        public boolean m272419b() {
            return this.f358229f;
        }

        /* renamed from: c */
        public void m272420c() {
            if (this.f358229f) {
                if (C86770b.f358218c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f358227d);
                }
                this.f358228e.onLoaderReset(this.f358227d);
            }
        }

        @Override // androidx.view.InterfaceC4106k0
        public void onChanged(D d14) {
            if (C86770b.f358218c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f358227d + ": " + this.f358227d.dataToString(d14));
            }
            this.f358229f = true;
            this.f358228e.onLoadFinished(this.f358227d, d14);
        }

        @NonNull
        public String toString() {
            return this.f358228e.toString();
        }
    }

    /* compiled from: LoaderManagerImpl.java */
    /* renamed from: z4.b$c */
    public static class c extends AbstractC4086d1 {

        /* renamed from: f */
        public static final C4095g1.c f358230f = new a();

        /* renamed from: d */
        public C1742b1<a> f358231d = new C1742b1<>();

        /* renamed from: e */
        public boolean f358232e = false;

        /* compiled from: LoaderManagerImpl.java */
        /* renamed from: z4.b$c$a */
        public static class a implements C4095g1.c {
            @Override // androidx.view.C4095g1.c
            @NonNull
            public <T extends AbstractC4086d1> T create(@NonNull Class<T> cls) {
                return new c();
            }
        }

        @NonNull
        /* renamed from: q3 */
        public static c m272421q3(C4098h1 c4098h1) {
            return (c) new C4095g1(c4098h1, f358230f).m18687a(c.class);
        }

        /* renamed from: o3 */
        public void m272422o3(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f358231d.m6002o() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i14 = 0; i14 < this.f358231d.m6002o(); i14++) {
                    a aVarM6003p = this.f358231d.m6003p(i14);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f358231d.m5998k(i14));
                    printWriter.print(": ");
                    printWriter.println(aVarM6003p.toString());
                    aVarM6003p.m272414r(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        @Override // androidx.view.AbstractC4086d1
        public void onCleared() {
            super.onCleared();
            int iM6002o = this.f358231d.m6002o();
            for (int i14 = 0; i14 < iM6002o; i14++) {
                this.f358231d.m6003p(i14).m272413q(true);
            }
            this.f358231d.m5990c();
        }

        /* renamed from: p3 */
        public void m272423p3() {
            this.f358232e = false;
        }

        /* renamed from: r3 */
        public <D> a<D> m272424r3(int i14) {
            return this.f358231d.m5994g(i14);
        }

        /* renamed from: s3 */
        public boolean m272425s3() {
            return this.f358232e;
        }

        /* renamed from: t3 */
        public void m272426t3() {
            int iM6002o = this.f358231d.m6002o();
            for (int i14 = 0; i14 < iM6002o; i14++) {
                this.f358231d.m6003p(i14).m272416t();
            }
        }

        /* renamed from: u3 */
        public void m272427u3(int i14, @NonNull a aVar) {
            this.f358231d.m5999l(i14, aVar);
        }

        /* renamed from: v3 */
        public void m272428v3() {
            this.f358232e = true;
        }
    }

    public C86770b(@NonNull InterfaceC4149x interfaceC4149x, @NonNull C4098h1 c4098h1) {
        this.f358219a = interfaceC4149x;
        this.f358220b = c.m272421q3(c4098h1);
    }

    @Override // p799z4.AbstractC86769a
    @Deprecated
    /* renamed from: a */
    public void mo272409a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f358220b.m272422o3(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p799z4.AbstractC86769a
    @NonNull
    /* renamed from: c */
    public <D> C0242b<D> mo272410c(int i14, Bundle bundle, @NonNull AbstractC86769a.a<D> aVar) {
        if (this.f358220b.m272425s3()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarM272424r3 = this.f358220b.m272424r3(i14);
        if (f358218c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarM272424r3 == null) {
            return m272412e(i14, bundle, aVar, null);
        }
        if (f358218c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarM272424r3);
        }
        return aVarM272424r3.m272417u(this.f358219a, aVar);
    }

    @Override // p799z4.AbstractC86769a
    /* renamed from: d */
    public void mo272411d() {
        this.f358220b.m272426t3();
    }

    @NonNull
    /* renamed from: e */
    public final <D> C0242b<D> m272412e(int i14, Bundle bundle, @NonNull AbstractC86769a.a<D> aVar, C0242b<D> c0242b) {
        try {
            this.f358220b.m272428v3();
            C0242b<D> c0242bOnCreateLoader = aVar.onCreateLoader(i14, bundle);
            if (c0242bOnCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (c0242bOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(c0242bOnCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + c0242bOnCreateLoader);
            }
            a aVar2 = new a(i14, bundle, c0242bOnCreateLoader, c0242b);
            if (f358218c) {
                Log.v("LoaderManager", "  Created new loader " + aVar2);
            }
            this.f358220b.m272427u3(i14, aVar2);
            this.f358220b.m272423p3();
            return aVar2.m272417u(this.f358219a, aVar);
        } catch (Throwable th4) {
            this.f358220b.m272423p3();
            throw th4;
        }
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder(128);
        sb4.append("LoaderManager{");
        sb4.append(Integer.toHexString(System.identityHashCode(this)));
        sb4.append(" in ");
        Class<?> cls = this.f358219a.getClass();
        sb4.append(cls.getSimpleName());
        sb4.append("{");
        sb4.append(Integer.toHexString(System.identityHashCode(cls)));
        sb4.append("}}");
        return sb4.toString();
    }
}
