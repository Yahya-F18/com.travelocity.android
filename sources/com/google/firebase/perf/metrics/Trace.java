package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import ap3.C5067k;
import bp3.C6838a;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import qo3.AbstractC62836b;
import qo3.C62835a;
import ro3.C65782a;
import uo3.C76121a;
import vo3.C78153i;
import wo3.AbstractC80125e;
import yo3.InterfaceC85863a;

/* loaded from: classes10.dex */
public class Trace extends AbstractC62836b implements Parcelable, InterfaceC85863a {

    /* renamed from: d */
    public final WeakReference<InterfaceC85863a> f64093d;

    /* renamed from: e */
    public final Trace f64094e;

    /* renamed from: f */
    public final GaugeManager f64095f;

    /* renamed from: g */
    public final String f64096g;

    /* renamed from: h */
    public final Map<String, Counter> f64097h;

    /* renamed from: i */
    public final Map<String, String> f64098i;

    /* renamed from: j */
    public final List<PerfSession> f64099j;

    /* renamed from: k */
    public final List<Trace> f64100k;

    /* renamed from: l */
    public final C5067k f64101l;

    /* renamed from: m */
    public final C6838a f64102m;

    /* renamed from: n */
    public Timer f64103n;

    /* renamed from: o */
    public Timer f64104o;

    /* renamed from: p */
    public static final C76121a f64090p = C76121a.m238306e();

    /* renamed from: q */
    public static final Map<String, Trace> f64091q = new ConcurrentHashMap();

    @Keep
    public static final Parcelable.Creator<Trace> CREATOR = new C19402a();

    /* renamed from: r */
    public static final Parcelable.Creator<Trace> f64092r = new C19403b();

    /* renamed from: com.google.firebase.perf.metrics.Trace$a */
    public class C19402a implements Parcelable.Creator<Trace> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(@NonNull Parcel parcel) {
            return new Trace(parcel, false, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i14) {
            return new Trace[i14];
        }
    }

