package androidx.compose.foundation.layout;

import android.view.View;
import android.view.WindowInsets;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.WeakHashMap;
import kotlin.C53423d0;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p052c3.C7442c;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46077q;
import p760y0.AbstractC84454k;

/* compiled from: WindowInsets.android.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 Z2\u00020\u0001:\u0001\u0015B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010 \u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\"\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b!\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010%\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\u0018R\u0017\u0010(\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018R\u0017\u0010*\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b)\u0010\u0018R\u0017\u0010,\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b'\u0010\u0016\u001a\u0004\b+\u0010\u0018R\u0017\u00101\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b/\u00100R\u0017\u00105\u001a\u0002028\u0006¢\u0006\f\n\u0004\b\u000f\u00103\u001a\u0004\b&\u00104R\u0017\u00108\u001a\u0002028\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00104R\u0017\u00109\u001a\u0002028\u0006¢\u0006\f\n\u0004\b\u0011\u00103\u001a\u0004\b#\u00104R\u0017\u0010;\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b\u0013\u0010.\u001a\u0004\b:\u00100R\u0017\u0010>\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b<\u0010.\u001a\u0004\b=\u00100R\u0017\u0010A\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b?\u0010.\u001a\u0004\b@\u00100R\u0017\u0010D\u001a\u00020-8\u0006¢\u0006\f\n\u0004\bB\u0010.\u001a\u0004\bC\u00100R\u0017\u0010G\u001a\u00020-8\u0006¢\u0006\f\n\u0004\bE\u0010.\u001a\u0004\bF\u00100R\u0017\u0010J\u001a\u00020-8\u0006¢\u0006\f\n\u0004\bH\u0010.\u001a\u0004\bI\u00100R\u0017\u0010M\u001a\u00020-8\u0006¢\u0006\f\n\u0004\bK\u0010.\u001a\u0004\bL\u00100R\u0017\u0010R\u001a\u00020N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\b\u001c\u0010QR\u0016\u0010U\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006["}, m122960d2 = {"Landroidx/compose/foundation/layout/z1;", "", "Lm3/e2;", "insets", "Landroid/view/View;", "view", "<init>", "(Lm3/e2;Landroid/view/View;)V", "", "j", "(Landroid/view/View;)V", "b", "windowInsets", "", "types", "k", "(Lm3/e2;I)V", "m", "(Lm3/e2;)V", "n", "Landroidx/compose/foundation/layout/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/layout/f;", "getCaptionBar", "()Landroidx/compose/foundation/layout/f;", "captionBar", "getDisplayCutout", "displayCutout", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "ime", "getMandatorySystemGestures", "mandatorySystemGestures", "e", "navigationBars", PhoneLaunchActivity.TAG, "h", "statusBars", "g", "i", "systemBars", "getSystemGestures", "systemGestures", "getTappableElement", "tappableElement", "Landroidx/compose/foundation/layout/w1;", "Landroidx/compose/foundation/layout/w1;", "getWaterfall", "()Landroidx/compose/foundation/layout/w1;", "waterfall", "Landroidx/compose/foundation/layout/y1;", "Landroidx/compose/foundation/layout/y1;", "()Landroidx/compose/foundation/layout/y1;", "safeDrawing", "l", "getSafeGestures", "safeGestures", "safeContent", "getCaptionBarIgnoringVisibility", "captionBarIgnoringVisibility", "o", "getNavigationBarsIgnoringVisibility", "navigationBarsIgnoringVisibility", "p", "getStatusBarsIgnoringVisibility", "statusBarsIgnoringVisibility", "q", "getSystemBarsIgnoringVisibility", "systemBarsIgnoringVisibility", "r", "getTappableElementIgnoringVisibility", "tappableElementIgnoringVisibility", "s", "getImeAnimationTarget", "imeAnimationTarget", "t", "getImeAnimationSource", "imeAnimationSource", "", "u", "Z", "()Z", "consumes", Defaults.ABLY_VERSION_PARAM, "I", "accessCount", "Landroidx/compose/foundation/layout/n0;", "w", "Landroidx/compose/foundation/layout/n0;", "insetsListener", "x", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.z1 */
/* loaded from: classes.dex */
public final class C2067z1 {

