package p567r8;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4901f0;
import androidx.work.AbstractC4907i0;
import androidx.work.AbstractC4957v;
import androidx.work.EnumC4943k;
import androidx.work.InterfaceC4961z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p768y8.RunnableC84952d;

/* compiled from: WorkContinuationImpl.java */
/* renamed from: r8.c0 */
/* loaded from: classes12.dex */
public class C63822c0 extends AbstractC4901f0 {

    /* renamed from: j */
    public static final String f254549j = AbstractC4957v.m23600i("WorkContinuationImpl");

    /* renamed from: a */
    public final C63848p0 f254550a;

    /* renamed from: b */
    public final String f254551b;

    /* renamed from: c */
    public final EnumC4943k f254552c;

    /* renamed from: d */
    public final List<? extends AbstractC4907i0> f254553d;

    /* renamed from: e */
    public final List<String> f254554e;

    /* renamed from: f */
    public final List<String> f254555f;

    /* renamed from: g */
    public final List<C63822c0> f254556g;

    /* renamed from: h */
    public boolean f254557h;

    /* renamed from: i */
    public InterfaceC4961z f254558i;

    public C63822c0(@NonNull C63848p0 c63848p0, @NonNull List<? extends AbstractC4907i0> list) {
        this(c63848p0, null, EnumC4943k.KEEP, list, null);
    }

    /* renamed from: i */
    public static boolean m198573i(@NonNull C63822c0 c63822c0, @NonNull Set<String> set) {
        set.addAll(c63822c0.m198576c());
        Set<String> setM198574l = m198574l(c63822c0);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (setM198574l.contains(it.next())) {
                return true;
            }
        }
        List<C63822c0> listM198578e = c63822c0.m198578e();
        if (listM198578e != null && !listM198578e.isEmpty()) {
            Iterator<C63822c0> it4 = listM198578e.iterator();
            while (it4.hasNext()) {
                if (m198573i(it4.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(c63822c0.m198576c());
        return false;
    }

    @NonNull
    /* renamed from: l */
    public static Set<String> m198574l(@NonNull C63822c0 c63822c0) {
        HashSet hashSet = new HashSet();
        List<C63822c0> listM198578e = c63822c0.m198578e();
        if (listM198578e != null && !listM198578e.isEmpty()) {
            Iterator<C63822c0> it = listM198578e.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().m198576c());
            }
        }
        return hashSet;
    }

    @Override // androidx.work.AbstractC4901f0
    @NonNull
    /* renamed from: a */
    public InterfaceC4961z mo23383a() {
        if (this.f254557h) {
            AbstractC4957v.m23598e().mo23608k(f254549j, "Already enqueued work ids (" + TextUtils.join(", ", this.f254554e) + ")");
        } else {
            RunnableC84952d runnableC84952d = new RunnableC84952d(this);
            this.f254550a.m198615z().m953b(runnableC84952d);
            this.f254558i = runnableC84952d.m267207d();
        }
        return this.f254558i;
    }

    @NonNull
    /* renamed from: b */
    public EnumC4943k m198575b() {
        return this.f254552c;
    }

    @NonNull
    /* renamed from: c */
    public List<String> m198576c() {
        return this.f254554e;
    }

    /* renamed from: d */
    public String m198577d() {
        return this.f254551b;
    }

    /* renamed from: e */
    public List<C63822c0> m198578e() {
        return this.f254556g;
    }

    @NonNull
    /* renamed from: f */
    public List<? extends AbstractC4907i0> m198579f() {
        return this.f254553d;
    }

    @NonNull
    /* renamed from: g */
    public C63848p0 m198580g() {
        return this.f254550a;
    }

    /* renamed from: h */
    public boolean m198581h() {
        return m198573i(this, new HashSet());
    }

    /* renamed from: j */
    public boolean m198582j() {
        return this.f254557h;
    }

    /* renamed from: k */
    public void m198583k() {
        this.f254557h = true;
    }

    public C63822c0(@NonNull C63848p0 c63848p0, String str, @NonNull EnumC4943k enumC4943k, @NonNull List<? extends AbstractC4907i0> list) {
        this(c63848p0, str, enumC4943k, list, null);
    }

    public C63822c0(@NonNull C63848p0 c63848p0, String str, @NonNull EnumC4943k enumC4943k, @NonNull List<? extends AbstractC4907i0> list, List<C63822c0> list2) {
        this.f254550a = c63848p0;
        this.f254551b = str;
        this.f254552c = enumC4943k;
        this.f254553d = list;
        this.f254556g = list2;
        this.f254554e = new ArrayList(list.size());
        this.f254555f = new ArrayList();
        if (list2 != null) {
            Iterator<C63822c0> it = list2.iterator();
            while (it.hasNext()) {
                this.f254555f.addAll(it.next().f254555f);
            }
        }
        for (int i14 = 0; i14 < list.size(); i14++) {
            if (enumC4943k == EnumC4943k.REPLACE && list.get(i14).getWorkSpec().getNextScheduleTimeOverride() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strM23422b = list.get(i14).m23422b();
            this.f254554e.add(strM23422b);
            this.f254555f.add(strM23422b);
        }
    }
}
