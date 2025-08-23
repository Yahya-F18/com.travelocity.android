package vq1;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import vq1.C78233p;

/* compiled from: OnShown.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a[\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a;\u0010\u001f\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a3\u0010!\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"\u001a3\u0010#\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010\"\u001a3\u0010$\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010\"\u001a+\u0010%\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010&\u001a#\u0010'\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(\u001a#\u0010)\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010(\u001a#\u0010*\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010(\u001a#\u0010+\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010(\u001a+\u0010,\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b,\u0010-\u001a+\u0010.\u001a\u00020\u0007*\u00020\u001a2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010-\"\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00066²\u0006\u0010\u00103\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "A", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", "uniqueKeyName", "Lvq1/j;", "composableSize", "", "reportOnlyFirstTime", "reportOnNewRecomposition", "mustBeFullyShown", "Lvq1/u;", "screenBorderRatio", "Lkotlin/Function0;", "", "appeared", "y", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lvq1/j;ZZZLvq1/u;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroid/content/Context;", "Landroid/app/Activity;", "n", "(Landroid/content/Context;)Landroid/app/Activity;", "Landroidx/lifecycle/q;", "Landroidx/lifecycle/q$b;", "i", "(Landroidx/lifecycle/q;Landroidx/compose/runtime/a;I)Landroidx/lifecycle/q$b;", "Landroidx/compose/ui/layout/w;", "isFullyShown", "", "screenHeightInPx", "screenWidthInPx", "x", "(Landroidx/compose/ui/layout/w;ZLvq1/u;FFLvq1/j;)Z", "w", "(Landroidx/compose/ui/layout/w;Lvq1/u;Lvq1/j;FF)Z", Defaults.ABLY_VERSION_PARAM, "h", "o", "(Landroidx/compose/ui/layout/w;Lvq1/u;FF)Z", "t", "(Landroidx/compose/ui/layout/w;Lvq1/u;F)Z", "q", "u", "r", "p", "(Landroidx/compose/ui/layout/w;Lvq1/u;Lvq1/j;F)Z", "s", "Landroid/util/SparseBooleanArray;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/util/SparseBooleanArray;", "seenMap", "isVisible", "seen", "state", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vq1.p */
/* loaded from: classes18.dex */
public final class C78233p {

    /* renamed from: a */
    @NotNull
    public static final SparseBooleanArray f320493a = new SparseBooleanArray();

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"vq1/p$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vq1.p$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f320494a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f320495b;

