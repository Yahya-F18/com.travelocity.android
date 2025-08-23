package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.AbstractC1590a;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.C1596g;
import androidx.appcompat.view.menu.C1597h;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.view.menu.InterfaceC1599j;
import androidx.appcompat.view.menu.SubMenuC1601l;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import p167d3.C21209a;
import p330j.C35844a;
import p365k.InterfaceC38512e;
import p423m3.AbstractC46017b;

/* loaded from: classes.dex */
public class ActionMenuPresenter extends AbstractC1590a implements AbstractC46017b.a {

    /* renamed from: A */
    public final SparseBooleanArray f7938A;

    /* renamed from: B */
    public C1616d f7939B;

    /* renamed from: C */
    public C1613a f7940C;

    /* renamed from: D */
    public RunnableC1615c f7941D;

    /* renamed from: E */
    public C1614b f7942E;

    /* renamed from: F */
    public final C1617e f7943F;

    /* renamed from: G */
    public int f7944G;

    /* renamed from: n */
    public OverflowMenuButton f7945n;

    /* renamed from: o */
    public Drawable f7946o;

    /* renamed from: p */
    public boolean f7947p;

    /* renamed from: q */
    public boolean f7948q;

    /* renamed from: r */
    public boolean f7949r;

    /* renamed from: s */
    public int f7950s;

    /* renamed from: t */
    public int f7951t;

    /* renamed from: u */
    public int f7952u;

    /* renamed from: v */
    public boolean f7953v;

    /* renamed from: w */
    public boolean f7954w;

    /* renamed from: x */
    public boolean f7955x;

    /* renamed from: y */
    public boolean f7956y;

    /* renamed from: z */
    public int f7957z;

    public class OverflowMenuButton extends AppCompatImageView implements ActionMenuView.InterfaceC1618a {

        /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$OverflowMenuButton$a */
        public class C1611a extends AbstractViewOnTouchListenerC1711t {

            /* renamed from: m */
            public final /* synthetic */ ActionMenuPresenter f7959m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1611a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f7959m = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t
            /* renamed from: b */
            public InterfaceC38512e mo5155b() {
                C1616d c1616d = ActionMenuPresenter.this.f7939B;
                if (c1616d == null) {
                    return null;
                }
                return c1616d.m5313c();
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t
            /* renamed from: c */
            public boolean mo5156c() {
                ActionMenuPresenter.this.m5385K();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t
            /* renamed from: d */
            public boolean mo5388d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.f7941D != null) {
                    return false;
                }
                actionMenuPresenter.m5376B();
                return true;
            }
        }

