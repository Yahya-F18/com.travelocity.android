package ue0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bumptech.glide.C8778R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import te0.InterfaceC72485d;
import xe0.C82587k;

/* compiled from: ViewTarget.java */
@Deprecated
/* renamed from: ue0.i */
/* loaded from: classes17.dex */
public abstract class AbstractC75552i<T extends View, Z> extends AbstractC75544a<Z> {

    /* renamed from: i */
    public static boolean f306101i;

    /* renamed from: j */
    public static int f306102j = C8778R.id.glide_custom_view_target_tag;

    /* renamed from: d */
    public final T f306103d;

    /* renamed from: e */
    public final a f306104e;

    /* renamed from: f */
    public View.OnAttachStateChangeListener f306105f;

    /* renamed from: g */
    public boolean f306106g;

    /* renamed from: h */
    public boolean f306107h;

    /* compiled from: ViewTarget.java */
    /* renamed from: ue0.i$a */
    public static final class a {

        /* renamed from: e */
        public static Integer f306108e;

        /* renamed from: a */
        public final View f306109a;

        /* renamed from: b */
        public final List<InterfaceC75550g> f306110b = new ArrayList();

        /* renamed from: c */
        public boolean f306111c;

        /* renamed from: d */
        public ViewTreeObserverOnPreDrawListenerC90187a f306112d;

        /* compiled from: ViewTarget.java */
        /* renamed from: ue0.i$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC90187a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: d */
            public final WeakReference<a> f306113d;

            public ViewTreeObserverOnPreDrawListenerC90187a(@NonNull a aVar) {
                this.f306113d = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f306113d.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m236773a();
                return true;
            }
        }

        public a(@NonNull View view) {
            this.f306109a = view;
        }

        /* renamed from: c */
        public static int m236772c(@NonNull Context context) {
            if (f306108e == null) {
                Display defaultDisplay = ((WindowManager) C82587k.m260876d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f306108e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f306108e.intValue();
        }

        /* renamed from: a */
        public void m236773a() {
            if (this.f306110b.isEmpty()) {
                return;
            }
            int iM236778g = m236778g();
            int iM236777f = m236777f();
            if (m236780i(iM236778g, iM236777f)) {
                m236781j(iM236778g, iM236777f);
                m236774b();
            }
        }

        /* renamed from: b */
        public void m236774b() {
            ViewTreeObserver viewTreeObserver = this.f306109a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f306112d);
            }
            this.f306112d = null;
            this.f306110b.clear();
        }

        /* renamed from: d */
        public void m236775d(@NonNull InterfaceC75550g interfaceC75550g) {
            int iM236778g = m236778g();
            int iM236777f = m236777f();
            if (m236780i(iM236778g, iM236777f)) {
                interfaceC75550g.mo35457e(iM236778g, iM236777f);
                return;
            }
            if (!this.f306110b.contains(interfaceC75550g)) {
                this.f306110b.add(interfaceC75550g);
            }
            if (this.f306112d == null) {
                ViewTreeObserver viewTreeObserver = this.f306109a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC90187a viewTreeObserverOnPreDrawListenerC90187a = new ViewTreeObserverOnPreDrawListenerC90187a(this);
                this.f306112d = viewTreeObserverOnPreDrawListenerC90187a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC90187a);
            }
        }

        /* renamed from: e */
        public final int m236776e(int i14, int i15, int i16) {
            int i17 = i15 - i16;
            if (i17 > 0) {
                return i17;
            }
            if (this.f306111c && this.f306109a.isLayoutRequested()) {
                return 0;
            }
            int i18 = i14 - i16;
            if (i18 > 0) {
                return i18;
            }
            if (this.f306109a.isLayoutRequested() || i15 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m236772c(this.f306109a.getContext());
        }

        /* renamed from: f */
        public final int m236777f() {
            int paddingTop = this.f306109a.getPaddingTop() + this.f306109a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f306109a.getLayoutParams();
            return m236776e(this.f306109a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        public final int m236778g() {
            int paddingLeft = this.f306109a.getPaddingLeft() + this.f306109a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f306109a.getLayoutParams();
            return m236776e(this.f306109a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        public final boolean m236779h(int i14) {
            return i14 > 0 || i14 == Integer.MIN_VALUE;
        }

        /* renamed from: i */
        public final boolean m236780i(int i14, int i15) {
            return m236779h(i14) && m236779h(i15);
        }

        /* renamed from: j */
        public final void m236781j(int i14, int i15) {
            Iterator it = new ArrayList(this.f306110b).iterator();
            while (it.hasNext()) {
                ((InterfaceC75550g) it.next()).mo35457e(i14, i15);
            }
        }

        /* renamed from: k */
        public void m236782k(@NonNull InterfaceC75550g interfaceC75550g) {
            this.f306110b.remove(interfaceC75550g);
        }
    }

    public AbstractC75552i(@NonNull T t14) {
        this.f306103d = (T) C82587k.m260876d(t14);
        this.f306104e = new a(t14);
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: a */
    public InterfaceC72485d mo236758a() {
        Object objM236767i = m236767i();
        if (objM236767i == null) {
            return null;
        }
        if (objM236767i instanceof InterfaceC72485d) {
            return (InterfaceC72485d) objM236767i;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: b */
    public void mo236759b(@NonNull InterfaceC75550g interfaceC75550g) {
        this.f306104e.m236775d(interfaceC75550g);
    }

    @Override // ue0.AbstractC75544a, ue0.InterfaceC75551h
    /* renamed from: c */
    public void mo35363c(Drawable drawable) {
        super.mo35363c(drawable);
        this.f306104e.m236774b();
        if (this.f306106g) {
            return;
        }
        m236770l();
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: e */
    public void mo236760e(@NonNull InterfaceC75550g interfaceC75550g) {
        this.f306104e.m236782k(interfaceC75550g);
    }

    @Override // ue0.AbstractC75544a, ue0.InterfaceC75551h
    /* renamed from: f */
    public void mo236754f(Drawable drawable) {
        super.mo236754f(drawable);
        m236769k();
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: g */
    public void mo236761g(InterfaceC72485d interfaceC72485d) {
        m236771m(interfaceC72485d);
    }

    /* renamed from: i */
    public final Object m236767i() {
        return this.f306103d.getTag(f306102j);
    }

    @NonNull
    /* renamed from: j */
    public T m236768j() {
        return this.f306103d;
    }

    /* renamed from: k */
    public final void m236769k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f306105f;
        if (onAttachStateChangeListener == null || this.f306107h) {
            return;
        }
        this.f306103d.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f306107h = true;
    }

    /* renamed from: l */
    public final void m236770l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f306105f;
        if (onAttachStateChangeListener == null || !this.f306107h) {
            return;
        }
        this.f306103d.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f306107h = false;
    }

    /* renamed from: m */
    public final void m236771m(Object obj) {
        f306101i = true;
        this.f306103d.setTag(f306102j, obj);
    }

    public String toString() {
        return "Target for: " + this.f306103d;
    }
}
