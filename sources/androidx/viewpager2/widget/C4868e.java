package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* compiled from: ScrollEventAdapter.java */
/* renamed from: androidx.viewpager2.widget.e */
/* loaded from: classes12.dex */
public final class C4868e extends RecyclerView.AbstractC4683u {

    /* renamed from: c */
    public ViewPager2.AbstractC4859i f26726c;

    /* renamed from: d */
    @NonNull
    public final ViewPager2 f26727d;

    /* renamed from: e */
    @NonNull
    public final RecyclerView f26728e;

    /* renamed from: f */
    @NonNull
    public final LinearLayoutManager f26729f;

    /* renamed from: g */
    public int f26730g;

    /* renamed from: h */
    public int f26731h;

    /* renamed from: i */
    public a f26732i;

    /* renamed from: j */
    public int f26733j;

    /* renamed from: k */
    public int f26734k;

    /* renamed from: l */
    public boolean f26735l;

    /* renamed from: m */
    public boolean f26736m;

    /* renamed from: n */
    public boolean f26737n;

    /* renamed from: o */
    public boolean f26738o;

    /* compiled from: ScrollEventAdapter.java */
    /* renamed from: androidx.viewpager2.widget.e$a */
    public static final class a {

        /* renamed from: a */
        public int f26739a;

        /* renamed from: b */
        public float f26740b;

        /* renamed from: c */
        public int f26741c;

        /* renamed from: a */
        public void m23253a() {
            this.f26739a = -1;
            this.f26740b = 0.0f;
            this.f26741c = 0;
        }
    }

    public C4868e(@NonNull ViewPager2 viewPager2) {
        this.f26727d = viewPager2;
        RecyclerView recyclerView = viewPager2.f26685m;
        this.f26728e = recyclerView;
        this.f26729f = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f26732i = new a();
        resetState();
    }

    private void resetState() {
        this.f26730g = 0;
        this.f26731h = 0;
        this.f26732i.m23253a();
        this.f26733j = -1;
        this.f26734k = -1;
        this.f26735l = false;
        this.f26736m = false;
        this.f26738o = false;
        this.f26737n = false;
    }

    /* renamed from: a */
    public final void m23239a(int i14, float f14, int i15) {
        ViewPager2.AbstractC4859i abstractC4859i = this.f26726c;
        if (abstractC4859i != null) {
            abstractC4859i.onPageScrolled(i14, f14, i15);
        }
    }

    /* renamed from: b */
    public final void m23240b(int i14) {
        ViewPager2.AbstractC4859i abstractC4859i = this.f26726c;
        if (abstractC4859i != null) {
            abstractC4859i.onPageSelected(i14);
        }
    }

    /* renamed from: c */
    public final void m23241c(int i14) {
        if ((this.f26730g == 3 && this.f26731h == 0) || this.f26731h == i14) {
            return;
        }
        this.f26731h = i14;
        ViewPager2.AbstractC4859i abstractC4859i = this.f26726c;
        if (abstractC4859i != null) {
            abstractC4859i.onPageScrollStateChanged(i14);
        }
    }

    /* renamed from: d */
    public final int m23242d() {
        return this.f26729f.findFirstVisibleItemPosition();
    }

    /* renamed from: e */
    public double m23243e() {
        m23252n();
        a aVar = this.f26732i;
        return aVar.f26739a + aVar.f26740b;
    }

    /* renamed from: f */
    public int m23244f() {
        return this.f26731h;
    }

    /* renamed from: g */
    public boolean m23245g() {
        return this.f26738o;
    }

    /* renamed from: h */
    public boolean m23246h() {
        return this.f26731h == 0;
    }

    /* renamed from: i */
    public final boolean m23247i() {
        int i14 = this.f26730g;
        return i14 == 1 || i14 == 4;
    }

    /* renamed from: j */
    public void m23248j() {
        this.f26737n = true;
    }

    /* renamed from: k */
    public void m23249k(int i14, boolean z14) {
        this.f26730g = z14 ? 2 : 3;
        this.f26738o = false;
        boolean z15 = this.f26734k != i14;
        this.f26734k = i14;
        m23241c(2);
        if (z15) {
            m23240b(i14);
        }
    }

    /* renamed from: l */
    public void m23250l(ViewPager2.AbstractC4859i abstractC4859i) {
        this.f26726c = abstractC4859i;
    }

