package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.DialogC1574p;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.C18818R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.C18966d;
import com.google.android.material.shape.MaterialShapeDrawable;
import nl3.C55414a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46079q1;
import p423m3.InterfaceC46050j0;
import p438n3.C53645j;

/* compiled from: BottomSheetDialog.java */
/* renamed from: com.google.android.material.bottomsheet.a */
/* loaded from: classes10.dex */
public class DialogC18873a extends DialogC1574p {

    /* renamed from: d */
    public BottomSheetBehavior<FrameLayout> f61640d;

    /* renamed from: e */
    public FrameLayout f61641e;

    /* renamed from: f */
    public CoordinatorLayout f61642f;

    /* renamed from: g */
    public FrameLayout f61643g;

    /* renamed from: h */
    public boolean f61644h;

    /* renamed from: i */
    public boolean f61645i;

    /* renamed from: j */
    public boolean f61646j;

    /* renamed from: k */
    public boolean f61647k;

    /* renamed from: l */
    public f f61648l;

    /* renamed from: m */
    public boolean f61649m;

    /* renamed from: n */
    @NonNull
    public BottomSheetBehavior.AbstractC18871f f61650n;

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: com.google.android.material.bottomsheet.a$a */
    public class a implements InterfaceC46050j0 {
        public a() {
        }

        @Override // p423m3.InterfaceC46050j0
        public C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
            if (DialogC18873a.this.f61648l != null) {
                DialogC18873a.this.f61640d.m50127T(DialogC18873a.this.f61648l);
            }
            if (c46032e2 != null) {
                DialogC18873a dialogC18873a = DialogC18873a.this;
                dialogC18873a.f61648l = new f(dialogC18873a.f61643g, c46032e2, null);
                DialogC18873a.this.f61648l.m50188e(DialogC18873a.this.getWindow());
                DialogC18873a.this.f61640d.m50155u(DialogC18873a.this.f61648l);
            }
            return c46032e2;
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: com.google.android.material.bottomsheet.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC18873a dialogC18873a = DialogC18873a.this;
            if (dialogC18873a.f61645i && dialogC18873a.isShowing() && DialogC18873a.this.m50185j()) {
                DialogC18873a.this.cancel();
            }
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: com.google.android.material.bottomsheet.a$c */
    public class c extends C46013a {
        public c() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            if (!DialogC18873a.this.f61645i) {
                c53645j.m168197m0(false);
            } else {
                c53645j.m168173a(Constants.DEFAULT_MAX_CACHE_SIZE);
                c53645j.m168197m0(true);
            }
        }

