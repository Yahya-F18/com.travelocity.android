package com.p063eg.shareduicomponents.checkout.common.composable;

import android.content.Context;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18437j0;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import db3.C21585p;
import du3.C23268a;
import java.util.List;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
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
import kotlin.text.StringsKt;
import md0.vq2;
import org.jetbrains.annotations.NotNull;
import p003a1.C0099h;
import p003a1.C0100i;
import p003a1.EnumC0101j;
import p003a1.InterfaceC0095d;
import p513pi.PaymentTypeLogo;
import p658v0.C76975c;
import s72.C68036l;
import xv3.InterfaceC84103o0;
import yc3.AbstractC85217a;
import yc3.AbstractC85220d;
import yc3.EGDSPaymentTypeAttributes;

/* compiled from: Utility.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001aE\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lpi/g5;", "logo", "", "e", "(Landroidx/compose/ui/Modifier;Lpi/g5;Landroidx/compose/runtime/a;II)V", "", "La1/j;", "autofillType", "Lkotlin/Function1;", "", "onFill", "Lkotlin/Function0;", "onReady", "g", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "", "ready", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.checkout.common.composable.e0 */
/* loaded from: classes18.dex */
public final class C9042e0 {

    /* compiled from: Utility.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.checkout.common.composable.e0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentTypeLogo f44642d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f44643e;

        public a(PaymentTypeLogo paymentTypeLogo, Modifier modifier) {
            this.f44642d = paymentTypeLogo;
            this.f44643e = modifier;
        }

        /* renamed from: a */
        public final void m35739a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-437314529, i14, -1, "com.eg.shareduicomponents.checkout.common.composable.IconOrMark.<anonymous> (Utility.kt:38)");
            }
            Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            vq2 size = this.f44642d.getSize();
            interfaceC3048a.mo12271u(691196305);
            boolean zMo12268t = interfaceC3048a.mo12268t(size);
            PaymentTypeLogo paymentTypeLogo = this.f44642d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = paymentTypeLogo.getSize() == vq2.f204981h ? AbstractC85220d.b.f350840b : AbstractC85220d.a.f350839b;
                interfaceC3048a.mo12187I(objMo12199O);
            }
            AbstractC85220d abstractC85220d = (AbstractC85220d) objMo12199O;
            interfaceC3048a.mo12262r();
            PaymentTypeLogo.Icon icon = this.f44642d.getIcon();
            if ((icon != null ? icon.getIcon() : null) == null || StringsKt.m130339n0(this.f44642d.getIcon().getIcon().getToken())) {
                PaymentTypeLogo.Mark mark = this.f44642d.getMark();
                if ((mark != null ? mark.getMark() : null) == null || StringsKt.m130339n0(this.f44642d.getMark().getMark().getToken())) {
                    interfaceC3048a.mo12271u(-46341484);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-46877722);
                    C18437j0.m46038b(new EGDSPaymentTypeAttributes(null, new AbstractC85217a.b(abstractC85220d), C68036l.m213517a(context, this.f44642d.getMark().getMark().getToken())), this.f44643e, interfaceC3048a, 0, 0);
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                }
            } else {
                interfaceC3048a.mo12271u(-47502682);
                C18437j0.m46038b(new EGDSPaymentTypeAttributes(null, new AbstractC85217a.a(abstractC85220d), C68036l.m213517a(context, this.f44642d.getIcon().getIcon().getToken())), this.f44643e, interfaceC3048a, 0, 0);
                C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m35739a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Utility.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.common.composable.UtilityKt$autofill$2$1", m123675f = "Utility.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.checkout.common.composable.e0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f44644d;

        /* renamed from: e */
        public final /* synthetic */ C0100i f44645e;

        /* renamed from: f */
        public final /* synthetic */ C0099h f44646f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0100i c0100i, C0099h c0099h, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f44645e = c0100i;
            this.f44646f = c0099h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f44645e, this.f44646f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f44644d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f44645e.m291c(this.f44646f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: e */
    public static final void m35731e(final Modifier modifier, @NotNull final PaymentTypeLogo logo, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(logo, "logo");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1769617569);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(logo) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1769617569, i16, -1, "com.eg.shareduicomponents.checkout.common.composable.IconOrMark (Utility.kt:36)");
            }
            C53482q.m167585a(C21585p.m63423d().m167645d(C21575f.m63406e(interfaceC3048aMo12172C, 0)), C76975c.m241308e(-437314529, true, new a(logo, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.eg.shareduicomponents.checkout.common.composable.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9042e0.m35732f(modifier, logo, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m35732f(Modifier modifier, PaymentTypeLogo paymentTypeLogo, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35731e(modifier, paymentTypeLogo, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m35733g(@NotNull Modifier modifier, @NotNull List<? extends EnumC0101j> autofillType, @NotNull Function1<? super String, Unit> onFill, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        final Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(autofillType, "autofillType");
        Intrinsics.checkNotNullParameter(onFill, "onFill");
        interfaceC3048a.mo12271u(-1675993783);
        if ((i15 & 4) != 0) {
            interfaceC3048a.mo12271u(-658333478);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.checkout.common.composable.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9042e0.m35735i();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            function02 = (Function0) objMo12199O;
        } else {
            function02 = function0;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1675993783, i14, -1, "com.eg.shareduicomponents.checkout.common.composable.autofill (Utility.kt:81)");
        }
        final InterfaceC0095d interfaceC0095d = (InterfaceC0095d) interfaceC3048a.mo12231e(C3448c1.m14923d());
        C0100i c0100i = (C0100i) interfaceC3048a.mo12231e(C3448c1.m14924e());
        interfaceC3048a.mo12271u(-658329446);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-658327542);
        boolean zMo12268t = interfaceC3048a.mo12268t(autofillType);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O3 == companion.m12453a()) {
            Object c0099h = new C0099h(autofillType, null, onFill, 2, null);
            interfaceC3048a.mo12187I(c0099h);
            objMo12199O3 = c0099h;
        }
        final C0099h c0099h2 = (C0099h) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-658323836);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(c0100i) | interfaceC3048a.mo12203Q(c0099h2);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new b(c0100i, c0099h2, null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(c0099h2, (Function2) objMo12199O4, interfaceC3048a, C0099h.f407f);
        interfaceC3048a.mo12271u(-658320771);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c0099h2) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(function02)) || (i14 & 3072) == 2048);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new Function1() { // from class: com.eg.shareduicomponents.checkout.common.composable.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C9042e0.m35738l(c0099h2, function02, interfaceC53449i1, (InterfaceC3348w) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM14150a = C3343t0.m14150a(modifier, (Function1) objMo12199O5);
        interfaceC3048a.mo12271u(-658314539);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC0095d) | interfaceC3048a.mo12203Q(c0099h2);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O6 == companion.m12453a()) {
            objMo12199O6 = new Function1() { // from class: com.eg.shareduicomponents.checkout.common.composable.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C9042e0.m35734h(interfaceC0095d, c0099h2, interfaceC53449i1, (InterfaceC3114f0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O6);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM12936a = C3107c.m12936a(modifierM14150a, (Function1) objMo12199O6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM12936a;
    }

    /* renamed from: h */
    public static final Unit m35734h(InterfaceC0095d interfaceC0095d, C0099h c0099h, InterfaceC53449i1 interfaceC53449i1, InterfaceC3114f0 focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        if (interfaceC0095d != null) {
            if (!m35736j(interfaceC53449i1)) {
                return Unit.f159932a;
            }
            if (focusState.mo12972a()) {
                interfaceC0095d.mo257a(c0099h);
            } else {
                interfaceC0095d.mo258b(c0099h);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m35735i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final boolean m35736j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m35737k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Unit m35738l(C0099h c0099h, Function0 function0, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c0099h.m286g(C3350x.m14158c(it));
        if (!m35736j(interfaceC53449i1)) {
            m35737k(interfaceC53449i1, true);
            function0.invoke();
        }
        return Unit.f159932a;
    }
}
