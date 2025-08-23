package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: FragmentStore.java */
/* renamed from: androidx.fragment.app.l0 */
/* loaded from: classes.dex */
public class C4018l0 {

    /* renamed from: a */
    public final ArrayList<Fragment> f22220a = new ArrayList<>();

    /* renamed from: b */
    public final HashMap<String, C4016k0> f22221b = new HashMap<>();

    /* renamed from: c */
    public final HashMap<String, Bundle> f22222c = new HashMap<>();

    /* renamed from: d */
    public C4010h0 f22223d;

    /* renamed from: A */
    public void m18351A(@NonNull C4010h0 c4010h0) {
        this.f22223d = c4010h0;
    }

    /* renamed from: B */
    public Bundle m18352B(@NonNull String str, Bundle bundle) {
        return bundle != null ? this.f22222c.put(str, bundle) : this.f22222c.remove(str);
    }

    /* renamed from: a */
    public void m18353a(@NonNull Fragment fragment) {
        if (this.f22220a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f22220a) {
            this.f22220a.add(fragment);
        }
        fragment.mAdded = true;
    }

    /* renamed from: b */
    public void m18354b() {
        this.f22221b.values().removeAll(Collections.singleton(null));
    }

    /* renamed from: c */
    public boolean m18355c(@NonNull String str) {
        return this.f22221b.get(str) != null;
    }

    /* renamed from: d */
    public void m18356d(int i14) {
        for (C4016k0 c4016k0 : this.f22221b.values()) {
            if (c4016k0 != null) {
                c4016k0.m18347t(i14);
            }
        }
    }

