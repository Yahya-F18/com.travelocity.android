package fw2;

import a03.InterfaceC0087n;
import android.content.Context;
import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21643f;
import defpackage.T;
import du3.C23268a;
import fw2.InterfaceC28413c1;
import kb0.SharedUIAndroid_TripItemCardContextualContentQuery;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mb0.TripsUIItemCardContextualContentResponse;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import re.IconFragment;
import s72.C68036l;
import tv2.AbstractC74249l0;
import tv2.C74233d0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vv2.C78447g;
import vv2.InterfaceC78449i;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUITripItemContextualContentView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u00020\f*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0012\u001a\u00020\b2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00100\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b!\u0010\u001d¨\u0006#²\u0006\f\u0010\"\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "itemId", "Landroidx/compose/ui/Modifier;", "modifier", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "y", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lwz2/a;Luz2/f;Landroidx/compose/runtime/a;II)V", "Lkb0/a$b;", "Lfw2/c1;", "I", "(Lkb0/a$b;)Lfw2/c1;", "Ln0/d3;", "Luz2/d;", "state", "B", "(Ln0/d3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lmb0/h;", ReqResponseLog.KEY_RESPONSE, "p", "(Lmb0/h;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "r", "(Landroidx/compose/runtime/a;I)V", "Lre/kx;", "iconFragment", "u", "(Landroidx/compose/ui/Modifier;Lre/kx;Landroidx/compose/runtime/a;I)V", "primary", "m", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "w", "uiState", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fw2.b1 */
/* loaded from: classes2.dex */
public final class C28410b1 {

