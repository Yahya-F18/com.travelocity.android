package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ChildHelper.java */
/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: classes12.dex */
public class C4700f {

    /* renamed from: a */
    public final b f25886a;

    /* renamed from: e */
    public View f25890e;

    /* renamed from: d */
    public int f25889d = 0;

    /* renamed from: b */
    public final a f25887b = new a();

    /* renamed from: c */
    public final List<View> f25888c = new ArrayList();

    /* compiled from: ChildHelper.java */
    /* renamed from: androidx.recyclerview.widget.f$a */
    public static class a {

        /* renamed from: a */
        public long f25891a = 0;

        /* renamed from: b */
        public a f25892b;

        /* renamed from: a */
        public void m22494a(int i14) {
            if (i14 < 64) {
                this.f25891a &= ~(1 << i14);
                return;
            }
            a aVar = this.f25892b;
            if (aVar != null) {
                aVar.m22494a(i14 - 64);
            }
        }

        /* renamed from: b */
        public int m22495b(int i14) {
            a aVar = this.f25892b;
            if (aVar == null) {
                if (i14 >= 64) {
                    return Long.bitCount(this.f25891a);
                }
                return Long.bitCount(((1 << i14) - 1) & this.f25891a);
            }
            if (i14 >= 64) {
                return aVar.m22495b(i14 - 64) + Long.bitCount(this.f25891a);
            }
            return Long.bitCount(((1 << i14) - 1) & this.f25891a);
        }

        /* renamed from: c */
        public final void m22496c() {
            if (this.f25892b == null) {
                this.f25892b = new a();
            }
        }

        /* renamed from: d */
        public boolean m22497d(int i14) {
            if (i14 < 64) {
                return ((1 << i14) & this.f25891a) != 0;
            }
            m22496c();
            return this.f25892b.m22497d(i14 - 64);
        }

        /* renamed from: e */
        public void m22498e(int i14, boolean z14) {
            if (i14 >= 64) {
                m22496c();
                this.f25892b.m22498e(i14 - 64, z14);
                return;
            }
            long j14 = this.f25891a;
            boolean z15 = (Long.MIN_VALUE & j14) != 0;
            long j15 = (1 << i14) - 1;
            this.f25891a = ((j14 & (~j15)) << 1) | (j14 & j15);
            if (z14) {
                m22501h(i14);
            } else {
                m22494a(i14);
            }
            if (z15 || this.f25892b != null) {
                m22496c();
                this.f25892b.m22498e(0, z15);
            }
        }

        /* renamed from: f */
        public boolean m22499f(int i14) {
            if (i14 >= 64) {
                m22496c();
                return this.f25892b.m22499f(i14 - 64);
            }
            long j14 = 1 << i14;
            long j15 = this.f25891a;
            boolean z14 = (j15 & j14) != 0;
            long j16 = j15 & (~j14);
            this.f25891a = j16;
            long j17 = j14 - 1;
            this.f25891a = (j16 & j17) | Long.rotateRight((~j17) & j16, 1);
            a aVar = this.f25892b;
            if (aVar != null) {
                if (aVar.m22497d(0)) {
                    m22501h(63);
                }
                this.f25892b.m22499f(0);
            }
            return z14;
        }

        /* renamed from: g */
        public void m22500g() {
            this.f25891a = 0L;
            a aVar = this.f25892b;
            if (aVar != null) {
                aVar.m22500g();
            }
        }

        /* renamed from: h */
        public void m22501h(int i14) {
            if (i14 < 64) {
                this.f25891a |= 1 << i14;
            } else {
                m22496c();
                this.f25892b.m22501h(i14 - 64);
            }
        }

        public String toString() {
            if (this.f25892b == null) {
                return Long.toBinaryString(this.f25891a);
            }
            return this.f25892b.toString() + "xx" + Long.toBinaryString(this.f25891a);
        }
    }

    /* compiled from: ChildHelper.java */
    /* renamed from: androidx.recyclerview.widget.f$b */
    public interface b {
        /* renamed from: a */
        View mo22216a(int i14);

        /* renamed from: b */
        void mo22217b(View view);

        /* renamed from: c */
        int mo22218c();

        /* renamed from: d */
        RecyclerView.AbstractC4667e0 mo22219d(View view);

        /* renamed from: e */
        void mo22220e(View view, int i14);

        /* renamed from: f */
        void mo22221f();

        /* renamed from: g */
        void mo22222g(View view, int i14, ViewGroup.LayoutParams layoutParams);

        /* renamed from: h */
        void mo22223h(int i14);

        /* renamed from: i */
        int mo22224i(View view);

        /* renamed from: j */
        void mo22225j(View view);

        /* renamed from: k */
        void mo22226k(int i14);
    }

    public C4700f(b bVar) {
        this.f25886a = bVar;
    }

    /* renamed from: a */
    public void m22474a(View view, int i14, boolean z14) {
        int iMo22218c = i14 < 0 ? this.f25886a.mo22218c() : m22481h(i14);
        this.f25887b.m22498e(iMo22218c, z14);
        if (z14) {
            m22485l(view);
        }
        this.f25886a.mo22220e(view, iMo22218c);
    }

    /* renamed from: b */
    public void m22475b(View view, boolean z14) {
        m22474a(view, -1, z14);
    }

    /* renamed from: c */
    public void m22476c(View view, int i14, ViewGroup.LayoutParams layoutParams, boolean z14) {
        int iMo22218c = i14 < 0 ? this.f25886a.mo22218c() : m22481h(i14);
        this.f25887b.m22498e(iMo22218c, z14);
        if (z14) {
            m22485l(view);
        }
        this.f25886a.mo22222g(view, iMo22218c, layoutParams);
    }