        public OverflowMenuButton(Context context) {
            super(context, null, C1533R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C1699k0.m5742a(this, getContentDescription());
            setOnTouchListener(new C1611a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC1618a
        /* renamed from: a */
        public boolean mo5148a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC1618a
        /* renamed from: b */
        public boolean mo5149b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m5385K();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i14, int i15, int i16, int i17) {
            boolean frame = super.setFrame(i14, i15, i16, i17);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                C21209a.m62329l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1612a();

        /* renamed from: d */
        public int f7961d;

        /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$SavedState$a */
        public class C1612a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeInt(this.f7961d);
        }

        public SavedState(Parcel parcel) {
            this.f7961d = parcel.readInt();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$a */
    public class C1613a extends C1597h {
        public C1613a(Context context, SubMenuC1601l subMenuC1601l, View view) {
            super(context, subMenuC1601l, view, false, C1533R.attr.actionOverflowMenuStyle);
            if (!((C1596g) subMenuC1601l.getItem()).m5296l()) {
                View view2 = ActionMenuPresenter.this.f7945n;
                m5316f(view2 == null ? (View) ActionMenuPresenter.this.f7707l : view2);
            }
            m5320j(ActionMenuPresenter.this.f7943F);
        }

        @Override // androidx.appcompat.view.menu.C1597h
        /* renamed from: e */
        public void mo5315e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f7940C = null;
            actionMenuPresenter.f7944G = 0;
            super.mo5315e();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$b */
    public class C1614b extends ActionMenuItemView.AbstractC1586b {
        public C1614b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC1586b
        /* renamed from: a */
        public InterfaceC38512e mo5157a() {
            C1613a c1613a = ActionMenuPresenter.this.f7940C;
            if (c1613a != null) {
                return c1613a.m5313c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$c */
    public class RunnableC1615c implements Runnable {

        /* renamed from: d */
        public C1616d f7964d;

        public RunnableC1615c(C1616d c1616d) {
            this.f7964d = c1616d;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.f7701f != null) {
                ActionMenuPresenter.this.f7701f.m5257d();
            }
            View view = (View) ActionMenuPresenter.this.f7707l;
            if (view != null && view.getWindowToken() != null && this.f7964d.m5323m()) {
                ActionMenuPresenter.this.f7939B = this.f7964d;
            }
            ActionMenuPresenter.this.f7941D = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$d */
    public class C1616d extends C1597h {
        public C1616d(Context context, C1594e c1594e, View view, boolean z14) {
            super(context, c1594e, view, z14, C1533R.attr.actionOverflowMenuStyle);
            m5318h(8388613);
            m5320j(ActionMenuPresenter.this.f7943F);
        }

        @Override // androidx.appcompat.view.menu.C1597h
        /* renamed from: e */
        public void mo5315e() {
            if (ActionMenuPresenter.this.f7701f != null) {
                ActionMenuPresenter.this.f7701f.close();
            }
            ActionMenuPresenter.this.f7939B = null;
            super.mo5315e();
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuPresenter$e */
    public class C1617e implements InterfaceC1598i.a {
        public C1617e() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: b */
        public void mo4981b(@NonNull C1594e c1594e, boolean z14) {
            if (c1594e instanceof SubMenuC1601l) {
                c1594e.mo5228D().m5259e(false);
            }
            InterfaceC1598i.a aVarM5188m = ActionMenuPresenter.this.m5188m();
            if (aVarM5188m != null) {
                aVarM5188m.mo4981b(c1594e, z14);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: c */
        public boolean mo4982c(@NonNull C1594e c1594e) {
            if (c1594e == ActionMenuPresenter.this.f7701f) {
                return false;
            }
            ActionMenuPresenter.this.f7944G = ((SubMenuC1601l) c1594e).getItem().getItemId();
            InterfaceC1598i.a aVarM5188m = ActionMenuPresenter.this.m5188m();
            if (aVarM5188m != null) {
                return aVarM5188m.mo4982c(c1594e);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, C1533R.layout.abc_action_menu_layout, C1533R.layout.abc_action_menu_item_layout);
        this.f7938A = new SparseBooleanArray();
        this.f7943F = new C1617e();
    }

    /* renamed from: A */
    public Drawable m5375A() {
        OverflowMenuButton overflowMenuButton = this.f7945n;
        if (overflowMenuButton != null) {
            return overflowMenuButton.getDrawable();
        }
        if (this.f7947p) {
            return this.f7946o;
        }
        return null;
    }

    /* renamed from: B */
    public boolean m5376B() {
        Object obj;
        RunnableC1615c runnableC1615c = this.f7941D;
        if (runnableC1615c != null && (obj = this.f7707l) != null) {
            ((View) obj).removeCallbacks(runnableC1615c);
            this.f7941D = null;
            return true;
        }
        C1616d c1616d = this.f7939B;
        if (c1616d == null) {
            return false;
        }
        c1616d.m5312b();
        return true;
    }

    /* renamed from: C */
    public boolean m5377C() {
        C1613a c1613a = this.f7940C;
        if (c1613a == null) {
            return false;
        }
        c1613a.m5312b();
        return true;
    }

    /* renamed from: D */
    public boolean m5378D() {
        return this.f7941D != null || m5379E();
    }

    /* renamed from: E */
    public boolean m5379E() {
        C1616d c1616d = this.f7939B;
        return c1616d != null && c1616d.m5314d();
    }

    /* renamed from: F */
    public void m5380F(Configuration configuration) {
        if (!this.f7953v) {
            this.f7952u = C35844a.m107168b(this.f7700e).m107171d();
        }
        C1594e c1594e = this.f7701f;
        if (c1594e != null) {
            c1594e.m5236L(true);
        }
    }

    /* renamed from: G */
    public void m5381G(boolean z14) {
        this.f7956y = z14;
    }

    /* renamed from: H */
    public void m5382H(ActionMenuView actionMenuView) {
        this.f7707l = actionMenuView;
        actionMenuView.mo5158a(this.f7701f);
    }

    /* renamed from: I */
    public void m5383I(Drawable drawable) {
        OverflowMenuButton overflowMenuButton = this.f7945n;
        if (overflowMenuButton != null) {
            overflowMenuButton.setImageDrawable(drawable);
        } else {
            this.f7947p = true;
            this.f7946o = drawable;
        }
    }

    /* renamed from: J */
    public void m5384J(boolean z14) {
        this.f7948q = z14;
        this.f7949r = true;
    }

    /* renamed from: K */
    public boolean m5385K() {
        C1594e c1594e;
        if (!this.f7948q || m5379E() || (c1594e = this.f7701f) == null || this.f7707l == null || this.f7941D != null || c1594e.m5280z().isEmpty()) {
            return false;
        }
        RunnableC1615c runnableC1615c = new RunnableC1615c(new C1616d(this.f7700e, this.f7701f, this.f7945n, true));
        this.f7941D = runnableC1615c;
        ((View) this.f7707l).post(runnableC1615c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a, androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: b */
    public void mo5178b(C1594e c1594e, boolean z14) {
        m5386y();
        super.mo5178b(c1594e, z14);
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a
    /* renamed from: c */
    public void mo5179c(C1596g c1596g, InterfaceC1599j.a aVar) {
        aVar.mo5151d(c1596g, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f7707l);
        if (this.f7942E == null) {
            this.f7942E = new C1614b();
        }
        actionMenuItemView.setPopupCallback(this.f7942E);
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a, androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: e */
    public void mo5181e(boolean z14) {
        super.mo5181e(z14);
        ((View) this.f7707l).requestLayout();
        C1594e c1594e = this.f7701f;
        boolean z15 = false;
        if (c1594e != null) {
            ArrayList<C1596g> arrayListM5273s = c1594e.m5273s();
            int size = arrayListM5273s.size();
            for (int i14 = 0; i14 < size; i14++) {
                AbstractC46017b abstractC46017bMo5287b = arrayListM5273s.get(i14).mo5287b();
                if (abstractC46017bMo5287b != null) {
                    abstractC46017bMo5287b.m144932i(this);
                }
            }
        }
        C1594e c1594e2 = this.f7701f;
        ArrayList<C1596g> arrayListM5280z = c1594e2 != null ? c1594e2.m5280z() : null;
        if (this.f7948q && arrayListM5280z != null) {
            int size2 = arrayListM5280z.size();
            if (size2 == 1) {
                z15 = !arrayListM5280z.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z15 = true;
            }
        }
        if (z15) {
            if (this.f7945n == null) {
                this.f7945n = new OverflowMenuButton(this.f7699d);
            }
            ViewGroup viewGroup = (ViewGroup) this.f7945n.getParent();
            if (viewGroup != this.f7707l) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f7945n);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f7707l;
                actionMenuView.addView(this.f7945n, actionMenuView.m5395D());
            }
        } else {
            OverflowMenuButton overflowMenuButton = this.f7945n;
            if (overflowMenuButton != null) {
                Object parent = overflowMenuButton.getParent();
                Object obj = this.f7707l;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f7945n);
                }
            }
        }
        ((ActionMenuView) this.f7707l).setOverflowReserved(this.f7948q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: f */
    public boolean mo5201f() {
        ArrayList<C1596g> arrayListM5229E;
        int size;
        int i14;
        int iM5391J;
        boolean z14;
        int i15;
        ActionMenuPresenter actionMenuPresenter = this;
        C1594e c1594e = actionMenuPresenter.f7701f;
        View view = null;
        ?? r34 = 0;
        if (c1594e != null) {
            arrayListM5229E = c1594e.m5229E();
            size = arrayListM5229E.size();
        } else {
            arrayListM5229E = null;
            size = 0;
        }
        int i16 = actionMenuPresenter.f7952u;
        int i17 = actionMenuPresenter.f7951t;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f7707l;
        boolean z15 = false;
        int i18 = 0;
        int i19 = 0;
        for (int i24 = 0; i24 < size; i24++) {
            C1596g c1596g = arrayListM5229E.get(i24);
            if (c1596g.m5299o()) {
                i18++;
            } else if (c1596g.m5298n()) {
                i19++;
            } else {
                z15 = true;
            }
            if (actionMenuPresenter.f7956y && c1596g.isActionViewExpanded()) {
                i16 = 0;
            }
        }
        if (actionMenuPresenter.f7948q && (z15 || i19 + i18 > i16)) {
            i16--;
        }
        int i25 = i16 - i18;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f7938A;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f7954w) {
            int i26 = actionMenuPresenter.f7957z;
            iM5391J = i17 / i26;
            i14 = i26 + ((i17 % i26) / iM5391J);
        } else {
            i14 = 0;
            iM5391J = 0;
        }
        int i27 = 0;
        int i28 = 0;
        while (i27 < size) {
            C1596g c1596g2 = arrayListM5229E.get(i27);
            if (c1596g2.m5299o()) {
                View viewMo5189n = actionMenuPresenter.mo5189n(c1596g2, view, viewGroup);
                if (actionMenuPresenter.f7954w) {
                    iM5391J -= ActionMenuView.m5391J(viewMo5189n, i14, iM5391J, iMakeMeasureSpec, r34);
                } else {
                    viewMo5189n.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo5189n.getMeasuredWidth();
                i17 -= measuredWidth;
                if (i28 == 0) {
                    i28 = measuredWidth;
                }
                int groupId = c1596g2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c1596g2.m5305u(true);
                z14 = r34;
                i15 = size;
            } else if (c1596g2.m5298n()) {
                int groupId2 = c1596g2.getGroupId();
                boolean z16 = sparseBooleanArray.get(groupId2);
                boolean z17 = (i25 > 0 || z16) && i17 > 0 && (!actionMenuPresenter.f7954w || iM5391J > 0);
                boolean z18 = z17;
                i15 = size;
                if (z17) {
                    View viewMo5189n2 = actionMenuPresenter.mo5189n(c1596g2, null, viewGroup);
                    if (actionMenuPresenter.f7954w) {
                        int iM5391J2 = ActionMenuView.m5391J(viewMo5189n2, i14, iM5391J, iMakeMeasureSpec, 0);
                        iM5391J -= iM5391J2;
                        if (iM5391J2 == 0) {
                            z18 = false;
                        }
                    } else {
                        viewMo5189n2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z19 = z18;
                    int measuredWidth2 = viewMo5189n2.getMeasuredWidth();
                    i17 -= measuredWidth2;
                    if (i28 == 0) {
                        i28 = measuredWidth2;
                    }
                    z17 = z19 & (!actionMenuPresenter.f7954w ? i17 + i28 <= 0 : i17 < 0);
                }
                if (z17 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z16) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i29 = 0; i29 < i27; i29++) {
                        C1596g c1596g3 = arrayListM5229E.get(i29);
                        if (c1596g3.getGroupId() == groupId2) {
                            if (c1596g3.m5296l()) {
                                i25++;
                            }
                            c1596g3.m5305u(false);
                        }
                    }
                }
                if (z17) {
                    i25--;
                }
                c1596g2.m5305u(z17);
                z14 = false;
            } else {
                z14 = r34;
                i15 = size;
                c1596g2.m5305u(z14);
            }
            i27++;
            r34 = z14;
            size = i15;
            view = null;
            actionMenuPresenter = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a, androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: h */
    public void mo5183h(@NonNull Context context, C1594e c1594e) {
        super.mo5183h(context, c1594e);
        Resources resources = context.getResources();
        C35844a c35844aM107168b = C35844a.m107168b(context);
        if (!this.f7949r) {
            this.f7948q = c35844aM107168b.m107175h();
        }
        if (!this.f7955x) {
            this.f7950s = c35844aM107168b.m107170c();
        }
        if (!this.f7953v) {
            this.f7952u = c35844aM107168b.m107171d();
        }
        int measuredWidth = this.f7950s;
        if (this.f7948q) {
            if (this.f7945n == null) {
                OverflowMenuButton overflowMenuButton = new OverflowMenuButton(this.f7699d);
                this.f7945n = overflowMenuButton;
                if (this.f7947p) {
                    overflowMenuButton.setImageDrawable(this.f7946o);
                    this.f7946o = null;
                    this.f7947p = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f7945n.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f7945n.getMeasuredWidth();
        } else {
            this.f7945n = null;
        }
        this.f7951t = measuredWidth;
        this.f7957z = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a, androidx.appcompat.view.menu.InterfaceC1598i
    /* renamed from: j */
    public boolean mo5185j(SubMenuC1601l subMenuC1601l) {
        boolean z14 = false;
        if (!subMenuC1601l.hasVisibleItems()) {
            return false;
        }
        SubMenuC1601l subMenuC1601l2 = subMenuC1601l;
        while (subMenuC1601l2.m5326f0() != this.f7701f) {
            subMenuC1601l2 = (SubMenuC1601l) subMenuC1601l2.m5326f0();
        }
        View viewM5387z = m5387z(subMenuC1601l2.getItem());
        if (viewM5387z == null) {
            return false;
        }
        this.f7944G = subMenuC1601l.getItem().getItemId();
        int size = subMenuC1601l.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                break;
            }
            MenuItem item = subMenuC1601l.getItem(i14);
            if (item.isVisible() && item.getIcon() != null) {
                z14 = true;
                break;
            }
            i14++;
        }
        C1613a c1613a = new C1613a(this.f7700e, subMenuC1601l, viewM5387z);
        this.f7940C = c1613a;
        c1613a.m5317g(z14);
        this.f7940C.m5321k();
        super.mo5185j(subMenuC1601l);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a
    /* renamed from: l */
    public boolean mo5187l(ViewGroup viewGroup, int i14) {
        if (viewGroup.getChildAt(i14) == this.f7945n) {
            return false;
        }
        return super.mo5187l(viewGroup, i14);
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a
    /* renamed from: n */
    public View mo5189n(C1596g c1596g, View view, ViewGroup viewGroup) {
        View actionView = c1596g.getActionView();
        if (actionView == null || c1596g.m5294j()) {
            actionView = super.mo5189n(c1596g, view, viewGroup);
        }
        actionView.setVisibility(c1596g.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a
    /* renamed from: o */
    public InterfaceC1599j mo5190o(ViewGroup viewGroup) {
        InterfaceC1599j interfaceC1599j = this.f7707l;
        InterfaceC1599j interfaceC1599jMo5190o = super.mo5190o(viewGroup);
        if (interfaceC1599j != interfaceC1599jMo5190o) {
            ((ActionMenuView) interfaceC1599jMo5190o).setPresenter(this);
        }
        return interfaceC1599jMo5190o;
    }

    @Override // androidx.appcompat.view.menu.AbstractC1590a
    /* renamed from: q */
    public boolean mo5192q(int i14, C1596g c1596g) {
        return c1596g.m5296l();
    }

    /* renamed from: y */
    public boolean m5386y() {
        return m5377C() | m5376B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public final View m5387z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f7707l;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = viewGroup.getChildAt(i14);
            if ((childAt instanceof InterfaceC1599j.a) && ((InterfaceC1599j.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }
}
