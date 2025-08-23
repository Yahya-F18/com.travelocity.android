package ex1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.dealdiscovery.C9140R;
import du3.C23268a;
import gd3.EGDSIconSpotlightAttributes;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md0.um0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59868b;
import qq1.C62931l;
import qq1.C62940u;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: DealDiscoveryError.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onRetry", "d", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ex1.q */
/* loaded from: classes18.dex */
public final class C25928q {

    /* compiled from: DealDiscoveryError.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.dealdiscovery.listings.presentation.composbles.DealDiscoveryErrorKt$DealDiscoveryError$1$1", m123675f = "DealDiscoveryError.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ex1.q$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f93878d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f93879e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f93879e = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f93879e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f93878d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v.a.m234672f(this.f93879e, "FLT.DR.FlightDeals.Error.System.Displayed", "System error occurs", vr0.f205001h.getRawValue(), null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: d */
    public static final void m76776d(Modifier modifier, @NotNull final Function0<Unit> onRetry, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        final Modifier modifier2;
        int i16;
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1907862581);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(onRetry) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1907862581, i18, -1, "com.eg.shareduicomponents.dealdiscovery.listings.presentation.composbles.DealDiscoveryError (DealDiscoveryError.kt:35)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-258633209);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "DealDiscoveryError");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1716283231);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ex1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25928q.m76777e((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18472z.m46564b(new EGDSIconSpotlightAttributes(C18515R.drawable.icon__warning, false, null, EnumC59868b.f237986h, 6, null), C77028m.m241495c(companion2, (Function1) objMo12199O2), interfaceC3048aMo12172C, 0, 0);
            EgdsHeading egdsHeading = new EgdsHeading(C71330i.m223057b(C9140R.string.retry_heading, interfaceC3048aMo12172C, 0), um0.f202304k);
            C33519j.Companion companion4 = C33519j.INSTANCE;
            int iM99525a = companion4.m99525a();
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifier4 = modifier3;
            C62931l.m195906b(C1998d1.m7352o(companion2, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), egdsHeading, null, null, iM99525a, interfaceC3048aMo12172C, 0, 12);
            boolean z14 = false;
            C62940u.m195924b(C1998d1.m7352o(companion2, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), null, false, null, null, companion4.m99525a(), new EgdsParagraph(C71330i.m223057b(C9140R.string.retry_description, interfaceC3048aMo12172C, 0), io0.f193082h), interfaceC3048aMo12172C, 0, 30);
            String strM223057b = C71330i.m223057b(C9140R.string.retry_button_label, interfaceC3048aMo12172C, 0);
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340253g);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), "DealDiscoveryRetryButton");
            String strM223057b2 = C71330i.m223057b(C9140R.string.retry_button_label, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1716247692);
            if ((i18 & 112) == 32) {
                z14 = true;
            }
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ex1.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25928q.m76778f(onRetry);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45619h(primary, (Function0) objMo12199O3, modifierM15206a2, null, strM223057b, null, false, false, false, null, strM223057b2, interfaceC3048aMo12172C, 6, 0, 1000);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ex1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25928q.m76779g(modifier2, onRetry, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m76777e(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m76778f(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m76779g(Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m76776d(modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
