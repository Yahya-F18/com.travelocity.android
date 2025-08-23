package androidx.compose.material;

import androidx.compose.foundation.layout.C1987a2;
import androidx.compose.foundation.layout.C1991b2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3322k1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3328m1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: Scaffold.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0089\u0002\u0010'\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u001b\b\u0002\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020\u001f2\b\b\u0002\u0010#\u001a\u00020\u001f2\b\b\u0002\u0010$\u001a\u00020\u001f2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\r0\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u0081\u0002\u0010)\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00102\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u001b\b\u0002\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020\u001f2\b\b\u0002\u0010#\u001a\u00020\u001f2\b\b\u0002\u0010$\u001a\u00020\u001f2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\r0\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001av\u0010/\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u00132\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\r0\u00102\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003ø\u0001\u0000¢\u0006\u0004\b/\u00100\"\"\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000102018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u00103\u001a\u0004\b4\u00105\"\u0014\u00108\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00107\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00069"}, m122960d2 = {"Landroidx/compose/material/z0;", "drawerState", "Landroidx/compose/material/h3;", "snackbarHostState", "Landroidx/compose/material/w2;", "g", "(Landroidx/compose/material/z0;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;II)Landroidx/compose/material/w2;", "Landroidx/compose/foundation/layout/y1;", "contentWindowInsets", "Landroidx/compose/ui/Modifier;", "modifier", "scaffoldState", "Lkotlin/Function0;", "", "topBar", "bottomBar", "Lkotlin/Function1;", "snackbarHost", "floatingActionButton", "Landroidx/compose/material/h1;", "floatingActionButtonPosition", "", "isFloatingActionButtonDocked", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", "drawerContent", "drawerGesturesEnabled", "Landroidx/compose/ui/graphics/f2;", "drawerShape", "Ll2/h;", "drawerElevation", "Landroidx/compose/ui/graphics/Color;", "drawerBackgroundColor", "drawerContentColor", "drawerScrimColor", "backgroundColor", "contentColor", "Landroidx/compose/foundation/layout/f1;", "content", "b", "(Landroidx/compose/foundation/layout/y1;Landroidx/compose/ui/Modifier;Landroidx/compose/material/w2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/f2;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/w2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/f2;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "isFabDocked", "fabPosition", "snackbar", "fab", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/y1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Landroidx/compose/material/g1;", "Ln0/u1;", PhoneLaunchActivity.TAG, "()Ln0/u1;", "LocalFabPlacement", "F", "FabSpacing", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.u2 */
/* loaded from: classes.dex */
public final class C2821u2 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<C2742g1> f15516a = C53482q.m167590f(a.f15518d);

    /* renamed from: b */
    public static final float f15517b = C42759h.m134762p(16);

    /* compiled from: Scaffold.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/material/g1;", "g", "()Landroidx/compose/material/g1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.u2$a */
    public static final class a extends Lambda implements Function0<C2742g1> {

        /* renamed from: d */
        public static final a f15518d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C2742g1 invoke() {
            return null;
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.u2$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Modifier, InterfaceC3048a, Integer, Unit> f15519d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f15519d = function3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1409196448, i14, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:242)");
            }
            this.f15519d.invoke(Modifier.INSTANCE, interfaceC3048a, 54);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.u2$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2064y1 f15520d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f15521e;

        /* renamed from: f */
        public final /* synthetic */ C2831w2 f15522f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15523g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15524h;

        /* renamed from: i */
        public final /* synthetic */ Function3<C2749h3, InterfaceC3048a, Integer, Unit> f15525i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15526j;

        /* renamed from: k */
        public final /* synthetic */ int f15527k;

        /* renamed from: l */
        public final /* synthetic */ boolean f15528l;

        /* renamed from: m */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f15529m;

        /* renamed from: n */
        public final /* synthetic */ boolean f15530n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC3172f2 f15531o;

        /* renamed from: p */
        public final /* synthetic */ float f15532p;

        /* renamed from: q */
        public final /* synthetic */ long f15533q;

        /* renamed from: r */
        public final /* synthetic */ long f15534r;

        /* renamed from: s */
        public final /* synthetic */ long f15535s;

        /* renamed from: t */
        public final /* synthetic */ long f15536t;

        /* renamed from: u */
        public final /* synthetic */ long f15537u;

        /* renamed from: v */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f15538v;

        /* renamed from: w */
        public final /* synthetic */ int f15539w;

        /* renamed from: x */
        public final /* synthetic */ int f15540x;

        /* renamed from: y */
        public final /* synthetic */ int f15541y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC2064y1 interfaceC2064y1, Modifier modifier, C2831w2 c2831w2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super C2749h3, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, int i14, boolean z14, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function32, boolean z15, InterfaceC3172f2 interfaceC3172f2, float f14, long j14, long j15, long j16, long j17, long j18, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function33, int i15, int i16, int i17) {
            super(2);
            this.f15520d = interfaceC2064y1;
            this.f15521e = modifier;
            this.f15522f = c2831w2;
            this.f15523g = function2;
            this.f15524h = function22;
            this.f15525i = function3;
            this.f15526j = function23;
            this.f15527k = i14;
            this.f15528l = z14;
            this.f15529m = function32;
            this.f15530n = z15;
            this.f15531o = interfaceC3172f2;
            this.f15532p = f14;
            this.f15533q = j14;
            this.f15534r = j15;
            this.f15535s = j16;
            this.f15536t = j17;
            this.f15537u = j18;
            this.f15538v = function33;
            this.f15539w = i15;
            this.f15540x = i16;
            this.f15541y = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2821u2.m11208b(this.f15520d, this.f15521e, this.f15522f, this.f15523g, this.f15524h, this.f15525i, this.f15526j, this.f15527k, this.f15528l, this.f15529m, this.f15530n, this.f15531o, this.f15532p, this.f15533q, this.f15534r, this.f15535s, this.f15536t, this.f15537u, this.f15538v, interfaceC3048a, C53512x1.m167679a(this.f15539w | 1), C53512x1.m167679a(this.f15540x), this.f15541y);
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.u2$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f15542d;

        /* renamed from: e */
        public final /* synthetic */ C2831w2 f15543e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15544f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15545g;

        /* renamed from: h */
        public final /* synthetic */ Function3<C2749h3, InterfaceC3048a, Integer, Unit> f15546h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15547i;

        /* renamed from: j */
        public final /* synthetic */ int f15548j;

        /* renamed from: k */
        public final /* synthetic */ boolean f15549k;

        /* renamed from: l */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f15550l;

        /* renamed from: m */
        public final /* synthetic */ boolean f15551m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3172f2 f15552n;

        /* renamed from: o */
        public final /* synthetic */ float f15553o;

        /* renamed from: p */
        public final /* synthetic */ long f15554p;

        /* renamed from: q */
        public final /* synthetic */ long f15555q;

        /* renamed from: r */
        public final /* synthetic */ long f15556r;

        /* renamed from: s */
        public final /* synthetic */ long f15557s;

        /* renamed from: t */
        public final /* synthetic */ long f15558t;

        /* renamed from: u */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f15559u;

        /* renamed from: v */
        public final /* synthetic */ int f15560v;

        /* renamed from: w */
        public final /* synthetic */ int f15561w;

        /* renamed from: x */
        public final /* synthetic */ int f15562x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Modifier modifier, C2831w2 c2831w2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function3<? super C2749h3, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, int i14, boolean z14, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function32, boolean z15, InterfaceC3172f2 interfaceC3172f2, float f14, long j14, long j15, long j16, long j17, long j18, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function33, int i15, int i16, int i17) {
            super(2);
            this.f15542d = modifier;
            this.f15543e = c2831w2;
            this.f15544f = function2;
            this.f15545g = function22;
            this.f15546h = function3;
            this.f15547i = function23;
            this.f15548j = i14;
            this.f15549k = z14;
            this.f15550l = function32;
            this.f15551m = z15;
            this.f15552n = interfaceC3172f2;
            this.f15553o = f14;
            this.f15554p = j14;
            this.f15555q = j15;
            this.f15556r = j16;
            this.f15557s = j17;
            this.f15558t = j18;
            this.f15559u = function33;
            this.f15560v = i15;
            this.f15561w = i16;
            this.f15562x = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2821u2.m11207a(this.f15542d, this.f15543e, this.f15544f, this.f15545g, this.f15546h, this.f15547i, this.f15548j, this.f15549k, this.f15550l, this.f15551m, this.f15552n, this.f15553o, this.f15554p, this.f15555q, this.f15556r, this.f15557s, this.f15558t, this.f15559u, interfaceC3048a, C53512x1.m167679a(this.f15560v | 1), C53512x1.m167679a(this.f15561w), this.f15562x);
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "childModifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.u2$e */
    public static final class e extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2748h2 f15563d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2064y1 f15564e;

        /* renamed from: f */
        public final /* synthetic */ long f15565f;

        /* renamed from: g */
        public final /* synthetic */ long f15566g;

        /* renamed from: h */
        public final /* synthetic */ boolean f15567h;

        /* renamed from: i */
        public final /* synthetic */ int f15568i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15569j;

        /* renamed from: k */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f15570k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15571l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15572m;

        /* renamed from: n */
        public final /* synthetic */ Function3<C2749h3, InterfaceC3048a, Integer, Unit> f15573n;

        /* renamed from: o */
        public final /* synthetic */ C2831w2 f15574o;

        /* compiled from: Scaffold.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/layout/y1;", "consumedWindowInsets", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/y1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.u2$e$a */
        public static final class a extends Lambda implements Function1<InterfaceC2064y1, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2748h2 f15575d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2064y1 f15576e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2748h2 c2748h2, InterfaceC2064y1 interfaceC2064y1) {
                super(1);
                this.f15575d = c2748h2;
                this.f15576e = interfaceC2064y1;
            }

            /* renamed from: a */
            public final void m11216a(@NotNull InterfaceC2064y1 interfaceC2064y1) {
                this.f15575d.m10857f(C1987a2.m7259h(this.f15576e, interfaceC2064y1));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2064y1 interfaceC2064y1) {
                m11216a(interfaceC2064y1);
                return Unit.f159932a;
            }
        }

        /* compiled from: Scaffold.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.u2$e$b */
        public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f15577d;

            /* renamed from: e */
            public final /* synthetic */ int f15578e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15579f;

            /* renamed from: g */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f15580g;

            /* renamed from: h */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15581h;

            /* renamed from: i */
            public final /* synthetic */ C2748h2 f15582i;

            /* renamed from: j */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15583j;

            /* renamed from: k */
            public final /* synthetic */ Function3<C2749h3, InterfaceC3048a, Integer, Unit> f15584k;

            /* renamed from: l */
            public final /* synthetic */ C2831w2 f15585l;

            /* compiled from: Scaffold.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.material.u2$e$b$a */
            public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function3<C2749h3, InterfaceC3048a, Integer, Unit> f15586d;

                /* renamed from: e */
                public final /* synthetic */ C2831w2 f15587e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function3<? super C2749h3, ? super InterfaceC3048a, ? super Integer, Unit> function3, C2831w2 c2831w2) {
                    super(2);
                    this.f15586d = function3;
                    this.f15587e = c2831w2;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(433906483, i14, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:223)");
                    }
                    this.f15586d.invoke(this.f15587e.getSnackbarHostState(), interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(boolean z14, int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, C2748h2 c2748h2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function3<? super C2749h3, ? super InterfaceC3048a, ? super Integer, Unit> function32, C2831w2 c2831w2) {
                super(2);
                this.f15577d = z14;
                this.f15578e = i14;
                this.f15579f = function2;
                this.f15580g = function3;
                this.f15581h = function22;
                this.f15582i = c2748h2;
                this.f15583j = function23;
                this.f15584k = function32;
                this.f15585l = c2831w2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1772955108, i14, -1, "androidx.compose.material.Scaffold.<anonymous>.<anonymous> (Scaffold.kt:216)");
                }
                C2821u2.m11209c(this.f15577d, this.f15578e, this.f15579f, this.f15580g, C76975c.m241308e(433906483, true, new a(this.f15584k, this.f15585l), interfaceC3048a, 54), this.f15581h, this.f15582i, this.f15583j, interfaceC3048a, 24576);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C2748h2 c2748h2, InterfaceC2064y1 interfaceC2064y1, long j14, long j15, boolean z14, int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function3<? super C2749h3, ? super InterfaceC3048a, ? super Integer, Unit> function32, C2831w2 c2831w2) {
            super(3);
            this.f15563d = c2748h2;
            this.f15564e = interfaceC2064y1;
            this.f15565f = j14;
            this.f15566g = j15;
            this.f15567h = z14;
            this.f15568i = i14;
            this.f15569j = function2;
            this.f15570k = function3;
            this.f15571l = function22;
            this.f15572m = function23;
            this.f15573n = function32;
            this.f15574o = c2831w2;
        }

        /* renamed from: a */
        public final void m11215a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(modifier) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-219833176, i15, -1, "androidx.compose.material.Scaffold.<anonymous> (Scaffold.kt:207)");
            }
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f15563d) | interfaceC3048a.mo12268t(this.f15564e);
            C2748h2 c2748h2 = this.f15563d;
            InterfaceC2064y1 interfaceC2064y1 = this.f15564e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c2748h2, interfaceC2064y1);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C2774l3.m10993a(C1991b2.m7286c(modifier, (Function1) objMo12199O), null, this.f15565f, this.f15566g, null, 0.0f, C76975c.m241308e(1772955108, true, new b(this.f15567h, this.f15568i, this.f15569j, this.f15570k, this.f15571l, this.f15563d, this.f15572m, this.f15573n, this.f15574o), interfaceC3048a, 54), interfaceC3048a, 1572864, 50);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m11215a(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/m1;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m1;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.u2$f */
    public static final class f extends Lambda implements Function2<InterfaceC3328m1, C42753b, InterfaceC3324l0> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15588d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15589e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15590f;

        /* renamed from: g */
        public final /* synthetic */ int f15591g;

        /* renamed from: h */
        public final /* synthetic */ boolean f15592h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2064y1 f15593i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15594j;

        /* renamed from: k */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f15595k;

        /* compiled from: Scaffold.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.u2$f$a */
        public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<AbstractC3298c1> f15596d;

            /* renamed from: e */
            public final /* synthetic */ List<AbstractC3298c1> f15597e;

            /* renamed from: f */
            public final /* synthetic */ List<AbstractC3298c1> f15598f;

            /* renamed from: g */
            public final /* synthetic */ List<AbstractC3298c1> f15599g;

            /* renamed from: h */
            public final /* synthetic */ List<AbstractC3298c1> f15600h;

            /* renamed from: i */
            public final /* synthetic */ int f15601i;

            /* renamed from: j */
            public final /* synthetic */ int f15602j;

            /* renamed from: k */
            public final /* synthetic */ int f15603k;

            /* renamed from: l */
            public final /* synthetic */ Integer f15604l;

            /* renamed from: m */
            public final /* synthetic */ C2742g1 f15605m;

            /* renamed from: n */
            public final /* synthetic */ Integer f15606n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends AbstractC3298c1> list, List<? extends AbstractC3298c1> list2, List<? extends AbstractC3298c1> list3, List<? extends AbstractC3298c1> list4, List<? extends AbstractC3298c1> list5, int i14, int i15, int i16, Integer num, C2742g1 c2742g1, Integer num2) {
                super(1);
                this.f15596d = list;
                this.f15597e = list2;
                this.f15598f = list3;
                this.f15599g = list4;
                this.f15600h = list5;
                this.f15601i = i14;
                this.f15602j = i15;
                this.f15603k = i16;
                this.f15604l = num;
                this.f15605m = c2742g1;
                this.f15606n = num2;
            }

            /* renamed from: a */
            public final void m11218a(@NotNull AbstractC3298c1.a aVar) {
                List<AbstractC3298c1> list = this.f15596d;
                int i14 = this.f15601i;
                int size = list.size();
                for (int i15 = 0; i15 < size; i15++) {
                    AbstractC3298c1.a.m14004i(aVar, list.get(i15), 0, i14, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list2 = this.f15597e;
                int size2 = list2.size();
                for (int i16 = 0; i16 < size2; i16++) {
                    AbstractC3298c1.a.m14004i(aVar, list2.get(i16), 0, 0, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list3 = this.f15598f;
                int i17 = this.f15602j;
                int i18 = this.f15603k;
                int size3 = list3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    AbstractC3298c1.a.m14004i(aVar, list3.get(i19), 0, i17 - i18, 0.0f, 4, null);
                }
                List<AbstractC3298c1> list4 = this.f15599g;
                int i24 = this.f15602j;
                Integer num = this.f15604l;
                int size4 = list4.size();
                for (int i25 = 0; i25 < size4; i25++) {
                    AbstractC3298c1.a.m14004i(aVar, list4.get(i25), 0, i24 - (num != null ? num.intValue() : 0), 0.0f, 4, null);
                }
                List<AbstractC3298c1> list5 = this.f15600h;
                C2742g1 c2742g1 = this.f15605m;
                int i26 = this.f15602j;
                Integer num2 = this.f15606n;
                int size5 = list5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    AbstractC3298c1.a.m14004i(aVar, list5.get(i27), c2742g1 != null ? c2742g1.getLeft() : 0, i26 - (num2 != null ? num2.intValue() : 0), 0.0f, 4, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m11218a(aVar);
                return Unit.f159932a;
            }
        }

        /* compiled from: Scaffold.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.u2$f$b */
        public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2064y1 f15607d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3328m1 f15608e;

            /* renamed from: f */
            public final /* synthetic */ List<AbstractC3298c1> f15609f;

            /* renamed from: g */
            public final /* synthetic */ List<AbstractC3298c1> f15610g;

            /* renamed from: h */
            public final /* synthetic */ Integer f15611h;

            /* renamed from: i */
            public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f15612i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC2064y1 interfaceC2064y1, InterfaceC3328m1 interfaceC3328m1, List<? extends AbstractC3298c1> list, List<? extends AbstractC3298c1> list2, Integer num, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
                super(2);
                this.f15607d = interfaceC2064y1;
                this.f15608e = interfaceC3328m1;
                this.f15609f = list;
                this.f15610g = list2;
                this.f15611h = num;
                this.f15612i = function3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                Integer num;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-570781649, i14, -1, "androidx.compose.material.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:510)");
                }
                InterfaceC2006f1 interfaceC2006f1M7258g = C1987a2.m7258g(this.f15607d, this.f15608e);
                this.f15612i.invoke(C1998d1.m7341d(C1998d1.m7346i(interfaceC2006f1M7258g, this.f15608e.getLayoutDirection()), this.f15609f.isEmpty() ? interfaceC2006f1M7258g.getTop() : C42759h.m134762p(0), C1998d1.m7345h(interfaceC2006f1M7258g, this.f15608e.getLayoutDirection()), (this.f15610g.isEmpty() || (num = this.f15611h) == null) ? interfaceC2006f1M7258g.getBottom() : this.f15608e.mo6764w(num.intValue())), interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: Scaffold.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.u2$f$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2742g1 f15613d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15614e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(C2742g1 c2742g1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f15613d = c2742g1;
                this.f15614e = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(424088350, i14, -1, "androidx.compose.material.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:476)");
                }
                C53482q.m167585a(C2821u2.m11212f().m167645d(this.f15613d), this.f15614e, interfaceC3048a, C53504v1.f214261i);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, int i14, boolean z14, InterfaceC2064y1 interfaceC2064y1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            super(2);
            this.f15588d = function2;
            this.f15589e = function22;
            this.f15590f = function23;
            this.f15591g = i14;
            this.f15592h = z14;
            this.f15593i = interfaceC2064y1;
            this.f15594j = function24;
            this.f15595k = function3;
        }

        /* JADX WARN: Removed duplicated region for block: B:93:0x0243  */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final androidx.compose.p019ui.layout.InterfaceC3324l0 m11217a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.layout.InterfaceC3328m1 r33, long r34) {
            /*
                Method dump skipped, instructions count: 907
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2821u2.f.m11217a(androidx.compose.ui.layout.m1, long):androidx.compose.ui.layout.l0");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3328m1 interfaceC3328m1, C42753b c42753b) {
            return m11217a(interfaceC3328m1, c42753b.getValue());
        }
    }

    /* compiled from: Scaffold.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.u2$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f15615d;

        /* renamed from: e */
        public final /* synthetic */ int f15616e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15617f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f15618g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15619h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15620i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC2064y1 f15621j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15622k;

        /* renamed from: l */
        public final /* synthetic */ int f15623l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(boolean z14, int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, InterfaceC2064y1 interfaceC2064y1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, int i15) {
            super(2);
            this.f15615d = z14;
            this.f15616e = i14;
            this.f15617f = function2;
            this.f15618g = function3;
            this.f15619h = function22;
            this.f15620i = function23;
            this.f15621j = interfaceC2064y1;
            this.f15622k = function24;
            this.f15623l = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2821u2.m11209c(this.f15615d, this.f15616e, this.f15617f, this.f15618g, this.f15619h, this.f15620i, this.f15621j, this.f15622k, interfaceC3048a, C53512x1.m167679a(this.f15623l | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:290:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11207a(androidx.compose.p019ui.Modifier r39, androidx.compose.material.C2831w2 r40, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, kotlin.jvm.functions.Function3<? super androidx.compose.material.C2749h3, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, int r45, boolean r46, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, boolean r48, androidx.compose.p019ui.graphics.InterfaceC3172f2 r49, float r50, long r51, long r53, long r55, long r57, long r59, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r61, androidx.compose.runtime.InterfaceC3048a r62, int r63, int r64, int r65) {
        /*
            Method dump skipped, instructions count: 1161
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2821u2.m11207a(androidx.compose.ui.Modifier, androidx.compose.material.w2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, int, boolean, kotlin.jvm.functions.Function3, boolean, androidx.compose.ui.graphics.f2, float, long, long, long, long, long, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m11208b(@org.jetbrains.annotations.NotNull androidx.compose.foundation.layout.InterfaceC2064y1 r44, androidx.compose.p019ui.Modifier r45, androidx.compose.material.C2831w2 r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r48, kotlin.jvm.functions.Function3<? super androidx.compose.material.C2749h3, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r50, int r51, boolean r52, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, boolean r54, androidx.compose.p019ui.graphics.InterfaceC3172f2 r55, float r56, long r57, long r59, long r61, long r63, long r65, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2006f1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r67, androidx.compose.runtime.InterfaceC3048a r68, int r69, int r70, int r71) {
        /*
            Method dump skipped, instructions count: 1325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2821u2.m11208b(androidx.compose.foundation.layout.y1, androidx.compose.ui.Modifier, androidx.compose.material.w2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, int, boolean, kotlin.jvm.functions.Function3, boolean, androidx.compose.ui.graphics.f2, float, long, long, long, long, long, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final void m11209c(boolean z14, int i14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, InterfaceC2064y1 interfaceC2064y1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> function32;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function25;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-468424875);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            function32 = function3;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 2048 : 1024;
        } else {
            function32 = function3;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            function25 = function23;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function25) ? 131072 : 65536;
        } else {
            function25 = function23;
        }
        if ((i15 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC2064y1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function24) ? 8388608 : 4194304;
        }
        if ((i16 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-468424875, i16, -1, "androidx.compose.material.ScaffoldLayout (Scaffold.kt:390)");
            }
            boolean z15 = ((i16 & 896) == 256) | ((57344 & i16) == 16384) | ((3670016 & i16) == 1048576) | ((458752 & i16) == 131072) | ((i16 & 112) == 32) | ((i16 & 14) == 4) | ((29360128 & i16) == 8388608) | ((i16 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                i17 = 1;
                f fVar = new f(function2, function22, function25, i14, z14, interfaceC2064y1, function24, function32);
                interfaceC3048aMo12172C.mo12187I(fVar);
                objMo12199O = fVar;
            } else {
                i17 = 1;
            }
            C3322k1.m14099a(null, (Function2) objMo12199O, interfaceC3048aMo12172C, 0, i17);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(z14, i14, function2, function3, function22, function23, interfaceC2064y1, function24, i15));
        }
    }

    @NotNull
    /* renamed from: f */
    public static final AbstractC53500u1<C2742g1> m11212f() {
        return f15516a;
    }

    @NotNull
    /* renamed from: g */
    public static final C2831w2 m11213g(C2844z0 c2844z0, C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        if ((i15 & 1) != 0) {
            c2844z0 = C2839y0.m11348j(EnumC2708a1.Closed, null, interfaceC3048a, 6, 2);
        }
        if ((i15 & 2) != 0) {
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            c2749h3 = (C2749h3) objMo12199O;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1569641925, i14, -1, "androidx.compose.material.rememberScaffoldState (Scaffold.kt:74)");
        }
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new C2831w2(c2844z0, c2749h3);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        C2831w2 c2831w2 = (C2831w2) objMo12199O2;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2831w2;
    }
}
