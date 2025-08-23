package androidx.appcompat.app;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.C1592c;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.view.menu.InterfaceC1599j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C1684d;
import androidx.appcompat.widget.C1689f0;
import androidx.appcompat.widget.C1701l0;
import androidx.appcompat.widget.C1703m0;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.InterfaceC1707p;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.collection.C1739a1;
import androidx.core.app.C3741k;
import androidx.core.widget.C3777h;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4149x;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import okio.Segment;
import org.xmlpull.v1.XmlPullParser;
import p005a3.C0149a;
import p034b3.C5939h;
import p273h.C31123a;
import p308i3.C33550h;
import p330j.AbstractC35845b;
import p330j.C35847d;
import p330j.C35848e;
import p330j.C35849f;
import p330j.C35850g;
import p330j.WindowCallbackC35852i;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46063m1;
import p423m3.C46071o1;
import p423m3.C46093u;
import p423m3.C46097v;
import p423m3.InterfaceC46050j0;

/* loaded from: classes.dex */
public class AppCompatDelegateImpl extends AbstractC1565g implements C1594e.a, LayoutInflater.Factory2 {

    /* renamed from: G0 */
    public static final C1739a1<String, Integer> f7441G0 = new C1739a1<>();

    /* renamed from: H0 */
    public static final boolean f7442H0 = false;

    /* renamed from: I0 */
    public static final int[] f7443I0 = {R.attr.windowBackground};

    /* renamed from: J0 */
    public static final boolean f7444J0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A */
    public Runnable f7445A;

    /* renamed from: A0 */
    public Rect f7446A0;

    /* renamed from: B */
    public C46063m1 f7447B;

    /* renamed from: B0 */
    public Rect f7448B0;

    /* renamed from: C */
    public boolean f7449C;

    /* renamed from: C0 */
    public C1576r f7450C0;

    /* renamed from: D */
    public boolean f7451D;

    /* renamed from: D0 */
    public C1578t f7452D0;

    /* renamed from: E */
    public ViewGroup f7453E;

    /* renamed from: E0 */
    public OnBackInvokedDispatcher f7454E0;

    /* renamed from: F */
    public TextView f7455F;

    /* renamed from: F0 */
    public OnBackInvokedCallback f7456F0;

    /* renamed from: G */
    public View f7457G;

    /* renamed from: H */
    public boolean f7458H;

    /* renamed from: I */
    public boolean f7459I;

    /* renamed from: J */
    public boolean f7460J;

    /* renamed from: K */
    public boolean f7461K;

    /* renamed from: L */
    public boolean f7462L;

    /* renamed from: M */
    public boolean f7463M;

    /* renamed from: N */
    public boolean f7464N;

    /* renamed from: O */
    public boolean f7465O;

    /* renamed from: P */
    public PanelFeatureState[] f7466P;

    /* renamed from: Q */
    public PanelFeatureState f7467Q;

    /* renamed from: R */
    public boolean f7468R;

    /* renamed from: S */
    public boolean f7469S;

    /* renamed from: T */
    public boolean f7470T;

    /* renamed from: U */
    public boolean f7471U;

    /* renamed from: V */
    public Configuration f7472V;

    /* renamed from: W */
    public int f7473W;

    /* renamed from: X */
    public int f7474X;

    /* renamed from: Y */
    public int f7475Y;

    /* renamed from: Z */
    public boolean f7476Z;

    /* renamed from: m */
    public final Object f7477m;

    /* renamed from: n */
    public final Context f7478n;

    /* renamed from: o */
    public Window f7479o;

    /* renamed from: p */
    public C1555n f7480p;

    /* renamed from: q */
    public final InterfaceC1562d f7481q;

    /* renamed from: r */
    public AbstractC1559a f7482r;

    /* renamed from: s */
    public MenuInflater f7483s;

    /* renamed from: t */
    public CharSequence f7484t;

    /* renamed from: u */
    public InterfaceC1707p f7485u;

    /* renamed from: u0 */
    public AutoNightModeManager f7486u0;

    /* renamed from: v */
    public C1549h f7487v;

    /* renamed from: v0 */
    public AutoNightModeManager f7488v0;

    /* renamed from: w */
    public C1558q f7489w;

    /* renamed from: w0 */
    public boolean f7490w0;

    /* renamed from: x */
    public AbstractC35845b f7491x;

    /* renamed from: x0 */
    public int f7492x0;

    /* renamed from: y */
    public ActionBarContextView f7493y;

    /* renamed from: y0 */
    public final Runnable f7494y0;

    /* renamed from: z */
    public PopupWindow f7495z;

    /* renamed from: z0 */
    public boolean f7496z0;

    public abstract class AutoNightModeManager {

        /* renamed from: a */
        public BroadcastReceiver f7497a;

        public AutoNightModeManager() {
        }

        /* renamed from: a */
        public void m4963a() {
            BroadcastReceiver broadcastReceiver = this.f7497a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f7478n.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f7497a = null;
            }
        }

        /* renamed from: b */
        public abstract IntentFilter mo4964b();

        /* renamed from: c */
        public abstract int mo4965c();

        /* renamed from: d */
        public abstract void mo4966d();