    /* renamed from: d */
    public void m22477d(int i14) {
        int iM22481h = m22481h(i14);
        this.f25887b.m22499f(iM22481h);
        this.f25886a.mo22223h(iM22481h);
    }

    /* renamed from: e */
    public View m22478e(int i14) {
        int size = this.f25888c.size();
        for (int i15 = 0; i15 < size; i15++) {
            View view = this.f25888c.get(i15);
            RecyclerView.AbstractC4667e0 abstractC4667e0Mo22219d = this.f25886a.mo22219d(view);
            if (abstractC4667e0Mo22219d.getLayoutPosition() == i14 && !abstractC4667e0Mo22219d.isInvalid() && !abstractC4667e0Mo22219d.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: f */
    public View m22479f(int i14) {
        return this.f25886a.mo22216a(m22481h(i14));
    }

    /* renamed from: g */
    public int m22480g() {
        return this.f25886a.mo22218c() - this.f25888c.size();
    }

    /* renamed from: h */
    public final int m22481h(int i14) {
        if (i14 < 0) {
            return -1;
        }
        int iMo22218c = this.f25886a.mo22218c();
        int i15 = i14;
        while (i15 < iMo22218c) {
            int iM22495b = i14 - (i15 - this.f25887b.m22495b(i15));
            if (iM22495b == 0) {
                while (this.f25887b.m22497d(i15)) {
                    i15++;
                }
                return i15;
            }
            i15 += iM22495b;
        }
        return -1;
    }

    /* renamed from: i */
    public View m22482i(int i14) {
        return this.f25886a.mo22216a(i14);
    }

    /* renamed from: j */
    public int m22483j() {
        return this.f25886a.mo22218c();
    }

    /* renamed from: k */
    public void m22484k(View view) {
        int iMo22224i = this.f25886a.mo22224i(view);
        if (iMo22224i >= 0) {
            this.f25887b.m22501h(iMo22224i);
            m22485l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* renamed from: l */
    public final void m22485l(View view) {
        this.f25888c.add(view);
        this.f25886a.mo22217b(view);
    }

    /* renamed from: m */
    public int m22486m(View view) {
        int iMo22224i = this.f25886a.mo22224i(view);
        if (iMo22224i == -1 || this.f25887b.m22497d(iMo22224i)) {
            return -1;
        }
        return iMo22224i - this.f25887b.m22495b(iMo22224i);
    }

    /* renamed from: n */
    public boolean m22487n(View view) {
        return this.f25888c.contains(view);
    }

    /* renamed from: o */
    public void m22488o() {
        this.f25887b.m22500g();
        for (int size = this.f25888c.size() - 1; size >= 0; size--) {
            this.f25886a.mo22225j(this.f25888c.get(size));
            this.f25888c.remove(size);
        }
        this.f25886a.mo22221f();
    }

    /* renamed from: p */
    public void m22489p(View view) {
        int i14 = this.f25889d;
        if (i14 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i14 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            this.f25889d = 1;
            this.f25890e = view;
            int iMo22224i = this.f25886a.mo22224i(view);
            if (iMo22224i >= 0) {
                if (this.f25887b.m22499f(iMo22224i)) {
                    m22493t(view);
                }
                this.f25886a.mo22226k(iMo22224i);
            }
            this.f25889d = 0;
            this.f25890e = null;
        } catch (Throwable th4) {
            this.f25889d = 0;
            this.f25890e = null;
            throw th4;
        }
    }

    /* renamed from: q */
    public void m22490q(int i14) {
        int i15 = this.f25889d;
        if (i15 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i15 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iM22481h = m22481h(i14);
            View viewMo22216a = this.f25886a.mo22216a(iM22481h);
            if (viewMo22216a != null) {
                this.f25889d = 1;
                this.f25890e = viewMo22216a;
                if (this.f25887b.m22499f(iM22481h)) {
                    m22493t(viewMo22216a);
                }
                this.f25886a.mo22226k(iM22481h);
            }
            this.f25889d = 0;
            this.f25890e = null;
        } catch (Throwable th4) {
            this.f25889d = 0;
            this.f25890e = null;
            throw th4;
        }
    }

    /* renamed from: r */
    public boolean m22491r(View view) {
        int i14 = this.f25889d;
        if (i14 == 1) {
            if (this.f25890e == view) {
                return false;
            }
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
        }
        if (i14 == 2) {
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
        }
        try {
            this.f25889d = 2;
            int iMo22224i = this.f25886a.mo22224i(view);
            if (iMo22224i == -1) {
                m22493t(view);
                return true;
            }
            if (!this.f25887b.m22497d(iMo22224i)) {
                return false;
            }
            this.f25887b.m22499f(iMo22224i);
            m22493t(view);
            this.f25886a.mo22226k(iMo22224i);
            return true;
        } finally {
            this.f25889d = 0;
        }
    }

    /* renamed from: s */
    public void m22492s(View view) {
        int iMo22224i = this.f25886a.mo22224i(view);
        if (iMo22224i < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f25887b.m22497d(iMo22224i)) {
            this.f25887b.m22494a(iMo22224i);
            m22493t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    /* renamed from: t */
    public final boolean m22493t(View view) {
        if (!this.f25888c.remove(view)) {
            return false;
        }
        this.f25886a.mo22225j(view);
        return true;
    }

    public String toString() {
        return this.f25887b.toString() + ", hidden list:" + this.f25888c.size();
    }
}