    /* renamed from: A */
    public static boolean f10345A;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: y */
    public static final int f10347y = 8;

    /* renamed from: z */
    @NotNull
    public static final WeakHashMap<View, C2067z1> f10348z = new WeakHashMap<>();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2004f captionBar;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2004f displayCutout;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2004f ime;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C2004f mandatorySystemGestures;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C2004f navigationBars;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C2004f statusBars;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C2004f systemBars;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C2004f systemGestures;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C2004f tappableElement;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C2058w1 waterfall;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2064y1 safeDrawing;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2064y1 safeGestures;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2064y1 safeContent;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C2058w1 captionBarIgnoringVisibility;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C2058w1 navigationBarsIgnoringVisibility;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C2058w1 statusBarsIgnoringVisibility;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C2058w1 systemBarsIgnoringVisibility;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C2058w1 tappableElementIgnoringVisibility;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C2058w1 imeAnimationTarget;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C2058w1 imeAnimationSource;

    /* renamed from: u, reason: from kotlin metadata */
    public final boolean consumes;

    /* renamed from: v, reason: from kotlin metadata */
    public int accessCount;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final RunnableC2031n0 insetsListener;

    /* compiled from: WindowInsets.android.kt */
    @Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0015\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/layout/z1$a;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/z1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/z1;", "Landroid/view/View;", "view", "d", "(Landroid/view/View;)Landroidx/compose/foundation/layout/z1;", "Lm3/e2;", "windowInsets", "", "type", "", "name", "Landroidx/compose/foundation/layout/f;", "e", "(Lm3/e2;ILjava/lang/String;)Landroidx/compose/foundation/layout/f;", "Landroidx/compose/foundation/layout/w1;", PhoneLaunchActivity.TAG, "(Lm3/e2;ILjava/lang/String;)Landroidx/compose/foundation/layout/w1;", "", "testInsets", "Z", "Ljava/util/WeakHashMap;", "viewMap", "Ljava/util/WeakHashMap;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.z1$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: WindowInsets.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.layout.z1$a$a, reason: collision with other inner class name */
        public static final class C89090a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

            /* renamed from: d */
            public final /* synthetic */ C2067z1 f10372d;

            /* renamed from: e */
            public final /* synthetic */ View f10373e;

            /* compiled from: Effects.kt */
            @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/foundation/layout/z1$a$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.layout.z1$a$a$a, reason: collision with other inner class name */
            public static final class C89091a implements InterfaceC53418c0 {

                /* renamed from: a */
                public final /* synthetic */ C2067z1 f10374a;

                /* renamed from: b */
                public final /* synthetic */ View f10375b;

                public C89091a(C2067z1 c2067z1, View view) {
                    this.f10374a = c2067z1;
                    this.f10375b = view;
                }