        @Override // p423m3.C46013a
        public boolean performAccessibilityAction(View view, int i14, Bundle bundle) {
            if (i14 == 1048576) {
                DialogC18873a dialogC18873a = DialogC18873a.this;
                if (dialogC18873a.f61645i) {
                    dialogC18873a.cancel();
                    return true;
                }
            }
            return super.performAccessibilityAction(view, i14, bundle);
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: com.google.android.material.bottomsheet.a$d */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: com.google.android.material.bottomsheet.a$f */
    public static class f extends BottomSheetBehavior.AbstractC18871f {

        /* renamed from: a */
        public final Boolean f61656a;

        /* renamed from: b */
        @NonNull
        public final C46032e2 f61657b;

        /* renamed from: c */
        public Window f61658c;

        /* renamed from: d */
        public boolean f61659d;

        public /* synthetic */ f(View view, C46032e2 c46032e2, a aVar) {
            this(view, c46032e2);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC18871f
        /* renamed from: a */
        public void mo50171a(@NonNull View view) {
            m50187d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC18871f
        /* renamed from: b */
        public void mo50172b(@NonNull View view, float f14) {
            m50187d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC18871f
        /* renamed from: c */
        public void mo50173c(@NonNull View view, int i14) {
            m50187d(view);
        }

        /* renamed from: d */
        public final void m50187d(View view) {
            if (view.getTop() < this.f61657b.m145185m()) {
                Window window = this.f61658c;
                if (window != null) {
                    Boolean bool = this.f61656a;
                    C18966d.m51073f(window, bool == null ? this.f61659d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.f61657b.m145185m() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.f61658c;
                if (window2 != null) {
                    C18966d.m51073f(window2, this.f61659d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        /* renamed from: e */
        public void m50188e(Window window) {
            if (this.f61658c == window) {
                return;
            }
            this.f61658c = window;
            if (window != null) {
                this.f61659d = C46079q1.m145379a(window, window.getDecorView()).m145423c();
            }
        }

        public f(@NonNull View view, @NonNull C46032e2 c46032e2) {
            this.f61657b = c46032e2;
            MaterialShapeDrawable materialShapeDrawableM50117J = BottomSheetBehavior.m50089G(view).m50117J();
            ColorStateList colorStateListM51315x = materialShapeDrawableM50117J != null ? materialShapeDrawableM50117J.m51315x() : C46023c1.m145026q(view);
            if (colorStateListM51315x != null) {
                this.f61656a = Boolean.valueOf(C55414a.m172604g(colorStateListM51315x.getDefaultColor()));
            } else if (view.getBackground() instanceof ColorDrawable) {
                this.f61656a = Boolean.valueOf(C55414a.m172604g(((ColorDrawable) view.getBackground()).getColor()));
            } else {
                this.f61656a = null;
            }
        }
    }

    public DialogC18873a(@NonNull Context context) {
        this(context, 0);
        this.f61649m = getContext().getTheme().obtainStyledAttributes(new int[]{C18818R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    public static int getThemeResId(@NonNull Context context, int i14) {
        if (i14 != 0) {
            return i14;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(C18818R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : C18818R.style.Theme_Design_Light_BottomSheetDialog;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorM50182g = m50182g();
        if (!this.f61644h || bottomSheetBehaviorM50182g.m50118K() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorM50182g.m50145l0(5);
        }
    }

    /* renamed from: f */
    public final FrameLayout m50181f() {
        if (this.f61641e == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), C18818R.layout.design_bottom_sheet_dialog, null);
            this.f61641e = frameLayout;
            this.f61642f = (CoordinatorLayout) frameLayout.findViewById(C18818R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f61641e.findViewById(C18818R.id.design_bottom_sheet);
            this.f61643g = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorM50089G = BottomSheetBehavior.m50089G(frameLayout2);
            this.f61640d = bottomSheetBehaviorM50089G;
            bottomSheetBehaviorM50089G.m50155u(this.f61650n);
            this.f61640d.m50137d0(this.f61645i);
        }
        return this.f61641e;
    }

    @NonNull
    /* renamed from: g */
    public BottomSheetBehavior<FrameLayout> m50182g() {
        if (this.f61640d == null) {
            m50181f();
        }
        return this.f61640d;
    }

    /* renamed from: h */
    public boolean m50183h() {
        return this.f61644h;
    }

    /* renamed from: i */
    public void m50184i() {
        this.f61640d.m50127T(this.f61650n);
    }

    /* renamed from: j */
    public boolean m50185j() {
        if (!this.f61647k) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.f61646j = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f61647k = true;
        }
        return this.f61646j;
    }

    /* renamed from: k */
    public final View m50186k(int i14, View view, ViewGroup.LayoutParams layoutParams) {
        m50181f();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f61641e.findViewById(C18818R.id.coordinator);
        if (i14 != 0 && view == null) {
            view = getLayoutInflater().inflate(i14, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f61649m) {
            C46023c1.m144960C0(this.f61643g, new a());
        }
        this.f61643g.removeAllViews();
        if (layoutParams == null) {
            this.f61643g.addView(view);
        } else {
            this.f61643g.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(C18818R.id.touch_outside).setOnClickListener(new b());
        C46023c1.m145021n0(this.f61643g, new c());
        this.f61643g.setOnTouchListener(new d());
        return this.f61641e;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z14 = this.f61649m && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f61641e;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z14);
            }
            CoordinatorLayout coordinatorLayout = this.f61642f;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z14);
            }
            C46079q1.m145380b(window, !z14);
            f fVar = this.f61648l;
            if (fVar != null) {
                fVar.m50188e(window);
            }
        }
    }

    @Override // androidx.appcompat.app.DialogC1574p, androidx.view.DialogC1512k, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        f fVar = this.f61648l;
        if (fVar != null) {
            fVar.m50188e(null);
        }
    }

    @Override // androidx.view.DialogC1512k, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f61640d;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m50118K() != 5) {
            return;
        }
        this.f61640d.m50145l0(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z14) {
        super.setCancelable(z14);
        if (this.f61645i != z14) {
            this.f61645i = z14;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f61640d;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m50137d0(z14);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z14) {
        super.setCanceledOnTouchOutside(z14);
        if (z14 && !this.f61645i) {
            this.f61645i = true;
        }
        this.f61646j = z14;
        this.f61647k = true;
    }

    @Override // androidx.appcompat.app.DialogC1574p, androidx.view.DialogC1512k, android.app.Dialog
    public void setContentView(int i14) {
        super.setContentView(m50186k(i14, null, null));
    }

    @Override // androidx.appcompat.app.DialogC1574p, androidx.view.DialogC1512k, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m50186k(0, view, null));
    }

    @Override // androidx.appcompat.app.DialogC1574p, androidx.view.DialogC1512k, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m50186k(0, view, layoutParams));
    }

    public DialogC18873a(@NonNull Context context, int i14) {
        super(context, getThemeResId(context, i14));
        this.f61645i = true;
        this.f61646j = true;
        this.f61650n = new e();
        supportRequestWindowFeature(1);
        this.f61649m = getContext().getTheme().obtainStyledAttributes(new int[]{C18818R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    /* compiled from: BottomSheetDialog.java */
    /* renamed from: com.google.android.material.bottomsheet.a$e */
    public class e extends BottomSheetBehavior.AbstractC18871f {
        public e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC18871f
        /* renamed from: c */
        public void mo50173c(@NonNull View view, int i14) {
            if (i14 == 5) {
                DialogC18873a.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC18871f
        /* renamed from: b */
        public void mo50172b(@NonNull View view, float f14) {
        }
    }
}
