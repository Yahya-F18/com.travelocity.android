package vb2;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2797q1;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3747q;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.lodging.C9324R;
import db3.C21585p;
import db3.EGDSColorTheme;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.p32;
import md0.vr0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import zk2.C87967c;
import zk2.InterfaceC87968d;

/* compiled from: LodgingPriceAlertsButtonView.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aA\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isForToolbar", "Lmd0/p32;", "subscriptionStatusType", "Lzk2/d;", "permissionHandler", "Lkotlin/Function0;", "", "onAction", "n", "(Landroidx/compose/ui/Modifier;ZLmd0/p32;Lzk2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "triggerPermissionRequest", "i", "(Lzk2/d;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "selectedState", "", "w", "(ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "selected", "Lh1/c;", Defaults.ABLY_VERSION_PARAM, "(ZLandroidx/compose/runtime/a;I)Lh1/c;", "Landroidx/compose/ui/graphics/Color;", "u", "(ZLandroidx/compose/runtime/a;I)J", "", "x", "(Landroidx/compose/runtime/a;I)F", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.y */
/* loaded from: classes19.dex */
public final class C77603y {

    /* compiled from: LodgingPriceAlertsButtonView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vb2.y$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f316437d;

        /* renamed from: e */
        public final /* synthetic */ boolean f316438e;

        public a(boolean z14, boolean z15) {
            this.f316437d = z14;
            this.f316438e = z15;
        }

