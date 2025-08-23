package p316ib;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import java.io.Serializable;
import java.util.HashMap;
import p377kb.C39035p;
import p377kb.C39037r;
import p668vb.C77523a;

/* renamed from: ib.a */
/* loaded from: classes12.dex */
public class C33975a implements Serializable {

    /* renamed from: f */
    public static final HashMap f128876f = new HashMap();

    /* renamed from: d */
    public int f128877d = 0;

    /* renamed from: e */
    public transient FragmentActivity f128878e = null;

    /* renamed from: ib.a$a */
    public interface a {
        /* renamed from: a */
        void mo27231a(C33976b c33976b);
    }

    /* renamed from: ib.a$b */
    public interface b {
        /* renamed from: a */
        void mo27233a(C33976b c33976b);
    }

    /* renamed from: ib.a$c */
    public interface c {
        /* renamed from: a */
        void mo27232a(C33976b c33976b);
    }

    /* renamed from: ib.a$d */
    public interface d {
        void onHide();
    }

    /* renamed from: ib.a$e */
    public interface e {
        void onReady();
    }

    /* renamed from: ib.a$f */
    public interface f {
        void onReset();
    }

    /* renamed from: ib.a$g */
    public interface g {
        /* renamed from: a */
        void mo101106a(C33976b c33976b);
    }

    /* renamed from: ib.a$h */
    public interface h {
        void onShow();
    }

    /* renamed from: ib.a$i */
    public interface i {
        void onShown();
    }

    /* renamed from: ib.a$j */
    public interface j {
        /* renamed from: a */
        void mo101107a();
    }

    /* renamed from: ib.a$k */
    public interface k {
        /* renamed from: a */
        void mo101108a(C33976b c33976b);
    }

    /* renamed from: ib.a$l */
    public interface l {
        /* renamed from: a */
        void m101109a(C33976b c33976b);
    }

    /* renamed from: m */
    public static synchronized C39035p m101091m(int i14) {
        if (i14 != 0) {
            HashMap map = f128876f;
            if (map.containsKey(Integer.valueOf(i14))) {
                return (C39035p) map.get(Integer.valueOf(i14));
            }
        }
        return null;
    }

    /* renamed from: n */
    public static synchronized void m101092n(int i14) {
        if (i14 != 0) {
            HashMap map = f128876f;
            if (map.containsKey(Integer.valueOf(i14))) {
                C39037r.m116571b(i14);
                map.remove(Integer.valueOf(i14));
                map.size();
            }
        }
    }

    /* renamed from: o */
    public static synchronized void m101093o(int i14, C39035p c39035p) {
        if (i14 == 0 || c39035p == null) {
            return;
        }
        f128876f.put(Integer.valueOf(i14), c39035p);
    }

    /* renamed from: a */
    public final void m101094a(C33977c c33977c, FragmentActivity fragmentActivity, Boolean bool) {
        try {
            this.f128877d = hashCode();
            C77523a c77523a = C77523a.f316094b;
            c77523a.m243260b(4, "ArkoseChallenge", "ArkoseChallenge.showEnforcementChallengeImpl Instance Id: " + this.f128877d, new Throwable[0]);
            Integer numValueOf = Integer.valueOf(this.f128877d);
            C33981g c33981g = new C33981g(this);
            int i14 = C39035p.f151326G;
            Bundle bundle = new Bundle();
            bundle.putSerializable("KEY_CONFIG", c33977c);
            bundle.putSerializable("KEY_INSTANCE_ID", numValueOf);
            bundle.putSerializable("KEY_LISTENER", c33981g);
            C39035p c39035p = new C39035p();
            c39035p.setArguments(bundle);
            this.f128878e = fragmentActivity;
            if (fragmentActivity != null && bool.booleanValue()) {
                c77523a.m243260b(4, "ArkoseChallenge", "Adding ChallengeFragment to Fragment Manager", new Throwable[0]);
                c39035p.show(fragmentActivity.getSupportFragmentManager(), "ChallengeFragment");
            }
            m101093o(this.f128877d, c39035p);
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "ArkoseChallenge", e14.getMessage(), new Throwable[0]);
        }
    }

    /* renamed from: b */
    public C33975a m101095b(@NonNull a aVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151357a.put(null, aVar);
        }
        return this;
    }

    /* renamed from: c */
    public C33975a m101096c(@NonNull b bVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151359c.put(null, bVar);
        }
        return this;
    }

    /* renamed from: d */
    public C33975a m101097d(@NonNull c cVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151358b.put(null, cVar);
        }
        return this;
    }

    /* renamed from: e */
    public C33975a m101098e(@NonNull d dVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151368l.put(null, dVar);
        }
        return this;
    }

    /* renamed from: f */
    public C33975a m101099f(@NonNull e eVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151363g.put(null, eVar);
        }
        return this;
    }

    /* renamed from: g */
    public C33975a m101100g(@NonNull f fVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151366j.put(null, fVar);
        }
        return this;
    }

    /* renamed from: h */
    public C33975a m101101h(@NonNull g gVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151361e.put(null, gVar);
        }
        return this;
    }

    /* renamed from: i */
    public C33975a m101102i(@NonNull h hVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151364h.put(null, hVar);
        }
        return this;
    }

    /* renamed from: j */
    public C33975a m101103j(@NonNull j jVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151367k.put(null, jVar);
        }
        return this;
    }

    /* renamed from: l */
    public C33975a m101104l(@NonNull k kVar) {
        C39037r c39037rM116570a = C39037r.m116570a(this.f128877d);
        if (c39037rM116570a != null) {
            c39037rM116570a.f151362f.put(null, kVar);
        }
        return this;
    }

    /* renamed from: p */
    public void m101105p() {
        C39035p c39035pM101091m = m101091m(this.f128877d);
        if (c39035pM101091m != null) {
            C77523a.f316094b.m243260b(4, "ArkoseChallenge", "showEnforcementChallenge(): Adding ChallengeFragment to Fragment Manager", new Throwable[0]);
            c39035pM101091m.show(this.f128878e.getSupportFragmentManager(), "ChallengeFragment");
        }
    }
}