        /* renamed from: e */
        public void m4967e() {
            m4963a();
            IntentFilter intentFilterMo4964b = mo4964b();
            if (intentFilterMo4964b == null || intentFilterMo4964b.countActions() == 0) {
                return;
            }
            if (this.f7497a == null) {
                this.f7497a = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        AutoNightModeManager.this.mo4966d();
                    }
                };
            }
            AppCompatDelegateImpl.this.f7478n.registerReceiver(this.f7497a, intentFilterMo4964b);
        }
    }

    public class ListMenuDecorView extends ContentFrameLayout {
        public ListMenuDecorView(Context context) {
            super(context);
        }

        /* renamed from: b */
        public final boolean m4968b(int i14, int i15) {
            return i14 < -5 || i15 < -5 || i14 > getWidth() + 5 || i15 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.m4948p0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !m4968b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.m4935j0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i14) {
            setBackgroundDrawable(C31123a.m92802b(getContext(), i14));
        }
    }

    public static final class PanelFeatureState {

        /* renamed from: a */
        public int f7500a;

        /* renamed from: b */
        public int f7501b;

        /* renamed from: c */
        public int f7502c;

        /* renamed from: d */
        public int f7503d;

        /* renamed from: e */
        public int f7504e;

        /* renamed from: f */
        public int f7505f;

        /* renamed from: g */
        public ViewGroup f7506g;

        /* renamed from: h */
        public View f7507h;

        /* renamed from: i */
        public View f7508i;

        /* renamed from: j */
        public C1594e f7509j;

        /* renamed from: k */
        public C1592c f7510k;

        /* renamed from: l */
        public Context f7511l;

        /* renamed from: m */
        public boolean f7512m;

        /* renamed from: n */
        public boolean f7513n;

        /* renamed from: o */
        public boolean f7514o;

        /* renamed from: p */
        public boolean f7515p;

        /* renamed from: q */
        public boolean f7516q = false;

        /* renamed from: r */
        public boolean f7517r;

        /* renamed from: s */
        public Bundle f7518s;

        @SuppressLint({"BanParcelableUsage"})
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new C1541a();

            /* renamed from: d */
            public int f7519d;

            /* renamed from: e */
            public boolean f7520e;

            /* renamed from: f */
            public Bundle f7521f;

            /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState$SavedState$a */
            public class C1541a implements Parcelable.ClassLoaderCreator<SavedState> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.m4973a(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.m4973a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i14) {
                    return new SavedState[i14];
                }
            }

            /* renamed from: a */
            public static SavedState m4973a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f7519d = parcel.readInt();
                boolean z14 = parcel.readInt() == 1;
                savedState.f7520e = z14;
                if (z14) {
                    savedState.f7521f = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i14) {
                parcel.writeInt(this.f7519d);
                parcel.writeInt(this.f7520e ? 1 : 0);
                if (this.f7520e) {
                    parcel.writeBundle(this.f7521f);
                }
            }
        }

        public PanelFeatureState(int i14) {
            this.f7500a = i14;
        }

        /* renamed from: a */
        public InterfaceC1599j m4969a(InterfaceC1598i.a aVar) {
            if (this.f7509j == null) {
                return null;
            }
            if (this.f7510k == null) {
                C1592c c1592c = new C1592c(this.f7511l, C1533R.layout.abc_list_menu_item_layout);
                this.f7510k = c1592c;
                c1592c.mo5184i(aVar);
                this.f7509j.m5253b(this.f7510k);
            }
            return this.f7510k.m5217c(this.f7506g);
        }

        /* renamed from: b */
        public boolean m4970b() {
            if (this.f7507h == null) {
                return false;
            }
            return this.f7508i != null || this.f7510k.m5216a().getCount() > 0;
        }

        /* renamed from: c */
        public void m4971c(C1594e c1594e) {
            C1592c c1592c;
            C1594e c1594e2 = this.f7509j;
            if (c1594e == c1594e2) {
                return;
            }
            if (c1594e2 != null) {
                c1594e2.m5240P(this.f7510k);
            }
            this.f7509j = c1594e;
            if (c1594e == null || (c1592c = this.f7510k) == null) {
                return;
            }
            c1594e.m5253b(c1592c);
        }

        /* renamed from: d */
        public void m4972d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(C1533R.attr.actionBarPopupTheme, typedValue, true);
            int i14 = typedValue.resourceId;
            if (i14 != 0) {
                themeNewTheme.applyStyle(i14, true);
            }
            themeNewTheme.resolveAttribute(C1533R.attr.panelMenuListTheme, typedValue, true);
            int i15 = typedValue.resourceId;
            if (i15 != 0) {
                themeNewTheme.applyStyle(i15, true);
            } else {
                themeNewTheme.applyStyle(C1533R.style.Theme_AppCompat_CompactMenu, true);
            }
            C35847d c35847d = new C35847d(context, 0);
            c35847d.getTheme().setTo(themeNewTheme);
            this.f7511l = c35847d;
            TypedArray typedArrayObtainStyledAttributes = c35847d.obtainStyledAttributes(C1533R.styleable.AppCompatTheme);
            this.f7501b = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AppCompatTheme_panelBackground, 0);
            this.f7505f = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$a */
    public class RunnableC1542a implements Runnable {
        public RunnableC1542a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.f7492x0 & 1) != 0) {
                appCompatDelegateImpl.m4949q0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.f7492x0 & 4096) != 0) {
                appCompatDelegateImpl2.m4949q0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.f7490w0 = false;
            appCompatDelegateImpl3.f7492x0 = 0;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$b */
    public class C1543b implements InterfaceC46050j0 {
        public C1543b() {
        }

        @Override // p423m3.InterfaceC46050j0
        public C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
            int iM145185m = c46032e2.m145185m();
            int iM4943m1 = AppCompatDelegateImpl.this.m4943m1(c46032e2, null);
            if (iM145185m != iM4943m1) {
                c46032e2 = c46032e2.m145190s(c46032e2.m145183k(), iM4943m1, c46032e2.m145184l(), c46032e2.m145182j());
            }
            return C46023c1.m144993Z(view, c46032e2);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d */
    public class RunnableC1545d implements Runnable {

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$d$a */
        public class a extends C46071o1 {
            public a() {
            }

            @Override // p423m3.InterfaceC46067n1
            /* renamed from: b */
            public void mo4978b(View view) {
                AppCompatDelegateImpl.this.f7493y.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f7447B.m145336g(null);
                AppCompatDelegateImpl.this.f7447B = null;
            }

            @Override // p423m3.C46071o1, p423m3.InterfaceC46067n1
            /* renamed from: c */
            public void mo4979c(View view) {
                AppCompatDelegateImpl.this.f7493y.setVisibility(0);
            }
        }

        public RunnableC1545d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.f7495z.showAtLocation(appCompatDelegateImpl.f7493y, 55, 0, 0);
            AppCompatDelegateImpl.this.m4951r0();
            if (!AppCompatDelegateImpl.this.m4919c1()) {
                AppCompatDelegateImpl.this.f7493y.setAlpha(1.0f);
                AppCompatDelegateImpl.this.f7493y.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.f7493y.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f7447B = C46023c1.m145002e(appCompatDelegateImpl2.f7493y).m145331b(1.0f);
                AppCompatDelegateImpl.this.f7447B.m145336g(new a());
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$e */
    public class C1546e extends C46071o1 {
        public C1546e() {
        }

        @Override // p423m3.InterfaceC46067n1
        /* renamed from: b */
        public void mo4978b(View view) {
            AppCompatDelegateImpl.this.f7493y.setAlpha(1.0f);
            AppCompatDelegateImpl.this.f7447B.m145336g(null);
            AppCompatDelegateImpl.this.f7447B = null;
        }

        @Override // p423m3.C46071o1, p423m3.InterfaceC46067n1
        /* renamed from: c */
        public void mo4979c(View view) {
            AppCompatDelegateImpl.this.f7493y.setVisibility(0);
            if (AppCompatDelegateImpl.this.f7493y.getParent() instanceof View) {
                C46023c1.m145015k0((View) AppCompatDelegateImpl.this.f7493y.getParent());
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$f */
    public class C1547f implements InterfaceC1560b {
        public C1547f() {
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$g */
    public interface InterfaceC1548g {
        /* renamed from: a */
        boolean mo4980a(int i14);

        View onCreatePanelView(int i14);
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$h */
    public final class C1549h implements InterfaceC1598i.a {
        public C1549h() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: b */
        public void mo4981b(@NonNull C1594e c1594e, boolean z14) {
            AppCompatDelegateImpl.this.m4931h0(c1594e);
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: c */
        public boolean mo4982c(@NonNull C1594e c1594e) {
            Window.Callback callbackM4873D0 = AppCompatDelegateImpl.this.m4873D0();
            if (callbackM4873D0 == null) {
                return true;
            }
            callbackM4873D0.onMenuOpened(108, c1594e);
            return true;
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$i */
    public class C1550i implements AbstractC35845b.a {

        /* renamed from: a */
        public AbstractC35845b.a f7530a;

        /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$i$a */
        public class a extends C46071o1 {
            public a() {
            }

            @Override // p423m3.InterfaceC46067n1
            /* renamed from: b */
            public void mo4978b(View view) {
                AppCompatDelegateImpl.this.f7493y.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.f7495z;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.f7493y.getParent() instanceof View) {
                    C46023c1.m145015k0((View) AppCompatDelegateImpl.this.f7493y.getParent());
                }
                AppCompatDelegateImpl.this.f7493y.m5343k();
                AppCompatDelegateImpl.this.f7447B.m145336g(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.f7447B = null;
                C46023c1.m145015k0(appCompatDelegateImpl2.f7453E);
            }
        }

        public C1550i(AbstractC35845b.a aVar) {
            this.f7530a = aVar;
        }

        @Override // p330j.AbstractC35845b.a
        /* renamed from: a */
        public void mo4983a(AbstractC35845b abstractC35845b) {
            this.f7530a.mo4983a(abstractC35845b);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.f7495z != null) {
                appCompatDelegateImpl.f7479o.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.f7445A);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.f7493y != null) {
                appCompatDelegateImpl2.m4951r0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.f7447B = C46023c1.m145002e(appCompatDelegateImpl3.f7493y).m145331b(0.0f);
                AppCompatDelegateImpl.this.f7447B.m145336g(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            InterfaceC1562d interfaceC1562d = appCompatDelegateImpl4.f7481q;
            if (interfaceC1562d != null) {
                interfaceC1562d.onSupportActionModeFinished(appCompatDelegateImpl4.f7491x);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.f7491x = null;
            C46023c1.m145015k0(appCompatDelegateImpl5.f7453E);
            AppCompatDelegateImpl.this.m4938k1();
        }

        @Override // p330j.AbstractC35845b.a
        /* renamed from: b */
        public boolean mo4984b(AbstractC35845b abstractC35845b, Menu menu) {
            C46023c1.m145015k0(AppCompatDelegateImpl.this.f7453E);
            return this.f7530a.mo4984b(abstractC35845b, menu);
        }

        @Override // p330j.AbstractC35845b.a
        /* renamed from: c */
        public boolean mo4985c(AbstractC35845b abstractC35845b, Menu menu) {
            return this.f7530a.mo4985c(abstractC35845b, menu);
        }

        @Override // p330j.AbstractC35845b.a
        /* renamed from: d */
        public boolean mo4986d(AbstractC35845b abstractC35845b, MenuItem menuItem) {
            return this.f7530a.mo4986d(abstractC35845b, menuItem);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$j */
    public static class C1551j {
        /* renamed from: a */
        public static boolean m4987a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        /* renamed from: b */
        public static String m4988b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$k */
    public static class C1552k {
        /* renamed from: a */
        public static void m4989a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        /* renamed from: b */
        public static C33550h m4990b(Configuration configuration) {
            return C33550h.m99659b(configuration.getLocales().toLanguageTags());
        }

        /* renamed from: c */
        public static void m4991c(C33550h c33550h) {
            LocaleList.setDefault(LocaleList.forLanguageTags(c33550h.m99665g()));
        }

        /* renamed from: d */
        public static void m4992d(Configuration configuration, C33550h c33550h) {
            configuration.setLocales(LocaleList.forLanguageTags(c33550h.m99665g()));
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$l */
    public static class C1553l {
        /* renamed from: a */
        public static void m4993a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i14 = configuration.colorMode & 3;
            int i15 = configuration2.colorMode;
            if (i14 != (i15 & 3)) {
                configuration3.colorMode |= i15 & 3;
            }
            int i16 = configuration.colorMode & 12;
            int i17 = configuration2.colorMode;
            if (i16 != (i17 & 12)) {
                configuration3.colorMode |= i17 & 12;
            }
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$m */
    public static class C1554m {
        /* renamed from: a */
        public static OnBackInvokedDispatcher m4994a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        /* renamed from: b */
        public static OnBackInvokedCallback m4995b(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.n
                public final void onBackInvoked() {
                    appCompatDelegateImpl.m4888L0();
                }
            };
            C1568j.m5062a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        /* renamed from: c */
        public static void m4996c(Object obj, Object obj2) {
            C1568j.m5062a(obj).unregisterOnBackInvokedCallback(C1567i.m5061a(obj2));
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$n */
    public class C1555n extends WindowCallbackC35852i {

        /* renamed from: e */
        public InterfaceC1548g f7533e;

        /* renamed from: f */
        public boolean f7534f;

        /* renamed from: g */
        public boolean f7535g;

        /* renamed from: h */
        public boolean f7536h;

        public C1555n(Window.Callback callback) {
            super(callback);
        }

        /* renamed from: b */
        public boolean m4997b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f7535g = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f7535g = false;
            }
        }

        /* renamed from: c */
        public void m4998c(Window.Callback callback) {
            try {
                this.f7534f = true;
                callback.onContentChanged();
            } finally {
                this.f7534f = false;
            }
        }

        /* renamed from: d */
        public void m4999d(Window.Callback callback, int i14, Menu menu) {
            try {
                this.f7536h = true;
                callback.onPanelClosed(i14, menu);
            } finally {
                this.f7536h = false;
            }
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f7535g ? m107208a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.m4948p0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.m4892O0(keyEvent.getKeyCode(), keyEvent);
        }

        /* renamed from: e */
        public void m5000e(InterfaceC1548g interfaceC1548g) {
            this.f7533e = interfaceC1548g;
        }

        /* renamed from: f */
        public final ActionMode m5001f(ActionMode.Callback callback) {
            C35849f.a aVar = new C35849f.a(AppCompatDelegateImpl.this.f7478n, callback);
            AbstractC35845b abstractC35845bMo4908X = AppCompatDelegateImpl.this.mo4908X(aVar);
            if (abstractC35845bMo4908X != null) {
                return aVar.m107185e(abstractC35845bMo4908X);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f7534f) {
                m107208a().onContentChanged();
            }
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i14, Menu menu) {
            if (i14 != 0 || (menu instanceof C1594e)) {
                return super.onCreatePanelMenu(i14, menu);
            }
            return false;
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public View onCreatePanelView(int i14) {
            View viewOnCreatePanelView;
            InterfaceC1548g interfaceC1548g = this.f7533e;
            return (interfaceC1548g == null || (viewOnCreatePanelView = interfaceC1548g.onCreatePanelView(i14)) == null) ? super.onCreatePanelView(i14) : viewOnCreatePanelView;
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public boolean onMenuOpened(int i14, Menu menu) {
            super.onMenuOpened(i14, menu);
            AppCompatDelegateImpl.this.m4898R0(i14);
            return true;
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public void onPanelClosed(int i14, Menu menu) {
            if (this.f7536h) {
                m107208a().onPanelClosed(i14, menu);
            } else {
                super.onPanelClosed(i14, menu);
                AppCompatDelegateImpl.this.m4899S0(i14);
            }
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public boolean onPreparePanel(int i14, View view, Menu menu) {
            C1594e c1594e = menu instanceof C1594e ? (C1594e) menu : null;
            if (i14 == 0 && c1594e == null) {
                return false;
            }
            if (c1594e != null) {
                c1594e.m5254b0(true);
            }
            InterfaceC1548g interfaceC1548g = this.f7533e;
            boolean zOnPreparePanel = interfaceC1548g != null && interfaceC1548g.mo4980a(i14);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i14, view, menu);
            }
            if (c1594e != null) {
                c1594e.m5254b0(false);
            }
            return zOnPreparePanel;
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i14) {
            C1594e c1594e;
            PanelFeatureState panelFeatureStateM4870B0 = AppCompatDelegateImpl.this.m4870B0(0, true);
            if (panelFeatureStateM4870B0 == null || (c1594e = panelFeatureStateM4870B0.f7509j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i14);
            } else {
                super.onProvideKeyboardShortcuts(list, c1594e, i14);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // p330j.WindowCallbackC35852i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i14) {
            return (AppCompatDelegateImpl.this.m4885J0() && i14 == 0) ? m5001f(callback) : super.onWindowStartingActionMode(callback, i14);
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$o */
    public class C1556o extends AutoNightModeManager {

        /* renamed from: c */
        public final PowerManager f7538c;

        public C1556o(@NonNull Context context) {
            super();
            this.f7538c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: b */
        public IntentFilter mo4964b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: c */
        public int mo4965c() {
            return C1551j.m4987a(this.f7538c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: d */
        public void mo4966d() {
            AppCompatDelegateImpl.this.mo4930h();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$p */
    public class C1557p extends AutoNightModeManager {

        /* renamed from: c */
        public final C1582x f7540c;

        public C1557p(@NonNull C1582x c1582x) {
            super();
            this.f7540c = c1582x;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: b */
        public IntentFilter mo4964b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: c */
        public int mo4965c() {
            return this.f7540c.m5105d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager
        /* renamed from: d */
        public void mo4966d() {
            AppCompatDelegateImpl.this.mo4930h();
        }
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$q */
    public final class C1558q implements InterfaceC1598i.a {
        public C1558q() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: b */
        public void mo4981b(@NonNull C1594e c1594e, boolean z14) {
            C1594e c1594eMo5228D = c1594e.mo5228D();
            boolean z15 = c1594eMo5228D != c1594e;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z15) {
                c1594e = c1594eMo5228D;
            }
            PanelFeatureState panelFeatureStateM4956u0 = appCompatDelegateImpl.m4956u0(c1594e);
            if (panelFeatureStateM4956u0 != null) {
                if (!z15) {
                    AppCompatDelegateImpl.this.m4937k0(panelFeatureStateM4956u0, z14);
                } else {
                    AppCompatDelegateImpl.this.m4928g0(panelFeatureStateM4956u0.f7500a, panelFeatureStateM4956u0, c1594eMo5228D);
                    AppCompatDelegateImpl.this.m4937k0(panelFeatureStateM4956u0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: c */
        public boolean mo4982c(@NonNull C1594e c1594e) {
            Window.Callback callbackM4873D0;
            if (c1594e != c1594e.mo5228D()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.f7460J || (callbackM4873D0 = appCompatDelegateImpl.m4873D0()) == null || AppCompatDelegateImpl.this.f7471U) {
                return true;
            }
            callbackM4873D0.onMenuOpened(108, c1594e);
            return true;
        }
    }

    public AppCompatDelegateImpl(Activity activity, InterfaceC1562d interfaceC1562d) {
        this(activity, null, interfaceC1562d, activity);
    }

    @NonNull
    /* renamed from: v0 */
    public static Configuration m4866v0(@NonNull Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f14 = configuration.fontScale;
            float f15 = configuration2.fontScale;
            if (f14 != f15) {
                configuration3.fontScale = f15;
            }
            int i14 = configuration.mcc;
            int i15 = configuration2.mcc;
            if (i14 != i15) {
                configuration3.mcc = i15;
            }
            int i16 = configuration.mnc;
            int i17 = configuration2.mnc;
            if (i16 != i17) {
                configuration3.mnc = i17;
            }
            C1552k.m4989a(configuration, configuration2, configuration3);
            int i18 = configuration.touchscreen;
            int i19 = configuration2.touchscreen;
            if (i18 != i19) {
                configuration3.touchscreen = i19;
            }
            int i24 = configuration.keyboard;
            int i25 = configuration2.keyboard;
            if (i24 != i25) {
                configuration3.keyboard = i25;
            }
            int i26 = configuration.keyboardHidden;
            int i27 = configuration2.keyboardHidden;
            if (i26 != i27) {
                configuration3.keyboardHidden = i27;
            }
            int i28 = configuration.navigation;
            int i29 = configuration2.navigation;
            if (i28 != i29) {
                configuration3.navigation = i29;
            }
            int i34 = configuration.navigationHidden;
            int i35 = configuration2.navigationHidden;
            if (i34 != i35) {
                configuration3.navigationHidden = i35;
            }
            int i36 = configuration.orientation;
            int i37 = configuration2.orientation;
            if (i36 != i37) {
                configuration3.orientation = i37;
            }
            int i38 = configuration.screenLayout & 15;
            int i39 = configuration2.screenLayout;
            if (i38 != (i39 & 15)) {
                configuration3.screenLayout |= i39 & 15;
            }
            int i44 = configuration.screenLayout & 192;
            int i45 = configuration2.screenLayout;
            if (i44 != (i45 & 192)) {
                configuration3.screenLayout |= i45 & 192;
            }
            int i46 = configuration.screenLayout & 48;
            int i47 = configuration2.screenLayout;
            if (i46 != (i47 & 48)) {
                configuration3.screenLayout |= i47 & 48;
            }
            int i48 = configuration.screenLayout & 768;
            int i49 = configuration2.screenLayout;
            if (i48 != (i49 & 768)) {
                configuration3.screenLayout |= i49 & 768;
            }
            C1553l.m4993a(configuration, configuration2, configuration3);
            int i54 = configuration.uiMode & 15;
            int i55 = configuration2.uiMode;
            if (i54 != (i55 & 15)) {
                configuration3.uiMode |= i55 & 15;
            }
            int i56 = configuration.uiMode & 48;
            int i57 = configuration2.uiMode;
            if (i56 != (i57 & 48)) {
                configuration3.uiMode |= i57 & 48;
            }
            int i58 = configuration.screenWidthDp;
            int i59 = configuration2.screenWidthDp;
            if (i58 != i59) {
                configuration3.screenWidthDp = i59;
            }
            int i64 = configuration.screenHeightDp;
            int i65 = configuration2.screenHeightDp;
            if (i64 != i65) {
                configuration3.screenHeightDp = i65;
            }
            int i66 = configuration.smallestScreenWidthDp;
            int i67 = configuration2.smallestScreenWidthDp;
            if (i66 != i67) {
                configuration3.smallestScreenWidthDp = i67;
            }
            int i68 = configuration.densityDpi;
            int i69 = configuration2.densityDpi;
            if (i68 != i69) {
                configuration3.densityDpi = i69;
            }
        }
        return configuration3;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: A */
    public void mo4867A() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f7478n);
        if (layoutInflaterFrom.getFactory() == null) {
            C46097v.m145455a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* renamed from: A0 */
    public C33550h m4868A0(Configuration configuration) {
        return C1552k.m4990b(configuration);
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: B */
    public void mo4869B() {
        if (m4905V0() == null || mo4961z().mo5011l()) {
            return;
        }
        m4883I0(0);
    }

    /* renamed from: B0 */
    public PanelFeatureState m4870B0(int i14, boolean z14) {
        PanelFeatureState[] panelFeatureStateArr = this.f7466P;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i14) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i14 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f7466P = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i14];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i14);
        panelFeatureStateArr[i14] = panelFeatureState2;
        return panelFeatureState2;
    }

    /* renamed from: C0 */
    public final CharSequence m4871C0() {
        Object obj = this.f7477m;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f7484t;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: D */
    public void mo4872D(Configuration configuration) throws PackageManager.NameNotFoundException {
        AbstractC1559a abstractC1559aMo4961z;
        if (this.f7460J && this.f7451D && (abstractC1559aMo4961z = mo4961z()) != null) {
            abstractC1559aMo4961z.mo5012m(configuration);
        }
        C1684d.m5621b().m5628g(this.f7478n);
        this.f7472V = new Configuration(this.f7478n.getResources().getConfiguration());
        m4916b0(false, false);
    }

    /* renamed from: D0 */
    public final Window.Callback m4873D0() {
        return this.f7479o.getCallback();
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: E */
    public void mo4874E(Bundle bundle) {
        String strM16277c;
        this.f7469S = true;
        m4913a0(false);
        m4954t0();
        Object obj = this.f7477m;
        if (obj instanceof Activity) {
            try {
                strM16277c = C3741k.m16277c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strM16277c = null;
            }
            if (strM16277c != null) {
                AbstractC1559a abstractC1559aM4905V0 = m4905V0();
                if (abstractC1559aM4905V0 == null) {
                    this.f7496z0 = true;
                } else {
                    abstractC1559aM4905V0.mo5018s(true);
                }
            }
            AbstractC1565g.m5044e(this);
        }
        this.f7472V = new Configuration(this.f7478n.getResources().getConfiguration());
        this.f7470T = true;
    }

    /* renamed from: E0 */
    public final void m4875E0() {
        m4952s0();
        if (this.f7460J && this.f7482r == null) {
            Object obj = this.f7477m;
            if (obj instanceof Activity) {
                this.f7482r = new C1583y((Activity) this.f7477m, this.f7461K);
            } else if (obj instanceof Dialog) {
                this.f7482r = new C1583y((Dialog) this.f7477m);
            }
            AbstractC1559a abstractC1559a = this.f7482r;
            if (abstractC1559a != null) {
                abstractC1559a.mo5018s(this.f7496z0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo4876F() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f7477m
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.AbstractC1565g.m5036L(r3)
        L9:
            boolean r0 = r3.f7490w0
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f7479o
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f7494y0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.f7471U = r0
            int r0 = r3.f7473W
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f7477m
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            androidx.collection.a1<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.f7441G0
            java.lang.Object r1 = r3.f7477m
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f7473W
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            androidx.collection.a1<java.lang.String, java.lang.Integer> r0 = androidx.appcompat.app.AppCompatDelegateImpl.f7441G0
            java.lang.Object r1 = r3.f7477m
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.a r0 = r3.f7482r
            if (r0 == 0) goto L5b
            r0.mo5013n()
        L5b:
            r3.m4933i0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.mo4876F():void");
    }

    /* renamed from: F0 */
    public final boolean m4877F0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f7508i;
        if (view != null) {
            panelFeatureState.f7507h = view;
            return true;
        }
        if (panelFeatureState.f7509j == null) {
            return false;
        }
        if (this.f7489w == null) {
            this.f7489w = new C1558q();
        }
        View view2 = (View) panelFeatureState.m4969a(this.f7489w);
        panelFeatureState.f7507h = view2;
        return view2 != null;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: G */
    public void mo4878G(Bundle bundle) {
        m4952s0();
    }

    /* renamed from: G0 */
    public final boolean m4879G0(PanelFeatureState panelFeatureState) {
        panelFeatureState.m4972d(m4958w0());
        panelFeatureState.f7506g = new ListMenuDecorView(panelFeatureState.f7511l);
        panelFeatureState.f7502c = 81;
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: H */
    public void mo4880H() {
        AbstractC1559a abstractC1559aMo4961z = mo4961z();
        if (abstractC1559aMo4961z != null) {
            abstractC1559aMo4961z.mo5024y(true);
        }
    }

    /* renamed from: H0 */
    public final boolean m4881H0(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.f7478n;
        int i14 = panelFeatureState.f7500a;
        if ((i14 == 0 || i14 == 108) && this.f7485u != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(C1533R.attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(C1533R.attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(C1533R.attr.actionBarWidgetTheme, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                C35847d c35847d = new C35847d(context, 0);
                c35847d.getTheme().setTo(themeNewTheme);
                context = c35847d;
            }
        }
        C1594e c1594e = new C1594e(context);
        c1594e.mo5243S(this);
        panelFeatureState.m4971c(c1594e);
        return true;
    }

    /* renamed from: I0 */
    public final void m4883I0(int i14) {
        this.f7492x0 = (1 << i14) | this.f7492x0;
        if (this.f7490w0) {
            return;
        }
        C46023c1.m145005f0(this.f7479o.getDecorView(), this.f7494y0);
        this.f7490w0 = true;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: J */
    public void mo4884J() throws PackageManager.NameNotFoundException {
        m4916b0(true, false);
    }

    /* renamed from: J0 */
    public boolean m4885J0() {
        return this.f7449C;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: K */
    public void mo4886K() {
        AbstractC1559a abstractC1559aMo4961z = mo4961z();
        if (abstractC1559aMo4961z != null) {
            abstractC1559aMo4961z.mo5024y(false);
        }
    }

    /* renamed from: K0 */
    public int m4887K0(@NonNull Context context, int i14) {
        if (i14 == -100) {
            return -1;
        }
        if (i14 != -1) {
            if (i14 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return m4962z0(context).mo4965c();
            }
            if (i14 != 1 && i14 != 2) {
                if (i14 == 3) {
                    return m4960y0(context).mo4965c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i14;
    }

    /* renamed from: L0 */
    public boolean m4888L0() {
        boolean z14 = this.f7468R;
        this.f7468R = false;
        PanelFeatureState panelFeatureStateM4870B0 = m4870B0(0, false);
        if (panelFeatureStateM4870B0 != null && panelFeatureStateM4870B0.f7514o) {
            if (!z14) {
                m4937k0(panelFeatureStateM4870B0, true);
            }
            return true;
        }
        AbstractC35845b abstractC35845b = this.f7491x;
        if (abstractC35845b != null) {
            abstractC35845b.mo5130c();
            return true;
        }
        AbstractC1559a abstractC1559aMo4961z = mo4961z();
        return abstractC1559aMo4961z != null && abstractC1559aMo4961z.mo5006g();
    }

    /* renamed from: M0 */
    public boolean m4889M0(int i14, KeyEvent keyEvent) {
        if (i14 == 4) {
            this.f7468R = (keyEvent.getFlags() & 128) != 0;
        } else if (i14 == 82) {
            m4891N0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: N */
    public boolean mo4890N(int i14) {
        int iM4911Z0 = m4911Z0(i14);
        if (this.f7464N && iM4911Z0 == 108) {
            return false;
        }
        if (this.f7460J && iM4911Z0 == 1) {
            this.f7460J = false;
        }
        if (iM4911Z0 == 1) {
            m4929g1();
            this.f7464N = true;
            return true;
        }
        if (iM4911Z0 == 2) {
            m4929g1();
            this.f7458H = true;
            return true;
        }
        if (iM4911Z0 == 5) {
            m4929g1();
            this.f7459I = true;
            return true;
        }
        if (iM4911Z0 == 10) {
            m4929g1();
            this.f7462L = true;
            return true;
        }
        if (iM4911Z0 == 108) {
            m4929g1();
            this.f7460J = true;
            return true;
        }
        if (iM4911Z0 != 109) {
            return this.f7479o.requestFeature(iM4911Z0);
        }
        m4929g1();
        this.f7461K = true;
        return true;
    }

    /* renamed from: N0 */
    public final boolean m4891N0(int i14, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateM4870B0 = m4870B0(i14, true);
        if (panelFeatureStateM4870B0.f7514o) {
            return false;
        }
        return m4909X0(panelFeatureStateM4870B0, keyEvent);
    }

    /* renamed from: O0 */
    public boolean m4892O0(int i14, KeyEvent keyEvent) {
        AbstractC1559a abstractC1559aMo4961z = mo4961z();
        if (abstractC1559aMo4961z != null && abstractC1559aMo4961z.mo5014o(i14, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.f7467Q;
        if (panelFeatureState != null && m4907W0(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.f7467Q;
            if (panelFeatureState2 != null) {
                panelFeatureState2.f7513n = true;
            }
            return true;
        }
        if (this.f7467Q == null) {
            PanelFeatureState panelFeatureStateM4870B0 = m4870B0(0, true);
            m4909X0(panelFeatureStateM4870B0, keyEvent);
            boolean zM4907W0 = m4907W0(panelFeatureStateM4870B0, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateM4870B0.f7512m = false;
            if (zM4907W0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: P */
    public void mo4893P(int i14) {
        m4952s0();
        ViewGroup viewGroup = (ViewGroup) this.f7453E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f7478n).inflate(i14, viewGroup);
        this.f7480p.m4998c(this.f7479o.getCallback());
    }

    /* renamed from: P0 */
    public boolean m4894P0(int i14, KeyEvent keyEvent) {
        if (i14 != 4) {
            if (i14 == 82) {
                m4896Q0(0, keyEvent);
                return true;
            }
        } else if (m4888L0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: Q */
    public void mo4895Q(View view) {
        m4952s0();
        ViewGroup viewGroup = (ViewGroup) this.f7453E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f7480p.m4998c(this.f7479o.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* renamed from: Q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m4896Q0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            j.b r0 = r4.f7491x
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r4.m4870B0(r5, r0)
            if (r5 != 0) goto L43
            androidx.appcompat.widget.p r5 = r4.f7485u
            if (r5 == 0) goto L43
            boolean r5 = r5.mo5345a()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.f7478n
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            androidx.appcompat.widget.p r5 = r4.f7485u
            boolean r5 = r5.mo5348d()
            if (r5 != 0) goto L3c
            boolean r5 = r4.f7471U
            if (r5 != 0) goto L62
            boolean r5 = r4.m4909X0(r2, r6)
            if (r5 == 0) goto L62
            androidx.appcompat.widget.p r5 = r4.f7485u
            boolean r0 = r5.mo5347c()
            goto L68
        L3c:
            androidx.appcompat.widget.p r5 = r4.f7485u
            boolean r0 = r5.mo5349e()
            goto L68
        L43:
            boolean r5 = r2.f7514o
            if (r5 != 0) goto L64
            boolean r3 = r2.f7513n
            if (r3 == 0) goto L4c
            goto L64
        L4c:
            boolean r5 = r2.f7512m
            if (r5 == 0) goto L62
            boolean r5 = r2.f7517r
            if (r5 == 0) goto L5b
            r2.f7512m = r1
            boolean r5 = r4.m4909X0(r2, r6)
            goto L5c
        L5b:
            r5 = r0
        L5c:
            if (r5 == 0) goto L62
            r4.m4903U0(r2, r6)
            goto L68
        L62:
            r0 = r1
            goto L68
        L64:
            r4.m4937k0(r2, r0)
            r0 = r5
        L68:
            if (r0 == 0) goto L85
            android.content.Context r4 = r4.f7478n
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r5 = "audio"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.media.AudioManager r4 = (android.media.AudioManager) r4
            if (r4 == 0) goto L7e
            r4.playSoundEffect(r1)
            return r0
        L7e:
            java.lang.String r4 = "AppCompatDelegate"
            java.lang.String r5 = "Couldn't get audio manager"
            android.util.Log.w(r4, r5)
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m4896Q0(int, android.view.KeyEvent):boolean");
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: R */
    public void mo4897R(View view, ViewGroup.LayoutParams layoutParams) {
        m4952s0();
        ViewGroup viewGroup = (ViewGroup) this.f7453E.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f7480p.m4998c(this.f7479o.getCallback());
    }

    /* renamed from: R0 */
    public void m4898R0(int i14) {
        AbstractC1559a abstractC1559aMo4961z;
        if (i14 != 108 || (abstractC1559aMo4961z = mo4961z()) == null) {
            return;
        }
        abstractC1559aMo4961z.mo5007h(true);
    }

    /* renamed from: S0 */
    public void m4899S0(int i14) {
        if (i14 == 108) {
            AbstractC1559a abstractC1559aMo4961z = mo4961z();
            if (abstractC1559aMo4961z != null) {
                abstractC1559aMo4961z.mo5007h(false);
                return;
            }
            return;
        }
        if (i14 == 0) {
            PanelFeatureState panelFeatureStateM4870B0 = m4870B0(i14, true);
            if (panelFeatureStateM4870B0.f7514o) {
                m4937k0(panelFeatureStateM4870B0, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo4900T(android.window.OnBackInvokedDispatcher r3) {
        /*
            r2 = this;
            super.mo4900T(r3)
            android.window.OnBackInvokedDispatcher r0 = r2.f7454E0
            if (r0 == 0) goto L11
            android.window.OnBackInvokedCallback r1 = r2.f7456F0
            if (r1 == 0) goto L11
            androidx.appcompat.app.AppCompatDelegateImpl.C1554m.m4996c(r0, r1)
            r0 = 0
            r2.f7456F0 = r0
        L11:
            if (r3 != 0) goto L2c
            java.lang.Object r0 = r2.f7477m
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L2c
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L2c
            java.lang.Object r3 = r2.f7477m
            android.app.Activity r3 = (android.app.Activity) r3
            android.window.OnBackInvokedDispatcher r3 = androidx.appcompat.app.AppCompatDelegateImpl.C1554m.m4994a(r3)
            r2.f7454E0 = r3
            goto L2e
        L2c:
            r2.f7454E0 = r3
        L2e:
            r2.m4938k1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.mo4900T(android.window.OnBackInvokedDispatcher):void");
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: U */
    public void mo4902U(Toolbar toolbar) {
        if (this.f7477m instanceof Activity) {
            AbstractC1559a abstractC1559aMo4961z = mo4961z();
            if (abstractC1559aMo4961z instanceof C1583y) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f7483s = null;
            if (abstractC1559aMo4961z != null) {
                abstractC1559aMo4961z.mo5013n();
            }
            this.f7482r = null;
            if (toolbar != null) {
                C1580v c1580v = new C1580v(toolbar, m4871C0(), this.f7480p);
                this.f7482r = c1580v;
                this.f7480p.m5000e(c1580v.f7580c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f7480p.m5000e(null);
            }
            mo4869B();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m4903U0(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m4903U0(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: V */
    public void mo4904V(int i14) {
        this.f7474X = i14;
    }

    /* renamed from: V0 */
    public final AbstractC1559a m4905V0() {
        return this.f7482r;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: W */
    public final void mo4906W(CharSequence charSequence) {
        this.f7484t = charSequence;
        InterfaceC1707p interfaceC1707p = this.f7485u;
        if (interfaceC1707p != null) {
            interfaceC1707p.setWindowTitle(charSequence);
            return;
        }
        if (m4905V0() != null) {
            m4905V0().mo5002A(charSequence);
            return;
        }
        TextView textView = this.f7455F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* renamed from: W0 */
    public final boolean m4907W0(PanelFeatureState panelFeatureState, int i14, KeyEvent keyEvent, int i15) {
        C1594e c1594e;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f7512m || m4909X0(panelFeatureState, keyEvent)) && (c1594e = panelFeatureState.f7509j) != null) {
            zPerformShortcut = c1594e.performShortcut(i14, keyEvent, i15);
        }
        if (zPerformShortcut && (i15 & 1) == 0 && this.f7485u == null) {
            m4937k0(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: X */
    public AbstractC35845b mo4908X(@NonNull AbstractC35845b.a aVar) {
        InterfaceC1562d interfaceC1562d;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        AbstractC35845b abstractC35845b = this.f7491x;
        if (abstractC35845b != null) {
            abstractC35845b.mo5130c();
        }
        C1550i c1550i = new C1550i(aVar);
        AbstractC1559a abstractC1559aMo4961z = mo4961z();
        if (abstractC1559aMo4961z != null) {
            AbstractC35845b abstractC35845bMo5004C = abstractC1559aMo4961z.mo5004C(c1550i);
            this.f7491x = abstractC35845bMo5004C;
            if (abstractC35845bMo5004C != null && (interfaceC1562d = this.f7481q) != null) {
                interfaceC1562d.onSupportActionModeStarted(abstractC35845bMo5004C);
            }
        }
        if (this.f7491x == null) {
            this.f7491x = m4926f1(c1550i);
        }
        m4938k1();
        return this.f7491x;
    }

    /* renamed from: X0 */
    public final boolean m4909X0(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        InterfaceC1707p interfaceC1707p;
        InterfaceC1707p interfaceC1707p2;
        InterfaceC1707p interfaceC1707p3;
        if (this.f7471U) {
            return false;
        }
        if (panelFeatureState.f7512m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.f7467Q;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            m4937k0(panelFeatureState2, false);
        }
        Window.Callback callbackM4873D0 = m4873D0();
        if (callbackM4873D0 != null) {
            panelFeatureState.f7508i = callbackM4873D0.onCreatePanelView(panelFeatureState.f7500a);
        }
        int i14 = panelFeatureState.f7500a;
        boolean z14 = i14 == 0 || i14 == 108;
        if (z14 && (interfaceC1707p3 = this.f7485u) != null) {
            interfaceC1707p3.mo5351g();
        }
        if (panelFeatureState.f7508i == null && (!z14 || !(m4905V0() instanceof C1580v))) {
            C1594e c1594e = panelFeatureState.f7509j;
            if (c1594e == null || panelFeatureState.f7517r) {
                if (c1594e == null && (!m4881H0(panelFeatureState) || panelFeatureState.f7509j == null)) {
                    return false;
                }
                if (z14 && this.f7485u != null) {
                    if (this.f7487v == null) {
                        this.f7487v = new C1549h();
                    }
                    this.f7485u.mo5350f(panelFeatureState.f7509j, this.f7487v);
                }
                panelFeatureState.f7509j.m5260e0();
                if (!callbackM4873D0.onCreatePanelMenu(panelFeatureState.f7500a, panelFeatureState.f7509j)) {
                    panelFeatureState.m4971c(null);
                    if (z14 && (interfaceC1707p = this.f7485u) != null) {
                        interfaceC1707p.mo5350f(null, this.f7487v);
                    }
                    return false;
                }
                panelFeatureState.f7517r = false;
            }
            panelFeatureState.f7509j.m5260e0();
            Bundle bundle = panelFeatureState.f7518s;
            if (bundle != null) {
                panelFeatureState.f7509j.m5241Q(bundle);
                panelFeatureState.f7518s = null;
            }
            if (!callbackM4873D0.onPreparePanel(0, panelFeatureState.f7508i, panelFeatureState.f7509j)) {
                if (z14 && (interfaceC1707p2 = this.f7485u) != null) {
                    interfaceC1707p2.mo5350f(null, this.f7487v);
                }
                panelFeatureState.f7509j.m5258d0();
                return false;
            }
            boolean z15 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f7515p = z15;
            panelFeatureState.f7509j.setQwertyMode(z15);
            panelFeatureState.f7509j.m5258d0();
        }
        panelFeatureState.f7512m = true;
        panelFeatureState.f7513n = false;
        this.f7467Q = panelFeatureState;
        return true;
    }

    /* renamed from: Y0 */
    public final void m4910Y0(boolean z14) {
        InterfaceC1707p interfaceC1707p = this.f7485u;
        if (interfaceC1707p == null || !interfaceC1707p.mo5345a() || (ViewConfiguration.get(this.f7478n).hasPermanentMenuKey() && !this.f7485u.mo5352h())) {
            PanelFeatureState panelFeatureStateM4870B0 = m4870B0(0, true);
            panelFeatureStateM4870B0.f7516q = true;
            m4937k0(panelFeatureStateM4870B0, false);
            m4903U0(panelFeatureStateM4870B0, null);
            return;
        }
        Window.Callback callbackM4873D0 = m4873D0();
        if (this.f7485u.mo5348d() && z14) {
            this.f7485u.mo5349e();
            if (this.f7471U) {
                return;
            }
            callbackM4873D0.onPanelClosed(108, m4870B0(0, true).f7509j);
            return;
        }
        if (callbackM4873D0 == null || this.f7471U) {
            return;
        }
        if (this.f7490w0 && (this.f7492x0 & 1) != 0) {
            this.f7479o.getDecorView().removeCallbacks(this.f7494y0);
            this.f7494y0.run();
        }
        PanelFeatureState panelFeatureStateM4870B02 = m4870B0(0, true);
        C1594e c1594e = panelFeatureStateM4870B02.f7509j;
        if (c1594e == null || panelFeatureStateM4870B02.f7517r || !callbackM4873D0.onPreparePanel(0, panelFeatureStateM4870B02.f7508i, c1594e)) {
            return;
        }
        callbackM4873D0.onMenuOpened(108, panelFeatureStateM4870B02.f7509j);
        this.f7485u.mo5347c();
    }

    /* renamed from: Z0 */
    public final int m4911Z0(int i14) {
        if (i14 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i14 != 9) {
            return i14;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    @Override // androidx.appcompat.view.menu.C1594e.a
    /* renamed from: a */
    public boolean mo4912a(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
        PanelFeatureState panelFeatureStateM4956u0;
        Window.Callback callbackM4873D0 = m4873D0();
        if (callbackM4873D0 == null || this.f7471U || (panelFeatureStateM4956u0 = m4956u0(c1594e.mo5228D())) == null) {
            return false;
        }
        return callbackM4873D0.onMenuItemSelected(panelFeatureStateM4956u0.f7500a, menuItem);
    }

    /* renamed from: a0 */
    public final boolean m4913a0(boolean z14) {
        return m4916b0(z14, true);
    }

    /* renamed from: a1 */
    public void m4914a1(Configuration configuration, @NonNull C33550h c33550h) {
        C1552k.m4992d(configuration, c33550h);
    }

    @Override // androidx.appcompat.view.menu.C1594e.a
    /* renamed from: b */
    public void mo4915b(@NonNull C1594e c1594e) {
        m4910Y0(true);
    }

    /* renamed from: b0 */
    public final boolean m4916b0(boolean z14, boolean z15) throws PackageManager.NameNotFoundException {
        if (this.f7471U) {
            return false;
        }
        int iM4925f0 = m4925f0();
        int iM4887K0 = m4887K0(this.f7478n, iM4925f0);
        C33550h c33550hM4922e0 = Build.VERSION.SDK_INT < 33 ? m4922e0(this.f7478n) : null;
        if (!z15 && c33550hM4922e0 != null) {
            c33550hM4922e0 = m4868A0(this.f7478n.getResources().getConfiguration());
        }
        boolean zM4936j1 = m4936j1(iM4887K0, c33550hM4922e0, z14);
        if (iM4925f0 == 0) {
            m4962z0(this.f7478n).m4967e();
        } else {
            AutoNightModeManager autoNightModeManager = this.f7486u0;
            if (autoNightModeManager != null) {
                autoNightModeManager.m4963a();
            }
        }
        if (iM4925f0 == 3) {
            m4960y0(this.f7478n).m4967e();
            return zM4936j1;
        }
        AutoNightModeManager autoNightModeManager2 = this.f7488v0;
        if (autoNightModeManager2 != null) {
            autoNightModeManager2.m4963a();
        }
        return zM4936j1;
    }

    /* renamed from: b1 */
    public void m4917b1(C33550h c33550h) {
        C1552k.m4991c(c33550h);
    }

    /* renamed from: c0 */
    public final void m4918c0() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f7453E.findViewById(R.id.content);
        View decorView = this.f7479o.getDecorView();
        contentFrameLayout.m5451a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f7478n.obtainStyledAttributes(C1533R.styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(C1533R.styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(C1533R.styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes.getValue(C1533R.styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.getValue(C1533R.styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes.getValue(C1533R.styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes.getValue(C1533R.styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    /* renamed from: c1 */
    public final boolean m4919c1() {
        ViewGroup viewGroup;
        return this.f7451D && (viewGroup = this.f7453E) != null && viewGroup.isLaidOut();
    }

    /* renamed from: d0 */
    public final void m4920d0(@NonNull Window window) {
        if (this.f7479o != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof C1555n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        C1555n c1555n = new C1555n(callback);
        this.f7480p = c1555n;
        window.setCallback(c1555n);
        C1689f0 c1689f0M5656u = C1689f0.m5656u(this.f7478n, null, f7443I0);
        Drawable drawableM5665h = c1689f0M5656u.m5665h(0);
        if (drawableM5665h != null) {
            window.setBackgroundDrawable(drawableM5665h);
        }
        c1689f0M5656u.m5678x();
        this.f7479o = window;
        if (Build.VERSION.SDK_INT < 33 || this.f7454E0 != null) {
            return;
        }
        mo4900T(null);
    }

    /* renamed from: d1 */
    public final boolean m4921d1(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f7479o.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    /* renamed from: e0 */
    public C33550h m4922e0(@NonNull Context context) {
        C33550h c33550hM5052x;
        if (Build.VERSION.SDK_INT >= 33 || (c33550hM5052x = AbstractC1565g.m5052x()) == null) {
            return null;
        }
        C33550h c33550hM4868A0 = m4868A0(context.getApplicationContext().getResources().getConfiguration());
        C33550h c33550hM5096b = C1579u.m5096b(c33550hM5052x, c33550hM4868A0);
        return c33550hM5096b.m99663e() ? c33550hM4868A0 : c33550hM5096b;
    }

    /* renamed from: e1 */
    public boolean m4923e1() {
        if (this.f7454E0 == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateM4870B0 = m4870B0(0, false);
        return (panelFeatureStateM4870B0 != null && panelFeatureStateM4870B0.f7514o) || this.f7491x != null;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: f */
    public void mo4924f(View view, ViewGroup.LayoutParams layoutParams) {
        m4952s0();
        ((ViewGroup) this.f7453E.findViewById(R.id.content)).addView(view, layoutParams);
        this.f7480p.m4998c(this.f7479o.getCallback());
    }

    /* renamed from: f0 */
    public final int m4925f0() {
        int i14 = this.f7473W;
        return i14 != -100 ? i14 : AbstractC1565g.m5050s();
    }

    /* renamed from: f1 */
    public AbstractC35845b m4926f1(@NonNull AbstractC35845b.a aVar) {
        AbstractC35845b abstractC35845bOnWindowStartingSupportActionMode;
        Context c35847d;
        InterfaceC1562d interfaceC1562d;
        m4951r0();
        AbstractC35845b abstractC35845b = this.f7491x;
        if (abstractC35845b != null) {
            abstractC35845b.mo5130c();
        }
        if (!(aVar instanceof C1550i)) {
            aVar = new C1550i(aVar);
        }
        InterfaceC1562d interfaceC1562d2 = this.f7481q;
        if (interfaceC1562d2 == null || this.f7471U) {
            abstractC35845bOnWindowStartingSupportActionMode = null;
        } else {
            try {
                abstractC35845bOnWindowStartingSupportActionMode = interfaceC1562d2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
            }
        }
        if (abstractC35845bOnWindowStartingSupportActionMode != null) {
            this.f7491x = abstractC35845bOnWindowStartingSupportActionMode;
        } else {
            if (this.f7493y == null) {
                if (this.f7463M) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f7478n.getTheme();
                    theme.resolveAttribute(C1533R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f7478n.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        c35847d = new C35847d(this.f7478n, 0);
                        c35847d.getTheme().setTo(themeNewTheme);
                    } else {
                        c35847d = this.f7478n;
                    }
                    this.f7493y = new ActionBarContextView(c35847d);
                    PopupWindow popupWindow = new PopupWindow(c35847d, (AttributeSet) null, C1533R.attr.actionModePopupWindowStyle);
                    this.f7495z = popupWindow;
                    C3777h.m16619b(popupWindow, 2);
                    this.f7495z.setContentView(this.f7493y);
                    this.f7495z.setWidth(-1);
                    c35847d.getTheme().resolveAttribute(C1533R.attr.actionBarSize, typedValue, true);
                    this.f7493y.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, c35847d.getResources().getDisplayMetrics()));
                    this.f7495z.setHeight(-2);
                    this.f7445A = new RunnableC1545d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f7453E.findViewById(C1533R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m4958w0()));
                        this.f7493y = (ActionBarContextView) viewStubCompat.m5586a();
                    }
                }
            }
            if (this.f7493y != null) {
                m4951r0();
                this.f7493y.m5343k();
                C35848e c35848e = new C35848e(this.f7493y.getContext(), this.f7493y, aVar, this.f7495z == null);
                if (aVar.mo4985c(c35848e, c35848e.mo5132e())) {
                    c35848e.mo5136k();
                    this.f7493y.m5340h(c35848e);
                    this.f7491x = c35848e;
                    if (m4919c1()) {
                        this.f7493y.setAlpha(0.0f);
                        C46063m1 c46063m1M145331b = C46023c1.m145002e(this.f7493y).m145331b(1.0f);
                        this.f7447B = c46063m1M145331b;
                        c46063m1M145331b.m145336g(new C1546e());
                    } else {
                        this.f7493y.setAlpha(1.0f);
                        this.f7493y.setVisibility(0);
                        if (this.f7493y.getParent() instanceof View) {
                            C46023c1.m145015k0((View) this.f7493y.getParent());
                        }
                    }
                    if (this.f7495z != null) {
                        this.f7479o.getDecorView().post(this.f7445A);
                    }
                } else {
                    this.f7491x = null;
                }
            }
        }
        AbstractC35845b abstractC35845b2 = this.f7491x;
        if (abstractC35845b2 != null && (interfaceC1562d = this.f7481q) != null) {
            interfaceC1562d.onSupportActionModeStarted(abstractC35845b2);
        }
        m4938k1();
        return this.f7491x;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: g */
    public boolean mo4927g() {
        if (AbstractC1565g.m5035C(this.f7478n) && AbstractC1565g.m5052x() != null && !AbstractC1565g.m5052x().equals(AbstractC1565g.m5053y())) {
            m5054k(this.f7478n);
        }
        return m4913a0(true);
    }

    /* renamed from: g0 */
    public void m4928g0(int i14, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i14 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f7466P;
                if (i14 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i14];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f7509j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f7514o) && !this.f7471U) {
            this.f7480p.m4999d(this.f7479o.getCallback(), i14, menu);
        }
    }

    /* renamed from: g1 */
    public final void m4929g1() {
        if (this.f7451D) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: h */
    public boolean mo4930h() {
        return m4913a0(true);
    }

    /* renamed from: h0 */
    public void m4931h0(@NonNull C1594e c1594e) {
        if (this.f7465O) {
            return;
        }
        this.f7465O = true;
        this.f7485u.mo5354j();
        Window.Callback callbackM4873D0 = m4873D0();
        if (callbackM4873D0 != null && !this.f7471U) {
            callbackM4873D0.onPanelClosed(108, c1594e);
        }
        this.f7465O = false;
    }

    /* renamed from: h1 */
    public final AppCompatActivity m4932h1() {
        for (Context baseContext = this.f7478n; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* renamed from: i0 */
    public final void m4933i0() {
        AutoNightModeManager autoNightModeManager = this.f7486u0;
        if (autoNightModeManager != null) {
            autoNightModeManager.m4963a();
        }
        AutoNightModeManager autoNightModeManager2 = this.f7488v0;
        if (autoNightModeManager2 != null) {
            autoNightModeManager2.m4963a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i1 */
    public final void m4934i1(Configuration configuration) {
        Activity activity = (Activity) this.f7477m;
        if (activity instanceof InterfaceC4149x) {
            if (((InterfaceC4149x) activity).getLifecycle().getState().m18755b(AbstractC4126q.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f7470T || this.f7471U) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* renamed from: j0 */
    public void m4935j0(int i14) {
        m4937k0(m4870B0(i14, true), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* renamed from: j1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m4936j1(int r10, p308i3.C33550h r11, boolean r12) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r9 = this;
            android.content.Context r1 = r9.f7478n
            r4 = 0
            r5 = 0
            r0 = r9
            r2 = r10
            r3 = r11
            android.content.res.Configuration r9 = r0.m4939l0(r1, r2, r3, r4, r5)
            android.content.Context r10 = r0.f7478n
            int r10 = r0.m4959x0(r10)
            android.content.res.Configuration r11 = r0.f7472V
            if (r11 != 0) goto L1f
            android.content.Context r11 = r0.f7478n
            android.content.res.Resources r11 = r11.getResources()
            android.content.res.Configuration r11 = r11.getConfiguration()
        L1f:
            int r1 = r11.uiMode
            r1 = r1 & 48
            int r4 = r9.uiMode
            r4 = r4 & 48
            i3.h r11 = r0.m4868A0(r11)
            r5 = 0
            if (r3 != 0) goto L30
            r6 = r5
            goto L34
        L30:
            i3.h r6 = r0.m4868A0(r9)
        L34:
            r7 = 0
            if (r1 == r4) goto L3a
            r1 = 512(0x200, float:7.175E-43)
            goto L3b
        L3a:
            r1 = r7
        L3b:
            if (r6 == 0) goto L45
            boolean r11 = r11.equals(r6)
            if (r11 != 0) goto L45
            r1 = r1 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r11 = ~r10
            r11 = r11 & r1
            r8 = 1
            if (r11 == 0) goto L8c
            if (r12 == 0) goto L8c
            boolean r11 = r0.f7469S
            if (r11 == 0) goto L8c
            boolean r11 = androidx.appcompat.app.AppCompatDelegateImpl.f7444J0
            if (r11 != 0) goto L58
            boolean r11 = r0.f7470T
            if (r11 == 0) goto L8c
        L58:
            java.lang.Object r11 = r0.f7477m
            boolean r12 = r11 instanceof android.app.Activity
            if (r12 == 0) goto L8c
            android.app.Activity r11 = (android.app.Activity) r11
            boolean r11 = r11.isChild()
            if (r11 != 0) goto L8c
            int r11 = android.os.Build.VERSION.SDK_INT
            r12 = 31
            if (r11 < r12) goto L83
            r11 = r1 & 8192(0x2000, float:1.14794E-41)
            if (r11 == 0) goto L83
            java.lang.Object r11 = r0.f7477m
            android.app.Activity r11 = (android.app.Activity) r11
            android.view.Window r11 = r11.getWindow()
            android.view.View r11 = r11.getDecorView()
            int r9 = r9.getLayoutDirection()
            r11.setLayoutDirection(r9)
        L83:
            java.lang.Object r9 = r0.f7477m
            android.app.Activity r9 = (android.app.Activity) r9
            androidx.core.app.C3731a.m16207e(r9)
            r9 = r8
            goto L8d
        L8c:
            r9 = r7
        L8d:
            if (r9 != 0) goto L9a
            if (r1 == 0) goto L9a
            r9 = r1 & r10
            if (r9 != r1) goto L96
            r7 = r8
        L96:
            r0.m4940l1(r4, r6, r7, r5)
            goto L9b
        L9a:
            r8 = r9
        L9b:
            if (r8 == 0) goto Lb7
            java.lang.Object r9 = r0.f7477m
            boolean r10 = r9 instanceof androidx.appcompat.app.AppCompatActivity
            if (r10 == 0) goto Lb7
            r10 = r1 & 512(0x200, float:7.175E-43)
            if (r10 == 0) goto Lac
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
            r9.onNightModeChanged(r2)
        Lac:
            r9 = r1 & 4
            if (r9 == 0) goto Lb7
            java.lang.Object r9 = r0.f7477m
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
            r9.onLocalesChanged(r3)
        Lb7:
            if (r6 == 0) goto Lca
            android.content.Context r9 = r0.f7478n
            android.content.res.Resources r9 = r9.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            i3.h r9 = r0.m4868A0(r9)
            r0.m4917b1(r9)
        Lca:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.m4936j1(int, i3.h, boolean):boolean");
    }

    /* renamed from: k0 */
    public void m4937k0(PanelFeatureState panelFeatureState, boolean z14) {
        ViewGroup viewGroup;
        InterfaceC1707p interfaceC1707p;
        if (z14 && panelFeatureState.f7500a == 0 && (interfaceC1707p = this.f7485u) != null && interfaceC1707p.mo5348d()) {
            m4931h0(panelFeatureState.f7509j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f7478n.getSystemService("window");
        if (windowManager != null && panelFeatureState.f7514o && (viewGroup = panelFeatureState.f7506g) != null) {
            windowManager.removeView(viewGroup);
            if (z14) {
                m4928g0(panelFeatureState.f7500a, panelFeatureState, null);
            }
        }
        panelFeatureState.f7512m = false;
        panelFeatureState.f7513n = false;
        panelFeatureState.f7514o = false;
        panelFeatureState.f7507h = null;
        panelFeatureState.f7516q = true;
        if (this.f7467Q == panelFeatureState) {
            this.f7467Q = null;
        }
        if (panelFeatureState.f7500a == 0) {
            m4938k1();
        }
    }

    /* renamed from: k1 */
    public void m4938k1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zM4923e1 = m4923e1();
            if (zM4923e1 && this.f7456F0 == null) {
                this.f7456F0 = C1554m.m4995b(this.f7454E0, this);
            } else {
                if (zM4923e1 || (onBackInvokedCallback = this.f7456F0) == null) {
                    return;
                }
                C1554m.m4996c(this.f7454E0, onBackInvokedCallback);
                this.f7456F0 = null;
            }
        }
    }

    @NonNull
    /* renamed from: l0 */
    public final Configuration m4939l0(@NonNull Context context, int i14, C33550h c33550h, Configuration configuration, boolean z14) {
        int i15 = i14 != 1 ? i14 != 2 ? z14 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i15 | (configuration2.uiMode & (-49));
        if (c33550h != null) {
            m4914a1(configuration2, c33550h);
        }
        return configuration2;
    }

    /* renamed from: l1 */
    public final void m4940l1(int i14, C33550h c33550h, boolean z14, Configuration configuration) {
        Resources resources = this.f7478n.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i14 | (resources.getConfiguration().uiMode & (-49));
        if (c33550h != null) {
            m4914a1(configuration2, c33550h);
        }
        resources.updateConfiguration(configuration2, null);
        int i15 = this.f7474X;
        if (i15 != 0) {
            this.f7478n.setTheme(i15);
            this.f7478n.getTheme().applyStyle(this.f7474X, true);
        }
        if (z14 && (this.f7477m instanceof Activity)) {
            m4934i1(configuration2);
        }
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    @NonNull
    /* renamed from: m */
    public Context mo4941m(@NonNull Context context) {
        AppCompatDelegateImpl appCompatDelegateImpl;
        Context context2;
        this.f7469S = true;
        int iM4887K0 = m4887K0(context, m4925f0());
        if (AbstractC1565g.m5035C(context)) {
            AbstractC1565g.m5041Z(context);
        }
        C33550h c33550hM4922e0 = m4922e0(context);
        if (context instanceof ContextThemeWrapper) {
            appCompatDelegateImpl = this;
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(appCompatDelegateImpl.m4939l0(context2, iM4887K0, c33550hM4922e0, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            appCompatDelegateImpl = this;
            context2 = context;
        }
        if (context2 instanceof C35847d) {
            try {
                ((C35847d) context2).m107180a(appCompatDelegateImpl.m4939l0(context2, iM4887K0, c33550hM4922e0, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f7444J0) {
            return super.mo4941m(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationM4939l0 = appCompatDelegateImpl.m4939l0(context2, iM4887K0, c33550hM4922e0, !configuration2.equals(configuration3) ? m4866v0(configuration2, configuration3) : null, true);
        C35847d c35847d = new C35847d(context2, C1533R.style.Theme_AppCompat_Empty);
        c35847d.m107180a(configurationM4939l0);
        try {
            if (context2.getTheme() != null) {
                C5939h.f.m26642a(c35847d.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.mo4941m(c35847d);
    }

    /* renamed from: m0 */
    public final ViewGroup m4942m0() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f7478n.obtainStyledAttributes(C1533R.styleable.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.AppCompatTheme_windowNoTitle, false)) {
            mo4890N(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.AppCompatTheme_windowActionBar, false)) {
            mo4890N(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            mo4890N(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            mo4890N(10);
        }
        this.f7463M = typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        m4954t0();
        this.f7479o.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f7478n);
        if (this.f7464N) {
            viewGroup = this.f7462L ? (ViewGroup) layoutInflaterFrom.inflate(C1533R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(C1533R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f7463M) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(C1533R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f7461K = false;
            this.f7460J = false;
        } else if (this.f7460J) {
            TypedValue typedValue = new TypedValue();
            this.f7478n.getTheme().resolveAttribute(C1533R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C35847d(this.f7478n, typedValue.resourceId) : this.f7478n).inflate(C1533R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC1707p interfaceC1707p = (InterfaceC1707p) viewGroup.findViewById(C1533R.id.decor_content_parent);
            this.f7485u = interfaceC1707p;
            interfaceC1707p.setWindowCallback(m4873D0());
            if (this.f7461K) {
                this.f7485u.mo5353i(109);
            }
            if (this.f7458H) {
                this.f7485u.mo5353i(2);
            }
            if (this.f7459I) {
                this.f7485u.mo5353i(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f7460J + ", windowActionBarOverlay: " + this.f7461K + ", android:windowIsFloating: " + this.f7463M + ", windowActionModeOverlay: " + this.f7462L + ", windowNoTitle: " + this.f7464N + " }");
        }
        C46023c1.m144960C0(viewGroup, new C1543b());
        if (this.f7485u == null) {
            this.f7455F = (TextView) viewGroup.findViewById(C1533R.id.title);
        }
        C1703m0.m5753c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(C1533R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f7479o.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f7479o.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C1544c());
        return viewGroup;
    }

    /* renamed from: m1 */
    public final int m4943m1(C46032e2 c46032e2, Rect rect) {
        boolean z14;
        boolean z15;
        int iM145185m = c46032e2 != null ? c46032e2.m145185m() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f7493y;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z14 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f7493y.getLayoutParams();
            if (this.f7493y.isShown()) {
                if (this.f7446A0 == null) {
                    this.f7446A0 = new Rect();
                    this.f7448B0 = new Rect();
                }
                Rect rect2 = this.f7446A0;
                Rect rect3 = this.f7448B0;
                if (c46032e2 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c46032e2.m145183k(), c46032e2.m145185m(), c46032e2.m145184l(), c46032e2.m145182j());
                }
                C1703m0.m5751a(this.f7453E, rect2, rect3);
                int i14 = rect2.top;
                int i15 = rect2.left;
                int i16 = rect2.right;
                C46032e2 c46032e2M144965F = C46023c1.m144965F(this.f7453E);
                int iM145183k = c46032e2M144965F == null ? 0 : c46032e2M144965F.m145183k();
                int iM145184l = c46032e2M144965F == null ? 0 : c46032e2M144965F.m145184l();
                if (marginLayoutParams.topMargin == i14 && marginLayoutParams.leftMargin == i15 && marginLayoutParams.rightMargin == i16) {
                    z15 = false;
                } else {
                    marginLayoutParams.topMargin = i14;
                    marginLayoutParams.leftMargin = i15;
                    marginLayoutParams.rightMargin = i16;
                    z15 = true;
                }
                if (i14 <= 0 || this.f7457G != null) {
                    View view = this.f7457G;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i17 = marginLayoutParams2.height;
                        int i18 = marginLayoutParams.topMargin;
                        if (i17 != i18 || marginLayoutParams2.leftMargin != iM145183k || marginLayoutParams2.rightMargin != iM145184l) {
                            marginLayoutParams2.height = i18;
                            marginLayoutParams2.leftMargin = iM145183k;
                            marginLayoutParams2.rightMargin = iM145184l;
                            this.f7457G.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f7478n);
                    this.f7457G = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iM145183k;
                    layoutParams.rightMargin = iM145184l;
                    this.f7453E.addView(this.f7457G, -1, layoutParams);
                }
                View view3 = this.f7457G;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    m4945n1(this.f7457G);
                }
                if (!this.f7462L && z) {
                    iM145185m = 0;
                }
                z14 = z;
                z = z15;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z14 = false;
            } else {
                z14 = false;
                z = false;
            }
            if (z) {
                this.f7493y.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f7457G;
        if (view4 != null) {
            view4.setVisibility(z14 ? 0 : 8);
        }
        return iM145185m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n0 */
    public View m4944n0(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z14;
        if (this.f7450C0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f7478n.obtainStyledAttributes(C1533R.styleable.AppCompatTheme);
            String string = typedArrayObtainStyledAttributes.getString(C1533R.styleable.AppCompatTheme_viewInflaterClass);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f7450C0 = new C1576r();
            } else {
                try {
                    this.f7450C0 = (C1576r) this.f7478n.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th4) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th4);
                    this.f7450C0 = new C1576r();
                }
            }
        }
        boolean z15 = f7442H0;
        boolean zM4921d1 = false;
        if (z15) {
            if (this.f7452D0 == null) {
                this.f7452D0 = new C1578t();
            }
            if (this.f7452D0.m5094a(attributeSet)) {
                z14 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zM4921d1 = m4921d1((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zM4921d1 = true;
                }
                z14 = zM4921d1;
            }
        } else {
            z14 = zM4921d1;
        }
        return this.f7450C0.m5084r(view, str, context, attributeSet, z14, z15, true, C1701l0.m5750c());
    }

    /* renamed from: n1 */
    public final void m4945n1(View view) {
        view.setBackgroundColor((C46023c1.m144975K(view) & Segment.SIZE) != 0 ? C0149a.getColor(this.f7478n, C1533R.color.abc_decor_view_status_guard_light) : C0149a.getColor(this.f7478n, C1533R.color.abc_decor_view_status_guard));
    }

    /* renamed from: o0 */
    public void m4946o0() {
        C1594e c1594e;
        InterfaceC1707p interfaceC1707p = this.f7485u;
        if (interfaceC1707p != null) {
            interfaceC1707p.mo5354j();
        }
        if (this.f7495z != null) {
            this.f7479o.getDecorView().removeCallbacks(this.f7445A);
            if (this.f7495z.isShowing()) {
                try {
                    this.f7495z.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f7495z = null;
        }
        m4951r0();
        PanelFeatureState panelFeatureStateM4870B0 = m4870B0(0, false);
        if (panelFeatureStateM4870B0 == null || (c1594e = panelFeatureStateM4870B0.f7509j) == null) {
            return;
        }
        c1594e.close();
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return m4944n0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: p */
    public <T extends View> T mo4947p(int i14) {
        m4952s0();
        return (T) this.f7479o.findViewById(i14);
    }

    /* renamed from: p0 */
    public boolean m4948p0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f7477m;
        if (((obj instanceof C46093u.a) || (obj instanceof DialogC1574p)) && (decorView = this.f7479o.getDecorView()) != null && C46093u.m145450a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f7480p.m4997b(this.f7479o.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? m4889M0(keyCode, keyEvent) : m4894P0(keyCode, keyEvent);
    }

    /* renamed from: q0 */
    public void m4949q0(int i14) {
        PanelFeatureState panelFeatureStateM4870B0;
        PanelFeatureState panelFeatureStateM4870B02 = m4870B0(i14, true);
        if (panelFeatureStateM4870B02.f7509j != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateM4870B02.f7509j.m5242R(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateM4870B02.f7518s = bundle;
            }
            panelFeatureStateM4870B02.f7509j.m5260e0();
            panelFeatureStateM4870B02.f7509j.clear();
        }
        panelFeatureStateM4870B02.f7517r = true;
        panelFeatureStateM4870B02.f7516q = true;
        if ((i14 != 108 && i14 != 0) || this.f7485u == null || (panelFeatureStateM4870B0 = m4870B0(0, false)) == null) {
            return;
        }
        panelFeatureStateM4870B0.f7512m = false;
        m4909X0(panelFeatureStateM4870B0, null);
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: r */
    public Context mo4950r() {
        return this.f7478n;
    }

    /* renamed from: r0 */
    public void m4951r0() {
        C46063m1 c46063m1 = this.f7447B;
        if (c46063m1 != null) {
            c46063m1.m145332c();
        }
    }

    /* renamed from: s0 */
    public final void m4952s0() {
        if (this.f7451D) {
            return;
        }
        this.f7453E = m4942m0();
        CharSequence charSequenceM4871C0 = m4871C0();
        if (!TextUtils.isEmpty(charSequenceM4871C0)) {
            InterfaceC1707p interfaceC1707p = this.f7485u;
            if (interfaceC1707p != null) {
                interfaceC1707p.setWindowTitle(charSequenceM4871C0);
            } else if (m4905V0() != null) {
                m4905V0().mo5002A(charSequenceM4871C0);
            } else {
                TextView textView = this.f7455F;
                if (textView != null) {
                    textView.setText(charSequenceM4871C0);
                }
            }
        }
        m4918c0();
        m4901T0(this.f7453E);
        this.f7451D = true;
        PanelFeatureState panelFeatureStateM4870B0 = m4870B0(0, false);
        if (this.f7471U) {
            return;
        }
        if (panelFeatureStateM4870B0 == null || panelFeatureStateM4870B0.f7509j == null) {
            m4883I0(108);
        }
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: t */
    public final InterfaceC1560b mo4953t() {
        return new C1547f();
    }

    /* renamed from: t0 */
    public final void m4954t0() {
        if (this.f7479o == null) {
            Object obj = this.f7477m;
            if (obj instanceof Activity) {
                m4920d0(((Activity) obj).getWindow());
            }
        }
        if (this.f7479o == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: u */
    public int mo4955u() {
        return this.f7473W;
    }

    /* renamed from: u0 */
    public PanelFeatureState m4956u0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f7466P;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i14 = 0; i14 < length; i14++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i14];
            if (panelFeatureState != null && panelFeatureState.f7509j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: w */
    public MenuInflater mo4957w() {
        if (this.f7483s == null) {
            m4875E0();
            AbstractC1559a abstractC1559a = this.f7482r;
            this.f7483s = new C35850g(abstractC1559a != null ? abstractC1559a.mo5009j() : this.f7478n);
        }
        return this.f7483s;
    }

    /* renamed from: w0 */
    public final Context m4958w0() {
        AbstractC1559a abstractC1559aMo4961z = mo4961z();
        Context contextMo5009j = abstractC1559aMo4961z != null ? abstractC1559aMo4961z.mo5009j() : null;
        return contextMo5009j == null ? this.f7478n : contextMo5009j;
    }

    /* renamed from: x0 */
    public final int m4959x0(Context context) throws PackageManager.NameNotFoundException {
        if (!this.f7476Z && (this.f7477m instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f7477m.getClass()), 269221888);
                if (activityInfo != null) {
                    this.f7475Y = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e14) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e14);
                this.f7475Y = 0;
            }
        }
        this.f7476Z = true;
        return this.f7475Y;
    }

    /* renamed from: y0 */
    public final AutoNightModeManager m4960y0(@NonNull Context context) {
        if (this.f7488v0 == null) {
            this.f7488v0 = new C1556o(context);
        }
        return this.f7488v0;
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: z */
    public AbstractC1559a mo4961z() {
        m4875E0();
        return this.f7482r;
    }

    /* renamed from: z0 */
    public final AutoNightModeManager m4962z0(@NonNull Context context) {
        if (this.f7486u0 == null) {
            this.f7486u0 = new C1557p(C1582x.m5102a(context));
        }
        return this.f7486u0;
    }

    public AppCompatDelegateImpl(Dialog dialog, InterfaceC1562d interfaceC1562d) {
        this(dialog.getContext(), dialog.getWindow(), interfaceC1562d, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public AppCompatDelegateImpl(Context context, Window window, InterfaceC1562d interfaceC1562d, Object obj) {
        C1739a1<String, Integer> c1739a1;
        Integer num;
        AppCompatActivity appCompatActivityM4932h1;
        this.f7447B = null;
        this.f7449C = true;
        this.f7473W = -100;
        this.f7494y0 = new RunnableC1542a();
        this.f7478n = context;
        this.f7481q = interfaceC1562d;
        this.f7477m = obj;
        if (this.f7473W == -100 && (obj instanceof Dialog) && (appCompatActivityM4932h1 = m4932h1()) != null) {
            this.f7473W = appCompatActivityM4932h1.getDelegate().mo4955u();
        }
        if (this.f7473W == -100 && (num = (c1739a1 = f7441G0).get(obj.getClass().getName())) != null) {
            this.f7473W = num.intValue();
            c1739a1.remove(obj.getClass().getName());
        }
        if (window != null) {
            m4920d0(window);
        }
        C1684d.m5623h();
    }

    /* renamed from: androidx.appcompat.app.AppCompatDelegateImpl$c */
    public class C1544c implements ContentFrameLayout.InterfaceC1636a {
        public C1544c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC1636a
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.m4946o0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.InterfaceC1636a
        /* renamed from: a */
        public void mo4977a() {
        }
    }

    @Override // androidx.appcompat.app.AbstractC1565g
    /* renamed from: I */
    public void mo4882I(Bundle bundle) {
    }

    /* renamed from: T0 */
    public void m4901T0(ViewGroup viewGroup) {
    }
}
