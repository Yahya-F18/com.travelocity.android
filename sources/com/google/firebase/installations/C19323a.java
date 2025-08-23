package com.google.firebase.installations;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.C19323a;
import com.google.firebase.installations.FirebaseInstallationsException;
import eo3.InterfaceC25365i;
import go3.InterfaceC30523b;
import hn3.C32519t;
import ho3.AbstractC32562k;
import ho3.C32553b;
import ho3.C32560i;
import ho3.C32561j;
import ho3.C32563l;
import ho3.C32565n;
import ho3.InterfaceC32558g;
import ho3.InterfaceC32564m;
import io3.InterfaceC35259a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import jo3.AbstractC37722d;
import jo3.C37720b;
import jo3.C37721c;
import ko3.AbstractC41033d;
import ko3.AbstractC41035f;
import ko3.C41032c;

/* compiled from: FirebaseInstallations.java */
/* renamed from: com.google.firebase.installations.a */
/* loaded from: classes10.dex */
public class C19323a implements InterfaceC32558g {

    /* renamed from: m */
    public static final Object f63845m = new Object();

    /* renamed from: n */
    public static final ThreadFactory f63846n = new a();

    /* renamed from: a */
    public final FirebaseApp f63847a;

    /* renamed from: b */
    public final C41032c f63848b;

    /* renamed from: c */
    public final C37721c f63849c;

    /* renamed from: d */
    public final C32565n f63850d;

    /* renamed from: e */
    public final C32519t<C37720b> f63851e;

    /* renamed from: f */
    public final C32563l f63852f;

    /* renamed from: g */
    public final Object f63853g;

    /* renamed from: h */
    public final ExecutorService f63854h;

    /* renamed from: i */
    public final Executor f63855i;

    /* renamed from: j */
    public String f63856j;

    /* renamed from: k */
    public Set<InterfaceC35259a> f63857k;

    /* renamed from: l */
    public final List<InterfaceC32564m> f63858l;

    /* compiled from: FirebaseInstallations.java */
    /* renamed from: com.google.firebase.installations.a$a */
    public class a implements ThreadFactory {

