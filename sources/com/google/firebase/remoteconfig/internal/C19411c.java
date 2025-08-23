package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.C19411c;
import com.google.firebase.remoteconfig.internal.C19413e;
import en3.InterfaceC25292a;
import fp3.C27816e;
import go3.InterfaceC30523b;
import ho3.AbstractC32562k;
import ho3.InterfaceC32558g;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: ConfigFetchHandler.java */
/* renamed from: com.google.firebase.remoteconfig.internal.c */
/* loaded from: classes10.dex */
public class C19411c {

    /* renamed from: j */
    public static final long f64153j = TimeUnit.HOURS.toSeconds(12);

    /* renamed from: k */
    public static final int[] f64154k = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: a */
    public final InterfaceC32558g f64155a;

    /* renamed from: b */
    public final InterfaceC30523b<InterfaceC25292a> f64156b;

    /* renamed from: c */
    public final Executor f64157c;

    /* renamed from: d */
    public final Clock f64158d;

    /* renamed from: e */
    public final Random f64159e;

    /* renamed from: f */
    public final C27816e f64160f;

    /* renamed from: g */
    public final ConfigFetchHttpClient f64161g;

    /* renamed from: h */
    public final C19413e f64162h;

    /* renamed from: i */
    public final Map<String, String> f64163i;

    /* compiled from: ConfigFetchHandler.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.c$a */
    public static class a {

        /* renamed from: a */
        public final Date f64164a;

        /* renamed from: b */
        public final int f64165b;

        /* renamed from: c */
        public final C19410b f64166c;

        /* renamed from: d */
        public final String f64167d;

        public a(Date date, int i14, C19410b c19410b, String str) {
            this.f64164a = date;
            this.f64165b = i14;
            this.f64166c = c19410b;
            this.f64167d = str;
        }

        /* renamed from: a */
        public static a m53793a(Date date, C19410b c19410b) {
            return new a(date, 1, c19410b, null);
        }

        /* renamed from: b */
        public static a m53794b(C19410b c19410b, String str) {
            return new a(c19410b.m53758h(), 0, c19410b, str);
        }

        /* renamed from: c */
        public static a m53795c(Date date) {
            return new a(date, 2, null, null);
        }

        /* renamed from: d */
        public C19410b m53796d() {
            return this.f64166c;
        }

        /* renamed from: e */
        public String m53797e() {
            return this.f64167d;
        }

        /* renamed from: f */
        public int m53798f() {
            return this.f64165b;
        }
    }

    /* compiled from: ConfigFetchHandler.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.c$b */
    public enum b {
        BASE("BASE"),
        REALTIME("REALTIME");


        /* renamed from: d */
        public final String f64171d;

        b(String str) {
            this.f64171d = str;
        }

        /* renamed from: b */
        public String m53800b() {
            return this.f64171d;
        }
    }

