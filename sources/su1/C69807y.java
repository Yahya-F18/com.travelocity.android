package su1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import re.CreditCardCtaButton;
import su1.C69807y;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ButtonsColumn.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001ag\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u00072\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lxb3/h;", "buttonsSize", "", "Lre/mn;", OTUXParamsKeys.OT_UX_BUTTONS, "Lkotlin/Function1;", "Lre/mn$a;", "", "onPrimaryButtonClicked", "onTertiaryButtonClicked", "", "isPrimaryButtonEnabled", "b", "(Landroidx/compose/ui/Modifier;Lxb3/h;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.y */
/* loaded from: classes18.dex */
public final class C69807y {

    /* compiled from: ButtonsColumn.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: su1.y$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f279627d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC82441k f279628e;

        /* renamed from: f */
        public final /* synthetic */ Function1<CreditCardCtaButton.Action, Unit> f279629f;

        /* renamed from: g */
        public final /* synthetic */ CreditCardCtaButton f279630g;

        /* renamed from: h */
        public final /* synthetic */ String f279631h;

        /* renamed from: i */
        public final /* synthetic */ boolean f279632i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, AbstractC82441k abstractC82441k, Function1<? super CreditCardCtaButton.Action, Unit> function1, CreditCardCtaButton creditCardCtaButton, String str2, boolean z14) {
            this.f279627d = str;
            this.f279628e = abstractC82441k;
            this.f279629f = function1;
            this.f279630g = creditCardCtaButton;
            this.f279631h = str2;
            this.f279632i = z14;
        }

        /* renamed from: h */
        public static final Unit m217893h(Function1 function1, CreditCardCtaButton creditCardCtaButton) {
            function1.invoke(creditCardCtaButton.getAction());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m217894g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-759841562, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.ButtonsColumn.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ButtonsColumn.kt:59)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f279627d);
            AbstractC82441k abstractC82441k = this.f279628e;
            interfaceC3048a.mo12271u(834908637);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f279629f) | interfaceC3048a.mo12203Q(this.f279630g);
            final Function1<CreditCardCtaButton.Action, Unit> function1 = this.f279629f;
            final CreditCardCtaButton creditCardCtaButton = this.f279630g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: su1.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69807y.a.m217893h(function1, creditCardCtaButton);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45618g(abstractC82441k, (Function0) objMo12199O, modifierM15206a, null, this.f279631h, null, false, this.f279632i, false, null, interfaceC3048a, 0, 872);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217894g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217890b(androidx.compose.p019ui.Modifier r20, xb3.EnumC82438h r21, @org.jetbrains.annotations.NotNull final java.util.List<re.CreditCardCtaButton> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.CreditCardCtaButton.Action, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.CreditCardCtaButton.Action, kotlin.Unit> r24, boolean r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: su1.C69807y.m217890b(androidx.compose.ui.Modifier, xb3.h, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m217891c(Modifier modifier, EnumC82438h enumC82438h, List list, Function1 function1, Function1 function12, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217890b(modifier, enumC82438h, list, function1, function12, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
