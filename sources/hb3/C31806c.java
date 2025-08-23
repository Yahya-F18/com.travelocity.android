package hb3;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import db3.C21585p;
import jb3.C36375d;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p396l2.C42759h;
import p659v1.C77024i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSSkipLink.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\u000b²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/focus/y;", "destinationFocusRequester", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/focus/y;)V", "g", "", "isTalkbackEnabled", "isFocused", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb3.c */
/* loaded from: classes7.dex */
public final class C31806c {

    /* compiled from: EGDSSkipLink.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: hb3.c$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f119501d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3127m f119502e;

        /* renamed from: f */
        public final /* synthetic */ C3143y f119503f;

        /* compiled from: EGDSSkipLink.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.core.composables.util.EGDSSkipLinkKt$EGDSSkipLink$1$1", m123675f = "EGDSSkipLink.kt", m123676l = {84, 87}, m123677m = "invokeSuspend")
        /* renamed from: hb3.c$a$a, reason: collision with other inner class name */
        public static final class C89752a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f119504d;

            /* renamed from: e */
            public int f119505e;

            /* renamed from: f */
            public Object f119506f;

            /* renamed from: g */
            public Object f119507g;

            /* renamed from: h */
            public int f119508h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC3127m f119509i;

            /* renamed from: j */
            public final /* synthetic */ C3143y f119510j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89752a(InterfaceC3127m interfaceC3127m, C3143y c3143y, Continuation<? super C89752a> continuation) {
                super(2, continuation);
                this.f119509i = interfaceC3127m;
                this.f119510j = c3143y;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89752a(this.f119509i, this.f119510j, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
            
                if (xv3.C84143y0.m264760b(100, r10) != r0) goto L7;
             */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0074 -> B:7:0x0020). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r10.f119508h
                    r2 = 100
                    r4 = 0
                    r5 = 2
                    r6 = 1
                    if (r1 == 0) goto L3e
                    if (r1 == r6) goto L2e
                    if (r1 != r5) goto L26
                    int r1 = r10.f119505e
                    int r7 = r10.f119504d
                    java.lang.Object r8 = r10.f119507g
                    androidx.compose.ui.focus.y r8 = (androidx.compose.p019ui.focus.C3143y) r8
                    java.lang.Object r9 = r10.f119506f
                    androidx.compose.ui.focus.m r9 = (androidx.compose.p019ui.focus.InterfaceC3127m) r9
                    kotlin.ResultKt.m122984b(r11)
                L20:
                    r11 = r7
                    r7 = r1
                    r1 = r8
                    r8 = r11
                    r11 = r9
                    goto L77
                L26:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L2e:
                    int r1 = r10.f119505e
                    int r7 = r10.f119504d
                    java.lang.Object r8 = r10.f119507g
                    androidx.compose.ui.focus.y r8 = (androidx.compose.p019ui.focus.C3143y) r8
                    java.lang.Object r9 = r10.f119506f
                    androidx.compose.ui.focus.m r9 = (androidx.compose.p019ui.focus.InterfaceC3127m) r9
                    kotlin.ResultKt.m122984b(r11)
                    goto L63
                L3e:
                    kotlin.ResultKt.m122984b(r11)
                    androidx.compose.ui.focus.m r11 = r10.f119509i
                    androidx.compose.ui.focus.y r1 = r10.f119510j
                    r7 = r4
                    r8 = r5
                L47:
                    if (r7 >= r8) goto L7c
                    r9 = 0
                    androidx.compose.p019ui.focus.InterfaceC3127m.m13023e(r11, r4, r6, r9)
                    r10.f119506f = r11
                    r10.f119507g = r1
                    r10.f119504d = r8
                    r10.f119505e = r7
                    r10.f119508h = r6
                    java.lang.Object r9 = xv3.C84143y0.m264760b(r2, r10)
                    if (r9 != r0) goto L5e
                    goto L76
                L5e:
                    r9 = r8
                    r8 = r1
                    r1 = r7
                    r7 = r9
                    r9 = r11
                L63:
                    hb3.C31806c.m94384d(r8)
                    r10.f119506f = r9
                    r10.f119507g = r8
                    r10.f119504d = r7
                    r10.f119505e = r1
                    r10.f119508h = r5
                    java.lang.Object r11 = xv3.C84143y0.m264760b(r2, r10)
                    if (r11 != r0) goto L20
                L76:
                    return r0
                L77:
                    hb3.C31806c.m94385e(r1)
                    int r7 = r7 + r6
                    goto L47
                L7c:
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: hb3.C31806c.a.C89752a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89752a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC84103o0 interfaceC84103o0, InterfaceC3127m interfaceC3127m, C3143y c3143y) {
            super(0);
            this.f119501d = interfaceC84103o0;
            this.f119502e = interfaceC3127m;
            this.f119503f = c3143y;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C84086k.m264625d(this.f119501d, null, null, new C89752a(this.f119502e, this.f119503f, null), 3, null);
        }
    }

    /* compiled from: EGDSSkipLink.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: hb3.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f119511d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14) {
            super(2);
            this.f119511d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C31806c.m94381a(interfaceC3048a, C53512x1.m167679a(this.f119511d | 1));
        }
    }

    /* renamed from: a */
    public static final void m94381a(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1175136752);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1175136752, i14, -1, "com.expediagroup.egds.components.core.composables.util.EGDSSkipLink (EGDSSkipLink.kt:39)");
            }
            C3143y c3143y = (C3143y) interfaceC3048aMo12172C.mo12231e(C21585p.m63431l());
            String str = (String) interfaceC3048aMo12172C.mo12231e(C21585p.m63432m());
            boolean z14 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).keyboard != 1 || m94382b(C31810g.m94419b(interfaceC3048aMo12172C, 0));
            if (c3143y == null || str == null || !z14) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(160440468);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C0015k.m16a();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC53426d3<Boolean> interfaceC53426d3M10a = C0009e.m10a(interfaceC0016l, interfaceC3048aMo12172C, 6);
                String string = C37921a.m113651c((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18376R.string.accessibility_skip_link_content_description).m113662l("label_of_component_being_skipped", str).m113657b().toString();
                interfaceC3048aMo12172C.mo12271u(160453325);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new C3143y();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                C3143y c3143y2 = (C3143y) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
                InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM8469b = C2258n.m8469b(C3519q2.m15206a(C3144z.m13102a(C36375d.m108757d(FocusableKt.m6657c(C2043r1.m7573h(C31807d.m94395h(companion2, string, m94383c(interfaceC53426d3M10a)), 0.0f, 1, null), false, interfaceC0016l, 1, null), m94383c(interfaceC53426d3M10a)), c3143y2), "EGDSSkipLink"), interfaceC0016l, null, false, null, C77024i.m241438h(C77024i.INSTANCE.m241445a()), new a(coroutineScope, interfaceC3127m, c3143y), 12, null);
                InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8469b);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(string, C2024l.f10204a.mo7508d(C3080h.m12844b(C2043r1.m7574i(companion2, C42759h.m134762p(1))), companion3.m12802e()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32275a(interfaceC3048aMo12172C, 0), interfaceC3048a2, 0, 0, 65532);
                interfaceC3048a2.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(i14));
        }
    }

    /* renamed from: b */
    public static final boolean m94382b(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: c */
    public static final boolean m94383c(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final void m94386f(C3143y c3143y) {
        try {
            c3143y.m13093e();
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    public static final void m94387g(C3143y c3143y) {
        try {
            c3143y.m13095g();
        } catch (Exception unused) {
        }
    }
}