    /* renamed from: e */
    public void m18357e(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f22221b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C4016k0 c4016k0 : this.f22221b.values()) {
                printWriter.print(str);
                if (c4016k0 != null) {
                    Fragment fragmentM18338k = c4016k0.m18338k();
                    printWriter.println(fragmentM18338k);
                    fragmentM18338k.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f22220a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i14 = 0; i14 < size; i14++) {
                Fragment fragment = this.f22220a.get(i14);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i14);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    /* renamed from: f */
    public Fragment m18358f(@NonNull String str) {
        C4016k0 c4016k0 = this.f22221b.get(str);
        if (c4016k0 != null) {
            return c4016k0.m18338k();
        }
        return null;
    }

    /* renamed from: g */
    public Fragment m18359g(int i14) {
        for (int size = this.f22220a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f22220a.get(size);
            if (fragment != null && fragment.mFragmentId == i14) {
                return fragment;
            }
        }
        for (C4016k0 c4016k0 : this.f22221b.values()) {
            if (c4016k0 != null) {
                Fragment fragmentM18338k = c4016k0.m18338k();
                if (fragmentM18338k.mFragmentId == i14) {
                    return fragmentM18338k;
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    public Fragment m18360h(String str) {
        if (str != null) {
            for (int size = this.f22220a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f22220a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C4016k0 c4016k0 : this.f22221b.values()) {
            if (c4016k0 != null) {
                Fragment fragmentM18338k = c4016k0.m18338k();
                if (str.equals(fragmentM18338k.mTag)) {
                    return fragmentM18338k;
                }
            }
        }
        return null;
    }

    /* renamed from: i */
    public Fragment m18361i(@NonNull String str) {
        Fragment fragmentFindFragmentByWho;
        for (C4016k0 c4016k0 : this.f22221b.values()) {
            if (c4016k0 != null && (fragmentFindFragmentByWho = c4016k0.m18338k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    /* renamed from: j */
    public int m18362j(@NonNull Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f22220a.indexOf(fragment);
        for (int i14 = iIndexOf - 1; i14 >= 0; i14--) {
            Fragment fragment2 = this.f22220a.get(i14);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f22220a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f22220a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    @NonNull
    /* renamed from: k */
    public List<C4016k0> m18363k() {
        ArrayList arrayList = new ArrayList();
        for (C4016k0 c4016k0 : this.f22221b.values()) {
            if (c4016k0 != null) {
                arrayList.add(c4016k0);
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: l */
    public List<Fragment> m18364l() {
        ArrayList arrayList = new ArrayList();
        for (C4016k0 c4016k0 : this.f22221b.values()) {
            if (c4016k0 != null) {
                arrayList.add(c4016k0.m18338k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: m */
    public HashMap<String, Bundle> m18365m() {
        return this.f22222c;
    }

    /* renamed from: n */
    public C4016k0 m18366n(@NonNull String str) {
        return this.f22221b.get(str);
    }

    @NonNull
    /* renamed from: o */
    public List<Fragment> m18367o() {
        ArrayList arrayList;
        if (this.f22220a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f22220a) {
            arrayList = new ArrayList(this.f22220a);
        }
        return arrayList;
    }

    /* renamed from: p */
    public C4010h0 m18368p() {
        return this.f22223d;
    }

    /* renamed from: q */
    public Bundle m18369q(@NonNull String str) {
        return this.f22222c.get(str);
    }

    /* renamed from: r */
    public void m18370r(@NonNull C4016k0 c4016k0) {
        Fragment fragmentM18338k = c4016k0.m18338k();
        if (m18355c(fragmentM18338k.mWho)) {
            return;
        }
        this.f22221b.put(fragmentM18338k.mWho, c4016k0);
        if (fragmentM18338k.mRetainInstanceChangedWhileDetached) {
            if (fragmentM18338k.mRetainInstance) {
                this.f22223d.m18317o3(fragmentM18338k);
            } else {
                this.f22223d.m18326y3(fragmentM18338k);
            }
            fragmentM18338k.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentM18338k);
        }
    }

    /* renamed from: s */
    public void m18371s(@NonNull C4016k0 c4016k0) {
        Fragment fragmentM18338k = c4016k0.m18338k();
        if (fragmentM18338k.mRetainInstance) {
            this.f22223d.m18326y3(fragmentM18338k);
        }
        if (this.f22221b.get(fragmentM18338k.mWho) == c4016k0 && this.f22221b.put(fragmentM18338k.mWho, null) != null && FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentM18338k);
        }
    }

    /* renamed from: t */
    public void m18372t() {
        Iterator<Fragment> it = this.f22220a.iterator();
        while (it.hasNext()) {
            C4016k0 c4016k0 = this.f22221b.get(it.next().mWho);
            if (c4016k0 != null) {
                c4016k0.m18340m();
            }
        }
        for (C4016k0 c4016k02 : this.f22221b.values()) {
            if (c4016k02 != null) {
                c4016k02.m18340m();
                Fragment fragmentM18338k = c4016k02.m18338k();
                if (fragmentM18338k.mRemoving && !fragmentM18338k.isInBackStack()) {
                    if (fragmentM18338k.mBeingSaved && !this.f22222c.containsKey(fragmentM18338k.mWho)) {
                        m18352B(fragmentM18338k.mWho, c4016k02.m18345r());
                    }
                    m18371s(c4016k02);
                }
            }
        }
    }

    /* renamed from: u */
    public void m18373u(@NonNull Fragment fragment) {
        synchronized (this.f22220a) {
            this.f22220a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* renamed from: v */
    public void m18374v() {
        this.f22221b.clear();
    }

    /* renamed from: w */
    public void m18375w(List<String> list) {
        this.f22220a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentM18358f = m18358f(str);
                if (fragmentM18358f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentM18358f);
                }
                m18353a(fragmentM18358f);
            }
        }
    }

    /* renamed from: x */
    public void m18376x(@NonNull HashMap<String, Bundle> map) {
        this.f22222c.clear();
        this.f22222c.putAll(map);
    }

    @NonNull
    /* renamed from: y */
    public ArrayList<String> m18377y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f22221b.size());
        for (C4016k0 c4016k0 : this.f22221b.values()) {
            if (c4016k0 != null) {
                Fragment fragmentM18338k = c4016k0.m18338k();
                m18352B(fragmentM18338k.mWho, c4016k0.m18345r());
                arrayList.add(fragmentM18338k.mWho);
                if (FragmentManager.m18064R0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentM18338k + ": " + fragmentM18338k.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: z */
    public ArrayList<String> m18378z() {
        synchronized (this.f22220a) {
            try {
                if (this.f22220a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f22220a.size());
                Iterator<Fragment> it = this.f22220a.iterator();
                while (it.hasNext()) {
                    Fragment next = it.next();
                    arrayList.add(next.mWho);
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + next.mWho + "): " + next);
                    }
                }
                return arrayList;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
