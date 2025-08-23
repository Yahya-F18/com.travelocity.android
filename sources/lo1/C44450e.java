package lo1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import du3.C23268a;
import ge.EgdsParagraph;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lo1.C44450e;
import md0.io0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71330i;
import p658v0.C76975c;
import qq1.C62940u;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: FopFailedBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lo1.e */
/* loaded from: classes18.dex */
public final class C44450e {

    /* compiled from: FopFailedBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.FopFailedBottomSheetKt$FopFailedBottomSheet$2$1", m123675f = "FopFailedBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lo1.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178463d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f178464e;

        /* renamed from: f */
        public final /* synthetic */ C20475j f178465f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f178466g;

        /* renamed from: h */
        public final /* synthetic */ Modifier f178467h;

        /* compiled from: FopFailedBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: lo1.e$a$a, reason: collision with other inner class name */
        public static final class C89938a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C2738f2 f178468d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f178469e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f178470f;

            /* compiled from: FopFailedBottomSheet.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: lo1.e$a$a$a, reason: collision with other inner class name */
            public static final class C89939a implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Modifier f178471d;

                /* renamed from: e */
                public final /* synthetic */ Function0<Unit> f178472e;

                public C89939a(Modifier modifier, Function0<Unit> function0) {
                    this.f178471d = modifier;
                    this.f178472e = function0;
                }

                /* renamed from: a */
                public final void m139900a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-288929515, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.FopFailedBottomSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FopFailedBottomSheet.kt:62)");
                    }
                    C44450e.m139893c(this.f178471d, this.f178472e, interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                    m139900a(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public C89938a(C2738f2 c2738f2, Modifier modifier, Function0<Unit> function0) {
                this.f178468d = c2738f2;
                this.f178469e = modifier;
                this.f178470f = function0;
            }

            /* renamed from: a */
            public final void m139899a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1080174176, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.FopFailedBottomSheet.<anonymous>.<anonymous>.<anonymous> (FopFailedBottomSheet.kt:57)");
                }
                C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-288929515, true, new C89939a(this.f178469e, this.f178470f), interfaceC3048a, 54)), C3519q2.m15206a(Modifier.INSTANCE, "FopFailedBottomSheet"), this.f178468d, false, false, false, null, interfaceC3048a, 221232 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6), 72);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m139899a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, C20475j c20475j, Function0<Unit> function0, Modifier modifier, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f178464e = c2738f2;
            this.f178465f = c20475j;
            this.f178466g = function0;
            this.f178467h = modifier;
        }

        /* renamed from: n */
        public static final Unit m139898n(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f178464e, this.f178465f, this.f178466g, this.f178467h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f178463d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f178464e.m10812l()) {
                C20475j c20475j = this.f178465f;
                final Function0<Unit> function0 = this.f178466g;
                C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: lo1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C44450e.a.m139898n(function0);
                    }
                }, C76975c.m241306c(-1080174176, true, new C89938a(this.f178464e, this.f178467h, this.f178466g)), 0, 4, null), false, false, 6, null);
            } else {
                this.f178466g.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final void m139893c(@NotNull final Modifier modifier, @NotNull final Function0<Unit> onButtonClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1437176688);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1437176688, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.FopChangeFailedContent (FopFailedBottomSheet.kt:82)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifier, c18518c.m48247R4(interfaceC3048aMo12172C, i16)), "FopChangeFailedContentSheet");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48143E4(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            String strM223057b = C71330i.m223057b(C9031R.string.fop_update_fail_title, interfaceC3048aMo12172C, 0);
            AbstractC52073a.e eVar = new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18465v0.m46468a(strM223057b, eVar, C3519q2.m15206a(companion2, "FopChangeFailedSheetTitle"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.e.f208129f << 3) | 384, 56);
            C62940u.m195924b(C3519q2.m15206a(companion2, "FopChangeFailedSheetMessage"), null, true, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0, new EgdsParagraph(C71330i.m223057b(C9031R.string.fop_update_fail_message, interfaceC3048aMo12172C, 0), io0.f193081g), interfaceC3048aMo12172C, 390, 42);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), AbstractC82436f.d.f340245d, C71330i.m223057b(C9031R.string.fop_update_fail_cta_label_text, interfaceC3048aMo12172C, 0), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null), onButtonClick, C2043r1.m7573h(C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "FopChangeFailedSheetButton"), 0.0f, 1, null), null, interfaceC3048aMo12172C, i15 & 112, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lo1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44450e.m139894d(modifier, onButtonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m139894d(Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m139893c(modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m139895e(@NotNull final Modifier modifier, @NotNull final Function0<Unit> onButtonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1526236869);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1526236869, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.FopFailedBottomSheet (FopFailedBottomSheet.kt:46)");
            }
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048aMo12172C, 6, 14);
            interfaceC3048aMo12172C.mo12271u(-118991564);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C20475j();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C20475j c20475j = (C20475j) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-118989440);
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(c2738f2M10779j.m10812l());
            interfaceC3048aMo12172C.mo12271u(-118986157);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j) | interfaceC3048aMo12172C.mo12203Q(c20475j) | ((i15 & 14) == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Object aVar = new a(c2738f2M10779j, c20475j, onButtonClick, modifier, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lo1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44450e.m139896f(modifier, onButtonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m139896f(Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139895e(modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