        /* renamed from: d */
        public final AtomicInteger f63859d = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f63859d.getAndIncrement())));
        }
    }

    /* compiled from: FirebaseInstallations.java */
    /* renamed from: com.google.firebase.installations.a$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f63860a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f63861b;

        static {
            int[] iArr = new int[AbstractC41035f.b.values().length];
            f63861b = iArr;
            try {
                iArr[AbstractC41035f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63861b[AbstractC41035f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63861b[AbstractC41035f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AbstractC41033d.b.values().length];
            f63860a = iArr2;
            try {
                iArr2[AbstractC41033d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63860a[AbstractC41033d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    public C19323a(final FirebaseApp firebaseApp, @NonNull InterfaceC30523b<InterfaceC25365i> interfaceC30523b, @NonNull ExecutorService executorService, @NonNull Executor executor) {
        this(executorService, executor, firebaseApp, new C41032c(firebaseApp.m53256k(), interfaceC30523b), new C37721c(firebaseApp), C32565n.m96415c(), new C32519t(new InterfaceC30523b() { // from class: ho3.c
            @Override // go3.InterfaceC30523b
            public final Object get() {
                return C19323a.m53319e(firebaseApp);
            }
        }), new C32563l());
    }

    /* renamed from: e */
    public static /* synthetic */ C37720b m53319e(FirebaseApp firebaseApp) {
        return new C37720b(firebaseApp);
    }

    @NonNull
    /* renamed from: p */
    public static C19323a m53320p() {
        return m53321q(FirebaseApp.m53247m());
    }

    @NonNull
    /* renamed from: q */
    public static C19323a m53321q(@NonNull FirebaseApp firebaseApp) {
        Preconditions.checkArgument(firebaseApp != null, "Null is not a valid value of FirebaseApp.");
        return (C19323a) firebaseApp.m53255j(InterfaceC32558g.class);
    }

    /* renamed from: A */
    public final synchronized void m53322A(String str) {
        this.f63856j = str;
    }

    /* renamed from: B */
    public final synchronized void m53323B(AbstractC37722d abstractC37722d, AbstractC37722d abstractC37722d2) {
        if (this.f63857k.size() != 0 && !TextUtils.equals(abstractC37722d.mo112884d(), abstractC37722d2.mo112884d())) {
            Iterator<InterfaceC35259a> it = this.f63857k.iterator();
            while (it.hasNext()) {
                it.next().m105479a(abstractC37722d2.mo112884d());
            }
        }
    }

    @Override // ho3.InterfaceC32558g
    @NonNull
    /* renamed from: a */
    public Task<AbstractC32562k> mo53324a(final boolean z14) {
        m53339v();
        Task<AbstractC32562k> taskM53325f = m53325f();
        this.f63854h.execute(new Runnable() { // from class: ho3.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f122373d.m53329j(z14);
            }
        });
        return taskM53325f;
    }

    /* renamed from: f */
    public final Task<AbstractC32562k> m53325f() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m53327h(new C32560i(this.f63850d, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    /* renamed from: g */
    public final Task<String> m53326g() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m53327h(new C32561j(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // ho3.InterfaceC32558g
    @NonNull
    public Task<String> getId() {
        m53339v();
        String strM53333n = m53333n();
        if (strM53333n != null) {
            return Tasks.forResult(strM53333n);
        }
        Task<String> taskM53326g = m53326g();
        this.f63854h.execute(new Runnable() { // from class: ho3.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f122372d.m53329j(false);
            }
        });
        return taskM53326g;
    }

    /* renamed from: h */
    public final void m53327h(InterfaceC32564m interfaceC32564m) {
        synchronized (this.f63853g) {
            this.f63858l.add(interfaceC32564m);
        }
    }

    /* renamed from: i */
    public final void m53328i(boolean z14) {
        AbstractC37722d abstractC37722dM53341x;
        AbstractC37722d abstractC37722dM53335r = m53335r();
        try {
            if (abstractC37722dM53335r.m112913i() || abstractC37722dM53335r.m112916l()) {
                abstractC37722dM53341x = m53341x(abstractC37722dM53335r);
            } else {
                if (!z14 && !this.f63850d.m96422f(abstractC37722dM53335r)) {
                    return;
                }
                abstractC37722dM53341x = m53330k(abstractC37722dM53335r);
            }
            m53338u(abstractC37722dM53341x);
            m53323B(abstractC37722dM53335r, abstractC37722dM53341x);
            if (abstractC37722dM53341x.m112915k()) {
                m53322A(abstractC37722dM53341x.mo112884d());
            }
            if (abstractC37722dM53341x.m112913i()) {
                m53342y(new FirebaseInstallationsException(FirebaseInstallationsException.EnumC19321a.BAD_CONFIG));
            } else if (abstractC37722dM53341x.m112914j()) {
                m53342y(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                m53343z(abstractC37722dM53341x);
            }
        } catch (FirebaseInstallationsException e14) {
            m53342y(e14);
        }
    }

    /* renamed from: j */
    public final void m53329j(final boolean z14) {
        AbstractC37722d abstractC37722dM53336s = m53336s();
        if (z14) {
            abstractC37722dM53336s = abstractC37722dM53336s.m112919p();
        }
        m53343z(abstractC37722dM53336s);
        this.f63855i.execute(new Runnable() { // from class: ho3.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f122375d.m53328i(z14);
            }
        });
    }

    /* renamed from: k */
    public final AbstractC37722d m53330k(@NonNull AbstractC37722d abstractC37722d) throws FirebaseInstallationsException {
        AbstractC41035f abstractC41035fM122931e = this.f63848b.m122931e(m53331l(), abstractC37722d.mo112884d(), m53337t(), abstractC37722d.mo112886f());
        int i14 = b.f63861b[abstractC41035fM122931e.mo122913b().ordinal()];
        if (i14 == 1) {
            return abstractC37722d.m112918o(abstractC41035fM122931e.mo122914c(), abstractC41035fM122931e.mo122915d(), this.f63850d.m96420b());
        }
        if (i14 == 2) {
            return abstractC37722d.m112920q("BAD CONFIG");
        }
        if (i14 != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.EnumC19321a.UNAVAILABLE);
        }
        m53322A(null);
        return abstractC37722d.m112921r();
    }

    /* renamed from: l */
    public String m53331l() {
        return this.f63847a.m53258o().m53350b();
    }

    /* renamed from: m */
    public String m53332m() {
        return this.f63847a.m53258o().m53351c();
    }

    /* renamed from: n */
    public final synchronized String m53333n() {
        return this.f63856j;
    }

    /* renamed from: o */
    public final C37720b m53334o() {
        return this.f63851e.get();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: r */
    public final AbstractC37722d m53335r() {
        AbstractC37722d abstractC37722dM112910d;
        synchronized (f63845m) {
            try {
                C32553b c32553bM96407a = C32553b.m96407a(this.f63847a.m53256k(), "generatefid.lock");
                try {
                    abstractC37722dM112910d = this.f63849c.m112910d();
                    if (c32553bM96407a != null) {
                        c32553bM96407a.m96408b();
                    }
                } catch (Throwable th4) {
                    if (c32553bM96407a != null) {
                        c32553bM96407a.m96408b();
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return abstractC37722dM112910d;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: s */
    public final AbstractC37722d m53336s() {
        AbstractC37722d abstractC37722dM112910d;
        synchronized (f63845m) {
            try {
                C32553b c32553bM96407a = C32553b.m96407a(this.f63847a.m53256k(), "generatefid.lock");
                try {
                    abstractC37722dM112910d = this.f63849c.m112910d();
                    if (abstractC37722dM112910d.m112914j()) {
                        abstractC37722dM112910d = this.f63849c.m112908b(abstractC37722dM112910d.m112923t(m53340w(abstractC37722dM112910d)));
                    }
                    if (c32553bM96407a != null) {
                        c32553bM96407a.m96408b();
                    }
                } catch (Throwable th4) {
                    if (c32553bM96407a != null) {
                        c32553bM96407a.m96408b();
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return abstractC37722dM112910d;
    }

    /* renamed from: t */
    public String m53337t() {
        return this.f63847a.m53258o().m53353e();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: u */
    public final void m53338u(AbstractC37722d abstractC37722d) {
        synchronized (f63845m) {
            try {
                C32553b c32553bM96407a = C32553b.m96407a(this.f63847a.m53256k(), "generatefid.lock");
                try {
                    this.f63849c.m112908b(abstractC37722d);
                    if (c32553bM96407a != null) {
                        c32553bM96407a.m96408b();
                    }
                } catch (Throwable th4) {
                    if (c32553bM96407a != null) {
                        c32553bM96407a.m96408b();
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* renamed from: v */
    public final void m53339v() {
        Preconditions.checkNotEmpty(m53332m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(m53337t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(m53331l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(C32565n.m96418h(m53332m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(C32565n.m96417g(m53331l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* renamed from: w */
    public final String m53340w(AbstractC37722d abstractC37722d) {
        if ((!this.f63847a.m53257n().equals("CHIME_ANDROID_SDK") && !this.f63847a.m53262v()) || !abstractC37722d.m112917m()) {
            return this.f63852f.m96414a();
        }
        String strM112903f = m53334o().m112903f();
        return TextUtils.isEmpty(strM112903f) ? this.f63852f.m96414a() : strM112903f;
    }

    /* renamed from: x */
    public final AbstractC37722d m53341x(AbstractC37722d abstractC37722d) throws FirebaseInstallationsException {
        AbstractC41033d abstractC41033dM122930d = this.f63848b.m122930d(m53331l(), abstractC37722d.mo112884d(), m53337t(), m53332m(), (abstractC37722d.mo112884d() == null || abstractC37722d.mo112884d().length() != 11) ? null : m53334o().m112906i());
        int i14 = b.f63860a[abstractC41033dM122930d.mo122905e().ordinal()];
        if (i14 == 1) {
            return abstractC37722d.m112922s(abstractC41033dM122930d.mo122903c(), abstractC41033dM122930d.mo122904d(), this.f63850d.m96420b(), abstractC41033dM122930d.mo122902b().mo122914c(), abstractC41033dM122930d.mo122902b().mo122915d());
        }
        if (i14 == 2) {
            return abstractC37722d.m112920q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.EnumC19321a.UNAVAILABLE);
    }

    /* renamed from: y */
    public final void m53342y(Exception exc) {
        synchronized (this.f63853g) {
            try {
                Iterator<InterfaceC32564m> it = this.f63858l.iterator();
                while (it.hasNext()) {
                    if (it.next().mo96409a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: z */
    public final void m53343z(AbstractC37722d abstractC37722d) {
        synchronized (this.f63853g) {
            try {
                Iterator<InterfaceC32564m> it = this.f63858l.iterator();
                while (it.hasNext()) {
                    if (it.next().mo96410b(abstractC37722d)) {
                        it.remove();
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    public C19323a(ExecutorService executorService, Executor executor, FirebaseApp firebaseApp, C41032c c41032c, C37721c c37721c, C32565n c32565n, C32519t<C37720b> c32519t, C32563l c32563l) {
        this.f63853g = new Object();
        this.f63857k = new HashSet();
        this.f63858l = new ArrayList();
        this.f63847a = firebaseApp;
        this.f63848b = c41032c;
        this.f63849c = c37721c;
        this.f63850d = c32565n;
        this.f63851e = c32519t;
        this.f63852f = c32563l;
        this.f63854h = executorService;
        this.f63855i = executor;
    }
}
