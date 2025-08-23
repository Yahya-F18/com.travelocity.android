package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import androidx.collection.C1789y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p172d8.AbstractC21337d;
import p172d8.AbstractC21340g;
import p172d8.C21334a;
import p172d8.C21342i;
import p172d8.C21343j;
import p172d8.C21349p;
import p172d8.InterfaceC21356w;
import p423m3.C46023c1;

/* compiled from: Transition.java */
/* renamed from: androidx.transition.e */
/* loaded from: classes12.dex */
public abstract class AbstractC4806e implements Cloneable {

    /* renamed from: I */
    public static final int[] f26472I = {2, 1, 3, 4};

    /* renamed from: J */
    public static final AbstractC21337d f26473J = new a();

    /* renamed from: K */
    public static ThreadLocal<C1737a<Animator, d>> f26474K = new ThreadLocal<>();

    /* renamed from: F */
    public f f26480F;

    /* renamed from: G */
    public C1737a<String, String> f26481G;

    /* renamed from: w */
    public ArrayList<C21342i> f26502w;

    /* renamed from: x */
    public ArrayList<C21342i> f26503x;

    /* renamed from: d */
    public String f26483d = getClass().getName();

    /* renamed from: e */
    public long f26484e = -1;

    /* renamed from: f */
    public long f26485f = -1;

    /* renamed from: g */
    public TimeInterpolator f26486g = null;

    /* renamed from: h */
    public ArrayList<Integer> f26487h = new ArrayList<>();

    /* renamed from: i */
    public ArrayList<View> f26488i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<String> f26489j = null;

    /* renamed from: k */
    public ArrayList<Class<?>> f26490k = null;

    /* renamed from: l */
    public ArrayList<Integer> f26491l = null;

    /* renamed from: m */
    public ArrayList<View> f26492m = null;

    /* renamed from: n */
    public ArrayList<Class<?>> f26493n = null;

    /* renamed from: o */
    public ArrayList<String> f26494o = null;

    /* renamed from: p */
    public ArrayList<Integer> f26495p = null;

    /* renamed from: q */
    public ArrayList<View> f26496q = null;

    /* renamed from: r */
    public ArrayList<Class<?>> f26497r = null;

    /* renamed from: s */
    public C21343j f26498s = new C21343j();

    /* renamed from: t */
    public C21343j f26499t = new C21343j();

    /* renamed from: u */
    public C4809h f26500u = null;

    /* renamed from: v */
    public int[] f26501v = f26472I;

    /* renamed from: y */
    public boolean f26504y = false;

    /* renamed from: z */
    public ArrayList<Animator> f26505z = new ArrayList<>();

    /* renamed from: A */
    public int f26475A = 0;

    /* renamed from: B */
    public boolean f26476B = false;

    /* renamed from: C */
    public boolean f26477C = false;

    /* renamed from: D */
    public ArrayList<g> f26478D = null;

    /* renamed from: E */
    public ArrayList<Animator> f26479E = new ArrayList<>();

    /* renamed from: H */
    public AbstractC21337d f26482H = f26473J;

    /* compiled from: Transition.java */
    /* renamed from: androidx.transition.e$a */
    public class a extends AbstractC21337d {
        @Override // p172d8.AbstractC21337d
        /* renamed from: a */
        public Path mo23029a(float f14, float f15, float f16, float f17) {
            Path path = new Path();
            path.moveTo(f14, f15);
            path.lineTo(f16, f17);
            return path;
        }
    }

    /* compiled from: Transition.java */
    /* renamed from: androidx.transition.e$b */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ C1737a f26506d;

