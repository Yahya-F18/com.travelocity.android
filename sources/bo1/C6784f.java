package bo1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ao1.EnumC4965a;
import bo1.C6784f;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CardElement;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import do1.C22835c;
import eo1.C25301b;
import eo1.EnumC25300a;
import jm1.C37256n;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p181di.CreditCardApplicationPlacementQuery;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.InterfaceC74589u;

/* compiled from: OKCCContent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001au\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\t0\b2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aC\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001aY\u0010\u001a\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00152\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00152\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0015H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldi/a$f;", "placementData", "Lmd0/xx1;", "lineOfBusinessDomain", "", "checkoutSessionId", "Lkotlin/Function1;", "", "onCardClick", "onCardFeeLinkClick", "Lkotlin/Function2;", "Lao1/a;", "trackOKCCModuleEvent", "g", "(Landroidx/compose/ui/Modifier;Ldi/a$f;Lmd0/xx1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ltz2/u;", "telemetryProvider", "m", "(Ltz2/u;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function0;", "onAppear", "onClick", CardElement.JSON_PROPERTY_HEADER_CONTENT, "content", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Leo1/a;", "variant", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bo1.f */
/* loaded from: classes18.dex */
public final class C6784f {

    /* compiled from: OKCCContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bo1.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement f35507d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f35508e;

        /* renamed from: f */
        public final /* synthetic */ Function2<EnumC4965a, String, Unit> f35509f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<EnumC25300a> f35510g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement creditCardApplicationPlacement, Function1<? super String, Unit> function1, Function2<? super EnumC4965a, ? super String, Unit> function2, InterfaceC53449i1<EnumC25300a> interfaceC53449i1) {
            this.f35507d = creditCardApplicationPlacement;
            this.f35508e = function1;
            this.f35509f = function2;
            this.f35510g = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m29300h(Function1 function1, Function2 function2, String str) {
            function1.invoke(str);
            function2.invoke(EnumC4965a.f27091f, "chevron");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m29301g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-505696716, i14, -1, "com.eg.shareduicomponents.checkout.okcc.composables.OKCCContent.<anonymous> (OKCCContent.kt:64)");
            }
            boolean z14 = C6784f.m29293h(this.f35510g) == EnumC25300a.f91227e;
            CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement creditCardApplicationPlacement = this.f35507d;
            interfaceC3048a.mo12271u(-2107284166);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f35508e) | interfaceC3048a.mo12268t(this.f35509f);
            final Function1<String, Unit> function1 = this.f35508e;
            final Function2<EnumC4965a, String, Unit> function2 = this.f35509f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: bo1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6784f.a.m29300h(function1, function2, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C22835c.m66898c(null, z14, creditCardApplicationPlacement, (Function1) objMo12199O, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29301g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29290e(androidx.compose.p019ui.Modifier r21, final kotlin.jvm.functions.Function0<kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r24, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bo1.C6784f.m29290e(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m29291f(Modifier modifier, Function0 function0, Function0 function02, Function2 function2, Function2 function22, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m29290e(modifier, function0, function02, function2, function22, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m29292g(@NotNull final Modifier modifier, @NotNull final CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement placementData, @NotNull final xx1 lineOfBusinessDomain, final String str, @NotNull final Function1<? super String, Unit> onCardClick, @NotNull final Function1<? super String, Unit> onCardFeeLinkClick, @NotNull final Function2<? super EnumC4965a, ? super String, Unit> trackOKCCModuleEvent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(placementData, "placementData");
        Intrinsics.checkNotNullParameter(lineOfBusinessDomain, "lineOfBusinessDomain");
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        Intrinsics.checkNotNullParameter(onCardFeeLinkClick, "onCardFeeLinkClick");
        Intrinsics.checkNotNullParameter(trackOKCCModuleEvent, "trackOKCCModuleEvent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1362117583);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(placementData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(lineOfBusinessDomain) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCardClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCardFeeLinkClick) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(trackOKCCModuleEvent) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1362117583, i15, -1, "com.eg.shareduicomponents.checkout.okcc.composables.OKCCContent (OKCCContent.kt:42)");
            }
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            interfaceC3048aMo12172C.mo12271u(-1180278964);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(placementData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(C25301b.m75078e(placementData), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1180274605);
            int i16 = 3670016 & i15;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i15 & 7168) == 2048) | ((i15 & 896) == 256) | (i16 == 1048576);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: bo1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6784f.m29294i(interfaceC74589u, str, lineOfBusinessDomain, trackOKCCModuleEvent);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1180264585);
            boolean zMo12203Q2 = ((57344 & i15) == 16384) | interfaceC3048aMo12172C.mo12203Q(placementData) | (i16 == 1048576);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: bo1.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C6784f.m29295j(onCardClick, placementData, trackOKCCModuleEvent);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m29290e(modifier, function0, (Function0) objMo12199O3, null, C76975c.m241308e(-505696716, true, new a(placementData, onCardFeeLinkClick, trackOKCCModuleEvent, interfaceC53449i1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i15 & 14) | 24576, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bo1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6784f.m29296k(modifier, placementData, lineOfBusinessDomain, str, onCardClick, onCardFeeLinkClick, trackOKCCModuleEvent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final EnumC25300a m29293h(InterfaceC53449i1<EnumC25300a> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: i */
    public static final Unit m29294i(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function2 function2) {
        m29298m(interfaceC74589u, str, xx1Var, function2);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m29295j(Function1 function1, CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement creditCardApplicationPlacement, Function2 function2) {
        function1.invoke(creditCardApplicationPlacement.getApplicationPageUrl());
        function2.invoke(EnumC4965a.f27090e, "chevron");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m29296k(Modifier modifier, CreditCardApplicationPlacementQuery.CreditCardApplicationPlacement creditCardApplicationPlacement, xx1 xx1Var, String str, Function1 function1, Function1 function12, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29292g(modifier, creditCardApplicationPlacement, xx1Var, str, function1, function12, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m29298m(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, Function2<? super EnumC4965a, ? super String, Unit> function2) {
        C37256n c37256n = C37256n.f143137a;
        if (str == null) {
            str = "";
        }
        c37256n.m111428d(interfaceC74589u, new ModulePresentedEvent("OneKeyCreditCardModule", "OneKeyCreditCardVariant1", null, str, null, xx1Var, 20, null));
        function2.invoke(EnumC4965a.f27089d, "chevron");
    }
}