    public C19411c(InterfaceC32558g interfaceC32558g, InterfaceC30523b<InterfaceC25292a> interfaceC30523b, Executor executor, Clock clock, Random random, C27816e c27816e, ConfigFetchHttpClient configFetchHttpClient, C19413e c19413e, Map<String, String> map) {
        this.f64155a = interfaceC32558g;
        this.f64156b = interfaceC30523b;
        this.f64157c = executor;
        this.f64158d = clock;
        this.f64159e = random;
        this.f64160f = c27816e;
        this.f64161g = configFetchHttpClient;
        this.f64162h = c19413e;
        this.f64163i = map;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m53769a(C19411c c19411c, Task task, Task task2, Date date, Map map, Task task3) {
        c19411c.getClass();
        return !task.isSuccessful() ? Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task.getException())) : !task2.isSuccessful() ? Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task2.getException())) : c19411c.m53780l((String) task.getResult(), ((AbstractC32562k) task2.getResult()).mo96400b(), date, map);
    }

    /* renamed from: c */
    public static /* synthetic */ Task m53771c(C19411c c19411c, Date date, Task task) {
        c19411c.m53792x(task, date);
        return task;
    }

    /* renamed from: f */
    public final boolean m53774f(long j14, Date date) {
        Date dateM53836f = this.f64162h.m53836f();
        if (dateM53836f.equals(C19413e.f64192f)) {
            return false;
        }
        return date.before(new Date(dateM53836f.getTime() + TimeUnit.SECONDS.toMillis(j14)));
    }

    /* renamed from: g */
    public final FirebaseRemoteConfigServerException m53775g(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) throws FirebaseRemoteConfigClientException {
        String str;
        int iM53725a = firebaseRemoteConfigServerException.m53725a();
        if (iM53725a == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iM53725a == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iM53725a == 429) {
                throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iM53725a != 500) {
                switch (iM53725a) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.m53725a(), "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    /* renamed from: h */
    public final String m53776h(long j14) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j14)));
    }

    /* renamed from: i */
    public Task<a> m53777i() {
        return m53778j(this.f64162h.m53838h());
    }

    /* renamed from: j */
    public Task<a> m53778j(final long j14) {
        final HashMap map = new HashMap(this.f64163i);
        map.put("X-Firebase-RC-Fetch-Type", b.BASE.m53800b() + AgentHeaderCreator.AGENT_DIVIDER + 1);
        return this.f64160f.m82916e().continueWithTask(this.f64157c, new Continuation() { // from class: fp3.f
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f102983a.m53781m(task, j14, map);
            }
        });
    }

    /* renamed from: k */
    public final a m53779k(String str, String str2, Date date, Map<String, String> map) throws FirebaseRemoteConfigException {
        Date date2;
        try {
            date2 = date;
            try {
                a aVarFetch = this.f64161g.fetch(this.f64161g.m53732d(), str, str2, m53787s(), this.f64162h.m53835e(), map, m53784p(), date2, this.f64162h.m53832b());
                if (aVarFetch.m53796d() != null) {
                    this.f64162h.m53844n(aVarFetch.m53796d().m53761k());
                }
                if (aVarFetch.m53797e() != null) {
                    this.f64162h.m53843m(aVarFetch.m53797e());
                }
                this.f64162h.m53840j();
                return aVarFetch;
            } catch (FirebaseRemoteConfigServerException e14) {
                e = e14;
                FirebaseRemoteConfigServerException firebaseRemoteConfigServerException = e;
                C19413e.a aVarM53790v = m53790v(firebaseRemoteConfigServerException.m53725a(), date2);
                if (m53789u(aVarM53790v, firebaseRemoteConfigServerException.m53725a())) {
                    throw new FirebaseRemoteConfigFetchThrottledException(aVarM53790v.m53849a().getTime());
                }
                throw m53775g(firebaseRemoteConfigServerException);
            }
        } catch (FirebaseRemoteConfigServerException e15) {
            e = e15;
            date2 = date;
        }
    }

    /* renamed from: l */
    public final Task<a> m53780l(String str, String str2, Date date, Map<String, String> map) {
        try {
            final a aVarM53779k = m53779k(str, str2, date, map);
            return aVarM53779k.m53798f() != 0 ? Tasks.forResult(aVarM53779k) : this.f64160f.m82919i(aVarM53779k.m53796d()).onSuccessTask(this.f64157c, new SuccessContinuation() { // from class: fp3.j
                @Override // com.google.android.gms.tasks.SuccessContinuation
                public final Task then(Object obj) {
                    return Tasks.forResult(aVarM53779k);
                }
            });
        } catch (FirebaseRemoteConfigException e14) {
            return Tasks.forException(e14);
        }
    }

    /* renamed from: m */
    public final Task<a> m53781m(Task<C19410b> task, long j14, final Map<String, String> map) {
        final C19411c c19411c;
        Task taskContinueWithTask;
        final Date date = new Date(this.f64158d.currentTimeMillis());
        if (task.isSuccessful() && m53774f(j14, date)) {
            return Tasks.forResult(a.m53795c(date));
        }
        Date dateM53783o = m53783o(date);
        if (dateM53783o != null) {
            taskContinueWithTask = Tasks.forException(new FirebaseRemoteConfigFetchThrottledException(m53776h(dateM53783o.getTime() - date.getTime()), dateM53783o.getTime()));
            c19411c = this;
        } else {
            final Task<String> id4 = this.f64155a.getId();
            final Task<AbstractC32562k> taskMo53324a = this.f64155a.mo53324a(false);
            c19411c = this;
            taskContinueWithTask = Tasks.whenAllComplete((Task<?>[]) new Task[]{id4, taskMo53324a}).continueWithTask(this.f64157c, new Continuation() { // from class: fp3.g
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task2) {
                    return C19411c.m53769a(this.f102986a, id4, taskMo53324a, date, map, task2);
                }
            });
        }
        return taskContinueWithTask.continueWithTask(c19411c.f64157c, new Continuation() { // from class: fp3.h
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                return C19411c.m53771c(this.f102991a, date, task2);
            }
        });
    }

    /* renamed from: n */
    public Task<a> m53782n(b bVar, int i14) {
        final HashMap map = new HashMap(this.f64163i);
        map.put("X-Firebase-RC-Fetch-Type", bVar.m53800b() + AgentHeaderCreator.AGENT_DIVIDER + i14);
        return this.f64160f.m82916e().continueWithTask(this.f64157c, new Continuation() { // from class: fp3.i
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f102993a.m53781m(task, 0L, map);
            }
        });
    }

    /* renamed from: o */
    public final Date m53783o(Date date) {
        Date dateM53849a = this.f64162h.m53831a().m53849a();
        if (date.before(dateM53849a)) {
            return dateM53849a;
        }
        return null;
    }

    /* renamed from: p */
    public final Long m53784p() {
        InterfaceC25292a interfaceC25292a = this.f64156b.get();
        if (interfaceC25292a == null) {
            return null;
        }
        return (Long) interfaceC25292a.mo75065g(true).get("_fot");
    }

    /* renamed from: q */
    public final long m53785q(int i14) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = f64154k;
        return (timeUnit.toMillis(iArr[Math.min(i14, iArr.length) - 1]) / 2) + this.f64159e.nextInt((int) r0);
    }

    /* renamed from: r */
    public long m53786r() {
        return this.f64162h.m53837g();
    }

    /* renamed from: s */
    public final Map<String, String> m53787s() {
        HashMap map = new HashMap();
        InterfaceC25292a interfaceC25292a = this.f64156b.get();
        if (interfaceC25292a != null) {
            for (Map.Entry<String, Object> entry : interfaceC25292a.mo75065g(false).entrySet()) {
                map.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    /* renamed from: t */
    public final boolean m53788t(int i14) {
        return i14 == 429 || i14 == 502 || i14 == 503 || i14 == 504;
    }

    /* renamed from: u */
    public final boolean m53789u(C19413e.a aVar, int i14) {
        return aVar.m53850b() > 1 || i14 == 429;
    }

    /* renamed from: v */
    public final C19413e.a m53790v(int i14, Date date) {
        if (m53788t(i14)) {
            m53791w(date);
        }
        return this.f64162h.m53831a();
    }

    /* renamed from: w */
    public final void m53791w(Date date) {
        int iM53850b = this.f64162h.m53831a().m53850b() + 1;
        this.f64162h.m53842l(iM53850b, new Date(date.getTime() + m53785q(iM53850b)));
    }

    /* renamed from: x */
    public final void m53792x(Task<a> task, Date date) {
        if (task.isSuccessful()) {
            this.f64162h.m53847q(date);
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            return;
        }
        if (exception instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.f64162h.m53848r();
        } else {
            this.f64162h.m53846p();
        }
    }
}
