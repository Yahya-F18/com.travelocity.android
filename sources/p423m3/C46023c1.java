package p423m3;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.NonNull;
import androidx.collection.C1739a1;
import androidx.core.C3728R;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import p423m3.C46013a;
import p423m3.C46032e2;
import p423m3.C46083r1;
import p438n3.C53645j;
import p438n3.InterfaceC53648m;
import p503p3.C59377a;
import p526q3.C61887a;

/* compiled from: ViewCompat.java */
@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: m3.c1 */
/* loaded from: classes.dex */
public class C46023c1 {

    /* renamed from: a */
    public static WeakHashMap<View, C46063m1> f184947a;

    /* renamed from: b */
    public static final int[] f184948b = {C3728R.id.accessibility_custom_action_0, C3728R.id.accessibility_custom_action_1, C3728R.id.accessibility_custom_action_2, C3728R.id.accessibility_custom_action_3, C3728R.id.accessibility_custom_action_4, C3728R.id.accessibility_custom_action_5, C3728R.id.accessibility_custom_action_6, C3728R.id.accessibility_custom_action_7, C3728R.id.accessibility_custom_action_8, C3728R.id.accessibility_custom_action_9, C3728R.id.accessibility_custom_action_10, C3728R.id.accessibility_custom_action_11, C3728R.id.accessibility_custom_action_12, C3728R.id.accessibility_custom_action_13, C3728R.id.accessibility_custom_action_14, C3728R.id.accessibility_custom_action_15, C3728R.id.accessibility_custom_action_16, C3728R.id.accessibility_custom_action_17, C3728R.id.accessibility_custom_action_18, C3728R.id.accessibility_custom_action_19, C3728R.id.accessibility_custom_action_20, C3728R.id.accessibility_custom_action_21, C3728R.id.accessibility_custom_action_22, C3728R.id.accessibility_custom_action_23, C3728R.id.accessibility_custom_action_24, C3728R.id.accessibility_custom_action_25, C3728R.id.accessibility_custom_action_26, C3728R.id.accessibility_custom_action_27, C3728R.id.accessibility_custom_action_28, C3728R.id.accessibility_custom_action_29, C3728R.id.accessibility_custom_action_30, C3728R.id.accessibility_custom_action_31};

    /* renamed from: c */
    public static final InterfaceC46058l0 f184949c = new InterfaceC46058l0() { // from class: m3.b1
        @Override // p423m3.InterfaceC46058l0
        public final C46025d onReceiveContent(C46025d c46025d) {
            return C46023c1.m144994a(c46025d);
        }
    };