    /* renamed from: m */
    public final void m23251m(boolean z14) {
        this.f26738o = z14;
        this.f26730g = z14 ? 4 : 1;
        int i14 = this.f26734k;
        if (i14 != -1) {
            this.f26733j = i14;
            this.f26734k = -1;
        } else if (this.f26733j == -1) {
            this.f26733j = m23242d();
        }
        m23241c(1);
    }

    /* renamed from: n */
    public final void m23252n() {
        int top;
        a aVar = this.f26732i;
        int iFindFirstVisibleItemPosition = this.f26729f.findFirstVisibleItemPosition();
        aVar.f26739a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            aVar.m23253a();
            return;
        }
        View viewFindViewByPosition = this.f26729f.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            aVar.m23253a();
            return;
        }
        int leftDecorationWidth = this.f26729f.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = this.f26729f.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = this.f26729f.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = this.f26729f.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        if (this.f26729f.getOrientation() == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.f26728e.getPaddingLeft();
            if (this.f26727d.m23186d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.f26728e.getPaddingTop();
        }
        int i14 = -top;
        aVar.f26741c = i14;
        if (i14 >= 0) {
            aVar.f26740b = height == 0 ? 0.0f : i14 / height;
        } else {
            if (!new C4864a(this.f26729f).m23231d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f26741c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i14) {
        if (!(this.f26730g == 1 && this.f26731h == 1) && i14 == 1) {
            m23251m(false);
            return;
        }
        if (m23247i() && i14 == 2) {
            if (this.f26736m) {
                m23241c(2);
                this.f26735l = true;
                return;
            }
            return;
        }
        if (m23247i() && i14 == 0) {
            m23252n();
            if (this.f26736m) {
                a aVar = this.f26732i;
                if (aVar.f26741c == 0) {
                    int i15 = this.f26733j;
                    int i16 = aVar.f26739a;
                    if (i15 != i16) {
                        m23240b(i16);
                    }
                }
            } else {
                int i17 = this.f26732i.f26739a;
                if (i17 != -1) {
                    m23239a(i17, 0.0f, 0);
                }
            }
            m23241c(0);
            resetState();
        }
        if (this.f26730g == 2 && i14 == 0 && this.f26737n) {
            m23252n();
            a aVar2 = this.f26732i;
            if (aVar2.f26741c == 0) {
                int i18 = this.f26734k;
                int i19 = aVar2.f26739a;
                if (i18 != i19) {
                    if (i19 == -1) {
                        i19 = 0;
                    }
                    m23240b(i19);
                }
                m23241c(0);
                resetState();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onScrolled(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f26736m = r4
            r3.m23252n()
            boolean r0 = r3.f26735l
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L37
            r3.f26735l = r2
            if (r6 > 0) goto L1f
            if (r6 != 0) goto L29
            if (r5 >= 0) goto L16
            r5 = r4
            goto L17
        L16:
            r5 = r2
        L17:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f26727d
            boolean r6 = r6.m23186d()
            if (r5 != r6) goto L29
        L1f:
            androidx.viewpager2.widget.e$a r5 = r3.f26732i
            int r6 = r5.f26741c
            if (r6 == 0) goto L29
            int r5 = r5.f26739a
            int r5 = r5 + r4
            goto L2d
        L29:
            androidx.viewpager2.widget.e$a r5 = r3.f26732i
            int r5 = r5.f26739a
        L2d:
            r3.f26734k = r5
            int r6 = r3.f26733j
            if (r6 == r5) goto L45
            r3.m23240b(r5)
            goto L45
        L37:
            int r5 = r3.f26730g
            if (r5 != 0) goto L45
            androidx.viewpager2.widget.e$a r5 = r3.f26732i
            int r5 = r5.f26739a
            if (r5 != r1) goto L42
            r5 = r2
        L42:
            r3.m23240b(r5)
        L45:
            androidx.viewpager2.widget.e$a r5 = r3.f26732i
            int r6 = r5.f26739a
            if (r6 != r1) goto L4c
            r6 = r2
        L4c:
            float r0 = r5.f26740b
            int r5 = r5.f26741c
            r3.m23239a(r6, r0, r5)
            androidx.viewpager2.widget.e$a r5 = r3.f26732i
            int r6 = r5.f26739a
            int r0 = r3.f26734k
            if (r6 == r0) goto L5d
            if (r0 != r1) goto L6b
        L5d:
            int r5 = r5.f26741c
            if (r5 != 0) goto L6b
            int r5 = r3.f26731h
            if (r5 == r4) goto L6b
            r3.m23241c(r2)
            r3.resetState()
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.C4868e.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