                @Override // kotlin.InterfaceC53418c0
                public void dispose() {
                    this.f10374a.m7647b(this.f10375b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89090a(C2067z1 c2067z1, View view) {
                super(1);
                this.f10372d = c2067z1;
                this.f10373e = view;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
                this.f10372d.m7655j(this.f10373e);
                return new C89091a(this.f10372d, this.f10373e);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: c */
        public final C2067z1 m7661c(InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1366542614, i14, -1, "androidx.compose.foundation.layout.WindowInsetsHolder.Companion.current (WindowInsets.android.kt:626)");
            }
            View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            C2067z1 c2067z1M7662d = m7662d(view);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c2067z1M7662d) | interfaceC3048a.mo12203Q(view);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89090a(c2067z1M7662d, view);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C90423g0.m167423c(c2067z1M7662d, (Function1) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            return c2067z1M7662d;
        }

        /* renamed from: d */
        public final C2067z1 m7662d(View view) {
            C2067z1 c2067z1;
            synchronized (C2067z1.f10348z) {
                try {
                    WeakHashMap weakHashMap = C2067z1.f10348z;
                    Object obj = weakHashMap.get(view);
                    Object obj2 = obj;
                    if (obj == null) {
                        C2067z1 c2067z12 = new C2067z1(null, view, false ? 1 : 0);
                        weakHashMap.put(view, c2067z12);
                        obj2 = c2067z12;
                    }
                    c2067z1 = (C2067z1) obj2;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return c2067z1;
        }

        /* renamed from: e */
        public final C2004f m7663e(C46032e2 windowInsets, int type, String name) {
            C2004f c2004f = new C2004f(type, name);
            if (windowInsets != null) {
                c2004f.m7393h(windowInsets, type);
            }
            return c2004f;
        }

        /* renamed from: f */
        public final C2058w1 m7664f(C46032e2 windowInsets, int type, String name) {
            C7442c c7442cM145179g;
            if (windowInsets == null || (c7442cM145179g = windowInsets.m145179g(type)) == null) {
                c7442cM145179g = C7442c.f38451e;
            }
            return C2007f2.m7413a(c7442cM145179g, name);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C2067z1(C46032e2 c46032e2, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(c46032e2, view);
    }

    /* renamed from: l */
    public static /* synthetic */ void m7646l(C2067z1 c2067z1, C46032e2 c46032e2, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = 0;
        }
        c2067z1.m7656k(c46032e2, i14);
    }

    /* renamed from: b */
    public final void m7647b(@NotNull View view) {
        int i14 = this.accessCount - 1;
        this.accessCount = i14;
        if (i14 == 0) {
            C46023c1.m144960C0(view, null);
            C46023c1.m144974J0(view, null);
            view.removeOnAttachStateChangeListener(this.insetsListener);
        }
    }

    /* renamed from: c, reason: from getter */
    public final boolean getConsumes() {
        return this.consumes;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final C2004f getIme() {
        return this.ime;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C2004f getNavigationBars() {
        return this.navigationBars;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC2064y1 getSafeContent() {
        return this.safeContent;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final InterfaceC2064y1 getSafeDrawing() {
        return this.safeDrawing;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final C2004f getStatusBars() {
        return this.statusBars;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final C2004f getSystemBars() {
        return this.systemBars;
    }

    /* renamed from: j */
    public final void m7655j(@NotNull View view) {
        if (this.accessCount == 0) {
            C46023c1.m144960C0(view, this.insetsListener);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(this.insetsListener);
            C46023c1.m144974J0(view, this.insetsListener);
        }
        this.accessCount++;
    }

    /* renamed from: k */
    public final void m7656k(@NotNull C46032e2 windowInsets, int types) {
        if (f10345A) {
            WindowInsets windowInsetsM145194w = windowInsets.m145194w();
            Intrinsics.m123812g(windowInsetsM145194w);
            windowInsets = C46032e2.m145171x(windowInsetsM145194w);
        }
        this.captionBar.m7393h(windowInsets, types);
        this.ime.m7393h(windowInsets, types);
        this.displayCutout.m7393h(windowInsets, types);
        this.navigationBars.m7393h(windowInsets, types);
        this.statusBars.m7393h(windowInsets, types);
        this.systemBars.m7393h(windowInsets, types);
        this.systemGestures.m7393h(windowInsets, types);
        this.tappableElement.m7393h(windowInsets, types);
        this.mandatorySystemGestures.m7393h(windowInsets, types);
        if (types == 0) {
            this.captionBarIgnoringVisibility.m7628f(C2007f2.m7419g(windowInsets.m145179g(C46032e2.l.m145235b())));
            this.navigationBarsIgnoringVisibility.m7628f(C2007f2.m7419g(windowInsets.m145179g(C46032e2.l.m145240g())));
            this.statusBarsIgnoringVisibility.m7628f(C2007f2.m7419g(windowInsets.m145179g(C46032e2.l.m145241h())));
            this.systemBarsIgnoringVisibility.m7628f(C2007f2.m7419g(windowInsets.m145179g(C46032e2.l.m145242i())));
            this.tappableElementIgnoringVisibility.m7628f(C2007f2.m7419g(windowInsets.m145179g(C46032e2.l.m145244k())));
            C46077q c46077qM145177e = windowInsets.m145177e();
            if (c46077qM145177e != null) {
                this.waterfall.m7628f(C2007f2.m7419g(c46077qM145177e.m145364e()));
            }
        }
        AbstractC84454k.INSTANCE.m265776n();
    }

    /* renamed from: m */
    public final void m7657m(@NotNull C46032e2 windowInsets) {
        this.imeAnimationSource.m7628f(C2007f2.m7419g(windowInsets.m145178f(C46032e2.l.m145237d())));
    }

    /* renamed from: n */
    public final void m7658n(@NotNull C46032e2 windowInsets) {
        this.imeAnimationTarget.m7628f(C2007f2.m7419g(windowInsets.m145178f(C46032e2.l.m145237d())));
    }

    public C2067z1(C46032e2 c46032e2, View view) {
        C46077q c46077qM145177e;
        C7442c c7442cM145364e;
        Companion companion = INSTANCE;
        this.captionBar = companion.m7663e(c46032e2, C46032e2.l.m145235b(), "captionBar");
        C2004f c2004fM7663e = companion.m7663e(c46032e2, C46032e2.l.m145236c(), "displayCutout");
        this.displayCutout = c2004fM7663e;
        C2004f c2004fM7663e2 = companion.m7663e(c46032e2, C46032e2.l.m145237d(), "ime");
        this.ime = c2004fM7663e2;
        C2004f c2004fM7663e3 = companion.m7663e(c46032e2, C46032e2.l.m145239f(), "mandatorySystemGestures");
        this.mandatorySystemGestures = c2004fM7663e3;
        this.navigationBars = companion.m7663e(c46032e2, C46032e2.l.m145240g(), "navigationBars");
        this.statusBars = companion.m7663e(c46032e2, C46032e2.l.m145241h(), "statusBars");
        C2004f c2004fM7663e4 = companion.m7663e(c46032e2, C46032e2.l.m145242i(), "systemBars");
        this.systemBars = c2004fM7663e4;
        C2004f c2004fM7663e5 = companion.m7663e(c46032e2, C46032e2.l.m145243j(), "systemGestures");
        this.systemGestures = c2004fM7663e5;
        C2004f c2004fM7663e6 = companion.m7663e(c46032e2, C46032e2.l.m145244k(), "tappableElement");
        this.tappableElement = c2004fM7663e6;
        C2058w1 c2058w1M7413a = C2007f2.m7413a((c46032e2 == null || (c46077qM145177e = c46032e2.m145177e()) == null || (c7442cM145364e = c46077qM145177e.m145364e()) == null) ? C7442c.f38451e : c7442cM145364e, "waterfall");
        this.waterfall = c2058w1M7413a;
        InterfaceC2064y1 interfaceC2064y1M7261j = C1987a2.m7261j(C1987a2.m7261j(c2004fM7663e4, c2004fM7663e2), c2004fM7663e);
        this.safeDrawing = interfaceC2064y1M7261j;
        InterfaceC2064y1 interfaceC2064y1M7261j2 = C1987a2.m7261j(C1987a2.m7261j(C1987a2.m7261j(c2004fM7663e6, c2004fM7663e3), c2004fM7663e5), c2058w1M7413a);
        this.safeGestures = interfaceC2064y1M7261j2;
        this.safeContent = C1987a2.m7261j(interfaceC2064y1M7261j, interfaceC2064y1M7261j2);
        this.captionBarIgnoringVisibility = companion.m7664f(c46032e2, C46032e2.l.m145235b(), "captionBarIgnoringVisibility");
        this.navigationBarsIgnoringVisibility = companion.m7664f(c46032e2, C46032e2.l.m145240g(), "navigationBarsIgnoringVisibility");
        this.statusBarsIgnoringVisibility = companion.m7664f(c46032e2, C46032e2.l.m145241h(), "statusBarsIgnoringVisibility");
        this.systemBarsIgnoringVisibility = companion.m7664f(c46032e2, C46032e2.l.m145242i(), "systemBarsIgnoringVisibility");
        this.tappableElementIgnoringVisibility = companion.m7664f(c46032e2, C46032e2.l.m145244k(), "tappableElementIgnoringVisibility");
        this.imeAnimationTarget = companion.m7664f(c46032e2, C46032e2.l.m145237d(), "imeAnimationTarget");
        this.imeAnimationSource = companion.m7664f(c46032e2, C46032e2.l.m145237d(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(C3067R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.consumes = bool != null ? bool.booleanValue() : true;
        this.insetsListener = new RunnableC2031n0(this);
    }
}