        /* renamed from: a */
        public final void m243463a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1294100809, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsBellButtonView.<anonymous> (LodgingPriceAlertsButtonView.kt:84)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Modifier.Companion companion = Modifier.INSTANCE;
            long jM243459u = C77603y.m243459u(this.f316437d, interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7580o = C2043r1.m7580o(C1882e.m6777c(companion, jM243459u, C2329e.m8720d(c18518c.m48196L1(interfaceC3048a, i15))), C42759h.m134762p(c18518c.m48204M1(interfaceC3048a, i15) * C77603y.m243462x(interfaceC3048a, 0)));
            boolean z14 = this.f316438e;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7580o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2801r1.m11139a(C77603y.m243460v(z14, interfaceC3048a, 0), C77603y.m243461w(z14, interfaceC3048a, 0), C2043r1.m7580o(companion, C42759h.m134762p(c18518c.m48212N1(interfaceC3048a, i15) * C77603y.m243462x(interfaceC3048a, 0))), C18516a.f60310a.m47097No(interfaceC3048a, C18516a.f60311b), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m243463a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m243447i(@NotNull InterfaceC87968d permissionHandler, @NotNull InterfaceC53449i1<Boolean> triggerPermissionRequest, @NotNull final Function0<Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC87968d interfaceC87968d;
        final InterfaceC53449i1<Boolean> interfaceC53449i1;
        Intrinsics.checkNotNullParameter(permissionHandler, "permissionHandler");
        Intrinsics.checkNotNullParameter(triggerPermissionRequest, "triggerPermissionRequest");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(434534330);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(permissionHandler) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(triggerPermissionRequest) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC87968d = permissionHandler;
            interfaceC53449i1 = triggerPermissionRequest;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(434534330, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.HandleNotificationPermission (LodgingPriceAlertsButtonView.kt:109)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-645956944);
            int i16 = i15 & 896;
            boolean zMo12203Q = (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vb2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77603y.m243451m(onAction, interfaceC74590vM234673a, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-645934223);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: vb2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77603y.m243448j(interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-645924509);
            boolean z14 = i16 == 256;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: vb2.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77603y.m243449k(onAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15 << 3;
            interfaceC87968d = permissionHandler;
            interfaceC53449i1 = triggerPermissionRequest;
            C87967c.m276698c("android.permission.POST_NOTIFICATIONS", interfaceC87968d, interfaceC53449i1, function1, function0, (Function0) objMo12199O3, interfaceC3048aMo12172C, (i17 & 112) | 6 | (i17 & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77603y.m243450l(interfaceC87968d, interfaceC53449i1, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m243448j(InterfaceC74590v interfaceC74590v) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "LodgingPDP.PriceAlert.SystemPrompt.Impression", "lodgingalertpdp_systemprompt.presented", vr0.f205001h.getRawValue(), null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m243449k(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m243450l(InterfaceC87968d interfaceC87968d, InterfaceC53449i1 interfaceC53449i1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243447i(interfaceC87968d, interfaceC53449i1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m243451m(Function0 function0, InterfaceC74590v interfaceC74590v, boolean z14) {
        if (z14) {
            function0.invoke();
            InterfaceC74590v.a.m234672f(interfaceC74590v, "LodgingPDP.PriceAlert.SystemPrompt.Allow.Click", "lodgingalertpdp_systemprompt.allow.selected", vr0.f205000g.getRawValue(), null, 8, null);
        } else {
            InterfaceC74590v.a.m234672f(interfaceC74590v, "LodgingPDP.PriceAlert.SystemPrompt.DontAllow.Click", "lodgingalertpdp_systemprompt.dontallow.selected", vr0.f205000g.getRawValue(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m243452n(Modifier modifier, final boolean z14, final p32 p32Var, @NotNull final InterfaceC87968d permissionHandler, @NotNull final Function0<Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(permissionHandler, "permissionHandler");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1802939163);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(p32Var) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(permissionHandler) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i18 = i16;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1802939163, i18, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsBellButtonView (LodgingPriceAlertsButtonView.kt:45)");
            }
            final boolean z15 = p32Var == p32.f197466g;
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-1290519562);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: vb2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77603y.m243453o();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            m243447i(permissionHandler, interfaceC53449i1, onAction, interfaceC3048aMo12172C, ((i18 >> 9) & 14) | ((i18 >> 6) & 896));
            interfaceC3048aMo12172C.mo12271u(-1290494292);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context) | ((57344 & i18) == 16384) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: vb2.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77603y.m243454p(context, onAction, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7580o(modifier3, C18518c.f60317a.m48282W(interfaceC3048aMo12172C, C18518c.f60318b)), "PriceAlertsButton");
            interfaceC3048aMo12172C.mo12271u(-1290477542);
            boolean zMo12274v = interfaceC3048aMo12172C.mo12274v(z15);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12274v || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: vb2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77603y.m243455q(z15, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2797q1.m11118a(function0, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null), false, null, C76975c.m241308e(-1294100809, true, new a(z14, z15), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24576, 12);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77603y.m243456r(modifier3, z14, p32Var, permissionHandler, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final InterfaceC53449i1 m243453o() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: p */
    public static final Unit m243454p(Context context, Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        if (!C3747q.m16418c(context).m16421a() && Build.VERSION.SDK_INT >= 33) {
            interfaceC53449i1.setValue(Boolean.TRUE);
        } else {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m243455q(boolean z14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241656p0(semantics, z14);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m243456r(Modifier modifier, boolean z14, p32 p32Var, InterfaceC87968d interfaceC87968d, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243452n(modifier, z14, p32Var, interfaceC87968d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final long m243459u(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(624798268);
        if (C3049b.m12463J()) {
            C3049b.m12472S(624798268, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.backgroundColor (LodgingPriceAlertsButtonView.kt:158)");
        }
        long surfaceLowElevation = z14 ? ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSurfaceLowElevation() : C18516a.f60310a.m46891G0(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return surfaceLowElevation;
    }

    /* renamed from: v */
    public static final AbstractC31158c m243460v(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC31158c abstractC31158cM48538G;
        interfaceC3048a.mo12271u(1207345095);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1207345095, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.bellIcon (LodgingPriceAlertsButtonView.kt:152)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(816645900);
            abstractC31158cM48538G = C18522g.f60324a.m48537F(interfaceC3048a, C18522g.f60325b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(816647088);
            abstractC31158cM48538G = C18522g.f60324a.m48538G(interfaceC3048a, C18522g.f60325b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC31158cM48538G;
    }

    /* renamed from: w */
    public static final String m243461w(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(-105695287);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-105695287, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.getStateContentDescription (LodgingPriceAlertsButtonView.kt:145)");
        }
        if (z14) {
            interfaceC3048a.mo12271u(-1979379665);
            strM223057b = C71330i.m223057b(C9324R.string.turn_off_price_alerts, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1979320176);
            strM223057b = C71330i.m223057b(C9324R.string.turn_on_price_alerts, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: x */
    public static final float m243462x(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1662886290);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1662886290, i14, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.getSystemFontScale (LodgingPriceAlertsButtonView.kt:165)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }
}