        public b(C1737a c1737a) {
            this.f26506d = c1737a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f26506d.remove(animator);
            AbstractC4806e.this.f26505z.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC4806e.this.f26505z.add(animator);
        }
    }

    /* compiled from: Transition.java */
    /* renamed from: androidx.transition.e$c */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC4806e.this.m23019p();
            animator.removeListener(this);
        }
    }

    /* compiled from: Transition.java */
    /* renamed from: androidx.transition.e$d */
    public static class d {

        /* renamed from: a */
        public View f26509a;

        /* renamed from: b */
        public String f26510b;

        /* renamed from: c */
        public C21342i f26511c;

        /* renamed from: d */
        public InterfaceC21356w f26512d;

        /* renamed from: e */
        public AbstractC4806e f26513e;

        public d(View view, String str, AbstractC4806e abstractC4806e, InterfaceC21356w interfaceC21356w, C21342i c21342i) {
            this.f26509a = view;
            this.f26510b = str;
            this.f26511c = c21342i;
            this.f26512d = interfaceC21356w;
            this.f26513e = abstractC4806e;
        }
    }

    /* compiled from: Transition.java */
    /* renamed from: androidx.transition.e$e */
    public static class e {
        /* renamed from: a */
        public static <T> ArrayList<T> m23030a(ArrayList<T> arrayList, T t14) {
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(t14)) {
                arrayList.add(t14);
            }
            return arrayList;
        }

        /* renamed from: b */
        public static <T> ArrayList<T> m23031b(ArrayList<T> arrayList, T t14) {
            if (arrayList == null) {
                return arrayList;
            }
            arrayList.remove(t14);
            if (arrayList.isEmpty()) {
                return null;
            }
            return arrayList;
        }
    }

    /* compiled from: Transition.java */
    /* renamed from: androidx.transition.e$f */
    public static abstract class f {
    }

    /* compiled from: Transition.java */
    /* renamed from: androidx.transition.e$g */
    public interface g {
        /* renamed from: a */
        void mo22961a(@NonNull AbstractC4806e abstractC4806e);

        /* renamed from: b */
        void mo22974b(@NonNull AbstractC4806e abstractC4806e);

        /* renamed from: c */
        void mo22962c(@NonNull AbstractC4806e abstractC4806e);

        /* renamed from: d */
        void mo22963d(@NonNull AbstractC4806e abstractC4806e);

        /* renamed from: e */
        void mo22964e(@NonNull AbstractC4806e abstractC4806e);
    }

    /* renamed from: A */
    public static C1737a<Animator, d> m22978A() {
        C1737a<Animator, d> c1737a = f26474K.get();
        if (c1737a != null) {
            return c1737a;
        }
        C1737a<Animator, d> c1737a2 = new C1737a<>();
        f26474K.set(c1737a2);
        return c1737a2;
    }

    /* renamed from: K */
    public static boolean m22979K(C21342i c21342i, C21342i c21342i2, String str) {
        Object obj = c21342i.f73629a.get(str);
        Object obj2 = c21342i2.f73629a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* renamed from: e */
    public static void m22980e(C21343j c21343j, View view, C21342i c21342i) {
        c21343j.f73632a.put(view, c21342i);
        int id4 = view.getId();
        if (id4 >= 0) {
            if (c21343j.f73633b.indexOfKey(id4) >= 0) {
                c21343j.f73633b.put(id4, null);
            } else {
                c21343j.f73633b.put(id4, view);
            }
        }
        String strM144969H = C46023c1.m144969H(view);
        if (strM144969H != null) {
            if (c21343j.f73635d.containsKey(strM144969H)) {
                c21343j.f73635d.put(strM144969H, null);
            } else {
                c21343j.f73635d.put(strM144969H, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c21343j.f73634c.m6285f(itemIdAtPosition) < 0) {
                    C46023c1.m145041x0(view, true);
                    c21343j.f73634c.m6288i(itemIdAtPosition, view);
                    return;
                }
                View viewM6284e = c21343j.f73634c.m6284e(itemIdAtPosition);
                if (viewM6284e != null) {
                    C46023c1.m145041x0(viewM6284e, false);
                    c21343j.f73634c.m6288i(itemIdAtPosition, null);
                }
            }
        }
    }

    /* renamed from: B */
    public long m22981B() {
        return this.f26484e;
    }

    @NonNull
    /* renamed from: C */
    public List<Integer> m22982C() {
        return this.f26487h;
    }

    /* renamed from: D */
    public List<String> m22983D() {
        return this.f26489j;
    }

    /* renamed from: E */
    public List<Class<?>> m22984E() {
        return this.f26490k;
    }

    @NonNull
    /* renamed from: F */
    public List<View> m22985F() {
        return this.f26488i;
    }

    /* renamed from: G */
    public String[] mo22943G() {
        return null;
    }

    /* renamed from: H */
    public C21342i m22986H(@NonNull View view, boolean z14) {
        C4809h c4809h = this.f26500u;
        if (c4809h != null) {
            return c4809h.m22986H(view, z14);
        }
        return (z14 ? this.f26498s : this.f26499t).f73632a.get(view);
    }

    /* renamed from: I */
    public boolean mo22987I(C21342i c21342i, C21342i c21342i2) {
        if (c21342i != null && c21342i2 != null) {
            String[] strArrMo22943G = mo22943G();
            if (strArrMo22943G != null) {
                for (String str : strArrMo22943G) {
                    if (m22979K(c21342i, c21342i2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = c21342i.f73629a.keySet().iterator();
                while (it.hasNext()) {
                    if (m22979K(c21342i, c21342i2, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: J */
    public boolean m22988J(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id4 = view.getId();
        ArrayList<Integer> arrayList3 = this.f26491l;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id4))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f26492m;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f26493n;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (this.f26493n.get(i14).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f26494o != null && C46023c1.m144969H(view) != null && this.f26494o.contains(C46023c1.m144969H(view))) {
            return false;
        }
        if ((this.f26487h.size() == 0 && this.f26488i.size() == 0 && (((arrayList = this.f26490k) == null || arrayList.isEmpty()) && ((arrayList2 = this.f26489j) == null || arrayList2.isEmpty()))) || this.f26487h.contains(Integer.valueOf(id4)) || this.f26488i.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f26489j;
        if (arrayList6 != null && arrayList6.contains(C46023c1.m144969H(view))) {
            return true;
        }
        if (this.f26490k != null) {
            for (int i15 = 0; i15 < this.f26490k.size(); i15++) {
                if (this.f26490k.get(i15).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: L */
    public final void m22989L(C1737a<View, C21342i> c1737a, C1737a<View, C21342i> c1737a2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i14 = 0; i14 < size; i14++) {
            View viewValueAt = sparseArray.valueAt(i14);
            if (viewValueAt != null && m22988J(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i14))) != null && m22988J(view)) {
                C21342i c21342i = c1737a.get(viewValueAt);
                C21342i c21342i2 = c1737a2.get(view);
                if (c21342i != null && c21342i2 != null) {
                    this.f26502w.add(c21342i);
                    this.f26503x.add(c21342i2);
                    c1737a.remove(viewValueAt);
                    c1737a2.remove(view);
                }
            }
        }
    }

    /* renamed from: M */
    public final void m22990M(C1737a<View, C21342i> c1737a, C1737a<View, C21342i> c1737a2) {
        C21342i c21342iRemove;
        for (int size = c1737a.getSize() - 1; size >= 0; size--) {
            View viewKeyAt = c1737a.keyAt(size);
            if (viewKeyAt != null && m22988J(viewKeyAt) && (c21342iRemove = c1737a2.remove(viewKeyAt)) != null && m22988J(c21342iRemove.f73630b)) {
                this.f26502w.add(c1737a.removeAt(size));
                this.f26503x.add(c21342iRemove);
            }
        }
    }

    /* renamed from: N */
    public final void m22991N(C1737a<View, C21342i> c1737a, C1737a<View, C21342i> c1737a2, C1789y<View> c1789y, C1789y<View> c1789y2) {
        View viewM6284e;
        int iM6291l = c1789y.m6291l();
        for (int i14 = 0; i14 < iM6291l; i14++) {
            View viewM6292m = c1789y.m6292m(i14);
            if (viewM6292m != null && m22988J(viewM6292m) && (viewM6284e = c1789y2.m6284e(c1789y.m6287h(i14))) != null && m22988J(viewM6284e)) {
                C21342i c21342i = c1737a.get(viewM6292m);
                C21342i c21342i2 = c1737a2.get(viewM6284e);
                if (c21342i != null && c21342i2 != null) {
                    this.f26502w.add(c21342i);
                    this.f26503x.add(c21342i2);
                    c1737a.remove(viewM6292m);
                    c1737a2.remove(viewM6284e);
                }
            }
        }
    }

    /* renamed from: O */
    public final void m22992O(C1737a<View, C21342i> c1737a, C1737a<View, C21342i> c1737a2, C1737a<String, View> c1737a3, C1737a<String, View> c1737a4) {
        View view;
        int size = c1737a3.getSize();
        for (int i14 = 0; i14 < size; i14++) {
            View viewValueAt = c1737a3.valueAt(i14);
            if (viewValueAt != null && m22988J(viewValueAt) && (view = c1737a4.get(c1737a3.keyAt(i14))) != null && m22988J(view)) {
                C21342i c21342i = c1737a.get(viewValueAt);
                C21342i c21342i2 = c1737a2.get(view);
                if (c21342i != null && c21342i2 != null) {
                    this.f26502w.add(c21342i);
                    this.f26503x.add(c21342i2);
                    c1737a.remove(viewValueAt);
                    c1737a2.remove(view);
                }
            }
        }
    }

    /* renamed from: P */
    public final void m22993P(C21343j c21343j, C21343j c21343j2) {
        C1737a<View, C21342i> c1737a = new C1737a<>(c21343j.f73632a);
        C1737a<View, C21342i> c1737a2 = new C1737a<>(c21343j2.f73632a);
        int i14 = 0;
        while (true) {
            int[] iArr = this.f26501v;
            if (i14 >= iArr.length) {
                m23009d(c1737a, c1737a2);
                return;
            }
            int i15 = iArr[i14];
            if (i15 == 1) {
                m22990M(c1737a, c1737a2);
            } else if (i15 == 2) {
                m22992O(c1737a, c1737a2, c21343j.f73635d, c21343j2.f73635d);
            } else if (i15 == 3) {
                m22989L(c1737a, c1737a2, c21343j.f73633b, c21343j2.f73633b);
            } else if (i15 == 4) {
                m22991N(c1737a, c1737a2, c21343j.f73634c, c21343j2.f73634c);
            }
            i14++;
        }
    }

    /* renamed from: Q */
    public void mo22994Q(View view) {
        if (this.f26477C) {
            return;
        }
        for (int size = this.f26505z.size() - 1; size >= 0; size--) {
            C21334a.m62705b(this.f26505z.get(size));
        }
        ArrayList<g> arrayList = this.f26478D;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f26478D.clone();
            int size2 = arrayList2.size();
            for (int i14 = 0; i14 < size2; i14++) {
                ((g) arrayList2.get(i14)).mo22962c(this);
            }
        }
        this.f26476B = true;
    }

    /* renamed from: R */
    public void m22995R(ViewGroup viewGroup) {
        d dVar;
        this.f26502w = new ArrayList<>();
        this.f26503x = new ArrayList<>();
        m22993P(this.f26498s, this.f26499t);
        C1737a<Animator, d> c1737aM22978A = m22978A();
        int size = c1737aM22978A.getSize();
        InterfaceC21356w interfaceC21356wM62723d = C21349p.m62723d(viewGroup);
        for (int i14 = size - 1; i14 >= 0; i14--) {
            Animator animatorKeyAt = c1737aM22978A.keyAt(i14);
            if (animatorKeyAt != null && (dVar = c1737aM22978A.get(animatorKeyAt)) != null && dVar.f26509a != null && interfaceC21356wM62723d.equals(dVar.f26512d)) {
                C21342i c21342i = dVar.f26511c;
                View view = dVar.f26509a;
                C21342i c21342iM22986H = m22986H(view, true);
                C21342i c21342iM23025w = m23025w(view, true);
                if (c21342iM22986H == null && c21342iM23025w == null) {
                    c21342iM23025w = this.f26499t.f73632a.get(view);
                }
                if ((c21342iM22986H != null || c21342iM23025w != null) && dVar.f26513e.mo22987I(c21342i, c21342iM23025w)) {
                    if (animatorKeyAt.isRunning() || animatorKeyAt.isStarted()) {
                        animatorKeyAt.cancel();
                    } else {
                        c1737aM22978A.remove(animatorKeyAt);
                    }
                }
            }
        }
        mo23018o(viewGroup, this.f26498s, this.f26499t, this.f26502w, this.f26503x);
        mo23000W();
    }

    @NonNull
    /* renamed from: S */
    public AbstractC4806e mo22996S(@NonNull g gVar) {
        ArrayList<g> arrayList = this.f26478D;
        if (arrayList != null) {
            arrayList.remove(gVar);
            if (this.f26478D.size() == 0) {
                this.f26478D = null;
            }
        }
        return this;
    }

    @NonNull
    /* renamed from: T */
    public AbstractC4806e mo22997T(@NonNull View view) {
        this.f26488i.remove(view);
        return this;
    }

    /* renamed from: U */
    public void mo22998U(View view) {
        if (this.f26476B) {
            if (!this.f26477C) {
                for (int size = this.f26505z.size() - 1; size >= 0; size--) {
                    C21334a.m62706c(this.f26505z.get(size));
                }
                ArrayList<g> arrayList = this.f26478D;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f26478D.clone();
                    int size2 = arrayList2.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        ((g) arrayList2.get(i14)).mo22961a(this);
                    }
                }
            }
            this.f26476B = false;
        }
    }

    /* renamed from: V */
    public final void m22999V(Animator animator, C1737a<Animator, d> c1737a) {
        if (animator != null) {
            animator.addListener(new b(c1737a));
            m23012f(animator);
        }
    }

    /* renamed from: W */
    public void mo23000W() {
        m23010d0();
        C1737a<Animator, d> c1737aM22978A = m22978A();
        Iterator<Animator> it = this.f26479E.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (c1737aM22978A.containsKey(next)) {
                m23010d0();
                m22999V(next, c1737aM22978A);
            }
        }
        this.f26479E.clear();
        m23019p();
    }

    @NonNull
    /* renamed from: X */
    public AbstractC4806e mo23001X(long j14) {
        this.f26485f = j14;
        return this;
    }

    /* renamed from: Y */
    public void mo23002Y(f fVar) {
        this.f26480F = fVar;
    }

    @NonNull
    /* renamed from: Z */
    public AbstractC4806e mo23003Z(TimeInterpolator timeInterpolator) {
        this.f26486g = timeInterpolator;
        return this;
    }

    @NonNull
    /* renamed from: a */
    public AbstractC4806e mo23004a(@NonNull g gVar) {
        if (this.f26478D == null) {
            this.f26478D = new ArrayList<>();
        }
        this.f26478D.add(gVar);
        return this;
    }

    /* renamed from: a0 */
    public void mo23005a0(AbstractC21337d abstractC21337d) {
        if (abstractC21337d == null) {
            this.f26482H = f26473J;
        } else {
            this.f26482H = abstractC21337d;
        }
    }

    @NonNull
    /* renamed from: c */
    public AbstractC4806e mo23007c(@NonNull View view) {
        this.f26488i.add(view);
        return this;
    }

    @NonNull
    /* renamed from: c0 */
    public AbstractC4806e mo23008c0(long j14) {
        this.f26484e = j14;
        return this;
    }

    public void cancel() {
        for (int size = this.f26505z.size() - 1; size >= 0; size--) {
            this.f26505z.get(size).cancel();
        }
        ArrayList<g> arrayList = this.f26478D;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f26478D.clone();
        int size2 = arrayList2.size();
        for (int i14 = 0; i14 < size2; i14++) {
            ((g) arrayList2.get(i14)).mo22964e(this);
        }
    }

    /* renamed from: d */
    public final void m23009d(C1737a<View, C21342i> c1737a, C1737a<View, C21342i> c1737a2) {
        for (int i14 = 0; i14 < c1737a.getSize(); i14++) {
            C21342i c21342iValueAt = c1737a.valueAt(i14);
            if (m22988J(c21342iValueAt.f73630b)) {
                this.f26502w.add(c21342iValueAt);
                this.f26503x.add(null);
            }
        }
        for (int i15 = 0; i15 < c1737a2.getSize(); i15++) {
            C21342i c21342iValueAt2 = c1737a2.valueAt(i15);
            if (m22988J(c21342iValueAt2.f73630b)) {
                this.f26503x.add(c21342iValueAt2);
                this.f26502w.add(null);
            }
        }
    }

    /* renamed from: d0 */
    public void m23010d0() {
        if (this.f26475A == 0) {
            ArrayList<g> arrayList = this.f26478D;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f26478D.clone();
                int size = arrayList2.size();
                for (int i14 = 0; i14 < size; i14++) {
                    ((g) arrayList2.get(i14)).mo22974b(this);
                }
            }
            this.f26477C = false;
        }
        this.f26475A++;
    }

    /* renamed from: e0 */
    public String mo23011e0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f26485f != -1) {
            str2 = str2 + "dur(" + this.f26485f + ") ";
        }
        if (this.f26484e != -1) {
            str2 = str2 + "dly(" + this.f26484e + ") ";
        }
        if (this.f26486g != null) {
            str2 = str2 + "interp(" + this.f26486g + ") ";
        }
        if (this.f26487h.size() <= 0 && this.f26488i.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f26487h.size() > 0) {
            for (int i14 = 0; i14 < this.f26487h.size(); i14++) {
                if (i14 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f26487h.get(i14);
            }
        }
        if (this.f26488i.size() > 0) {
            for (int i15 = 0; i15 < this.f26488i.size(); i15++) {
                if (i15 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f26488i.get(i15);
            }
        }
        return str3 + ")";
    }

    /* renamed from: f */
    public void m23012f(Animator animator) {
        if (animator == null) {
            m23019p();
            return;
        }
        if (m23022t() >= 0) {
            animator.setDuration(m23022t());
        }
        if (m22981B() >= 0) {
            animator.setStartDelay(m22981B() + animator.getStartDelay());
        }
        if (m23024v() != null) {
            animator.setInterpolator(m23024v());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* renamed from: g */
    public abstract void mo22945g(@NonNull C21342i c21342i);

    /* renamed from: h */
    public final void m23013h(View view, boolean z14) {
        if (view == null) {
            return;
        }
        int id4 = view.getId();
        ArrayList<Integer> arrayList = this.f26491l;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id4))) {
            ArrayList<View> arrayList2 = this.f26492m;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f26493n;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        if (this.f26493n.get(i14).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C21342i c21342i = new C21342i(view);
                    if (z14) {
                        mo22947j(c21342i);
                    } else {
                        mo22945g(c21342i);
                    }
                    c21342i.f73631c.add(this);
                    mo23014i(c21342i);
                    if (z14) {
                        m22980e(this.f26498s, view, c21342i);
                    } else {
                        m22980e(this.f26499t, view, c21342i);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f26495p;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id4))) {
                        ArrayList<View> arrayList5 = this.f26496q;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f26497r;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i15 = 0; i15 < size2; i15++) {
                                    if (this.f26497r.get(i15).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
                                m23013h(viewGroup.getChildAt(i16), z14);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public abstract void mo22947j(@NonNull C21342i c21342i);

    /* renamed from: k */
    public void m23015k(ViewGroup viewGroup, boolean z14) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C1737a<String, String> c1737a;
        m23016l(z14);
        if ((this.f26487h.size() > 0 || this.f26488i.size() > 0) && (((arrayList = this.f26489j) == null || arrayList.isEmpty()) && ((arrayList2 = this.f26490k) == null || arrayList2.isEmpty()))) {
            for (int i14 = 0; i14 < this.f26487h.size(); i14++) {
                View viewFindViewById = viewGroup.findViewById(this.f26487h.get(i14).intValue());
                if (viewFindViewById != null) {
                    C21342i c21342i = new C21342i(viewFindViewById);
                    if (z14) {
                        mo22947j(c21342i);
                    } else {
                        mo22945g(c21342i);
                    }
                    c21342i.f73631c.add(this);
                    mo23014i(c21342i);
                    if (z14) {
                        m22980e(this.f26498s, viewFindViewById, c21342i);
                    } else {
                        m22980e(this.f26499t, viewFindViewById, c21342i);
                    }
                }
            }
            for (int i15 = 0; i15 < this.f26488i.size(); i15++) {
                View view = this.f26488i.get(i15);
                C21342i c21342i2 = new C21342i(view);
                if (z14) {
                    mo22947j(c21342i2);
                } else {
                    mo22945g(c21342i2);
                }
                c21342i2.f73631c.add(this);
                mo23014i(c21342i2);
                if (z14) {
                    m22980e(this.f26498s, view, c21342i2);
                } else {
                    m22980e(this.f26499t, view, c21342i2);
                }
            }
        } else {
            m23013h(viewGroup, z14);
        }
        if (z14 || (c1737a = this.f26481G) == null) {
            return;
        }
        int size = c1737a.getSize();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i16 = 0; i16 < size; i16++) {
            arrayList3.add(this.f26498s.f73635d.remove(this.f26481G.keyAt(i16)));
        }
        for (int i17 = 0; i17 < size; i17++) {
            View view2 = (View) arrayList3.get(i17);
            if (view2 != null) {
                this.f26498s.f73635d.put(this.f26481G.valueAt(i17), view2);
            }
        }
    }

    /* renamed from: l */
    public void m23016l(boolean z14) {
        if (z14) {
            this.f26498s.f73632a.clear();
            this.f26498s.f73633b.clear();
            this.f26498s.f73634c.m6281a();
        } else {
            this.f26499t.f73632a.clear();
            this.f26499t.f73633b.clear();
            this.f26499t.f73634c.m6281a();
        }
    }

    @Override // 
    /* renamed from: m */
    public AbstractC4806e clone() {
        try {
            AbstractC4806e abstractC4806e = (AbstractC4806e) super.clone();
            abstractC4806e.f26479E = new ArrayList<>();
            abstractC4806e.f26498s = new C21343j();
            abstractC4806e.f26499t = new C21343j();
            abstractC4806e.f26502w = null;
            abstractC4806e.f26503x = null;
            return abstractC4806e;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    /* renamed from: n */
    public Animator mo22948n(@NonNull ViewGroup viewGroup, C21342i c21342i, C21342i c21342i2) {
        return null;
    }

    /* renamed from: o */
    public void mo23018o(ViewGroup viewGroup, C21343j c21343j, C21343j c21343j2, ArrayList<C21342i> arrayList, ArrayList<C21342i> arrayList2) {
        View view;
        Animator animator;
        C21342i c21342i;
        View view2;
        Animator animator2;
        C1737a<Animator, d> c1737aM22978A = m22978A();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            C21342i c21342i2 = arrayList.get(i14);
            C21342i c21342i3 = arrayList2.get(i14);
            if (c21342i2 != null && !c21342i2.f73631c.contains(this)) {
                c21342i2 = null;
            }
            if (c21342i3 != null && !c21342i3.f73631c.contains(this)) {
                c21342i3 = null;
            }
            if ((c21342i2 != null || c21342i3 != null) && (c21342i2 == null || c21342i3 == null || mo22987I(c21342i2, c21342i3))) {
                Animator animatorMo22948n = mo22948n(viewGroup, c21342i2, c21342i3);
                if (animatorMo22948n != null) {
                    if (c21342i3 != null) {
                        View view3 = c21342i3.f73630b;
                        String[] strArrMo22943G = mo22943G();
                        if (strArrMo22943G != null && strArrMo22943G.length > 0) {
                            c21342i = new C21342i(view3);
                            C21342i c21342i4 = c21343j2.f73632a.get(view3);
                            if (c21342i4 != null) {
                                int i15 = 0;
                                while (i15 < strArrMo22943G.length) {
                                    Map<String, Object> map = c21342i.f73629a;
                                    String[] strArr = strArrMo22943G;
                                    String str = strArr[i15];
                                    map.put(str, c21342i4.f73629a.get(str));
                                    i15++;
                                    strArrMo22943G = strArr;
                                }
                            }
                            int size2 = c1737aM22978A.getSize();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size2) {
                                    view2 = view3;
                                    animator2 = animatorMo22948n;
                                    break;
                                }
                                d dVar = c1737aM22978A.get(c1737aM22978A.keyAt(i16));
                                if (dVar.f26511c != null && dVar.f26509a == view3) {
                                    view2 = view3;
                                    if (dVar.f26510b.equals(m23026x()) && dVar.f26511c.equals(c21342i)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i16++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = animatorMo22948n;
                            c21342i = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = c21342i2.f73630b;
                        animator = animatorMo22948n;
                        c21342i = null;
                    }
                    if (animator != null) {
                        c1737aM22978A.put(animator, new d(view, m23026x(), this, C21349p.m62723d(viewGroup), c21342i));
                        this.f26479E.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i17 = 0; i17 < sparseIntArray.size(); i17++) {
                Animator animator3 = this.f26479E.get(sparseIntArray.keyAt(i17));
                animator3.setStartDelay((sparseIntArray.valueAt(i17) - Long.MAX_VALUE) + animator3.getStartDelay());
            }
        }
    }

    /* renamed from: p */
    public void m23019p() {
        int i14 = this.f26475A - 1;
        this.f26475A = i14;
        if (i14 == 0) {
            ArrayList<g> arrayList = this.f26478D;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f26478D.clone();
                int size = arrayList2.size();
                for (int i15 = 0; i15 < size; i15++) {
                    ((g) arrayList2.get(i15)).mo22963d(this);
                }
            }
            for (int i16 = 0; i16 < this.f26498s.f73634c.m6291l(); i16++) {
                View viewM6292m = this.f26498s.f73634c.m6292m(i16);
                if (viewM6292m != null) {
                    C46023c1.m145041x0(viewM6292m, false);
                }
            }
            for (int i17 = 0; i17 < this.f26499t.f73634c.m6291l(); i17++) {
                View viewM6292m2 = this.f26499t.f73634c.m6292m(i17);
                if (viewM6292m2 != null) {
                    C46023c1.m145041x0(viewM6292m2, false);
                }
            }
            this.f26477C = true;
        }
    }

    @NonNull
    /* renamed from: q */
    public AbstractC4806e m23020q(@NonNull View view, boolean z14) {
        this.f26496q = m23021r(this.f26496q, view, z14);
        return this;
    }

    /* renamed from: r */
    public final ArrayList<View> m23021r(ArrayList<View> arrayList, View view, boolean z14) {
        return view != null ? z14 ? e.m23030a(arrayList, view) : e.m23031b(arrayList, view) : arrayList;
    }

    /* renamed from: t */
    public long m23022t() {
        return this.f26485f;
    }

    public String toString() {
        return mo23011e0("");
    }

    /* renamed from: u */
    public f m23023u() {
        return this.f26480F;
    }

    /* renamed from: v */
    public TimeInterpolator m23024v() {
        return this.f26486g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r5 = r5.f26503x;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r5 = r5.f26502w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        return r5.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        return null;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p172d8.C21342i m23025w(android.view.View r6, boolean r7) {
        /*
            r5 = this;
            androidx.transition.h r0 = r5.f26500u
            if (r0 == 0) goto L9
            d8.i r5 = r0.m23025w(r6, r7)
            return r5
        L9:
            if (r7 == 0) goto Le
            java.util.ArrayList<d8.i> r0 = r5.f26502w
            goto L10
        Le:
            java.util.ArrayList<d8.i> r0 = r5.f26503x
        L10:
            r1 = 0
            if (r0 != 0) goto L14
            return r1
        L14:
            int r2 = r0.size()
            r3 = 0
        L19:
            if (r3 >= r2) goto L2c
            java.lang.Object r4 = r0.get(r3)
            d8.i r4 = (p172d8.C21342i) r4
            if (r4 != 0) goto L24
            return r1
        L24:
            android.view.View r4 = r4.f73630b
            if (r4 != r6) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L19
        L2c:
            r3 = -1
        L2d:
            if (r3 < 0) goto L3d
            if (r7 == 0) goto L34
            java.util.ArrayList<d8.i> r5 = r5.f26503x
            goto L36
        L34:
            java.util.ArrayList<d8.i> r5 = r5.f26502w
        L36:
            java.lang.Object r5 = r5.get(r3)
            d8.i r5 = (p172d8.C21342i) r5
            return r5
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.AbstractC4806e.m23025w(android.view.View, boolean):d8.i");
    }

    @NonNull
    /* renamed from: x */
    public String m23026x() {
        return this.f26483d;
    }

    @NonNull
    /* renamed from: y */
    public AbstractC21337d m23027y() {
        return this.f26482H;
    }

    /* renamed from: z */
    public AbstractC21340g m23028z() {
        return null;
    }

    /* renamed from: b0 */
    public void mo23006b0(AbstractC21340g abstractC21340g) {
    }

    /* renamed from: i */
    public void mo23014i(C21342i c21342i) {
    }
}
