package kp2;

import android.annotation.SuppressLint;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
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
import lp2.InterfaceC44539a;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import mp2.RoomState;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import uo2.C76118a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: TravelSelectionRoom.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a=\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "showRemoveRoom", "Lmp2/b;", "roomState", "Lkotlin/Function1;", "Llp2/a;", "", "action", "k", "(IZLmp2/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "h", "(ILmp2/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kp2.a1 */
/* loaded from: classes2.dex */
public final class C41470a1 {

    /* compiled from: TravelSelectionRoom.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.TravelSelectionRoomKt$TravelSelectionRoom$1$1$1$1", m123675f = "TravelSelectionRoom.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: kp2.a1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f164852d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f164853e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3143y c3143y, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f164853e = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f164853e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f164852d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f164853e.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: h */
    public static final void m130785h(final int i14, final RoomState roomState, final Function1<? super InterfaceC44539a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-947955366);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(roomState) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-947955366, i16, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.RemoveRoomButton (TravelSelectionRoom.kt:109)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            EnumC82438h enumC82438h = EnumC82438h.f340253g;
            Modifier modifierM7574i = C2043r1.m7574i(modifierM7573h, C71327f.m223050a(enumC82438h.getDimens().getHeight(), interfaceC3048aMo12172C, 0));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7574i);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), null, roomState.getRemoveRoomButtonTitle(), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-1820463667);
            boolean z14 = ((i16 & 896) == 256) | ((i16 & 14) == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kp2.y0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C41470a1.m130786i(function1, i14);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, C3519q2.m15206a(c2024l.mo7508d(companion, companion2.m12803f()), "TravelerSelectorRoomRemoveRoomButton"), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41470a1.m130787j(i14, roomState, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m130786i(Function1 function1, int i14) {
        function1.invoke(new InterfaceC44539a.OnRemoveRoomClicked(i14));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m130787j(int i14, RoomState roomState, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m130785h(i14, roomState, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"ModifierParameter"})
    /* renamed from: k */
    public static final void m130788k(int i14, final boolean z14, @NotNull RoomState roomState, @NotNull final Function1<? super InterfaceC44539a, Unit> action, InterfaceC3048a interfaceC3048a, final int i15, final int i16) {
        int i17;
        int i18;
        final int i19;
        int i24;
        Modifier.Companion companion;
        int i25;
        final RoomState roomState2 = roomState;
        Intrinsics.checkNotNullParameter(roomState2, "roomState");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(189346206);
        int i26 = i16 & 1;
        if (i26 != 0) {
            i18 = i15 | 6;
            i17 = i14;
        } else if ((i15 & 6) == 0) {
            i17 = i14;
            i18 = (interfaceC3048aMo12172C.mo12283y(i17) ? 4 : 2) | i15;
        } else {
            i17 = i14;
            i18 = i15;
        }
        if ((i16 & 2) != 0) {
            i18 |= 48;
        } else if ((i15 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i16 & 4) != 0) {
            i18 |= 384;
        } else if ((i15 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(roomState2) ? 256 : 128;
        }
        if ((i16 & 8) != 0) {
            i18 |= 3072;
        } else if ((i15 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(action) ? 2048 : 1024;
        }
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i19 = i17;
        } else {
            i19 = i26 != 0 ? 0 : i17;
            if (C3049b.m12463J()) {
                C3049b.m12472S(189346206, i18, -1, "com.eg.shareduicomponents.searchtools.forms.internal.fields.travelers.TravelSelectionRoom (TravelSelectionRoom.kt:45)");
            }
            interfaceC3048aMo12172C.mo12271u(-1783399638);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-820541338);
            if (!C76118a.m238294g(interfaceC3048aMo12172C, 0)) {
                C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            String title = roomState2.getTitle();
            interfaceC3048aMo12172C.mo12271u(-820536230);
            if (title == null) {
                i24 = i18;
                companion = companion3;
            } else {
                i24 = i18;
                companion = companion3;
                C18465v0.m46468a(title, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), FocusableKt.m6657c(C3144z.m13102a(C3519q2.m15206a(companion3, "TravelerSelectorRoomHeader"), c3143y), false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(2007175048);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new a(c3143y, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i27 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i27)), interfaceC3048aMo12172C, 0);
            EGDSTravelerStepInputFragment adults = roomState2.getAdults();
            interfaceC3048aMo12172C.mo12271u(-820515590);
            int i28 = i24;
            int i29 = i28 & 7168;
            int i34 = i28 & 14;
            boolean z15 = (i29 == 2048) | (i34 == 4);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function1() { // from class: kp2.t0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41470a1.m130790m(action, i19, (EGDSTravelerStepInputFragment) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C41493i0.m130806c(adults, null, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, 6);
            EGDSTravelerChildrenFragment children = roomState2.getChildren();
            interfaceC3048aMo12172C.mo12271u(-820508288);
            boolean z16 = (i34 == 4) | (i29 == 2048);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: kp2.u0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C41470a1.m130791n(action, i19, (EGDSTravelerChildrenFragment) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C41508n0.m130816h(children, null, false, (Function1) objMo12199O4, interfaceC3048aMo12172C, 0, 6);
            EGDSTravelerInfantFragment infantsInSeat = roomState2.getInfantsInSeat();
            interfaceC3048aMo12172C.mo12271u(-820502947);
            if (infantsInSeat == null) {
                i25 = i29;
            } else {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i27)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(2007200784);
                boolean z17 = (i34 == 4) | (i29 == 2048);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: kp2.v0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41470a1.m130792o(action, i19, (EGDSTravelerInfantFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                i25 = i29;
                C41523s0.m130831h(infantsInSeat, null, 0, 0, (Function1) objMo12199O5, interfaceC3048a2, 0, 14);
                interfaceC3048aMo12172C = interfaceC3048a2;
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSTravelerInfantFragment infantsOnLap = roomState.getInfantsOnLap();
            interfaceC3048aMo12172C.mo12271u(-820491110);
            if (infantsOnLap != null) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i27)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(2007212621);
                boolean z18 = (i25 == 2048) | (i34 == 4);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (z18 || objMo12199O6 == companion2.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: kp2.w0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C41470a1.m130789l(action, i19, (EGDSTravelerInfantFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C41523s0.m130831h(infantsOnLap, null, 0, 0, (Function1) objMo12199O6, interfaceC3048a3, 0, 14);
                interfaceC3048aMo12172C = interfaceC3048a3;
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-820480313);
            if (z14) {
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i27)), interfaceC3048aMo12172C, 0);
                int i35 = i28 >> 3;
                roomState2 = roomState;
                m130785h(i19, roomState2, action, interfaceC3048aMo12172C, (i35 & 896) | (i35 & 112) | i34);
            } else {
                roomState2 = roomState;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kp2.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C41470a1.m130793p(i19, z14, roomState2, action, i15, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m130789l(Function1 function1, int i14, EGDSTravelerInfantFragment infantsOnLap) {
        Intrinsics.checkNotNullParameter(infantsOnLap, "infantsOnLap");
        function1.invoke(new InterfaceC44539a.UpdateInfantsOnLap(infantsOnLap, i14));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m130790m(Function1 function1, int i14, EGDSTravelerStepInputFragment adults) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        function1.invoke(new InterfaceC44539a.UpdateAdultsInRoom(adults, i14));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m130791n(Function1 function1, int i14, EGDSTravelerChildrenFragment children) {
        Intrinsics.checkNotNullParameter(children, "children");
        function1.invoke(new InterfaceC44539a.UpdateChildrenInRoom(children, i14));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m130792o(Function1 function1, int i14, EGDSTravelerInfantFragment infantsInSeat) {
        Intrinsics.checkNotNullParameter(infantsInSeat, "infantsInSeat");
        function1.invoke(new InterfaceC44539a.UpdateInfantsInSeat(infantsInSeat, i14));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m130793p(int i14, boolean z14, RoomState roomState, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m130788k(i14, z14, roomState, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
