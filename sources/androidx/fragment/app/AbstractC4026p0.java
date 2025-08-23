package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p308i3.C33546d;
import p423m3.C46023c1;
import p423m3.ViewTreeObserverOnPreDrawListenerC46062m0;

/* compiled from: FragmentTransitionImpl.java */
@SuppressLint({"UnknownNullness"})
/* renamed from: androidx.fragment.app.p0 */
/* loaded from: classes.dex */
public abstract class AbstractC4026p0 {

    /* compiled from: FragmentTransitionImpl.java */
    /* renamed from: androidx.fragment.app.p0$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f22275d;

        /* renamed from: e */
        public final /* synthetic */ ArrayList f22276e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList f22277f;

        /* renamed from: g */
        public final /* synthetic */ ArrayList f22278g;

        /* renamed from: h */
        public final /* synthetic */ ArrayList f22279h;

        public a(int i14, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
            this.f22275d = i14;
            this.f22276e = arrayList;
            this.f22277f = arrayList2;
            this.f22278g = arrayList3;
            this.f22279h = arrayList4;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i14 = 0; i14 < this.f22275d; i14++) {
                C46023c1.m144970H0((View) this.f22276e.get(i14), (String) this.f22277f.get(i14));
                C46023c1.m144970H0((View) this.f22278g.get(i14), (String) this.f22279h.get(i14));
            }
        }
    }

    /* renamed from: f */
    public static void m18418f(List<View> list, View view) {
        int size = list.size();
        if (m18419i(list, view, size)) {
            return;
        }
        if (C46023c1.m144969H(view) != null) {
            list.add(view);
        }
        for (int i14 = size; i14 < list.size(); i14++) {
            View view2 = list.get(i14);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i15 = 0; i15 < childCount; i15++) {
                    View childAt = viewGroup.getChildAt(i15);
                    if (!m18419i(list, childAt, size) && C46023c1.m144969H(childAt) != null) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public static boolean m18419i(List<View> list, View view, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (list.get(i15) == view) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public static boolean m18420l(List list) {
        return list == null || list.isEmpty();
    }

    /* renamed from: A */
    public abstract void mo18400A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    /* renamed from: B */
    public abstract Object mo18401B(Object obj);

    /* renamed from: a */
    public abstract void mo18403a(@NonNull Object obj, @NonNull View view);

    /* renamed from: b */
    public abstract void mo18404b(@NonNull Object obj, @NonNull ArrayList<View> arrayList);

    /* renamed from: e */
    public abstract void mo18405e(@NonNull ViewGroup viewGroup, Object obj);

    /* renamed from: g */
    public abstract boolean mo18406g(@NonNull Object obj);

    /* renamed from: h */
    public abstract Object mo18407h(Object obj);

    /* renamed from: j */
    public Object m18423j(@NonNull ViewGroup viewGroup, @NonNull Object obj) {
        return null;
    }

    /* renamed from: k */
    public void m18424k(View view, Rect rect) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r0[0], r0[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* renamed from: m */
    public boolean mo18408m() {
        if (!FragmentManager.m18064R0(4)) {
            return false;
        }
        Log.i("FragmentManager", "Older versions of AndroidX Transition do not support seeking. Add dependency on AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    /* renamed from: n */
    public boolean mo18409n(@NonNull Object obj) {
        return false;
    }

    /* renamed from: o */
    public abstract Object mo18410o(Object obj, Object obj2, Object obj3);

    /* renamed from: p */
    public abstract Object mo18411p(Object obj, Object obj2, Object obj3);

    /* renamed from: q */
    public ArrayList<String> m18425q(ArrayList<View> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = arrayList.get(i14);
            arrayList2.add(C46023c1.m144969H(view));
            C46023c1.m144970H0(view, null);
        }
        return arrayList2;
    }

    /* renamed from: r */
    public abstract void mo18412r(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList);

    /* renamed from: s */
    public abstract void mo18413s(@NonNull Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    /* renamed from: u */
    public abstract void mo18414u(@NonNull Object obj, @NonNull Rect rect);

    /* renamed from: v */
    public abstract void mo18415v(@NonNull Object obj, View view);

    /* renamed from: w */
    public void mo18416w(@NonNull Fragment fragment, @NonNull Object obj, @NonNull C33546d c33546d, @NonNull Runnable runnable) {
        m18427x(fragment, obj, c33546d, null, runnable);
    }

    /* renamed from: x */
    public void m18427x(@NonNull Fragment fragment, @NonNull Object obj, @NonNull C33546d c33546d, Runnable runnable, @NonNull Runnable runnable2) {
        runnable2.run();
    }

    /* renamed from: y */
    public void m18428y(View view, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayList<String> arrayList3, Map<String, String> map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = arrayList.get(i14);
            String strM144969H = C46023c1.m144969H(view2);
            arrayList4.add(strM144969H);
            if (strM144969H != null) {
                C46023c1.m144970H0(view2, null);
                String str = map.get(strM144969H);
                int i15 = 0;
                while (true) {
                    if (i15 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i15))) {
                        C46023c1.m144970H0(arrayList2.get(i15), strM144969H);
                        break;
                    }
                    i15++;
                }
            }
        }
        ViewTreeObserverOnPreDrawListenerC46062m0.m145328a(view, new a(size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    /* renamed from: z */
    public abstract void mo18417z(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList);

    /* renamed from: c */
    public void m18421c(@NonNull Object obj) {
    }

    /* renamed from: d */
    public void m18422d(@NonNull Object obj, @NonNull Runnable runnable) {
    }

    /* renamed from: t */
    public void m18426t(@NonNull Object obj, float f14) {
    }
}
