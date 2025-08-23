package rg1;

import android.content.res.Resources;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.securePaymentFields.components.util.C9023a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vd0.PaymentDialogButton;
import vd0.PaymentDialogElement;
import vd0.PaymentIconDialog;
import za3.C87004d;

/* compiled from: PaymentIconDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lvd0/d0;", "data", "Landroidx/compose/material/f2;", "state", "Lkotlin/Function0;", "", "onClose", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lvd0/d0;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "secure-payment-fields_productionRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: rg1.b */
/* loaded from: classes17.dex */
public final class C65408b {

    /* compiled from: PaymentIconDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.b$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f262129d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: PaymentIconDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: rg1.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentIconDialog f262130d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f262131e;

        /* renamed from: f */
        public final /* synthetic */ int f262132f;

        /* compiled from: PaymentIconDialog.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: rg1.b$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PaymentIconDialog f262133d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PaymentIconDialog paymentIconDialog) {
                super(2);
                this.f262133d = paymentIconDialog;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(495964450, i14, -1, "com.eg.securePaymentFields.components.cvv.PaymentIconDialog.<anonymous>.<anonymous> (PaymentIconDialog.kt:27)");
                }
                C65407a.m204630a(this.f262133d, null, interfaceC3048a, 8, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PaymentIconDialog paymentIconDialog, C2738f2 c2738f2, int i14) {
            super(2);
            this.f262130d = paymentIconDialog;
            this.f262131e = c2738f2;
            this.f262132f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            PaymentDialogButton paymentDialogButton;
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2038845814, i14, -1, "com.eg.securePaymentFields.components.cvv.PaymentIconDialog.<anonymous> (PaymentIconDialog.kt:22)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PaymentIconDialogBottomSheet");
            PaymentDialogElement.Button button = (PaymentDialogElement.Button) CollectionsKt.m123365x0(this.f262130d.getDialog().getPaymentDialogElement().m243613a(), 0);
            String text = (button == null || (paymentDialogButton = button.getPaymentDialogButton()) == null) ? null : paymentDialogButton.getText();
            if (text == null) {
                text = "";
            }
            C87004d.m273024e(new AbstractC7990d.b(null, text, false, C76975c.m241305b(interfaceC3048a, 495964450, true, new a(this.f262130d)), 5, null), modifierM15206a, this.f262131e, false, false, false, null, interfaceC3048a, 196656 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6) | ((this.f262132f << 3) & 896), 88);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: PaymentIconDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: rg1.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PaymentIconDialog f262134d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f262135e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f262136f;

        /* renamed from: g */
        public final /* synthetic */ int f262137g;

        /* renamed from: h */
        public final /* synthetic */ int f262138h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(PaymentIconDialog paymentIconDialog, C2738f2 c2738f2, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f262134d = paymentIconDialog;
            this.f262135e = c2738f2;
            this.f262136f = function0;
            this.f262137g = i14;
            this.f262138h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C65408b.m204631a(this.f262134d, this.f262135e, this.f262136f, interfaceC3048a, C53512x1.m167679a(this.f262137g | 1), this.f262138h);
        }
    }

    /* renamed from: a */
    public static final void m204631a(@NotNull PaymentIconDialog data, @NotNull C2738f2 state, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1618477187);
        if ((i15 & 4) != 0) {
            function0 = a.f262129d;
        }
        Function0<Unit> function02 = function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1618477187, i14, -1, "com.eg.securePaymentFields.components.cvv.PaymentIconDialog (PaymentIconDialog.kt:18)");
        }
        C9023a.m35700a(false, false, function02, C76975c.m241305b(interfaceC3048aMo12172C, 2038845814, true, new b(data, state, i14)), interfaceC3048aMo12172C, (i14 & 896) | 3072, 3);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(data, state, function02, i14, i15));
    }
}
