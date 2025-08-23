package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC4126q;
import java.io.PrintWriter;
import java.util.ArrayList;

/* compiled from: BackStackRecord.java */
/* renamed from: androidx.fragment.app.a */
/* loaded from: classes.dex */
public final class C3995a extends AbstractC4020m0 implements FragmentManager.InterfaceC3987o {

    /* renamed from: t */
    public final FragmentManager f22123t;

    /* renamed from: u */
    public boolean f22124u;

    /* renamed from: v */
    public int f22125v;

    /* renamed from: w */
    public boolean f22126w;

    public C3995a(@NonNull FragmentManager fragmentManager) {
        super(fragmentManager.m18084B0(), fragmentManager.m18093E0() != null ? fragmentManager.m18093E0().getContext().getClassLoader() : null);
        this.f22125v = -1;
        this.f22126w = false;
        this.f22123t = fragmentManager;
    }

    /* renamed from: A */
    public void m18239A(int i14) {
        if (this.f22233i) {
            if (FragmentManager.m18064R0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i14);
            }
            int size = this.f22227c.size();
            for (int i15 = 0; i15 < size; i15++) {
                AbstractC4020m0.a aVar = this.f22227c.get(i15);
                Fragment fragment = aVar.f22245b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i14;
                    if (FragmentManager.m18064R0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f22245b + " to " + aVar.f22245b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* renamed from: B */
    public void m18240B() {
        int size = this.f22227c.size() - 1;
        while (size >= 0) {
            AbstractC4020m0.a aVar = this.f22227c.get(size);
            if (aVar.f22246c) {
                if (aVar.f22244a == 8) {
                    aVar.f22246c = false;
                    this.f22227c.remove(size - 1);
                    size--;
                } else {
                    int i14 = aVar.f22245b.mContainerId;
                    aVar.f22244a = 2;
                    aVar.f22246c = false;
                    for (int i15 = size - 1; i15 >= 0; i15--) {
                        AbstractC4020m0.a aVar2 = this.f22227c.get(i15);
                        if (aVar2.f22246c && aVar2.f22245b.mContainerId == i14) {
                            this.f22227c.remove(i15);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* renamed from: C */
    public int m18241C(boolean z14) {
        if (this.f22124u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C4032s0("FragmentManager"));
            m18242D("  ", printWriter);
            printWriter.close();
        }
        this.f22124u = true;
        if (this.f22233i) {
            this.f22125v = this.f22123t.m18176o();
        } else {
            this.f22125v = -1;
        }
        this.f22123t.m18152d0(this, z14);
        return this.f22125v;
    }

    /* renamed from: D */
    public void m18242D(String str, PrintWriter printWriter) {
        m18243E(str, printWriter, true);
    }

    /* renamed from: E */
    public void m18243E(String str, PrintWriter printWriter, boolean z14) {
        String str2;
        if (z14) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f22235k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f22125v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f22124u);
            if (this.f22232h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f22232h));
            }
            if (this.f22228d != 0 || this.f22229e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f22228d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f22229e));
            }
            if (this.f22230f != 0 || this.f22231g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f22230f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f22231g));
            }
            if (this.f22236l != 0 || this.f22237m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f22236l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f22237m);
            }
            if (this.f22238n != 0 || this.f22239o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f22238n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f22239o);
            }
        }
        if (this.f22227c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f22227c.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC4020m0.a aVar = this.f22227c.get(i14);
            switch (aVar.f22244a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f22244a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i14);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f22245b);
            if (z14) {
                if (aVar.f22247d != 0 || aVar.f22248e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f22247d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f22248e));
                }
                if (aVar.f22249f != 0 || aVar.f22250g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f22249f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f22250g));
                }
            }
        }
    }

    /* renamed from: F */
    public void m18244F() {
        int size = this.f22227c.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC4020m0.a aVar = this.f22227c.get(i14);
            Fragment fragment = aVar.f22245b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f22126w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f22232h);
                fragment.setSharedElementNames(this.f22240p, this.f22241q);
            }
            switch (aVar.f22244a) {
                case 1:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18094E1(fragment, false);
                    this.f22123t.m18168l(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f22244a);
                case 3:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18185r1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18122O0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18094E1(fragment, false);
                    this.f22123t.m18114L1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18083B(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18094E1(fragment, false);
                    this.f22123t.m18182q(fragment);
                    break;
                case 8:
                    this.f22123t.m18109J1(fragment);
                    break;
                case 9:
                    this.f22123t.m18109J1(null);
                    break;
                case 10:
                    this.f22123t.m18106I1(fragment, aVar.f22252i);
                    break;
            }
        }
    }

    /* renamed from: G */
    public void m18245G() {
        for (int size = this.f22227c.size() - 1; size >= 0; size--) {
            AbstractC4020m0.a aVar = this.f22227c.get(size);
            Fragment fragment = aVar.f22245b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f22126w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.m18079y1(this.f22232h));
                fragment.setSharedElementNames(this.f22241q, this.f22240p);
            }
            switch (aVar.f22244a) {
                case 1:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18094E1(fragment, true);
                    this.f22123t.m18185r1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f22244a);
                case 3:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18168l(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18114L1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18094E1(fragment, true);
                    this.f22123t.m18122O0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18182q(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f22247d, aVar.f22248e, aVar.f22249f, aVar.f22250g);
                    this.f22123t.m18094E1(fragment, true);
                    this.f22123t.m18083B(fragment);
                    break;
                case 8:
                    this.f22123t.m18109J1(null);
                    break;
                case 9:
                    this.f22123t.m18109J1(fragment);
                    break;
                case 10:
                    this.f22123t.m18106I1(fragment, aVar.f22251h);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.fragment.app.Fragment m18246H(java.util.ArrayList<androidx.fragment.app.Fragment> r17, androidx.fragment.app.Fragment r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList<androidx.fragment.app.m0$a> r5 = r0.f22227c
            int r5 = r5.size()
            if (r4 >= r5) goto Lbe
            java.util.ArrayList<androidx.fragment.app.m0$a> r5 = r0.f22227c
            java.lang.Object r5 = r5.get(r4)
            androidx.fragment.app.m0$a r5 = (androidx.fragment.app.AbstractC4020m0.a) r5
            int r6 = r5.f22244a
            r7 = 1
            if (r6 == r7) goto Lb6
            r8 = 2
            r9 = 0
            r10 = 3
            r11 = 9
            if (r6 == r8) goto L5a
            if (r6 == r10) goto L43
            r8 = 6
            if (r6 == r8) goto L43
            r8 = 7
            if (r6 == r8) goto Lb6
            r8 = 8
            if (r6 == r8) goto L31
            goto Lbb
        L31:
            java.util.ArrayList<androidx.fragment.app.m0$a> r6 = r0.f22227c
            androidx.fragment.app.m0$a r8 = new androidx.fragment.app.m0$a
            r8.<init>(r11, r3, r7)
            r6.add(r4, r8)
            r5.f22246c = r7
            int r4 = r4 + 1
            androidx.fragment.app.Fragment r3 = r5.f22245b
            goto Lbb
        L43:
            androidx.fragment.app.Fragment r6 = r5.f22245b
            r1.remove(r6)
            androidx.fragment.app.Fragment r5 = r5.f22245b
            if (r5 != r3) goto Lbb
            java.util.ArrayList<androidx.fragment.app.m0$a> r3 = r0.f22227c
            androidx.fragment.app.m0$a r6 = new androidx.fragment.app.m0$a
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r9
            goto Lbb
        L5a:
            androidx.fragment.app.Fragment r6 = r5.f22245b
            int r8 = r6.mContainerId
            int r12 = r1.size()
            int r12 = r12 - r7
            r13 = 0
        L64:
            if (r12 < 0) goto La4
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            int r15 = r14.mContainerId
            if (r15 != r8) goto La1
            if (r14 != r6) goto L74
            r13 = r7
            goto La1
        L74:
            if (r14 != r3) goto L83
            java.util.ArrayList<androidx.fragment.app.m0$a> r3 = r0.f22227c
            androidx.fragment.app.m0$a r15 = new androidx.fragment.app.m0$a
            r15.<init>(r11, r14, r7)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r9
        L83:
            androidx.fragment.app.m0$a r15 = new androidx.fragment.app.m0$a
            r15.<init>(r10, r14, r7)
            int r2 = r5.f22247d
            r15.f22247d = r2
            int r2 = r5.f22249f
            r15.f22249f = r2
            int r2 = r5.f22248e
            r15.f22248e = r2
            int r2 = r5.f22250g
            r15.f22250g = r2
            java.util.ArrayList<androidx.fragment.app.m0$a> r2 = r0.f22227c
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r7
        La1:
            int r12 = r12 + (-1)
            goto L64
        La4:
            if (r13 == 0) goto Lae
            java.util.ArrayList<androidx.fragment.app.m0$a> r2 = r0.f22227c
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lbb
        Lae:
            r5.f22244a = r7
            r5.f22246c = r7
            r1.add(r6)
            goto Lbb
        Lb6:
            androidx.fragment.app.Fragment r2 = r5.f22245b
            r1.add(r2)
        Lbb:
            int r4 = r4 + r7
            goto L7
        Lbe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C3995a.m18246H(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    /* renamed from: I */
    public String m18247I() {
        return this.f22235k;
    }

    /* renamed from: J */
    public void m18248J() {
        if (this.f22243s != null) {
            for (int i14 = 0; i14 < this.f22243s.size(); i14++) {
                this.f22243s.get(i14).run();
            }
            this.f22243s = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.fragment.app.Fragment m18249K(java.util.ArrayList<androidx.fragment.app.Fragment> r6, androidx.fragment.app.Fragment r7) {
        /*
            r5 = this;
            java.util.ArrayList<androidx.fragment.app.m0$a> r0 = r5.f22227c
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList<androidx.fragment.app.m0$a> r2 = r5.f22227c
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.m0$a r2 = (androidx.fragment.app.AbstractC4020m0.a) r2
            int r3 = r2.f22244a
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            androidx.lifecycle.q$b r3 = r2.f22251h
            r2.f22252i = r3
            goto L32
        L22:
            androidx.fragment.app.Fragment r7 = r2.f22245b
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.Fragment r2 = r2.f22245b
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.Fragment r2 = r2.f22245b
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C3995a.m18249K(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    @Override // androidx.fragment.app.FragmentManager.InterfaceC3987o
    /* renamed from: a */
    public boolean mo18231a(@NonNull ArrayList<C3995a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (FragmentManager.m18064R0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f22233i) {
            return true;
        }
        this.f22123t.m18165k(this);
        return true;
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    /* renamed from: i */
    public int mo18250i() {
        return m18241C(false);
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    /* renamed from: j */
    public int mo18251j() {
        return m18241C(true);
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    /* renamed from: k */
    public void mo18252k() {
        m18386m();
        this.f22123t.m18158g0(this, false);
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    /* renamed from: l */
    public void mo18253l() {
        m18386m();
        this.f22123t.m18158g0(this, true);
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    /* renamed from: n */
    public void mo18254n(int i14, Fragment fragment, String str, int i15) {
        super.mo18254n(i14, fragment, str, i15);
        fragment.mFragmentManager = this.f22123t;
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    @NonNull
    /* renamed from: o */
    public AbstractC4020m0 mo18255o(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f22123t) {
            return super.mo18255o(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    /* renamed from: p */
    public boolean mo18256p() {
        return this.f22227c.isEmpty();
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    @NonNull
    /* renamed from: q */
    public AbstractC4020m0 mo18257q(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f22123t) {
            return super.mo18257q(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder(128);
        sb4.append("BackStackEntry{");
        sb4.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f22125v >= 0) {
            sb4.append(" #");
            sb4.append(this.f22125v);
        }
        if (this.f22235k != null) {
            sb4.append(" ");
            sb4.append(this.f22235k);
        }
        sb4.append("}");
        return sb4.toString();
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    @NonNull
    /* renamed from: w */
    public AbstractC4020m0 mo18258w(@NonNull Fragment fragment, @NonNull AbstractC4126q.b bVar) {
        if (fragment.mFragmentManager != this.f22123t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f22123t);
        }
        if (bVar == AbstractC4126q.b.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + " after the Fragment has been created");
        }
        if (bVar != AbstractC4126q.b.DESTROYED) {
            return super.mo18258w(fragment, bVar);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + bVar + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    @NonNull
    /* renamed from: x */
    public AbstractC4020m0 mo18259x(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.f22123t) {
            return super.mo18259x(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC4020m0
    @NonNull
    /* renamed from: z */
    public AbstractC4020m0 mo18260z(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f22123t) {
            return super.mo18260z(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public C3995a(@NonNull C3995a c3995a) {
        super(c3995a.f22123t.m18084B0(), c3995a.f22123t.m18093E0() != null ? c3995a.f22123t.m18093E0().getContext().getClassLoader() : null, c3995a);
        this.f22125v = -1;
        this.f22126w = false;
        this.f22123t = c3995a.f22123t;
        this.f22124u = c3995a.f22124u;
        this.f22125v = c3995a.f22125v;
        this.f22126w = c3995a.f22126w;
    }
}