    /* renamed from: com.google.firebase.perf.metrics.Trace$b */
    public class C19403b implements Parcelable.Creator<Trace> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, true, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i14) {
            return new Trace[i14];
        }
    }

    public /* synthetic */ Trace(Parcel parcel, boolean z14, C19402a c19402a) {
        this(parcel, z14);
    }

    @NonNull
    /* renamed from: c */
    public static Trace m53667c(@NonNull String str) {
        return new Trace(str);
    }

    @Override // yo3.InterfaceC85863a
    /* renamed from: a */
    public void mo53668a(PerfSession perfSession) {
        if (perfSession == null) {
            f64090p.m238315j("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (!m53676j() || m53678n()) {
                return;
            }
            this.f64099j.add(perfSession);
        }
    }

    /* renamed from: b */
    public final void m53669b(@NonNull String str, @NonNull String str2) {
        if (m53678n()) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.f64096g));
        }
        if (!this.f64098i.containsKey(str) && this.f64098i.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        AbstractC80125e.m253137d(str, str2);
    }

    @NonNull
    /* renamed from: d */
    public Map<String, Counter> m53670d() {
        return this.f64097h;
    }

    @Override // android.os.Parcelable
    @Keep
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public Timer m53671e() {
        return this.f64104o;
    }

    @NonNull
    /* renamed from: f */
    public String m53672f() {
        return this.f64096g;
    }

    public void finalize() throws Throwable {
        try {
            if (m53677k()) {
                f64090p.m238316k("Trace '%s' is started but not stopped when it is destructed!", this.f64096g);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    /* renamed from: g */
    public List<PerfSession> m53673g() {
        List<PerfSession> listUnmodifiableList;
        synchronized (this.f64099j) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.f64099j) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return listUnmodifiableList;
    }

    @Keep
    public String getAttribute(@NonNull String str) {
        return this.f64098i.get(str);
    }

    @NonNull
    @Keep
    public Map<String, String> getAttributes() {
        return new HashMap(this.f64098i);
    }

    @Keep
    public long getLongMetric(@NonNull String str) {
        Counter counter = str != null ? this.f64097h.get(str.trim()) : null;
        if (counter == null) {
            return 0L;
        }
        return counter.m53661a();
    }

    /* renamed from: h */
    public Timer m53674h() {
        return this.f64103n;
    }

    @NonNull
    /* renamed from: i */
    public List<Trace> m53675i() {
        return this.f64100k;
    }

    @Keep
    public void incrementMetric(@NonNull String str, long j14) {
        String strM253138e = AbstractC80125e.m253138e(str);
        if (strM253138e != null) {
            f64090p.m238310d("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strM253138e);
            return;
        }
        if (!m53676j()) {
            f64090p.m238316k("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.f64096g);
        } else {
            if (m53678n()) {
                f64090p.m238316k("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.f64096g);
                return;
            }
            Counter counterM53679o = m53679o(str.trim());
            counterM53679o.m53663c(j14);
            f64090p.m238308b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(counterM53679o.m53661a()), this.f64096g);
        }
    }

    /* renamed from: j */
    public boolean m53676j() {
        return this.f64103n != null;
    }

    /* renamed from: k */
    public boolean m53677k() {
        return m53676j() && !m53678n();
    }

    /* renamed from: n */
    public boolean m53678n() {
        return this.f64104o != null;
    }

    @NonNull
    /* renamed from: o */
    public final Counter m53679o(@NonNull String str) {
        Counter counter = this.f64097h.get(str);
        if (counter != null) {
            return counter;
        }
        Counter counter2 = new Counter(str);
        this.f64097h.put(str, counter2);
        return counter2;
    }

    /* renamed from: p */
    public final void m53680p(Timer timer) {
        if (this.f64100k.isEmpty()) {
            return;
        }
        Trace trace = this.f64100k.get(this.f64100k.size() - 1);
        if (trace.f64104o == null) {
            trace.f64104o = timer;
        }
    }

    @Keep
    public void putAttribute(@NonNull String str, @NonNull String str2) {
        boolean z14;
        try {
            str = str.trim();
            str2 = str2.trim();
            m53669b(str, str2);
            f64090p.m238308b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.f64096g);
            z14 = true;
        } catch (Exception e14) {
            f64090p.m238310d("Can not set attribute '%s' with value '%s' (%s)", str, str2, e14.getMessage());
            z14 = false;
        }
        if (z14) {
            this.f64098i.put(str, str2);
        }
    }

    @Keep
    public void putMetric(@NonNull String str, long j14) {
        String strM253138e = AbstractC80125e.m253138e(str);
        if (strM253138e != null) {
            f64090p.m238310d("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strM253138e);
            return;
        }
        if (!m53676j()) {
            f64090p.m238316k("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.f64096g);
        } else if (m53678n()) {
            f64090p.m238316k("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.f64096g);
        } else {
            m53679o(str.trim()).m53664d(j14);
            f64090p.m238308b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j14), this.f64096g);
        }
    }

    @Keep
    public void removeAttribute(@NonNull String str) {
        if (m53678n()) {
            f64090p.m238309c("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.f64098i.remove(str);
        }
    }

    @Keep
    public void start() {
        if (!C65782a.m206465g().m206476K()) {
            f64090p.m238307a("Trace feature is disabled.");
            return;
        }
        String strM253139f = AbstractC80125e.m253139f(this.f64096g);
        if (strM253139f != null) {
            f64090p.m238310d("Cannot start trace '%s'. Trace name is invalid.(%s)", this.f64096g, strM253139f);
            return;
        }
        if (this.f64103n != null) {
            f64090p.m238310d("Trace '%s' has already started, should not start again!", this.f64096g);
            return;
        }
        this.f64103n = this.f64102m.m29472a();
        registerForAppState();
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f64093d);
        mo53668a(perfSession);
        if (perfSession.m53702e()) {
            this.f64095f.collectGaugeMetricOnce(perfSession.m53701d());
        }
    }

    @Keep
    public void stop() {
        if (!m53676j()) {
            f64090p.m238310d("Trace '%s' has not been started so unable to stop!", this.f64096g);
            return;
        }
        if (m53678n()) {
            f64090p.m238310d("Trace '%s' has already stopped, should not stop again!", this.f64096g);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.f64093d);
        unregisterForAppState();
        Timer timerM29472a = this.f64102m.m29472a();
        this.f64104o = timerM29472a;
        if (this.f64094e == null) {
            m53680p(timerM29472a);
            if (this.f64096g.isEmpty()) {
                f64090p.m238309c("Trace name is empty, no log is sent to server");
                return;
            }
            this.f64101l.m23988x(new C78153i(this).m245526a(), getAppState());
            if (SessionManager.getInstance().perfSession().m53702e()) {
                this.f64095f.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().m53701d());
            }
        }
    }

    @Override // android.os.Parcelable
    @Keep
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeParcelable(this.f64094e, 0);
        parcel.writeString(this.f64096g);
        parcel.writeList(this.f64100k);
        parcel.writeMap(this.f64097h);
        parcel.writeParcelable(this.f64103n, 0);
        parcel.writeParcelable(this.f64104o, 0);
        synchronized (this.f64099j) {
            parcel.writeList(this.f64099j);
        }
    }

    public Trace(@NonNull String str) {
        this(str, C5067k.m23968k(), new C6838a(), C62835a.m195689b(), GaugeManager.getInstance());
    }

    public Trace(@NonNull String str, @NonNull C5067k c5067k, @NonNull C6838a c6838a, @NonNull C62835a c62835a) {
        this(str, c5067k, c6838a, c62835a, GaugeManager.getInstance());
    }

    public Trace(@NonNull String str, @NonNull C5067k c5067k, @NonNull C6838a c6838a, @NonNull C62835a c62835a, @NonNull GaugeManager gaugeManager) {
        super(c62835a);
        this.f64093d = new WeakReference<>(this);
        this.f64094e = null;
        this.f64096g = str.trim();
        this.f64100k = new ArrayList();
        this.f64097h = new ConcurrentHashMap();
        this.f64098i = new ConcurrentHashMap();
        this.f64102m = c6838a;
        this.f64101l = c5067k;
        this.f64099j = Collections.synchronizedList(new ArrayList());
        this.f64095f = gaugeManager;
    }

    public Trace(@NonNull Parcel parcel, boolean z14) {
        super(z14 ? null : C62835a.m195689b());
        this.f64093d = new WeakReference<>(this);
        this.f64094e = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.f64096g = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.f64100k = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f64097h = concurrentHashMap;
        this.f64098i = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, Counter.class.getClassLoader());
        this.f64103n = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        this.f64104o = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        List<PerfSession> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.f64099j = listSynchronizedList;
        parcel.readList(listSynchronizedList, PerfSession.class.getClassLoader());
        if (z14) {
            this.f64101l = null;
            this.f64102m = null;
            this.f64095f = null;
        } else {
            this.f64101l = C5067k.m23968k();
            this.f64102m = new C6838a();
            this.f64095f = GaugeManager.getInstance();
        }
    }
}