    /* compiled from: TripsUITripItemContextualContentView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.contextualContent.TripsUITripItemContextualContentViewKt$TripsUITripItemContextualContent$2$1", m123675f = "TripsUITripItemContextualContentView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fw2.b1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f105432d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripItemCardContextualContentQuery.Data> f105433e;

        /* renamed from: f */
        public final /* synthetic */ SharedUIAndroid_TripItemCardContextualContentQuery f105434f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f105435g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f105436h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f105437i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<SharedUIAndroid_TripItemCardContextualContentQuery.Data> interfaceC0087n, SharedUIAndroid_TripItemCardContextualContentQuery sharedUIAndroid_TripItemCardContextualContentQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f105433e = interfaceC0087n;
            this.f105434f = sharedUIAndroid_TripItemCardContextualContentQuery;
            this.f105435g = enumC81214a;
            this.f105436h = enumC76865f;
            this.f105437i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f105433e, this.f105434f, this.f105435g, this.f105436h, this.f105437i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f105432d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f105433e.mo242w(this.f105434f, this.f105435g, this.f105436h, true, this.f105437i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUITripItemContextualContentView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw2.b1$b */
    public static final class b implements Function4<InterfaceC1804c, InterfaceC28413c1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f105438d;

        public b(Modifier modifier) {
            this.f105438d = modifier;
        }

        /* renamed from: a */
        public final void m84695a(InterfaceC1804c AnimatedContent, InterfaceC28413c1 targetState, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            Intrinsics.checkNotNullParameter(targetState, "targetState");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-659694207, i14, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.TripsUITripItemContextualContentView.<anonymous> (TripsUITripItemContextualContentView.kt:129)");
            }
            if (Intrinsics.m123810e(targetState, InterfaceC28413c1.a.f105440a)) {
                interfaceC3048a.mo12271u(-1419091927);
                C28410b1.m84686r(interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (!(targetState instanceof InterfaceC28413c1.Success)) {
                    interfaceC3048a.mo12271u(-1419093423);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1419089806);
                C28410b1.m84684p(((InterfaceC28413c1.Success) targetState).getResponse(), this.f105438d, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, InterfaceC28413c1 interfaceC28413c1, InterfaceC3048a interfaceC3048a, Integer num) {
            m84695a(interfaceC1804c, interfaceC28413c1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m84660A(String str, Modifier modifier, EnumC81214a enumC81214a, EnumC76865f enumC76865f, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m84693y(str, modifier, enumC81214a, enumC76865f, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m84661B(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripItemCardContextualContentQuery.Data>> state, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1786866135);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1786866135, i16, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.TripsUITripItemContextualContentView (TripsUITripItemContextualContentView.kt:111)");
            }
            AbstractC76863d abstractC76863dM185057b = T.m185057b(state, interfaceC3048aMo12172C, i16 & 14);
            interfaceC3048aMo12172C.mo12271u(-315673919);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: fw2.a1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28410b1.m84664E((SharedUIAndroid_TripItemCardContextualContentQuery.Data) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78447g.m246319f("SharedUIAndroid_TripItemCardContextualContentQuery", abstractC76863dM185057b, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (AbstractC76863d.f311893d << 3) | 24582, 12);
            SharedUIAndroid_TripItemCardContextualContentQuery.Data data = (SharedUIAndroid_TripItemCardContextualContentQuery.Data) abstractC76863dM185057b.mo240752a();
            interfaceC3048aMo12172C.mo12271u(-315669543);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(data);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(m84668I((SharedUIAndroid_TripItemCardContextualContentQuery.Data) abstractC76863dM185057b.mo240752a()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC28413c1 interfaceC28413c1M84665F = m84665F((InterfaceC53449i1) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(-315662679);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: fw2.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28410b1.m84662C((InterfaceC1809e) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1802b.m6341a(interfaceC28413c1M84665F, null, (Function1) objMo12199O3, null, "TripsUITripItemContextualContentView", null, C76975c.m241308e(-659694207, true, new b(modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1597824, 42);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28410b1.m84663D(state, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final C1827n m84662C(InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        C76969y1 c76969y1M240974n = C76914j.m240974n(300, 0, null, 6, null);
        return C1802b.m6345e(C1836s.m6522o(c76969y1M240974n, 0.0f, 2, null), C1836s.m6524q(c76969y1M240974n, 0.0f, 2, null));
    }

    /* renamed from: D */
    public static final Unit m84663D(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m84661B(interfaceC53426d3, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final InterfaceC78449i m84664E(SharedUIAndroid_TripItemCardContextualContentQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTripItemCardContextualContent() == null ? InterfaceC78449i.b.f321364a : InterfaceC78449i.c.f321365a;
    }

    /* renamed from: F */
    public static final InterfaceC28413c1 m84665F(InterfaceC53449i1<InterfaceC28413c1> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: I */
    public static final InterfaceC28413c1 m84668I(SharedUIAndroid_TripItemCardContextualContentQuery.Data data) {
        SharedUIAndroid_TripItemCardContextualContentQuery.TripItemCardContextualContent tripItemCardContextualContent;
        TripsUIItemCardContextualContentResponse tripsUIItemCardContextualContentResponse;
        return (data == null || (tripItemCardContextualContent = data.getTripItemCardContextualContent()) == null || (tripsUIItemCardContextualContentResponse = tripItemCardContextualContent.getTripsUIItemCardContextualContentResponse()) == null) ? InterfaceC28413c1.a.f105440a : new InterfaceC28413c1.Success(tripsUIItemCardContextualContentResponse);
    }

    /* renamed from: m */
    public static final void m84681m(@NotNull Modifier modifier, @NotNull final String primary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        final String str;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(primary, "primary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(150490056);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(primary) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            str = primary;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(150490056, i16, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContentSection (TripsUITripItemContextualContentView.kt:234)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            modifier2 = modifier;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifier, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 10, null), "ContentSection");
            interfaceC3048aMo12172C.mo12271u(-873838331);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fw2.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28410b1.m84682n(primary, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            str = primary;
            C18465v0.m46468a(str, new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null), modifierM241498f, 0, 0, null, interfaceC3048a2, ((i16 >> 3) & 14) | (AbstractC52073a.b.f208126f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28410b1.m84683o(modifier2, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m84682n(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m84683o(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84681m(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m84684p(final TripsUIItemCardContextualContentResponse tripsUIItemCardContextualContentResponse, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1848044095);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardContextualContentResponse) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1848044095, i16, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualContent (TripsUITripItemContextualContentView.kt:137)");
            }
            Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7573h(modifier, 0.0f, 1, null), false, null, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM6657c, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i18), c18518c.m48120B5(interfaceC3048aMo12172C, i18), 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            if (tripsUIItemCardContextualContentResponse.getTripsUIItemCardNavigationContextualContent() != null) {
                interfaceC3048aMo12172C.mo12271u(-415205350);
                C28423h0.m84702f(tripsUIItemCardContextualContentResponse.getTripsUIItemCardNavigationContextualContent(), null, interfaceC3048aMo12172C, 0, 2);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tripsUIItemCardContextualContentResponse.getTripsUIItemCardThirdPartyConsentContextualContent() != null) {
                interfaceC3048aMo12172C.mo12271u(-414969037);
                C28437o0.m84750g(tripsUIItemCardContextualContentResponse.getTripsUIItemCardThirdPartyConsentContextualContent(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tripsUIItemCardContextualContentResponse.getTripsUIItemCardCopyContextualContent() != null) {
                interfaceC3048aMo12172C.mo12271u(-414739482);
                C28448u.m84770h(tripsUIItemCardContextualContentResponse.getTripsUIItemCardCopyContextualContent(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tripsUIItemCardContextualContentResponse.getTripsUIItemCardCommentContextualContent() != null) {
                interfaceC3048aMo12172C.mo12271u(-414525024);
                C28432m.m84728p(tripsUIItemCardContextualContentResponse.getTripsUIItemCardCommentContextualContent(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tripsUIItemCardContextualContentResponse.getTripsUIItemCardLinkContextualContent() != null) {
                interfaceC3048aMo12172C.mo12271u(-414307962);
                C28409b0.m84647g(tripsUIItemCardContextualContentResponse.getTripsUIItemCardLinkContextualContent(), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-414161580);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28410b1.m84685q(tripsUIItemCardContextualContentResponse, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m84685q(TripsUIItemCardContextualContentResponse tripsUIItemCardContextualContentResponse, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m84684p(tripsUIItemCardContextualContentResponse, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m84686r(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(733062193);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(733062193, i14, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.ContextualContentLoadingView (TripsUITripItemContextualContentView.kt:184)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, "ItemCardContextualContentLoadingView"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48120B5(interfaceC3048aMo12172C, i15), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i15), c18518c.m48120B5(interfaceC3048aMo12172C, i15), 2, null);
            interfaceC3048aMo12172C.mo12271u(1191463561);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fw2.s0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28410b1.m84687s((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(modifierM7352o, true, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            C2049t1.m7612a(C2043r1.m7574i(companion, C42759h.m134762p(4)), interfaceC3048aMo12172C, 6);
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28410b1.m84688t(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m84687s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m84688t(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84686r(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m84689u(@NotNull Modifier modifier, @NotNull final IconFragment iconFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(680422195);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(iconFragment) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(680422195, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.HeadingIcon (TripsUITripItemContextualContentView.kt:212)");
            }
            int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconFragment.getToken());
            interfaceC3048aMo12172C.mo12271u(592926359);
            if (iM213517a > 0) {
                modifier2 = modifier;
                C18470y.m46503d(iM213517a, EnumC59867a.f237975f, modifier2, iconFragment.getDescription(), C18516a.f60310a.m47400Zf(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, ((i15 << 6) & 896) | 48, 0);
            } else {
                modifier2 = modifier;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28410b1.m84690v(modifier2, iconFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m84690v(Modifier modifier, IconFragment iconFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84689u(modifier, iconFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m84691w(@NotNull Modifier modifier, @NotNull final IconFragment iconFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1930398569);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(iconFragment) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1930398569, i15, -1, "com.eg.shareduicomponents.trips.tripItems.contextualContent.TrailingIcon (TripsUITripItemContextualContentView.kt:252)");
            }
            int iM213517a = C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconFragment.getToken());
            interfaceC3048aMo12172C.mo12271u(-1220366142);
            if (iM213517a > 0) {
                modifier2 = modifier;
                C18470y.m46503d(iM213517a, EnumC59867a.f237977h, modifier2, iconFragment.getDescription(), C18516a.f60310a.m47400Zf(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, ((i15 << 6) & 896) | 48, 0);
            } else {
                modifier2 = modifier;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fw2.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28410b1.m84692x(modifier2, iconFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m84692x(Modifier modifier, IconFragment iconFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m84691w(modifier, iconFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c8  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m84693y(@org.jetbrains.annotations.NotNull java.lang.String r24, androidx.compose.p019ui.Modifier r25, wz2.EnumC81214a r26, uz2.EnumC76865f r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fw2.C28410b1.m84693y(java.lang.String, androidx.compose.ui.Modifier, wz2.a, uz2.f, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m84694z(InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripItemCardContextualContentQuery sharedUIAndroid_TripItemCardContextualContentQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74233d0) {
            interfaceC0087n.mo242w(sharedUIAndroid_TripItemCardContextualContentQuery, enumC81214a, enumC76865f, true, viewMetadata);
        }
        return Unit.f159932a;
    }
}
