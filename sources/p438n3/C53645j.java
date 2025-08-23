package p438n3;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.expedia.bookings.utils.Constants;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p438n3.InterfaceC53648m;

/* compiled from: AccessibilityNodeInfoCompat.java */
/* renamed from: n3.j */
/* loaded from: classes.dex */
public class C53645j {

    /* renamed from: a */
    public final AccessibilityNodeInfo f214856a;

    /* renamed from: b */
    public int f214857b = -1;

    /* renamed from: c */
    public int f214858c = -1;

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: n3.j$a */
    public static class a {

        /* renamed from: A */
        public static final a f214859A;

        /* renamed from: B */
        public static final a f214860B;

        /* renamed from: C */
        public static final a f214861C;

        /* renamed from: D */
        public static final a f214862D;

        /* renamed from: E */
        public static final a f214863E;

        /* renamed from: F */
        public static final a f214864F;

        /* renamed from: G */
        @NonNull
        public static final a f214865G;

        /* renamed from: H */
        @NonNull
        public static final a f214866H;

        /* renamed from: I */
        @NonNull
        public static final a f214867I;

        /* renamed from: J */
        @NonNull
        public static final a f214868J;

        /* renamed from: K */
        public static final a f214869K;

        /* renamed from: L */
        public static final a f214870L;

        /* renamed from: M */
        public static final a f214871M;

        /* renamed from: N */
        public static final a f214872N;

        /* renamed from: O */
        public static final a f214873O;

        /* renamed from: P */
        @NonNull
        public static final a f214874P;

        /* renamed from: Q */
        @NonNull
        public static final a f214875Q;

        /* renamed from: R */
        @NonNull
        public static final a f214876R;

        /* renamed from: S */
        @NonNull
        public static final a f214877S;

        /* renamed from: T */
        @NonNull
        public static final a f214878T;

        /* renamed from: U */
        @NonNull
        public static final a f214879U;

        /* renamed from: V */
        @NonNull
        public static final a f214880V;

        /* renamed from: e */
        public static final a f214881e = new a(1, null);

        /* renamed from: f */
        public static final a f214882f = new a(2, null);

        /* renamed from: g */
        public static final a f214883g = new a(4, null);

        /* renamed from: h */
        public static final a f214884h = new a(8, null);

        /* renamed from: i */
        public static final a f214885i = new a(16, null);

        /* renamed from: j */
        public static final a f214886j = new a(32, null);

        /* renamed from: k */
        public static final a f214887k = new a(64, null);

        /* renamed from: l */
        public static final a f214888l = new a(128, null);

        /* renamed from: m */
        public static final a f214889m = new a(256, (CharSequence) null, (Class<? extends InterfaceC53648m.a>) InterfaceC53648m.b.class);

        /* renamed from: n */
        public static final a f214890n = new a(512, (CharSequence) null, (Class<? extends InterfaceC53648m.a>) InterfaceC53648m.b.class);

        /* renamed from: o */
        public static final a f214891o = new a(1024, (CharSequence) null, (Class<? extends InterfaceC53648m.a>) InterfaceC53648m.c.class);

        /* renamed from: p */
        public static final a f214892p = new a(2048, (CharSequence) null, (Class<? extends InterfaceC53648m.a>) InterfaceC53648m.c.class);

        /* renamed from: q */
        public static final a f214893q = new a(4096, null);

        /* renamed from: r */
        public static final a f214894r = new a(Segment.SIZE, null);

        /* renamed from: s */
        public static final a f214895s = new a(Http2.INITIAL_MAX_FRAME_SIZE, null);

        /* renamed from: t */
        public static final a f214896t = new a(32768, null);

        /* renamed from: u */
        public static final a f214897u = new a(65536, null);

        /* renamed from: v */
        public static final a f214898v = new a(131072, (CharSequence) null, (Class<? extends InterfaceC53648m.a>) InterfaceC53648m.g.class);

        /* renamed from: w */
        public static final a f214899w = new a(262144, null);

        /* renamed from: x */
        public static final a f214900x = new a(524288, null);

        /* renamed from: y */
        public static final a f214901y = new a(Constants.DEFAULT_MAX_CACHE_SIZE, null);

