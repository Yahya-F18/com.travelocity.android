package io.branch.referral;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import io.branch.referral.AbstractC35125d0;
import io.branch.referral.C35122c;
import io.branch.referral.C35134i;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ServerRequestQueue.java */
/* renamed from: io.branch.referral.i0 */
/* loaded from: classes11.dex */
public class C35135i0 {

    /* renamed from: g */
    public static C35135i0 f133798g;

    /* renamed from: h */
    public static final Object f133799h = new Object();

    /* renamed from: a */
    public SharedPreferences f133800a;

    /* renamed from: b */
    public SharedPreferences.Editor f133801b;

    /* renamed from: c */
    public final List<AbstractC35125d0> f133802c;

    /* renamed from: d */
    public final Semaphore f133803d = new Semaphore(1);

    /* renamed from: e */
    public int f133804e = 0;

    /* renamed from: f */
    public final ConcurrentHashMap<String, String> f133805f = new ConcurrentHashMap<>();

    /* compiled from: ServerRequestQueue.java */
    /* renamed from: io.branch.referral.i0$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ CountDownLatch f133806d;

        /* renamed from: e */
        public final /* synthetic */ int f133807e;

        /* renamed from: f */
        public final /* synthetic */ b f133808f;

        public a(CountDownLatch countDownLatch, int i14, b bVar) {
            this.f133806d = countDownLatch;
            this.f133807e = i14;
            this.f133808f = bVar;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            C35135i0.this.m105087c(this.f133806d, this.f133807e, this.f133808f);
        }
    }

    /* compiled from: ServerRequestQueue.java */
    /* renamed from: io.branch.referral.i0$b */
    public class b extends AbstractAsyncTaskC35126e<Void, Void, C35141l0> {

        /* renamed from: a */
        public AbstractC35125d0 f133810a;

        /* renamed from: b */
        public final CountDownLatch f133811b;

        /* compiled from: ServerRequestQueue.java */
        /* renamed from: io.branch.referral.i0$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C35135i0.this.m105106w("onPostExecuteInner");
            }
        }

        public b(AbstractC35125d0 abstractC35125d0, CountDownLatch countDownLatch) {
            this.f133810a = abstractC35125d0;
            this.f133811b = countDownLatch;
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C35141l0 doInBackground(Void... voidArr) throws JSONException {
            C35141l0 c35141l0M105170f;
            this.f133810a.m105000d();
            if (C35122c.m104877S().m104924a0().m105194c() && !this.f133810a.mo105017y()) {
                return new C35141l0(this.f133810a.m105007m(), -117, "", "");
            }
            String strM104850n = C35122c.m104877S().f133697c.m104850n();
            if (this.f133810a.mo105010q()) {
                c35141l0M105170f = C35122c.m104877S().m104914M().m105169e(this.f133810a.m105008n(), this.f133810a.m105004j(), this.f133810a.m105007m(), strM104850n);
            } else {
                C35134i.m105076l("Beginning rest post for " + this.f133810a);
                c35141l0M105170f = C35122c.m104877S().m104914M().m105170f(this.f133810a.m105006l(C35135i0.this.f133805f), this.f133810a.m105008n(), this.f133810a.m105007m(), strM104850n);
            }
            CountDownLatch countDownLatch = this.f133811b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            return c35141l0M105170f;
        }

        @Override // android.os.AsyncTask
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(C35141l0 c35141l0) throws JSONException {
            super.onPostExecute(c35141l0);
            m105112d(c35141l0);
        }

        /* renamed from: d */
        public void m105112d(C35141l0 c35141l0) throws JSONException {
            C35134i.m105076l("onPostExecuteInner " + this + " " + c35141l0);
            CountDownLatch countDownLatch = this.f133811b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            if (c35141l0 == null) {
                this.f133810a.mo67667o(-116, "Null response.");
                return;
            }
            int iM105125d = c35141l0.m105125d();
            if (iM105125d == 200) {
                m105114f(c35141l0);
            } else {
                m105113e(c35141l0, iM105125d);
            }
            C35135i0.this.f133804e = 0;
            new Handler(Looper.getMainLooper()).post(new a());
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void m105113e(io.branch.referral.C35141l0 r5, int r6) {
            /*
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "onRequestFailed "
                r0.append(r1)
                java.lang.String r1 = r5.m105123b()
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                io.branch.referral.C35134i.m105076l(r0)
                io.branch.referral.d0 r0 = r4.f133810a
                boolean r0 = r0 instanceof io.branch.referral.AbstractC35131g0
                if (r0 == 0) goto L39
                io.branch.referral.c r0 = io.branch.referral.C35122c.m104877S()
                io.branch.referral.b0 r0 = r0.f133697c
                java.lang.String r0 = r0.m104819S()
                java.lang.String r1 = "bnc_no_value"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L39
                io.branch.referral.c r0 = io.branch.referral.C35122c.m104877S()
                io.branch.referral.c$j r1 = io.branch.referral.C35122c.j.UNINITIALISED
                r0.m104954x0(r1)
            L39:
                r0 = 400(0x190, float:5.6E-43)
                if (r6 == r0) goto L41
                r1 = 409(0x199, float:5.73E-43)
                if (r6 != r1) goto L4d
            L41:
                io.branch.referral.d0 r1 = r4.f133810a
                boolean r2 = r1 instanceof io.branch.referral.C35127e0
                if (r2 == 0) goto L4d
                io.branch.referral.e0 r1 = (io.branch.referral.C35127e0) r1
                r1.m105025T()
                goto L73
            L4d:
                io.branch.referral.i0 r1 = io.branch.referral.C35135i0.this
                r2 = 0
                r1.f133804e = r2
                io.branch.referral.d0 r1 = r4.f133810a
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = r5.m105122a()
                r2.append(r3)
                java.lang.String r3 = " "
                r2.append(r3)
                java.lang.String r5 = r5.m105123b()
                r2.append(r5)
                java.lang.String r5 = r2.toString()
                r1.mo67667o(r6, r5)
            L73:
                if (r0 > r6) goto L79
                r5 = 451(0x1c3, float:6.32E-43)
                if (r6 <= r5) goto L9d
            L79:
                r5 = -117(0xffffffffffffff8b, float:NaN)
                if (r6 != r5) goto L7e
                goto L9d
            L7e:
                io.branch.referral.d0 r5 = r4.f133810a
                boolean r5 = r5.mo104987G()
                if (r5 == 0) goto L9d
                io.branch.referral.d0 r5 = r4.f133810a
                int r5 = r5.f133745h
                io.branch.referral.c r6 = io.branch.referral.C35122c.m104877S()
                io.branch.referral.b0 r6 = r6.f133697c
                int r6 = r6.m104801G()
                if (r5 < r6) goto L97
                goto L9d
            L97:
                io.branch.referral.d0 r5 = r4.f133810a
                r5.mo104999c()
                goto La8
            L9d:
                io.branch.referral.c r5 = io.branch.referral.C35122c.m104877S()
                io.branch.referral.i0 r5 = r5.f133702h
                io.branch.referral.d0 r6 = r4.f133810a
                r5.m105107x(r6)
            La8:
                io.branch.referral.d0 r4 = r4.f133810a
                int r5 = r4.f133745h
                int r5 = r5 + 1
                r4.f133745h = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.branch.referral.C35135i0.b.m105113e(io.branch.referral.l0, int):void");
        }

        /* renamed from: f */
        public final void m105114f(C35141l0 c35141l0) throws JSONException {
            boolean z14;
            C35134i.m105076l("onRequestSuccess " + c35141l0);
            JSONObject jSONObjectM105124c = c35141l0.m105124c();
            if (jSONObjectM105124c == null) {
                this.f133810a.mo67667o(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, "Null response json.");
            }
            AbstractC35125d0 abstractC35125d0 = this.f133810a;
            if ((abstractC35125d0 instanceof C35127e0) && jSONObjectM105124c != null) {
                try {
                    C35122c.m104877S().f133703i.put(((C35127e0) abstractC35125d0).m105023R(), jSONObjectM105124c.getString("url"));
                } catch (JSONException e14) {
                    C35134i.m105077m("Caught JSONException " + e14.getMessage());
                }
            }
            if (this.f133810a instanceof AbstractC35131g0) {
                if (!C35122c.m104877S().m104935l0() && jSONObjectM105124c != null) {
                    try {
                        EnumC35159v enumC35159v = EnumC35159v.SessionID;
                        boolean z15 = true;
                        if (jSONObjectM105124c.has(enumC35159v.m105251b())) {
                            C35122c.m104877S().f133697c.m104806I0(jSONObjectM105124c.getString(enumC35159v.m105251b()));
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        EnumC35159v enumC35159v2 = EnumC35159v.RandomizedBundleToken;
                        if (jSONObjectM105124c.has(enumC35159v2.m105251b())) {
                            String string = jSONObjectM105124c.getString(enumC35159v2.m105251b());
                            if (!C35122c.m104877S().f133697c.m104805I().equals(string)) {
                                C35122c.m104877S().f133703i.clear();
                                C35122c.m104877S().f133697c.m104796D0(string);
                                z14 = true;
                            }
                        }
                        EnumC35159v enumC35159v3 = EnumC35159v.RandomizedDeviceToken;
                        if (jSONObjectM105124c.has(enumC35159v3.m105251b())) {
                            C35122c.m104877S().f133697c.m104798E0(jSONObjectM105124c.getString(enumC35159v3.m105251b()));
                        } else {
                            z15 = z14;
                        }
                        if (z15) {
                            C35135i0.this.m105085B();
                        }
                    } catch (JSONException e15) {
                        C35134i.m105077m("Caught JSONException " + e15.getMessage());
                    }
                }
                if (this.f133810a instanceof AbstractC35131g0) {
                    C35122c.m104877S().m104954x0(C35122c.j.INITIALISED);
                    C35122c.m104877S().m104934l();
                    if (C35122c.m104877S().f133709o != null) {
                        C35122c.m104877S().f133709o.countDown();
                    }
                    if (C35122c.m104877S().f133708n != null) {
                        C35122c.m104877S().f133708n.countDown();
                    }
                }
            }
            if (jSONObjectM105124c != null) {
                this.f133810a.mo67668w(c35141l0, C35122c.m104877S());
                C35135i0.this.m105107x(this.f133810a);
            } else if (this.f133810a.mo104987G()) {
                this.f133810a.mo104999c();
            } else {
                C35135i0.this.m105107x(this.f133810a);
            }
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() throws JSONException {
            super.onPreExecute();
            this.f133810a.mo105014u();
            this.f133810a.m105001e();
        }
    }

    @SuppressLint({"CommitPrefEdits"})
    public C35135i0(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("BNC_Server_Request_Queue", 0);
        this.f133800a = sharedPreferences;
        this.f133801b = sharedPreferences.edit();
        this.f133802c = m105109z(context);
    }

    /* renamed from: h */
    public static C35135i0 m105083h(Context context) {
        if (f133798g == null) {
            synchronized (C35135i0.class) {
                try {
                    if (f133798g == null) {
                        f133798g = new C35135i0(context);
                    }
                } finally {
                }
            }
        }
        return f133798g;
    }

    /* renamed from: A */
    public void m105084A(AbstractC35125d0.b bVar) {
        synchronized (f133799h) {
            try {
                for (AbstractC35125d0 abstractC35125d0 : this.f133802c) {
                    if (abstractC35125d0 != null) {
                        abstractC35125d0.m104983C(bVar);
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: B */
    public void m105085B() throws JSONException {
        JSONObject jSONObjectM105005k;
        for (int i14 = 0; i14 < m105093j(); i14++) {
            try {
                AbstractC35125d0 abstractC35125d0M105102s = m105102s(i14);
                if (abstractC35125d0M105102s != null && (jSONObjectM105005k = abstractC35125d0M105102s.m105005k()) != null) {
                    EnumC35159v enumC35159v = EnumC35159v.SessionID;
                    if (jSONObjectM105005k.has(enumC35159v.m105251b())) {
                        abstractC35125d0M105102s.m105005k().put(enumC35159v.m105251b(), C35122c.m104877S().f133697c.m104818R());
                    }
                    EnumC35159v enumC35159v2 = EnumC35159v.RandomizedBundleToken;
                    if (jSONObjectM105005k.has(enumC35159v2.m105251b())) {
                        abstractC35125d0M105102s.m105005k().put(enumC35159v2.m105251b(), C35122c.m104877S().f133697c.m104805I());
                    }
                    EnumC35159v enumC35159v3 = EnumC35159v.RandomizedDeviceToken;
                    if (jSONObjectM105005k.has(enumC35159v3.m105251b())) {
                        abstractC35125d0M105102s.m105005k().put(enumC35159v3.m105251b(), C35122c.m104877S().f133697c.m104807J());
                    }
                }
            } catch (JSONException e14) {
                C35134i.m105068b("Caught JSONException " + e14.getMessage());
                return;
            }
        }
    }

    /* renamed from: b */
    public void m105086b(String str, String str2) {
        this.f133805f.put(str, str2);
    }

    /* renamed from: c */
    public final void m105087c(CountDownLatch countDownLatch, int i14, b bVar) throws JSONException {
        try {
            if (countDownLatch.await(i14, TimeUnit.MILLISECONDS)) {
                return;
            }
            bVar.cancel(true);
            bVar.m105112d(new C35141l0(bVar.f133810a.m105007m(), -120, "", ""));
        } catch (InterruptedException e14) {
            C35134i.m105068b("Caught InterruptedException " + e14.getMessage());
            bVar.cancel(true);
            bVar.m105112d(new C35141l0(bVar.f133810a.m105007m(), -120, "", e14.getMessage()));
        }
    }

    /* renamed from: d */
    public boolean m105088d() {
        int i14;
        synchronized (f133799h) {
            i14 = 0;
            for (int i15 = 0; i15 < this.f133802c.size(); i15++) {
                try {
                    if (this.f133802c.get(i15) instanceof AbstractC35131g0) {
                        i14++;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return i14 <= 1;
    }

    /* renamed from: e */
    public void m105089e() {
        synchronized (f133799h) {
            try {
                this.f133802c.clear();
                m105103t();
            } catch (UnsupportedOperationException e14) {
                C35134i.m105068b("Caught UnsupportedOperationException " + e14.getMessage());
            }
        }
    }

    /* renamed from: f */
    public void m105090f(AbstractC35125d0 abstractC35125d0) {
        synchronized (f133799h) {
            if (abstractC35125d0 != null) {
                try {
                    this.f133802c.add(abstractC35125d0);
                    if (m105093j() >= 25) {
                        this.f133802c.remove(1);
                    }
                    m105103t();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: g */
    public final void m105091g(AbstractC35125d0 abstractC35125d0, int i14) throws JSONException {
        C35134i.m105076l("executeTimedBranchPostTask " + abstractC35125d0);
        if (abstractC35125d0 instanceof AbstractC35131g0) {
            C35134i.m105076l("callback to be returned " + ((AbstractC35131g0) abstractC35125d0).f133776k);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        b bVar = new b(abstractC35125d0, countDownLatch);
        bVar.m105021a(new Void[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread(new a(countDownLatch, i14, bVar)).start();
        } else {
            m105087c(countDownLatch, i14, bVar);
        }
    }

    /* renamed from: i */
    public AbstractC35131g0 m105092i() {
        synchronized (f133799h) {
            try {
                for (AbstractC35125d0 abstractC35125d0 : this.f133802c) {
                    if (abstractC35125d0 instanceof AbstractC35131g0) {
                        AbstractC35131g0 abstractC35131g0 = (AbstractC35131g0) abstractC35125d0;
                        if (abstractC35131g0.f133777l) {
                            return abstractC35131g0;
                        }
                    }
                }
                return null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: j */
    public int m105093j() {
        int size;
        synchronized (f133799h) {
            size = this.f133802c.size();
        }
        return size;
    }

    /* renamed from: k */
    public void m105094k(AbstractC35125d0 abstractC35125d0) {
        C35134i.m105067a("handleNewRequest " + abstractC35125d0);
        if (C35122c.m104877S().m104924a0().m105194c() && !abstractC35125d0.mo105017y()) {
            C35134i.m105067a("Requested operation cannot be completed since tracking is disabled [" + abstractC35125d0.f133739b.m105257b() + "]");
            abstractC35125d0.mo67667o(-117, "");
            return;
        }
        if (C35122c.m104877S().f133705k != C35122c.j.INITIALISED && !(abstractC35125d0 instanceof AbstractC35131g0) && m105108y(abstractC35125d0)) {
            C35134i.m105067a("handleNewRequest " + abstractC35125d0 + " needs a session");
            abstractC35125d0.m104998b(AbstractC35125d0.b.SDK_INIT_WAIT_LOCK);
        }
        m105090f(abstractC35125d0);
        abstractC35125d0.m105015v();
        m105106w("handleNewRequest");
    }

    /* renamed from: l */
    public final boolean m105095l() {
        return !C35122c.m104877S().f133697c.m104807J().equals("bnc_no_value");
    }

    /* renamed from: m */
    public final boolean m105096m() {
        return !C35122c.m104877S().f133697c.m104818R().equals("bnc_no_value");
    }

    /* renamed from: n */
    public boolean m105097n() {
        return !C35122c.m104877S().f133697c.m104805I().equals("bnc_no_value");
    }

    /* renamed from: o */
    public void m105098o(AbstractC35125d0 abstractC35125d0, int i14) {
        synchronized (f133799h) {
            try {
                try {
                    if (this.f133802c.size() < i14) {
                        i14 = this.f133802c.size();
                    }
                    this.f133802c.add(i14, abstractC35125d0);
                    m105103t();
                } catch (IndexOutOfBoundsException e14) {
                    C35134i.m105068b("Caught IndexOutOfBoundsException " + e14.getMessage());
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: p */
    public void m105099p(AbstractC35125d0 abstractC35125d0) {
        if (this.f133804e == 0) {
            m105098o(abstractC35125d0, 0);
        } else {
            m105098o(abstractC35125d0, 1);
        }
    }

    /* renamed from: q */
    public final boolean m105100q() {
        return m105096m() && m105095l();
    }

    /* renamed from: r */
    public AbstractC35125d0 m105101r() {
        AbstractC35125d0 abstractC35125d0;
        synchronized (f133799h) {
            try {
                abstractC35125d0 = this.f133802c.get(0);
            } catch (IndexOutOfBoundsException | NoSuchElementException e14) {
                C35134i.m105077m("Caught Exception " + e14.getMessage());
                abstractC35125d0 = null;
            }
        }
        return abstractC35125d0;
    }

    /* renamed from: s */
    public AbstractC35125d0 m105102s(int i14) {
        AbstractC35125d0 abstractC35125d0;
        synchronized (f133799h) {
            try {
                abstractC35125d0 = this.f133802c.get(i14);
            } catch (IndexOutOfBoundsException | NoSuchElementException e14) {
                C35134i.m105068b("Caught Exception " + e14.getMessage());
                abstractC35125d0 = null;
            }
        }
        return abstractC35125d0;
    }

    /* renamed from: t */
    public final void m105103t() {
        JSONObject jSONObjectMo104989I;
        try {
            JSONArray jSONArray = new JSONArray();
            synchronized (f133799h) {
                try {
                    for (AbstractC35125d0 abstractC35125d0 : this.f133802c) {
                        if (abstractC35125d0.mo105012s() && (jSONObjectMo104989I = abstractC35125d0.mo104989I()) != null) {
                            jSONArray.put(jSONObjectMo104989I);
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            this.f133801b.putString("BNCServerRequestQueue", jSONArray.toString()).apply();
        } catch (Exception e14) {
            String message = e14.getMessage();
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Failed to persist queue");
            if (message == null) {
                message = "";
            }
            sb4.append(message);
            C35134i.m105068b(sb4.toString());
        }
    }

    /* renamed from: u */
    public void m105104u() {
        C35121b0 c35121b0M104922X = C35122c.m104877S().m104922X();
        boolean zM105088d = m105088d();
        C35134i.m105076l("postInitClear " + c35121b0M104922X + " can clear init data " + zM105088d);
        if (c35121b0M104922X == null || !zM105088d) {
            return;
        }
        c35121b0M104922X.m104790A0("bnc_no_value");
        c35121b0M104922X.m104862t0("bnc_no_value");
        c35121b0M104922X.m104847l0("bnc_no_value");
        c35121b0M104922X.m104860s0("bnc_no_value");
        c35121b0M104922X.m104858r0("bnc_no_value");
        c35121b0M104922X.m104845k0("bnc_no_value");
        c35121b0M104922X.m104794C0("bnc_no_value");
        c35121b0M104922X.m104868w0("bnc_no_value");
        c35121b0M104922X.m104870x0(false);
        c35121b0M104922X.m104864u0("bnc_no_value");
        if (c35121b0M104922X.m104797E("bnc_previous_update_time") == 0) {
            c35121b0M104922X.m104792B0("bnc_previous_update_time", c35121b0M104922X.m104797E("bnc_last_known_update_time"));
        }
    }

    /* renamed from: v */
    public void m105105v() {
        if (C35134i.m105069c().getCom.expedia.bookings.utils.BranchConstants.BRANCH_EVENT_LEVEL java.lang.String() == C35134i.a.VERBOSE.getCom.expedia.bookings.utils.BranchConstants.BRANCH_EVENT_LEVEL java.lang.String()) {
            synchronized (f133799h) {
                try {
                    StringBuilder sb4 = new StringBuilder();
                    for (int i14 = 0; i14 < this.f133802c.size(); i14++) {
                        sb4.append(this.f133802c.get(i14));
                        sb4.append(" with locks ");
                        sb4.append(this.f133802c.get(i14).m105018z());
                        sb4.append("\n");
                    }
                    C35134i.m105076l("Queue is: " + ((Object) sb4));
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* renamed from: w */
    public void m105106w(String str) {
        C35134i.m105076l("processNextQueueItem " + str);
        m105105v();
        try {
            this.f133803d.acquire();
            if (this.f133804e != 0 || m105093j() <= 0) {
                this.f133803d.release();
                return;
            }
            this.f133804e = 1;
            AbstractC35125d0 abstractC35125d0M105101r = m105101r();
            this.f133803d.release();
            if (abstractC35125d0M105101r == null) {
                m105107x(null);
                return;
            }
            C35134i.m105067a("processNextQueueItem, req " + abstractC35125d0M105101r);
            if (abstractC35125d0M105101r.m105013t()) {
                this.f133804e = 0;
                return;
            }
            if (!(abstractC35125d0M105101r instanceof C35137j0) && !m105097n()) {
                C35134i.m105067a("Branch Error: User session has not been initialized!");
                this.f133804e = 0;
                abstractC35125d0M105101r.mo67667o(-101, "");
            } else if (!m105108y(abstractC35125d0M105101r) || m105100q()) {
                m105091g(abstractC35125d0M105101r, C35122c.m104877S().f133697c.m104821U());
            } else {
                this.f133804e = 0;
                abstractC35125d0M105101r.mo67667o(-101, "");
            }
        } catch (Exception e14) {
            C35134i.m105068b("Caught Exception " + e14.getMessage() + C35134i.m105075j(e14));
        }
    }

    /* renamed from: x */
    public boolean m105107x(AbstractC35125d0 abstractC35125d0) {
        boolean zRemove;
        synchronized (f133799h) {
            zRemove = false;
            try {
                zRemove = this.f133802c.remove(abstractC35125d0);
                m105103t();
            } catch (UnsupportedOperationException e14) {
                C35134i.m105068b("Caught UnsupportedOperationException " + e14.getMessage());
            }
        }
        return zRemove;
    }

    /* renamed from: y */
    public final boolean m105108y(AbstractC35125d0 abstractC35125d0) {
        return ((abstractC35125d0 instanceof AbstractC35131g0) || (abstractC35125d0 instanceof C35127e0)) ? false : true;
    }

    /* renamed from: z */
    public final List<AbstractC35125d0> m105109z(Context context) {
        String string = this.f133800a.getString("BNCServerRequestQueue", null);
        List<AbstractC35125d0> listSynchronizedList = Collections.synchronizedList(new LinkedList());
        synchronized (f133799h) {
            if (string != null) {
                try {
                    JSONArray jSONArray = new JSONArray(string);
                    int iMin = Math.min(jSONArray.length(), 25);
                    for (int i14 = 0; i14 < iMin; i14++) {
                        AbstractC35125d0 abstractC35125d0M104979g = AbstractC35125d0.m104979g(jSONArray.getJSONObject(i14), context);
                        if (abstractC35125d0M104979g != null) {
                            listSynchronizedList.add(abstractC35125d0M104979g);
                        }
                    }
                } catch (JSONException e14) {
                    C35134i.m105077m("Caught JSONException " + e14.getMessage());
                }
            }
        }
        return listSynchronizedList;
    }
}