        public a(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f320494a = abstractC4126q;
            this.f320495b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f320494a.mo18746d(this.f320495b);
        }
    }

    @NotNull
    /* renamed from: A */
    public static final Modifier m245708A(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return m245735z(modifier, "REGISTER_KEY", null, false, false, false, null, new Function0() { // from class: vq1.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78233p.m245709B();
            }
        }, 62, null);
    }

    /* renamed from: B */
    public static final Unit m245709B() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final boolean m245717h(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, ComposableSize composableSize, float f14, float f15) {
        if (m245730u(interfaceC3348w, screenBorderRatio, f14) || m245725p(interfaceC3348w, screenBorderRatio, composableSize, f14)) {
            return m245727r(interfaceC3348w, screenBorderRatio, f15) || m245728s(interfaceC3348w, screenBorderRatio, composableSize, f15);
        }
        return false;
    }

    /* renamed from: i */
    public static final AbstractC4126q.b m245718i(final AbstractC4126q abstractC4126q, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1445087755);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1445087755, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.collectState (OnShown.kt:177)");
        }
        interfaceC3048a.mo12271u(-888964663);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(abstractC4126q.getState(), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-888962293);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(abstractC4126q);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: vq1.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C78233p.m245721l(abstractC4126q, interfaceC53449i1, (C53423d0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167423c(abstractC4126q, (Function1) objMo12199O2, interfaceC3048a, i14 & 14);
        AbstractC4126q.b bVarM245719j = m245719j(interfaceC53449i1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bVarM245719j;
    }

    /* renamed from: j */
    public static final AbstractC4126q.b m245719j(InterfaceC53449i1<AbstractC4126q.b> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: k */
    public static final void m245720k(InterfaceC53449i1<AbstractC4126q.b> interfaceC53449i1, AbstractC4126q.b bVar) {
        interfaceC53449i1.setValue(bVar);
    }

    /* renamed from: l */
    public static final InterfaceC53418c0 m245721l(final AbstractC4126q abstractC4126q, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: vq1.o
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C78233p.m245722m(abstractC4126q, interfaceC53449i1, interfaceC4149x, aVar);
            }
        };
        abstractC4126q.mo18743a(interfaceC4139u);
        return new a(abstractC4126q, interfaceC4139u);
    }

    /* renamed from: m */
    public static final void m245722m(AbstractC4126q abstractC4126q, InterfaceC53449i1 interfaceC53449i1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        m245720k(interfaceC53449i1, abstractC4126q.getState());
    }

    /* renamed from: n */
    public static final Activity m245723n(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            throw new IllegalStateException("unable to find Activity");
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return m245723n(baseContext);
    }

    /* renamed from: o */
    public static final boolean m245724o(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, float f14, float f15) {
        return m245729t(interfaceC3348w, screenBorderRatio, f14) && m245726q(interfaceC3348w, screenBorderRatio, f15);
    }

    /* renamed from: p */
    public static final boolean m245725p(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, ComposableSize composableSize, float f14) {
        return C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) + ((float) composableSize.getHeight()) <= f14 - (screenBorderRatio.getBottom() * f14) && C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) + ((float) composableSize.getHeight()) >= f14 * screenBorderRatio.getUp();
    }

    /* renamed from: q */
    public static final boolean m245726q(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, float f14) {
        return C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) >= screenBorderRatio.getLeft() * f14 && C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) <= f14 * screenBorderRatio.getRight();
    }

    /* renamed from: r */
    public static final boolean m245727r(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, float f14) {
        return screenBorderRatio.getLeft() == 0.0f ? C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) <= f14 - (screenBorderRatio.getRight() * f14) && C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) >= -5.0f : C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) <= f14 - (screenBorderRatio.getRight() * f14) && C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) >= f14 * screenBorderRatio.getLeft();
    }

    /* renamed from: s */
    public static final boolean m245728s(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, ComposableSize composableSize, float f14) {
        return screenBorderRatio.getRight() == 0.0f ? C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) + ((float) composableSize.getWidth()) <= ((float) 5) + f14 && C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) + ((float) composableSize.getWidth()) >= f14 * screenBorderRatio.getLeft() : C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) + ((float) composableSize.getWidth()) <= f14 - (screenBorderRatio.getRight() * f14) && C21061g.m61896m(C3350x.m14162g(interfaceC3348w)) + ((float) composableSize.getWidth()) >= f14 * screenBorderRatio.getLeft();
    }

    /* renamed from: t */
    public static final boolean m245729t(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, float f14) {
        return C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) >= screenBorderRatio.getUp() * f14 && C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) <= f14 * screenBorderRatio.getBottom();
    }

    /* renamed from: u */
    public static final boolean m245730u(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, float f14) {
        return C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) <= f14 - (screenBorderRatio.getBottom() * f14) && C21061g.m61897n(C3350x.m14162g(interfaceC3348w)) >= f14 * screenBorderRatio.getUp();
    }

    /* renamed from: v */
    public static final boolean m245731v(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, ComposableSize composableSize, float f14, float f15) {
        if (composableSize.getHeight() <= 0 || composableSize.getWidth() <= 0) {
            return false;
        }
        return (m245728s(interfaceC3348w, screenBorderRatio, composableSize, f15) && m245727r(interfaceC3348w, screenBorderRatio, f15) && m245730u(interfaceC3348w, screenBorderRatio, f14) && m245725p(interfaceC3348w, screenBorderRatio, composableSize, f14)) || m245724o(interfaceC3348w, screenBorderRatio, f14, f15);
    }

    /* renamed from: w */
    public static final boolean m245732w(InterfaceC3348w interfaceC3348w, ScreenBorderRatio screenBorderRatio, ComposableSize composableSize, float f14, float f15) {
        return composableSize.getHeight() > 0 && composableSize.getWidth() > 0 && m245717h(interfaceC3348w, screenBorderRatio, composableSize, f14, f15);
    }

    /* renamed from: x */
    public static final boolean m245733x(InterfaceC3348w interfaceC3348w, boolean z14, ScreenBorderRatio screenBorderRatio, float f14, float f15, ComposableSize composableSize) {
        return z14 ? m245731v(interfaceC3348w, screenBorderRatio, composableSize, f14, f15) : m245732w(interfaceC3348w, screenBorderRatio, composableSize, f14, f15);
    }

    @NotNull
    /* renamed from: y */
    public static final Modifier m245734y(@NotNull Modifier modifier, @NotNull String uniqueKeyName, @NotNull ComposableSize composableSize, boolean z14, boolean z15, boolean z16, ScreenBorderRatio screenBorderRatio, @NotNull Function0<Unit> appeared) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(uniqueKeyName, "uniqueKeyName");
        Intrinsics.checkNotNullParameter(composableSize, "composableSize");
        Intrinsics.checkNotNullParameter(appeared, "appeared");
        return C3093f.m12880c(modifier, null, new b(uniqueKeyName, z15, z14, appeared, screenBorderRatio, composableSize, z16), 1, null);
    }

    /* renamed from: z */
    public static /* synthetic */ Modifier m245735z(Modifier modifier, String str, ComposableSize composableSize, boolean z14, boolean z15, boolean z16, ScreenBorderRatio screenBorderRatio, Function0 function0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            composableSize = C78229l.f320486a.m245706a();
        }
        ComposableSize composableSize2 = composableSize;
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        boolean z17 = z14;
        boolean z18 = (i14 & 8) != 0 ? false : z15;
        boolean z19 = (i14 & 16) != 0 ? false : z16;
        if ((i14 & 32) != 0) {
            screenBorderRatio = C78229l.f320486a.m245707b();
        }
        return m245734y(modifier, str, composableSize2, z17, z18, z19, screenBorderRatio, function0);
    }

    /* compiled from: OnShown.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vq1.p$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ String f320496d;

        /* renamed from: e */
        public final /* synthetic */ boolean f320497e;

        /* renamed from: f */
        public final /* synthetic */ boolean f320498f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f320499g;

        /* renamed from: h */
        public final /* synthetic */ ScreenBorderRatio f320500h;

        /* renamed from: i */
        public final /* synthetic */ ComposableSize f320501i;

        /* renamed from: j */
        public final /* synthetic */ boolean f320502j;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"vq1/p$b$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vq1.p$b$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ boolean f320503a;

            /* renamed from: b */
            public final /* synthetic */ View f320504b;

            /* renamed from: c */
            public final /* synthetic */ int f320505c;

            public a(boolean z14, View view, int i14) {
                this.f320503a = z14;
                this.f320504b = view;
                this.f320505c = i14;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                if (this.f320503a) {
                    Context context = this.f320504b.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (C78233p.m245723n(context).isChangingConfigurations()) {
                        return;
                    }
                    C78233p.f320493a.delete(this.f320505c);
                }
            }
        }

        public b(String str, boolean z14, boolean z15, Function0<Unit> function0, ScreenBorderRatio screenBorderRatio, ComposableSize composableSize, boolean z16) {
            this.f320496d = str;
            this.f320497e = z14;
            this.f320498f = z15;
            this.f320499g = function0;
            this.f320500h = screenBorderRatio;
            this.f320501i = composableSize;
            this.f320502j = z16;
        }

        /* renamed from: k */
        private static final Boolean m245739k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* renamed from: m */
        public static final InterfaceC53418c0 m245740m(boolean z14, View view, int i14, C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new a(z14, view, i14);
        }

        /* renamed from: n */
        public static final Unit m245741n(InterfaceC42755d interfaceC42755d, ComposableSize composableSize, boolean z14, ScreenBorderRatio screenBorderRatio, Configuration configuration, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            float fMo6765w1 = interfaceC42755d.mo6765w1(C42759h.m134762p(configuration.screenHeightDp));
            float fMo6765w12 = interfaceC42755d.mo6765w1(C42759h.m134762p(configuration.screenWidthDp));
            if (Intrinsics.m123810e(composableSize, C78229l.f320486a.m245706a())) {
                composableSize = new ComposableSize(C42769r.m134845f(layoutCoordinates.mo14052b()), C42769r.m134846g(layoutCoordinates.mo14052b()));
            }
            m245742r(interfaceC53449i1, Boolean.valueOf(C78233p.m245733x(layoutCoordinates, z14, screenBorderRatio, fMo6765w1, fMo6765w12, composableSize)));
            return Unit.f159932a;
        }

        /* renamed from: r */
        private static final void m245742r(InterfaceC53449i1<Boolean> interfaceC53449i1, Boolean bool) {
            interfaceC53449i1.setValue(bool);
        }

        /* renamed from: v */
        private static final boolean m245743v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: w */
        private static final void m245744w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: x */
        public static final InterfaceC53418c0 m245745x(boolean z14, int i14, boolean z15, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C53423d0 scope) {
            Intrinsics.checkNotNullParameter(scope, "$this$scope");
            if (z14 && Intrinsics.m123810e(m245739k(interfaceC53449i1), Boolean.TRUE)) {
                if (!m245743v(interfaceC53449i12)) {
                    m245744w(interfaceC53449i12, true);
                    if (!C78233p.f320493a.get(i14) || !z15) {
                        C78233p.f320493a.put(i14, true);
                        function0.invoke();
                    }
                }
            } else if (!z14 || (Intrinsics.m123810e(m245739k(interfaceC53449i1), Boolean.FALSE) && !z15)) {
                m245744w(interfaceC53449i12, false);
                if (i14 == 610821795) {
                    C78233p.f320493a.clear();
                } else {
                    C78233p.f320493a.delete(i14);
                }
            }
            return new C90258b();
        }

        /* renamed from: i */
        public final Modifier m245746i(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1472291013);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1472291013, i14, -1, "com.eg.shareduicomponents.common.composable.modifier.onShown.<anonymous> (OnShown.kt:95)");
            }
            final View view = (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            final Configuration configuration = (Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            final boolean zM18755b = C78233p.m245718i(((InterfaceC4149x) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle(), interfaceC3048a, 0).m18755b(AbstractC4126q.b.RESUMED);
            interfaceC3048a.mo12271u(-1410732551);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            int iHashCode = this.f320496d.hashCode();
            interfaceC3048a.mo12271u(-1410729932);
            int iM167445a = this.f320497e ? C53447i.m167445a(interfaceC3048a, 0) : 0;
            interfaceC3048a.mo12262r();
            final int i15 = iHashCode + iM167445a;
            interfaceC3048a.mo12271u(-1410727223);
            boolean zMo12283y = interfaceC3048a.mo12283y(i15);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(C78233p.f320493a.get(i15)), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            Object[] objArr = {Boolean.valueOf(zM18755b), m245739k(interfaceC53449i1), Boolean.valueOf(m245743v(interfaceC53449i12)), Boolean.valueOf(this.f320498f), this.f320499g};
            interfaceC3048a.mo12271u(-1410715940);
            boolean zMo12274v = interfaceC3048a.mo12274v(zM18755b) | interfaceC3048a.mo12268t(interfaceC53449i12) | interfaceC3048a.mo12283y(i15) | interfaceC3048a.mo12274v(this.f320498f) | interfaceC3048a.mo12268t(this.f320499g);
            final boolean z14 = this.f320498f;
            final Function0<Unit> function0 = this.f320499g;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12274v || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: vq1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78233p.b.m245745x(zM18755b, i15, z14, function0, interfaceC53449i1, interfaceC53449i12, (C53423d0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167424d(objArr, (Function1) objMo12199O3, interfaceC3048a, 0);
            Integer numValueOf = Integer.valueOf(i15);
            interfaceC3048a.mo12271u(-1410688853);
            boolean zMo12274v2 = interfaceC3048a.mo12274v(this.f320497e) | interfaceC3048a.mo12203Q(view) | interfaceC3048a.mo12283y(i15);
            final boolean z15 = this.f320497e;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12274v2 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: vq1.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78233p.b.m245740m(z15, view, i15, (C53423d0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167423c(numValueOf, (Function1) objMo12199O4, interfaceC3048a, 0);
            ScreenBorderRatio screenBorderRatioM245707b = this.f320500h;
            if (screenBorderRatioM245707b == null) {
                screenBorderRatioM245707b = C78229l.f320486a.m245707b();
            }
            final ScreenBorderRatio screenBorderRatio = screenBorderRatioM245707b;
            interfaceC3048a.mo12271u(-1410673973);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12203Q(configuration) | interfaceC3048a.mo12268t(this.f320501i) | interfaceC3048a.mo12274v(this.f320502j) | interfaceC3048a.mo12268t(screenBorderRatio);
            final ComposableSize composableSize = this.f320501i;
            final boolean z16 = this.f320502j;
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                Object obj = new Function1() { // from class: vq1.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C78233p.b.m245741n(interfaceC42755d, composableSize, z16, screenBorderRatio, configuration, interfaceC53449i1, (InterfaceC3348w) obj2);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O5 = obj;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O5);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m245746i(modifier, interfaceC3048a, num.intValue());
        }

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"vq1/p$b$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: vq1.p$b$b, reason: collision with other inner class name */
        public static final class C90258b implements InterfaceC53418c0 {
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
            }
        }
    }
}