        /* renamed from: z */
        public static final a f214902z = new a(2097152, (CharSequence) null, (Class<? extends InterfaceC53648m.a>) InterfaceC53648m.h.class);

        /* renamed from: a */
        public final Object f214903a;

        /* renamed from: b */
        public final int f214904b;

        /* renamed from: c */
        public final Class<? extends InterfaceC53648m.a> f214905c;

        /* renamed from: d */
        public final InterfaceC53648m f214906d;

        static {
            int i14 = Build.VERSION.SDK_INT;
            f214859A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f214860B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, InterfaceC53648m.e.class);
            f214861C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f214862D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f214863E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f214864F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f214865G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
            f214866H = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
            f214867I = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
            f214868J = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
            f214869K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f214870L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, InterfaceC53648m.f.class);
            f214871M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, InterfaceC53648m.d.class);
            f214872N = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
            f214873O = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
            f214874P = new a(i14 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f214875Q = new a(i14 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f214876R = new a(i14 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f214877S = new a(i14 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f214878T = new a(i14 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f214879U = new a(i14 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f214880V = new a(i14 >= 34 ? d.m168240a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i14, CharSequence charSequence) {
            this(null, i14, charSequence, null, null);
        }

        /* renamed from: a */
        public a m168223a(CharSequence charSequence, InterfaceC53648m interfaceC53648m) {
            return new a(null, this.f214904b, charSequence, interfaceC53648m, this.f214905c);
        }

        /* renamed from: b */
        public int m168224b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f214903a).getId();
        }

        /* renamed from: c */
        public CharSequence m168225c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f214903a).getLabel();
        }

        /* renamed from: d */
        public boolean m168226d(View view, Bundle bundle) {
            InterfaceC53648m.a aVarNewInstance;
            if (this.f214906d == null) {
                return false;
            }
            Class<? extends InterfaceC53648m.a> cls = this.f214905c;
            InterfaceC53648m.a aVar = null;
            if (cls != null) {
                try {
                    aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                } catch (Exception e14) {
                    e = e14;
                }
                try {
                    aVarNewInstance.m168260a(bundle);
                    aVar = aVarNewInstance;
                } catch (Exception e15) {
                    e = e15;
                    aVar = aVarNewInstance;
                    Class<? extends InterfaceC53648m.a> cls2 = this.f214905c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    return this.f214906d.mo23227a(view, aVar);
                }
            }
            return this.f214906d.mo23227a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f214903a;
            return obj2 == null ? aVar.f214903a == null : obj2.equals(aVar.f214903a);
        }

        public int hashCode() {
            Object obj = this.f214903a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        @NonNull
        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("AccessibilityActionCompat: ");
            String strM168126h = C53645j.m168126h(this.f214904b);
            if (strM168126h.equals("ACTION_UNKNOWN") && m168225c() != null) {
                strM168126h = m168225c().toString();
            }
            sb4.append(strM168126h);
            return sb4.toString();
        }

        public a(int i14, CharSequence charSequence, InterfaceC53648m interfaceC53648m) {
            this(null, i14, charSequence, interfaceC53648m, null);
        }

        public a(Object obj) {
            this(obj, 0, null, null, null);
        }

        public a(int i14, CharSequence charSequence, Class<? extends InterfaceC53648m.a> cls) {
            this(null, i14, charSequence, null, cls);
        }

        public a(Object obj, int i14, CharSequence charSequence, InterfaceC53648m interfaceC53648m, Class<? extends InterfaceC53648m.a> cls) {
            this.f214904b = i14;
            this.f214906d = interfaceC53648m;
            if (obj == null) {
                this.f214903a = new AccessibilityNodeInfo.AccessibilityAction(i14, charSequence);
            } else {
                this.f214903a = obj;
            }
            this.f214905c = cls;
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: n3.j$b */
    public static class b {
        /* renamed from: a */
        public static Object m168227a(int i14, float f14, float f15, float f16) {
            return new AccessibilityNodeInfo.RangeInfo(i14, f14, f15, f16);
        }

        /* renamed from: b */
        public static CharSequence m168228b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        /* renamed from: c */
        public static void m168229c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: n3.j$c */
    public static class c {
        /* renamed from: a */
        public static f m168230a(boolean z14, int i14, int i15, int i16, int i17, boolean z15, String str, String str2) {
            return new f(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z14).setColumnIndex(i14).setRowIndex(i15).setColumnSpan(i16).setRowSpan(i17).setSelected(z15).setRowTitle(str).setColumnTitle(str2).build());
        }

        /* renamed from: b */
        public static C53645j m168231b(AccessibilityNodeInfo accessibilityNodeInfo, int i14, int i15) {
            return C53645j.m168125X0(accessibilityNodeInfo.getChild(i14, i15));
        }

        /* renamed from: c */
        public static String m168232c(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        /* renamed from: d */
        public static String m168233d(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        /* renamed from: e */
        public static AccessibilityNodeInfo.ExtraRenderingInfo m168234e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        /* renamed from: f */
        public static C53645j m168235f(AccessibilityNodeInfo accessibilityNodeInfo, int i14) {
            return C53645j.m168125X0(accessibilityNodeInfo.getParent(i14));
        }

        /* renamed from: g */
        public static String m168236g(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        /* renamed from: h */
        public static boolean m168237h(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        /* renamed from: i */
        public static void m168238i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z14) {
            accessibilityNodeInfo.setTextSelectable(z14);
        }

        /* renamed from: j */
        public static void m168239j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: n3.j$d */
    public static class d {
        /* renamed from: a */
        public static AccessibilityNodeInfo.AccessibilityAction m168240a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        /* renamed from: b */
        public static void m168241b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        /* renamed from: c */
        public static CharSequence m168242c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        /* renamed from: d */
        public static long m168243d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        /* renamed from: e */
        public static boolean m168244e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        /* renamed from: f */
        public static boolean m168245f(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        /* renamed from: g */
        public static void m168246g(AccessibilityNodeInfo accessibilityNodeInfo, boolean z14) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z14);
        }

        /* renamed from: h */
        public static void m168247h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        /* renamed from: i */
        public static void m168248i(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        /* renamed from: j */
        public static void m168249j(AccessibilityNodeInfo accessibilityNodeInfo, long j14) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j14));
        }

        /* renamed from: k */
        public static void m168250k(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z14) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z14);
        }

        /* renamed from: l */
        public static void m168251l(AccessibilityNodeInfo accessibilityNodeInfo, boolean z14) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z14);
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: n3.j$e */
    public static class e {

        /* renamed from: a */
        public final Object f214907a;

        public e(Object obj) {
            this.f214907a = obj;
        }

        /* renamed from: a */
        public static e m168252a(int i14, int i15, boolean z14, int i16) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i14, i15, z14, i16));
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: n3.j$f */
    public static class f {

        /* renamed from: a */
        public final Object f214908a;

        public f(Object obj) {
            this.f214908a = obj;
        }

        /* renamed from: a */
        public static f m168253a(int i14, int i15, int i16, int i17, boolean z14, boolean z15) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, i15, i16, i17, z14, z15));
        }
    }

    /* compiled from: AccessibilityNodeInfoCompat.java */
    /* renamed from: n3.j$g */
    public static class g {

        /* renamed from: a */
        public final Object f214909a;

        public g(Object obj) {
            this.f214909a = obj;
        }

        /* renamed from: a */
        public static g m168254a(int i14, float f14, float f15, float f16) {
            return new g(AccessibilityNodeInfo.RangeInfo.obtain(i14, f14, f15, f16));
        }
    }

    @Deprecated
    public C53645j(Object obj) {
        this.f214856a = (AccessibilityNodeInfo) obj;
    }

    /* renamed from: U */
    public static C53645j m168121U() {
        return m168124W0(AccessibilityNodeInfo.obtain());
    }

    /* renamed from: V */
    public static C53645j m168122V(View view) {
        return m168124W0(AccessibilityNodeInfo.obtain(view));
    }

    /* renamed from: W */
    public static C53645j m168123W(C53645j c53645j) {
        return m168124W0(AccessibilityNodeInfo.obtain(c53645j.f214856a));
    }

    /* renamed from: W0 */
    public static C53645j m168124W0(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C53645j(accessibilityNodeInfo);
    }

    /* renamed from: X0 */
    public static C53645j m168125X0(Object obj) {
        if (obj != null) {
            return new C53645j(obj);
        }
        return null;
    }

    /* renamed from: h */
    public static String m168126h(int i14) {
        if (i14 == 1) {
            return "ACTION_FOCUS";
        }
        if (i14 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i14) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case Segment.SIZE /* 8192 */:
                return "ACTION_SCROLL_BACKWARD";
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i14) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i14) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i14) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    /* renamed from: p */
    public static ClickableSpan[] m168127p(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* renamed from: A */
    public String m168128A() {
        return Build.VERSION.SDK_INT >= 33 ? c.m168236g(this.f214856a) : this.f214856a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    /* renamed from: A0 */
    public void m168129A0(CharSequence charSequence) {
        this.f214856a.setPackageName(charSequence);
    }

    /* renamed from: B */
    public String m168130B() {
        return this.f214856a.getViewIdResourceName();
    }

    /* renamed from: B0 */
    public void m168131B0(CharSequence charSequence) {
        this.f214856a.setPaneTitle(charSequence);
    }

    /* renamed from: C */
    public final boolean m168132C() {
        return !m168183f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* renamed from: C0 */
    public void m168133C0(View view) {
        this.f214857b = -1;
        this.f214856a.setParent(view);
    }

    /* renamed from: D */
    public boolean m168134D() {
        return Build.VERSION.SDK_INT >= 34 ? d.m168245f(this.f214856a) : m168190j(64);
    }

    /* renamed from: D0 */
    public void m168135D0(View view, int i14) {
        this.f214857b = i14;
        this.f214856a.setParent(view, i14);
    }

    /* renamed from: E */
    public boolean m168136E() {
        return this.f214856a.isCheckable();
    }

    /* renamed from: E0 */
    public void m168137E0(boolean z14) {
        this.f214856a.setPassword(z14);
    }

    /* renamed from: F */
    public boolean m168138F() {
        return this.f214856a.isChecked();
    }

    /* renamed from: F0 */
    public void m168139F0(g gVar) {
        this.f214856a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gVar.f214909a);
    }

    /* renamed from: G */
    public boolean m168140G() {
        return this.f214856a.isClickable();
    }

    /* renamed from: G0 */
    public void m168141G0(CharSequence charSequence) {
        this.f214856a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    /* renamed from: H */
    public boolean m168142H() {
        return this.f214856a.isContextClickable();
    }

    /* renamed from: H0 */
    public void m168143H0(boolean z14) {
        this.f214856a.setScreenReaderFocusable(z14);
    }

    /* renamed from: I */
    public boolean m168144I() {
        return this.f214856a.isEnabled();
    }

    /* renamed from: I0 */
    public void m168145I0(boolean z14) {
        this.f214856a.setScrollable(z14);
    }

    /* renamed from: J */
    public boolean m168146J() {
        return this.f214856a.isFocusable();
    }

    /* renamed from: J0 */
    public void m168147J0(boolean z14) {
        this.f214856a.setSelected(z14);
    }

    /* renamed from: K */
    public boolean m168148K() {
        return this.f214856a.isFocused();
    }

    /* renamed from: K0 */
    public void m168149K0(boolean z14) {
        this.f214856a.setShowingHintText(z14);
    }

    /* renamed from: L */
    public boolean m168150L() {
        return m168190j(67108864);
    }

    /* renamed from: L0 */
    public void m168151L0(View view, int i14) {
        this.f214858c = i14;
        this.f214856a.setSource(view, i14);
    }

    /* renamed from: M */
    public boolean m168152M() {
        return this.f214856a.isImportantForAccessibility();
    }

    /* renamed from: M0 */
    public void m168153M0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.m168229c(this.f214856a, charSequence);
        } else {
            this.f214856a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* renamed from: N */
    public boolean m168154N() {
        return this.f214856a.isLongClickable();
    }

    /* renamed from: N0 */
    public void m168155N0(CharSequence charSequence) {
        this.f214856a.setText(charSequence);
    }

    /* renamed from: O */
    public boolean m168156O() {
        return this.f214856a.isPassword();
    }

    /* renamed from: O0 */
    public void m168157O0(int i14, int i15) {
        this.f214856a.setTextSelection(i14, i15);
    }

    /* renamed from: P */
    public boolean m168158P() {
        return this.f214856a.isScrollable();
    }

    /* renamed from: P0 */
    public void m168159P0(View view) {
        this.f214856a.setTraversalAfter(view);
    }

    /* renamed from: Q */
    public boolean m168160Q() {
        return this.f214856a.isSelected();
    }

    /* renamed from: Q0 */
    public void m168161Q0(View view, int i14) {
        this.f214856a.setTraversalAfter(view, i14);
    }

    /* renamed from: R */
    public boolean m168162R() {
        return this.f214856a.isShowingHintText();
    }

    /* renamed from: R0 */
    public void m168163R0(View view) {
        this.f214856a.setTraversalBefore(view);
    }

    /* renamed from: S */
    public boolean m168164S() {
        return Build.VERSION.SDK_INT >= 33 ? c.m168237h(this.f214856a) : m168190j(8388608);
    }

    /* renamed from: S0 */
    public void m168165S0(View view, int i14) {
        this.f214856a.setTraversalBefore(view, i14);
    }

    /* renamed from: T */
    public boolean m168166T() {
        return this.f214856a.isVisibleToUser();
    }

    /* renamed from: T0 */
    public void m168167T0(String str) {
        this.f214856a.setViewIdResourceName(str);
    }

    /* renamed from: U0 */
    public void m168168U0(boolean z14) {
        this.f214856a.setVisibleToUser(z14);
    }

    /* renamed from: V0 */
    public AccessibilityNodeInfo m168169V0() {
        return this.f214856a;
    }

    /* renamed from: X */
    public boolean m168170X(int i14, Bundle bundle) {
        return this.f214856a.performAction(i14, bundle);
    }

    /* renamed from: Z */
    public boolean m168172Z(a aVar) {
        return this.f214856a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f214903a);
    }

    /* renamed from: a */
    public void m168173a(int i14) {
        this.f214856a.addAction(i14);
    }

    /* renamed from: a0 */
    public void m168174a0(boolean z14) {
        this.f214856a.setAccessibilityFocused(z14);
    }

    /* renamed from: b */
    public void m168175b(a aVar) {
        this.f214856a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f214903a);
    }

    /* renamed from: b0 */
    public void m168176b0(@NonNull List<String> list) {
        this.f214856a.setAvailableExtraData(list);
    }

    /* renamed from: c */
    public void m168177c(View view) {
        this.f214856a.addChild(view);
    }

    @Deprecated
    /* renamed from: c0 */
    public void m168178c0(Rect rect) {
        this.f214856a.setBoundsInParent(rect);
    }

    /* renamed from: d */
    public void m168179d(View view, int i14) {
        this.f214856a.addChild(view, i14);
    }

    /* renamed from: d0 */
    public void m168180d0(Rect rect) {
        this.f214856a.setBoundsInScreen(rect);
    }

    /* renamed from: e0 */
    public void m168182e0(boolean z14) {
        this.f214856a.setCheckable(z14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C53645j)) {
            return false;
        }
        C53645j c53645j = (C53645j) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f214856a;
        if (accessibilityNodeInfo == null) {
            if (c53645j.f214856a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c53645j.f214856a)) {
            return false;
        }
        return this.f214858c == c53645j.f214858c && this.f214857b == c53645j.f214857b;
    }

    /* renamed from: f */
    public final List<Integer> m168183f(String str) {
        ArrayList<Integer> integerArrayList = this.f214856a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f214856a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* renamed from: f0 */
    public void m168184f0(boolean z14) {
        this.f214856a.setChecked(z14);
    }

    /* renamed from: g */
    public List<a> m168185g() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f214856a.getActionList();
        if (actionList == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i14 = 0; i14 < size; i14++) {
            arrayList.add(new a(actionList.get(i14)));
        }
        return arrayList;
    }

    /* renamed from: g0 */
    public void m168186g0(CharSequence charSequence) {
        this.f214856a.setClassName(charSequence);
    }

    /* renamed from: h0 */
    public void m168187h0(boolean z14) {
        this.f214856a.setClickable(z14);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f214856a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    @Deprecated
    /* renamed from: i */
    public int m168188i() {
        return this.f214856a.getActions();
    }

    /* renamed from: i0 */
    public void m168189i0(Object obj) {
        this.f214856a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f214907a);
    }

    /* renamed from: j */
    public final boolean m168190j(int i14) {
        Bundle bundleM168209t = m168209t();
        return bundleM168209t != null && (bundleM168209t.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i14) == i14;
    }

    /* renamed from: j0 */
    public void m168191j0(Object obj) {
        this.f214856a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f214908a);
    }

    @Deprecated
    /* renamed from: k */
    public void m168192k(Rect rect) {
        this.f214856a.getBoundsInParent(rect);
    }

    /* renamed from: k0 */
    public void m168193k0(CharSequence charSequence) {
        this.f214856a.setContentDescription(charSequence);
    }

    /* renamed from: l */
    public void m168194l(Rect rect) {
        this.f214856a.getBoundsInScreen(rect);
    }

    /* renamed from: l0 */
    public void m168195l0(boolean z14) {
        this.f214856a.setContentInvalid(z14);
    }

    /* renamed from: m */
    public void m168196m(@NonNull Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.m168241b(this.f214856a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f214856a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    /* renamed from: m0 */
    public void m168197m0(boolean z14) {
        this.f214856a.setDismissable(z14);
    }

    /* renamed from: n */
    public int m168198n() {
        return this.f214856a.getChildCount();
    }

    /* renamed from: n0 */
    public void m168199n0(boolean z14) {
        this.f214856a.setEditable(z14);
    }

    /* renamed from: o */
    public CharSequence m168200o() {
        return this.f214856a.getClassName();
    }

    /* renamed from: o0 */
    public void m168201o0(boolean z14) {
        this.f214856a.setEnabled(z14);
    }

    /* renamed from: p0 */
    public void m168202p0(CharSequence charSequence) {
        this.f214856a.setError(charSequence);
    }

    /* renamed from: q */
    public CharSequence m168203q() {
        return Build.VERSION.SDK_INT >= 34 ? d.m168242c(this.f214856a) : this.f214856a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    /* renamed from: q0 */
    public void m168204q0(boolean z14) {
        this.f214856a.setFocusable(z14);
    }

    /* renamed from: r */
    public CharSequence m168205r() {
        return this.f214856a.getContentDescription();
    }

    /* renamed from: r0 */
    public void m168206r0(boolean z14) {
        this.f214856a.setFocused(z14);
    }

    /* renamed from: s */
    public CharSequence m168207s() {
        return this.f214856a.getError();
    }

    /* renamed from: s0 */
    public void m168208s0(boolean z14) {
        this.f214856a.setHeading(z14);
    }

    /* renamed from: t */
    public Bundle m168209t() {
        return this.f214856a.getExtras();
    }

    /* renamed from: t0 */
    public void m168210t0(CharSequence charSequence) {
        this.f214856a.setHintText(charSequence);
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(super.toString());
        Rect rect = new Rect();
        m168192k(rect);
        sb4.append("; boundsInParent: " + rect);
        m168194l(rect);
        sb4.append("; boundsInScreen: " + rect);
        m168196m(rect);
        sb4.append("; boundsInWindow: " + rect);
        sb4.append("; packageName: ");
        sb4.append(m168215w());
        sb4.append("; className: ");
        sb4.append(m168200o());
        sb4.append("; text: ");
        sb4.append(m168219y());
        sb4.append("; error: ");
        sb4.append(m168207s());
        sb4.append("; maxTextLength: ");
        sb4.append(m168211u());
        sb4.append("; stateDescription: ");
        sb4.append(m168217x());
        sb4.append("; contentDescription: ");
        sb4.append(m168205r());
        sb4.append("; tooltipText: ");
        sb4.append(m168221z());
        sb4.append("; viewIdResName: ");
        sb4.append(m168130B());
        sb4.append("; uniqueId: ");
        sb4.append(m168128A());
        sb4.append("; checkable: ");
        sb4.append(m168136E());
        sb4.append("; checked: ");
        sb4.append(m168138F());
        sb4.append("; focusable: ");
        sb4.append(m168146J());
        sb4.append("; focused: ");
        sb4.append(m168148K());
        sb4.append("; selected: ");
        sb4.append(m168160Q());
        sb4.append("; clickable: ");
        sb4.append(m168140G());
        sb4.append("; longClickable: ");
        sb4.append(m168154N());
        sb4.append("; contextClickable: ");
        sb4.append(m168142H());
        sb4.append("; enabled: ");
        sb4.append(m168144I());
        sb4.append("; password: ");
        sb4.append(m168156O());
        sb4.append("; scrollable: " + m168158P());
        sb4.append("; containerTitle: ");
        sb4.append(m168203q());
        sb4.append("; granularScrollingSupported: ");
        sb4.append(m168150L());
        sb4.append("; importantForAccessibility: ");
        sb4.append(m168152M());
        sb4.append("; visible: ");
        sb4.append(m168166T());
        sb4.append("; isTextSelectable: ");
        sb4.append(m168164S());
        sb4.append("; accessibilityDataSensitive: ");
        sb4.append(m168134D());
        sb4.append("; [");
        List<a> listM168185g = m168185g();
        for (int i14 = 0; i14 < listM168185g.size(); i14++) {
            a aVar = listM168185g.get(i14);
            String strM168126h = m168126h(aVar.m168224b());
            if (strM168126h.equals("ACTION_UNKNOWN") && aVar.m168225c() != null) {
                strM168126h = aVar.m168225c().toString();
            }
            sb4.append(strM168126h);
            if (i14 != listM168185g.size() - 1) {
                sb4.append(", ");
            }
        }
        sb4.append("]");
        return sb4.toString();
    }

    /* renamed from: u */
    public int m168211u() {
        return this.f214856a.getMaxTextLength();
    }

    /* renamed from: u0 */
    public void m168212u0(boolean z14) {
        this.f214856a.setImportantForAccessibility(z14);
    }

    /* renamed from: v */
    public int m168213v() {
        return this.f214856a.getMovementGranularities();
    }

    /* renamed from: v0 */
    public void m168214v0(View view) {
        this.f214856a.setLabelFor(view);
    }

    /* renamed from: w */
    public CharSequence m168215w() {
        return this.f214856a.getPackageName();
    }

    /* renamed from: w0 */
    public void m168216w0(int i14) {
        this.f214856a.setLiveRegion(i14);
    }

    /* renamed from: x */
    public CharSequence m168217x() {
        return Build.VERSION.SDK_INT >= 30 ? b.m168228b(this.f214856a) : this.f214856a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    /* renamed from: x0 */
    public void m168218x0(boolean z14) {
        this.f214856a.setLongClickable(z14);
    }

    /* renamed from: y */
    public CharSequence m168219y() {
        if (!m168132C()) {
            return this.f214856a.getText();
        }
        List<Integer> listM168183f = m168183f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listM168183f2 = m168183f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listM168183f3 = m168183f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listM168183f4 = m168183f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f214856a.getText(), 0, this.f214856a.getText().length()));
        for (int i14 = 0; i14 < listM168183f.size(); i14++) {
            spannableString.setSpan(new C53636a(listM168183f4.get(i14).intValue(), this, m168209t().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listM168183f.get(i14).intValue(), listM168183f2.get(i14).intValue(), listM168183f3.get(i14).intValue());
        }
        return spannableString;
    }

    /* renamed from: y0 */
    public void m168220y0(int i14) {
        this.f214856a.setMaxTextLength(i14);
    }

    /* renamed from: z */
    public CharSequence m168221z() {
        return this.f214856a.getTooltipText();
    }

    /* renamed from: z0 */
    public void m168222z0(int i14) {
        this.f214856a.setMovementGranularities(i14);
    }

    public C53645j(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f214856a = accessibilityNodeInfo;
    }

    @Deprecated
    /* renamed from: Y */
    public void m168171Y() {
    }

    /* renamed from: e */
    public void m168181e(CharSequence charSequence, View view) {
    }
}
