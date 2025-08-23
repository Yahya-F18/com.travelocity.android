package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: FragmentManagerViewModel.java */
/* renamed from: androidx.fragment.app.h0 */
/* loaded from: classes.dex */
public final class C4010h0 extends AbstractC4086d1 {

    /* renamed from: k */
    public static final C4095g1.c f22192k = new a();

    /* renamed from: g */
    public final boolean f22196g;

    /* renamed from: d */
    public final HashMap<String, Fragment> f22193d = new HashMap<>();

    /* renamed from: e */
    public final HashMap<String, C4010h0> f22194e = new HashMap<>();

    /* renamed from: f */
    public final HashMap<String, C4098h1> f22195f = new HashMap<>();

    /* renamed from: h */
    public boolean f22197h = false;

    /* renamed from: i */
    public boolean f22198i = false;

    /* renamed from: j */
    public boolean f22199j = false;

    /* compiled from: FragmentManagerViewModel.java */
    /* renamed from: androidx.fragment.app.h0$a */
    public class a implements C4095g1.c {
        @Override // androidx.view.C4095g1.c
        @NonNull
        public <T extends AbstractC4086d1> T create(@NonNull Class<T> cls) {
            return new C4010h0(true);
        }
    }

    public C4010h0(boolean z14) {
        this.f22196g = z14;
    }

    @NonNull
    /* renamed from: u3 */
    public static C4010h0 m18315u3(C4098h1 c4098h1) {
        return (C4010h0) new C4095g1(c4098h1, f22192k).m18687a(C4010h0.class);
    }

    /* renamed from: A3 */
    public boolean m18316A3(@NonNull Fragment fragment) {
        if (this.f22193d.containsKey(fragment.mWho)) {
            return this.f22196g ? this.f22197h : !this.f22198i;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4010h0.class == obj.getClass()) {
            C4010h0 c4010h0 = (C4010h0) obj;
            if (this.f22193d.equals(c4010h0.f22193d) && this.f22194e.equals(c4010h0.f22194e) && this.f22195f.equals(c4010h0.f22195f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f22193d.hashCode() * 31) + this.f22194e.hashCode()) * 31) + this.f22195f.hashCode();
    }

    /* renamed from: o3 */
    public void m18317o3(@NonNull Fragment fragment) {
        if (this.f22199j) {
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f22193d.containsKey(fragment.mWho)) {
                return;
            }
            this.f22193d.put(fragment.mWho, fragment);
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f22197h = true;
    }

    /* renamed from: p3 */
    public void m18318p3(@NonNull Fragment fragment, boolean z14) {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        m18320r3(fragment.mWho, z14);
    }

    /* renamed from: q3 */
    public void m18319q3(@NonNull String str, boolean z14) {
        if (FragmentManager.m18064R0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m18320r3(str, z14);
    }

    /* renamed from: r3 */
    public final void m18320r3(@NonNull String str, boolean z14) {
        C4010h0 c4010h0 = this.f22194e.get(str);
        if (c4010h0 != null) {
            if (z14) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c4010h0.f22194e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c4010h0.m18319q3((String) it.next(), true);
                }
            }
            c4010h0.onCleared();
            this.f22194e.remove(str);
        }
        C4098h1 c4098h1 = this.f22195f.get(str);
        if (c4098h1 != null) {
            c4098h1.m18703a();
            this.f22195f.remove(str);
        }
    }

    /* renamed from: s3 */
    public Fragment m18321s3(String str) {
        return this.f22193d.get(str);
    }

    @NonNull
    /* renamed from: t3 */
    public C4010h0 m18322t3(@NonNull Fragment fragment) {
        C4010h0 c4010h0 = this.f22194e.get(fragment.mWho);
        if (c4010h0 != null) {
            return c4010h0;
        }
        C4010h0 c4010h02 = new C4010h0(this.f22196g);
        this.f22194e.put(fragment.mWho, c4010h02);
        return c4010h02;
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder("FragmentManagerViewModel{");
        sb4.append(Integer.toHexString(System.identityHashCode(this)));
        sb4.append("} Fragments (");
        Iterator<Fragment> it = this.f22193d.values().iterator();
        while (it.hasNext()) {
            sb4.append(it.next());
            if (it.hasNext()) {
                sb4.append(", ");
            }
        }
        sb4.append(") Child Non Config (");
        Iterator<String> it4 = this.f22194e.keySet().iterator();
        while (it4.hasNext()) {
            sb4.append(it4.next());
            if (it4.hasNext()) {
                sb4.append(", ");
            }
        }
        sb4.append(") ViewModelStores (");
        Iterator<String> it5 = this.f22195f.keySet().iterator();
        while (it5.hasNext()) {
            sb4.append(it5.next());
            if (it5.hasNext()) {
                sb4.append(", ");
            }
        }
        sb4.append(')');
        return sb4.toString();
    }

    @NonNull
    /* renamed from: v3 */
    public Collection<Fragment> m18323v3() {
        return new ArrayList(this.f22193d.values());
    }

    @NonNull
    /* renamed from: w3 */
    public C4098h1 m18324w3(@NonNull Fragment fragment) {
        C4098h1 c4098h1 = this.f22195f.get(fragment.mWho);
        if (c4098h1 != null) {
            return c4098h1;
        }
        C4098h1 c4098h12 = new C4098h1();
        this.f22195f.put(fragment.mWho, c4098h12);
        return c4098h12;
    }

    /* renamed from: x3 */
    public boolean m18325x3() {
        return this.f22197h;
    }

    /* renamed from: y3 */
    public void m18326y3(@NonNull Fragment fragment) {
        if (this.f22199j) {
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f22193d.remove(fragment.mWho) == null || !FragmentManager.m18064R0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* renamed from: z3 */
    public void m18327z3(boolean z14) {
        this.f22199j = z14;
    }
}