    /* renamed from: d */
    public static final e f184950d = new e();

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$a */
    public class a extends f<Boolean> {
        public a(int i14, Class cls, int i15) {
            super(i14, cls, i15);
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo145046c(@NonNull View view) {
            return Boolean.valueOf(l.m145127d(view));
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo145047d(@NonNull View view, Boolean bool) {
            l.m145133j(view, bool.booleanValue());
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo145048g(Boolean bool, Boolean bool2) {
            return !m145065a(bool, bool2);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$b */
    public class b extends f<CharSequence> {
        public b(int i14, Class cls, int i15, int i16) {
            super(i14, cls, i15, i16);
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo145046c(View view) {
            return l.m145125b(view);
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo145047d(View view, CharSequence charSequence) {
            l.m145131h(view, charSequence);
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo145048g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$c */
    public class c extends f<CharSequence> {
        public c(int i14, Class cls, int i15, int i16) {
            super(i14, cls, i15, i16);
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo145046c(View view) {
            return n.m145141b(view);
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo145047d(View view, CharSequence charSequence) {
            n.m145145f(view, charSequence);
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo145048g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$d */
    public class d extends f<Boolean> {
        public d(int i14, Class cls, int i15) {
            super(i14, cls, i15);
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo145046c(View view) {
            return Boolean.valueOf(l.m145126c(view));
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo145047d(View view, Boolean bool) {
            l.m145130g(view, bool.booleanValue());
        }

        @Override // p423m3.C46023c1.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo145048g(Boolean bool, Boolean bool2) {
            return !m145065a(bool, bool2);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$f */
    public static abstract class f<T> {

        /* renamed from: a */
        public final int f184952a;

        /* renamed from: b */
        public final Class<T> f184953b;

        /* renamed from: c */
        public final int f184954c;

        /* renamed from: d */
        public final int f184955d;

        public f(int i14, Class<T> cls, int i15) {
            this(i14, cls, 0, i15);
        }

        /* renamed from: a */
        public boolean m145065a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* renamed from: b */
        public final boolean m145066b() {
            return Build.VERSION.SDK_INT >= this.f184954c;
        }

        /* renamed from: c */
        public abstract T mo145046c(View view);

        /* renamed from: d */
        public abstract void mo145047d(View view, T t14);

        /* renamed from: e */
        public T m145067e(View view) {
            if (m145066b()) {
                return mo145046c(view);
            }
            T t14 = (T) view.getTag(this.f184952a);
            if (this.f184953b.isInstance(t14)) {
                return t14;
            }
            return null;
        }

        /* renamed from: f */
        public void m145068f(View view, T t14) {
            if (m145066b()) {
                mo145047d(view, t14);
            } else if (mo145048g(m145067e(view), t14)) {
                C46023c1.m145012j(view);
                view.setTag(this.f184952a, t14);
                C46023c1.m144990W(view, this.f184955d);
            }
        }

        /* renamed from: g */
        public abstract boolean mo145048g(T t14, T t15);

        public f(int i14, Class<T> cls, int i15, int i16) {
            this.f184952a = i14;
            this.f184953b = cls;
            this.f184955d = i15;
            this.f184954c = i16;
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$g */
    public static class g {
        /* renamed from: a */
        public static WindowInsets m145069a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        /* renamed from: b */
        public static WindowInsets m145070b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        /* renamed from: c */
        public static void m145071c(View view) {
            view.requestApplyInsets();
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$h */
    public static class h {

        /* compiled from: ViewCompat.java */
        /* renamed from: m3.c1$h$a */
        public class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a */
            public C46032e2 f184956a = null;

            /* renamed from: b */
            public final /* synthetic */ View f184957b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC46050j0 f184958c;

            public a(View view, InterfaceC46050j0 interfaceC46050j0) {
                this.f184957b = view;
                this.f184958c = interfaceC46050j0;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C46032e2 c46032e2M145172y = C46032e2.m145172y(windowInsets, view);
                int i14 = Build.VERSION.SDK_INT;
                if (i14 < 30) {
                    h.m145072a(windowInsets, this.f184957b);
                    if (c46032e2M145172y.equals(this.f184956a)) {
                        return this.f184958c.onApplyWindowInsets(view, c46032e2M145172y).m145194w();
                    }
                }
                this.f184956a = c46032e2M145172y;
                C46032e2 c46032e2OnApplyWindowInsets = this.f184958c.onApplyWindowInsets(view, c46032e2M145172y);
                if (i14 >= 30) {
                    return c46032e2OnApplyWindowInsets.m145194w();
                }
                C46023c1.m145015k0(view);
                return c46032e2OnApplyWindowInsets.m145194w();
            }
        }

        /* renamed from: a */
        public static void m145072a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(C3728R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        /* renamed from: b */
        public static C46032e2 m145073b(@NonNull View view, @NonNull C46032e2 c46032e2, @NonNull Rect rect) {
            WindowInsets windowInsetsM145194w = c46032e2.m145194w();
            if (windowInsetsM145194w != null) {
                return C46032e2.m145172y(view.computeSystemWindowInsets(windowInsetsM145194w, rect), view);
            }
            rect.setEmpty();
            return c46032e2;
        }

        /* renamed from: c */
        public static boolean m145074c(@NonNull View view, float f14, float f15, boolean z14) {
            return view.dispatchNestedFling(f14, f15, z14);
        }

        /* renamed from: d */
        public static boolean m145075d(@NonNull View view, float f14, float f15) {
            return view.dispatchNestedPreFling(f14, f15);
        }

        /* renamed from: e */
        public static boolean m145076e(View view, int i14, int i15, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i14, i15, iArr, iArr2);
        }

        /* renamed from: f */
        public static boolean m145077f(View view, int i14, int i15, int i16, int i17, int[] iArr) {
            return view.dispatchNestedScroll(i14, i15, i16, i17, iArr);
        }

        /* renamed from: g */
        public static ColorStateList m145078g(View view) {
            return view.getBackgroundTintList();
        }

        /* renamed from: h */
        public static PorterDuff.Mode m145079h(View view) {
            return view.getBackgroundTintMode();
        }

        /* renamed from: i */
        public static float m145080i(View view) {
            return view.getElevation();
        }

        /* renamed from: j */
        public static C46032e2 m145081j(@NonNull View view) {
            return C46032e2.a.m145195a(view);
        }

        /* renamed from: k */
        public static String m145082k(View view) {
            return view.getTransitionName();
        }

        /* renamed from: l */
        public static float m145083l(View view) {
            return view.getTranslationZ();
        }

        /* renamed from: m */
        public static float m145084m(@NonNull View view) {
            return view.getZ();
        }

        /* renamed from: n */
        public static boolean m145085n(View view) {
            return view.hasNestedScrollingParent();
        }

        /* renamed from: o */
        public static boolean m145086o(View view) {
            return view.isImportantForAccessibility();
        }

        /* renamed from: p */
        public static boolean m145087p(View view) {
            return view.isNestedScrollingEnabled();
        }

        /* renamed from: q */
        public static void m145088q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        /* renamed from: r */
        public static void m145089r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        /* renamed from: s */
        public static void m145090s(View view, float f14) {
            view.setElevation(f14);
        }

        /* renamed from: t */
        public static void m145091t(View view, boolean z14) {
            view.setNestedScrollingEnabled(z14);
        }

        /* renamed from: u */
        public static void m145092u(@NonNull View view, InterfaceC46050j0 interfaceC46050j0) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(C3728R.id.tag_on_apply_window_listener, interfaceC46050j0);
            }
            if (interfaceC46050j0 == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(C3728R.id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, interfaceC46050j0));
            }
        }

        /* renamed from: v */
        public static void m145093v(View view, String str) {
            view.setTransitionName(str);
        }

        /* renamed from: w */
        public static void m145094w(View view, float f14) {
            view.setTranslationZ(f14);
        }

        /* renamed from: x */
        public static void m145095x(@NonNull View view, float f14) {
            view.setZ(f14);
        }

        /* renamed from: y */
        public static boolean m145096y(View view, int i14) {
            return view.startNestedScroll(i14);
        }

        /* renamed from: z */
        public static void m145097z(View view) {
            view.stopNestedScroll();
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$i */
    public static class i {
        /* renamed from: a */
        public static C46032e2 m145098a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C46032e2 c46032e2M145171x = C46032e2.m145171x(rootWindowInsets);
            c46032e2M145171x.m145193v(c46032e2M145171x);
            c46032e2M145171x.m145176d(view.getRootView());
            return c46032e2M145171x;
        }

        /* renamed from: b */
        public static int m145099b(@NonNull View view) {
            return view.getScrollIndicators();
        }

        /* renamed from: c */
        public static void m145100c(@NonNull View view, int i14) {
            view.setScrollIndicators(i14);
        }

        /* renamed from: d */
        public static void m145101d(@NonNull View view, int i14, int i15) {
            view.setScrollIndicators(i14, i15);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$j */
    public static class j {
        /* renamed from: a */
        public static void m145102a(@NonNull View view) {
            view.cancelDragAndDrop();
        }

        /* renamed from: b */
        public static void m145103b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        /* renamed from: c */
        public static void m145104c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        /* renamed from: d */
        public static void m145105d(@NonNull View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        /* renamed from: e */
        public static boolean m145106e(@NonNull View view, ClipData clipData, @NonNull View.DragShadowBuilder dragShadowBuilder, Object obj, int i14) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i14);
        }

        /* renamed from: f */
        public static void m145107f(@NonNull View view, @NonNull View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$k */
    public static class k {
        /* renamed from: a */
        public static void m145108a(@NonNull View view, Collection<View> collection, int i14) {
            view.addKeyboardNavigationClusters(collection, i14);
        }

        /* renamed from: b */
        public static AutofillId m145109b(View view) {
            return view.getAutofillId();
        }

        /* renamed from: c */
        public static int m145110c(View view) {
            return view.getImportantForAutofill();
        }

        /* renamed from: d */
        public static int m145111d(@NonNull View view) {
            return view.getNextClusterForwardId();
        }

        /* renamed from: e */
        public static boolean m145112e(@NonNull View view) {
            return view.hasExplicitFocusable();
        }

        /* renamed from: f */
        public static boolean m145113f(@NonNull View view) {
            return view.isFocusedByDefault();
        }

        /* renamed from: g */
        public static boolean m145114g(View view) {
            return view.isImportantForAutofill();
        }

        /* renamed from: h */
        public static boolean m145115h(@NonNull View view) {
            return view.isKeyboardNavigationCluster();
        }

        /* renamed from: i */
        public static View m145116i(@NonNull View view, View view2, int i14) {
            return view.keyboardNavigationClusterSearch(view2, i14);
        }

        /* renamed from: j */
        public static boolean m145117j(@NonNull View view) {
            return view.restoreDefaultFocus();
        }

        /* renamed from: k */
        public static void m145118k(@NonNull View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        /* renamed from: l */
        public static void m145119l(@NonNull View view, boolean z14) {
            view.setFocusedByDefault(z14);
        }

        /* renamed from: m */
        public static void m145120m(View view, int i14) {
            view.setImportantForAutofill(i14);
        }

        /* renamed from: n */
        public static void m145121n(@NonNull View view, boolean z14) {
            view.setKeyboardNavigationCluster(z14);
        }

        /* renamed from: o */
        public static void m145122o(View view, int i14) {
            view.setNextClusterForwardId(i14);
        }

        /* renamed from: p */
        public static void m145123p(@NonNull View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$l */
    public static class l {
        /* renamed from: a */
        public static void m145124a(@NonNull View view, @NonNull final q qVar) {
            C1739a1 c1739a1 = (C1739a1) view.getTag(C3728R.id.tag_unhandled_key_listeners);
            if (c1739a1 == null) {
                c1739a1 = new C1739a1();
                view.setTag(C3728R.id.tag_unhandled_key_listeners, c1739a1);
            }
            Objects.requireNonNull(qVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: m3.d1
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return qVar.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            c1739a1.put(qVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        /* renamed from: b */
        public static CharSequence m145125b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        /* renamed from: c */
        public static boolean m145126c(View view) {
            return view.isAccessibilityHeading();
        }

        /* renamed from: d */
        public static boolean m145127d(View view) {
            return view.isScreenReaderFocusable();
        }

        /* renamed from: e */
        public static void m145128e(@NonNull View view, @NonNull q qVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            C1739a1 c1739a1 = (C1739a1) view.getTag(C3728R.id.tag_unhandled_key_listeners);
            if (c1739a1 == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) c1739a1.get(qVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        /* renamed from: f */
        public static <T> T m145129f(View view, int i14) {
            return (T) view.requireViewById(i14);
        }

        /* renamed from: g */
        public static void m145130g(View view, boolean z14) {
            view.setAccessibilityHeading(z14);
        }

        /* renamed from: h */
        public static void m145131h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        /* renamed from: i */
        public static void m145132i(View view, C59377a c59377a) {
            view.setAutofillId(null);
        }

        /* renamed from: j */
        public static void m145133j(View view, boolean z14) {
            view.setScreenReaderFocusable(z14);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$m */
    public static class m {
        /* renamed from: a */
        public static View.AccessibilityDelegate m145134a(View view) {
            return view.getAccessibilityDelegate();
        }

        /* renamed from: b */
        public static ContentCaptureSession m145135b(View view) {
            return view.getContentCaptureSession();
        }

        /* renamed from: c */
        public static List<Rect> m145136c(View view) {
            return view.getSystemGestureExclusionRects();
        }

        /* renamed from: d */
        public static void m145137d(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, AttributeSet attributeSet, @NonNull TypedArray typedArray, int i14, int i15) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i14, i15);
        }

        /* renamed from: e */
        public static void m145138e(View view, C61887a c61887a) {
            view.setContentCaptureSession(null);
        }

        /* renamed from: f */
        public static void m145139f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$n */
    public static class n {
        /* renamed from: a */
        public static int m145140a(View view) {
            return view.getImportantForContentCapture();
        }

        /* renamed from: b */
        public static CharSequence m145141b(View view) {
            return view.getStateDescription();
        }

        /* renamed from: c */
        public static C46084r2 m145142c(@NonNull View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return C46084r2.m145420g(windowInsetsController);
            }
            return null;
        }

        /* renamed from: d */
        public static boolean m145143d(View view) {
            return view.isImportantForContentCapture();
        }

        /* renamed from: e */
        public static void m145144e(View view, int i14) {
            view.setImportantForContentCapture(i14);
        }

        /* renamed from: f */
        public static void m145145f(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$o */
    public static final class o {
        /* renamed from: a */
        public static String[] m145146a(@NonNull View view) {
            return view.getReceiveContentMimeTypes();
        }

        /* renamed from: b */
        public static C46025d m145147b(@NonNull View view, @NonNull C46025d c46025d) {
            ContentInfo contentInfoM145156f = c46025d.m145156f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM145156f);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoM145156f ? c46025d : C46025d.m145152g(contentInfoPerformReceiveContent);
        }

        /* renamed from: c */
        public static void m145148c(@NonNull View view, String[] strArr, InterfaceC46054k0 interfaceC46054k0) {
            if (interfaceC46054k0 == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new p(interfaceC46054k0));
            }
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$p */
    public static final class p implements OnReceiveContentListener {

        /* renamed from: a */
        @NonNull
        public final InterfaceC46054k0 f184959a;

        public p(@NonNull InterfaceC46054k0 interfaceC46054k0) {
            this.f184959a = interfaceC46054k0;
        }

        public ContentInfo onReceiveContent(@NonNull View view, @NonNull ContentInfo contentInfo) {
            C46025d c46025dM145152g = C46025d.m145152g(contentInfo);
            C46025d c46025dMo16665a = this.f184959a.mo16665a(view, c46025dM145152g);
            if (c46025dMo16665a == null) {
                return null;
            }
            return c46025dMo16665a == c46025dM145152g ? contentInfo : c46025dMo16665a.m145156f();
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$q */
    public interface q {
        boolean onUnhandledKeyEvent(@NonNull View view, @NonNull KeyEvent keyEvent);
    }

    @Deprecated
    /* renamed from: A */
    public static int m144955A(@NonNull View view) {
        return view.getMinimumHeight();
    }

    /* renamed from: A0 */
    public static void m144956A0(@NonNull View view, int i14) {
        k.m145120m(view, i14);
    }

    @Deprecated
    /* renamed from: B */
    public static int m144957B(@NonNull View view) {
        return view.getMinimumWidth();
    }

    @Deprecated
    /* renamed from: B0 */
    public static void m144958B0(@NonNull View view, int i14) {
        view.setLabelFor(i14);
    }

    /* renamed from: C */
    public static String[] m144959C(@NonNull View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.m145146a(view) : (String[]) view.getTag(C3728R.id.tag_on_receive_content_mime_types);
    }

    /* renamed from: C0 */
    public static void m144960C0(@NonNull View view, InterfaceC46050j0 interfaceC46050j0) {
        h.m145092u(view, interfaceC46050j0);
    }

    @Deprecated
    /* renamed from: D */
    public static int m144961D(@NonNull View view) {
        return view.getPaddingEnd();
    }

    @Deprecated
    /* renamed from: D0 */
    public static void m144962D0(@NonNull View view, int i14, int i15, int i16, int i17) {
        view.setPaddingRelative(i14, i15, i16, i17);
    }

    @Deprecated
    /* renamed from: E */
    public static int m144963E(@NonNull View view) {
        return view.getPaddingStart();
    }

    /* renamed from: E0 */
    public static void m144964E0(@NonNull View view, C46066n0 c46066n0) {
        j.m145105d(view, (PointerIcon) (c46066n0 != null ? c46066n0.m145345a() : null));
    }

    /* renamed from: F */
    public static C46032e2 m144965F(@NonNull View view) {
        return i.m145098a(view);
    }

    /* renamed from: F0 */
    public static void m144966F0(@NonNull View view, int i14, int i15) {
        i.m145101d(view, i14, i15);
    }

    /* renamed from: G */
    public static CharSequence m144967G(@NonNull View view) {
        return m144978L0().m145067e(view);
    }

    /* renamed from: G0 */
    public static void m144968G0(@NonNull View view, CharSequence charSequence) {
        m144978L0().m145068f(view, charSequence);
    }

    /* renamed from: H */
    public static String m144969H(@NonNull View view) {
        return h.m145082k(view);
    }

    /* renamed from: H0 */
    public static void m144970H0(@NonNull View view, String str) {
        h.m145093v(view, str);
    }

    /* renamed from: I */
    public static float m144971I(@NonNull View view) {
        return h.m145083l(view);
    }

    /* renamed from: I0 */
    public static void m144972I0(@NonNull View view, float f14) {
        h.m145094w(view, f14);
    }

    @Deprecated
    /* renamed from: J */
    public static C46084r2 m144973J(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.m145142c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return C46079q1.m145379a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* renamed from: J0 */
    public static void m144974J0(@NonNull View view, C46083r1.b bVar) {
        C46083r1.m145388d(view, bVar);
    }

    @Deprecated
    /* renamed from: K */
    public static int m144975K(@NonNull View view) {
        return view.getWindowSystemUiVisibility();
    }

    /* renamed from: K0 */
    public static void m144976K0(@NonNull View view, float f14) {
        h.m145095x(view, f14);
    }

    /* renamed from: L */
    public static float m144977L(@NonNull View view) {
        return h.m145084m(view);
    }

    /* renamed from: L0 */
    public static f<CharSequence> m144978L0() {
        return new c(C3728R.id.tag_state_description, CharSequence.class, 64, 30);
    }

    /* renamed from: M */
    public static boolean m144979M(@NonNull View view) {
        return m145018m(view) != null;
    }

    /* renamed from: M0 */
    public static void m144980M0(@NonNull View view) {
        h.m145097z(view);
    }

    @Deprecated
    /* renamed from: N */
    public static boolean m144981N(@NonNull View view) {
        return view.hasOnClickListeners();
    }

    @Deprecated
    /* renamed from: O */
    public static boolean m144982O(@NonNull View view) {
        return view.hasOverlappingRendering();
    }

    @Deprecated
    /* renamed from: P */
    public static boolean m144983P(@NonNull View view) {
        return view.hasTransientState();
    }

    /* renamed from: Q */
    public static boolean m144984Q(@NonNull View view) {
        Boolean boolM145067e = m144996b().m145067e(view);
        return boolM145067e != null && boolM145067e.booleanValue();
    }

    @Deprecated
    /* renamed from: R */
    public static boolean m144985R(@NonNull View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    /* renamed from: S */
    public static boolean m144986S(@NonNull View view) {
        return view.isLaidOut();
    }

    /* renamed from: T */
    public static boolean m144987T(@NonNull View view) {
        return h.m145087p(view);
    }

    @Deprecated
    /* renamed from: U */
    public static boolean m144988U(@NonNull View view) {
        return view.isPaddingRelative();
    }

    /* renamed from: V */
    public static boolean m144989V(@NonNull View view) {
        Boolean boolM145067e = m145019m0().m145067e(view);
        return boolM145067e != null && boolM145067e.booleanValue();
    }

    /* renamed from: W */
    public static void m144990W(View view, int i14) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        if (accessibilityManager.isEnabled()) {
            boolean z14 = m145020n(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z14) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z14 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i14);
                if (z14) {
                    accessibilityEventObtain.getText().add(m145020n(view));
                    m145045z0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i14 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i14);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m145020n(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i14);
                } catch (AbstractMethodError e14) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e14);
                }
            }
        }
    }

    /* renamed from: X */
    public static void m144991X(@NonNull View view, int i14) {
        view.offsetLeftAndRight(i14);
    }

    /* renamed from: Y */
    public static void m144992Y(@NonNull View view, int i14) {
        view.offsetTopAndBottom(i14);
    }

    @NonNull
    /* renamed from: Z */
    public static C46032e2 m144993Z(@NonNull View view, @NonNull C46032e2 c46032e2) {
        WindowInsets windowInsetsM145194w = c46032e2.m145194w();
        if (windowInsetsM145194w != null) {
            WindowInsets windowInsetsM145070b = g.m145070b(view, windowInsetsM145194w);
            if (!windowInsetsM145070b.equals(windowInsetsM145194w)) {
                return C46032e2.m145172y(windowInsetsM145070b, view);
            }
        }
        return c46032e2;
    }

    @Deprecated
    /* renamed from: a0 */
    public static void m144995a0(@NonNull View view, @NonNull C53645j c53645j) {
        view.onInitializeAccessibilityNodeInfo(c53645j.m168169V0());
    }

    /* renamed from: b */
    public static f<Boolean> m144996b() {
        return new d(C3728R.id.tag_accessibility_heading, Boolean.class, 28);
    }

    /* renamed from: b0 */
    public static f<CharSequence> m144997b0() {
        return new b(C3728R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    /* renamed from: c */
    public static int m144998c(@NonNull View view, @NonNull CharSequence charSequence, @NonNull InterfaceC53648m interfaceC53648m) {
        int iM145024p = m145024p(view, charSequence);
        if (iM145024p != -1) {
            m145000d(view, new C53645j.a(iM145024p, charSequence, interfaceC53648m));
        }
        return iM145024p;
    }

    @Deprecated
    /* renamed from: c0 */
    public static boolean m144999c0(@NonNull View view, int i14, Bundle bundle) {
        return view.performAccessibilityAction(i14, bundle);
    }

    /* renamed from: d */
    public static void m145000d(@NonNull View view, @NonNull C53645j.a aVar) {
        m145012j(view);
        m145011i0(aVar.m168224b(), view);
        m145022o(view).add(aVar);
        m144990W(view, 0);
    }

    /* renamed from: d0 */
    public static C46025d m145001d0(@NonNull View view, @NonNull C46025d c46025d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c46025d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.m145147b(view, c46025d);
        }
        InterfaceC46054k0 interfaceC46054k0 = (InterfaceC46054k0) view.getTag(C3728R.id.tag_on_receive_content_listener);
        if (interfaceC46054k0 == null) {
            return m145036v(view).onReceiveContent(c46025d);
        }
        C46025d c46025dMo16665a = interfaceC46054k0.mo16665a(view, c46025d);
        if (c46025dMo16665a == null) {
            return null;
        }
        return m145036v(view).onReceiveContent(c46025dMo16665a);
    }

    @NonNull
    @Deprecated
    /* renamed from: e */
    public static C46063m1 m145002e(@NonNull View view) {
        if (f184947a == null) {
            f184947a = new WeakHashMap<>();
        }
        C46063m1 c46063m1 = f184947a.get(view);
        if (c46063m1 != null) {
            return c46063m1;
        }
        C46063m1 c46063m12 = new C46063m1(view);
        f184947a.put(view, c46063m12);
        return c46063m12;
    }

    @Deprecated
    /* renamed from: e0 */
    public static void m145003e0(@NonNull View view) {
        view.postInvalidateOnAnimation();
    }

    @NonNull
    /* renamed from: f */
    public static C46032e2 m145004f(@NonNull View view, @NonNull C46032e2 c46032e2, @NonNull Rect rect) {
        return h.m145073b(view, c46032e2, rect);
    }

    @Deprecated
    /* renamed from: f0 */
    public static void m145005f0(@NonNull View view, @NonNull Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @NonNull
    /* renamed from: g */
    public static C46032e2 m145006g(@NonNull View view, @NonNull C46032e2 c46032e2) {
        WindowInsets windowInsetsM145194w = c46032e2.m145194w();
        if (windowInsetsM145194w != null) {
            WindowInsets windowInsetsM145069a = g.m145069a(view, windowInsetsM145194w);
            if (!windowInsetsM145069a.equals(windowInsetsM145194w)) {
                return C46032e2.m145172y(windowInsetsM145069a, view);
            }
        }
        return c46032e2;
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    /* renamed from: g0 */
    public static void m145007g0(@NonNull View view, @NonNull Runnable runnable, long j14) {
        view.postOnAnimationDelayed(runnable, j14);
    }

    /* renamed from: h */
    public static boolean m145008h(View view, KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: h0 */
    public static void m145009h0(@NonNull View view, int i14) {
        m145011i0(i14, view);
        m144990W(view, 0);
    }

    /* renamed from: i */
    public static void m145010i(@NonNull View view) {
        m145012j(view);
    }

    /* renamed from: i0 */
    public static void m145011i0(int i14, View view) {
        List<C53645j.a> listM145022o = m145022o(view);
        for (int i15 = 0; i15 < listM145022o.size(); i15++) {
            if (listM145022o.get(i15).m168224b() == i14) {
                listM145022o.remove(i15);
                return;
            }
        }
    }

    /* renamed from: j */
    public static void m145012j(@NonNull View view) {
        C46013a c46013aM145016l = m145016l(view);
        if (c46013aM145016l == null) {
            c46013aM145016l = new C46013a();
        }
        m145021n0(view, c46013aM145016l);
    }

    /* renamed from: j0 */
    public static void m145013j0(@NonNull View view, @NonNull C53645j.a aVar, CharSequence charSequence, InterfaceC53648m interfaceC53648m) {
        if (interfaceC53648m == null && charSequence == null) {
            m145009h0(view, aVar.m168224b());
        } else {
            m145000d(view, aVar.m168223a(charSequence, interfaceC53648m));
        }
    }

    @Deprecated
    /* renamed from: k */
    public static int m145014k() {
        return View.generateViewId();
    }

    /* renamed from: k0 */
    public static void m145015k0(@NonNull View view) {
        g.m145071c(view);
    }

    /* renamed from: l */
    public static C46013a m145016l(@NonNull View view) {
        View.AccessibilityDelegate accessibilityDelegateM145018m = m145018m(view);
        if (accessibilityDelegateM145018m == null) {
            return null;
        }
        return accessibilityDelegateM145018m instanceof C46013a.a ? ((C46013a.a) accessibilityDelegateM145018m).f184933a : new C46013a(accessibilityDelegateM145018m);
    }

    /* renamed from: l0 */
    public static void m145017l0(@NonNull View view, @NonNull @SuppressLint({"ContextFirst"}) Context context, @NonNull int[] iArr, AttributeSet attributeSet, @NonNull TypedArray typedArray, int i14, int i15) {
        m.m145137d(view, context, iArr, attributeSet, typedArray, i14, i15);
    }

    /* renamed from: m */
    public static View.AccessibilityDelegate m145018m(@NonNull View view) {
        return m.m145134a(view);
    }

    /* renamed from: m0 */
    public static f<Boolean> m145019m0() {
        return new a(C3728R.id.tag_screen_reader_focusable, Boolean.class, 28);
    }

    /* renamed from: n */
    public static CharSequence m145020n(@NonNull View view) {
        return m144997b0().m145067e(view);
    }

    /* renamed from: n0 */
    public static void m145021n0(@NonNull View view, C46013a c46013a) {
        if (c46013a == null && (m145018m(view) instanceof C46013a.a)) {
            c46013a = new C46013a();
        }
        m145045z0(view);
        view.setAccessibilityDelegate(c46013a == null ? null : c46013a.getBridge());
    }

    /* renamed from: o */
    public static List<C53645j.a> m145022o(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(C3728R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(C3728R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    /* renamed from: o0 */
    public static void m145023o0(@NonNull View view, boolean z14) {
        m144996b().m145068f(view, Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static int m145024p(View view, @NonNull CharSequence charSequence) {
        List<C53645j.a> listM145022o = m145022o(view);
        for (int i14 = 0; i14 < listM145022o.size(); i14++) {
            if (TextUtils.equals(charSequence, listM145022o.get(i14).m168225c())) {
                return listM145022o.get(i14).m168224b();
            }
        }
        int i15 = -1;
        int i16 = 0;
        while (true) {
            int[] iArr = f184948b;
            if (i16 >= iArr.length || i15 != -1) {
                break;
            }
            int i17 = iArr[i16];
            boolean z14 = true;
            for (int i18 = 0; i18 < listM145022o.size(); i18++) {
                z14 &= listM145022o.get(i18).m168224b() != i17;
            }
            if (z14) {
                i15 = i17;
            }
            i16++;
        }
        return i15;
    }

    @Deprecated
    /* renamed from: p0 */
    public static void m145025p0(@NonNull View view, int i14) {
        view.setAccessibilityLiveRegion(i14);
    }

    /* renamed from: q */
    public static ColorStateList m145026q(@NonNull View view) {
        return h.m145078g(view);
    }

    /* renamed from: q0 */
    public static void m145027q0(@NonNull View view, CharSequence charSequence) {
        m144997b0().m145068f(view, charSequence);
        if (charSequence != null) {
            f184950d.m145061a(view);
        } else {
            f184950d.m145063c(view);
        }
    }

    /* renamed from: r */
    public static PorterDuff.Mode m145028r(@NonNull View view) {
        return h.m145079h(view);
    }

    @Deprecated
    /* renamed from: r0 */
    public static void m145029r0(@NonNull View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    @Deprecated
    /* renamed from: s */
    public static Rect m145030s(@NonNull View view) {
        return view.getClipBounds();
    }

    /* renamed from: s0 */
    public static void m145031s0(@NonNull View view, ColorStateList colorStateList) {
        h.m145088q(view, colorStateList);
    }

    @Deprecated
    /* renamed from: t */
    public static Display m145032t(@NonNull View view) {
        return view.getDisplay();
    }

    /* renamed from: t0 */
    public static void m145033t0(@NonNull View view, PorterDuff.Mode mode) {
        h.m145089r(view, mode);
    }

    /* renamed from: u */
    public static float m145034u(@NonNull View view) {
        return h.m145080i(view);
    }

    @Deprecated
    /* renamed from: u0 */
    public static void m145035u0(@NonNull View view, Rect rect) {
        view.setClipBounds(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public static InterfaceC46058l0 m145036v(@NonNull View view) {
        return view instanceof InterfaceC46058l0 ? (InterfaceC46058l0) view : f184949c;
    }

    /* renamed from: v0 */
    public static void m145037v0(@NonNull View view, float f14) {
        h.m145090s(view, f14);
    }

    @Deprecated
    /* renamed from: w */
    public static boolean m145038w(@NonNull View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    /* renamed from: w0 */
    public static void m145039w0(View view, boolean z14) {
        view.setFitsSystemWindows(z14);
    }

    @Deprecated
    /* renamed from: x */
    public static int m145040x(@NonNull View view) {
        return view.getImportantForAccessibility();
    }

    @Deprecated
    /* renamed from: x0 */
    public static void m145041x0(@NonNull View view, boolean z14) {
        view.setHasTransientState(z14);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: y */
    public static int m145042y(@NonNull View view) {
        return k.m145110c(view);
    }

    @Deprecated
    /* renamed from: y0 */
    public static void m145043y0(@NonNull View view, int i14) {
        view.setImportantForAccessibility(i14);
    }

    @Deprecated
    /* renamed from: z */
    public static int m145044z(@NonNull View view) {
        return view.getLayoutDirection();
    }

    /* renamed from: z0 */
    public static void m145045z0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    /* compiled from: ViewCompat.java */
    /* renamed from: m3.c1$e */
    public static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: d */
        public final WeakHashMap<View, Boolean> f184951d = new WeakHashMap<>();

        /* renamed from: a */
        public void m145061a(View view) {
            this.f184951d.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                m145062b(view);
            }
        }

        /* renamed from: b */
        public final void m145062b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        /* renamed from: c */
        public void m145063c(View view) {
            this.f184951d.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m145064d(view);
        }

        /* renamed from: d */
        public final void m145064d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m145062b(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ C46025d m144994a(C46025d c46025d) {
        return c46025d;
    }
}
