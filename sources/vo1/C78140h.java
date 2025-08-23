package vo1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.p063eg.shareduicomponents.checkout.C9031R;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import du3.C23268a;
import java.util.UUID;
import jm1.C37256n;
import jm1.C37262p;
import jm1.C37293z0;
import jm1.CheckoutPlatformUpdateData;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.ValidationSignalPayload;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC50153qu;
import md0.xx1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p735xc.CheckoutDetailsBookButtonQuery;
import qc3.AbstractC62205g;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import rz2.C66903q;
import t93.C71935a;
import tz2.InterfaceC74589u;
import uo1.CheckoutBookButtonData;
import uo1.UrlButtonParams;
import vj0.InterfaceC77835d;
import vo1.C78140h;
import vq1.C78226i;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import y93.EGDSTeamExternalButtonAttributes;
import y93.EGDSTeamExternalButtonUrlData;
import y93.EnumC85124b;
import y93.EnumC85127e;

/* compiled from: BookButton.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aO\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aE\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\r0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010\u001e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "isBookButtonEnabled", "isBookingInProgress", "Lvo1/j;", "bookButtonViewModel", "Lxc/a$c;", "checkoutBookButtonData", "", "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/xx1;ZZLvo1/j;Lxc/a$c;Landroidx/compose/runtime/a;II)V", "isEnabled", "Luo1/a;", "Lkotlin/Function0;", "onClick", "g", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Lmd0/xx1;Luo1/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lvj0/d;", "signalProvider", "Lxv3/o0;", "scope", "Lkotlin/Function1;", "updateBookButtonAndDialog", "p", "(Lvj0/d;Lxv3/o0;Lkotlin/jvm/functions/Function1;)V", "m", "(Luo1/a;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vo1.h */
/* loaded from: classes18.dex */
public final class C78140h {

    /* compiled from: BookButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.platformModules.bookButton.BookButtonKt$BookButtonContainer$2$1", m123675f = "BookButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vo1.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f320105d;

        /* renamed from: e */
        public /* synthetic */ Object f320106e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f320107f;

        /* renamed from: g */
        public final /* synthetic */ C78142j f320108g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, C78142j c78142j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f320107f = interfaceC77835d;
            this.f320108g = c78142j;
        }

        /* renamed from: n */
        public static final Unit m245481n(C78142j c78142j, String str) {
            c78142j.m245486q3().invoke(str);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f320107f, this.f320108g, continuation);
            aVar.f320106e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f320105d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f320106e;
            InterfaceC77835d interfaceC77835d = this.f320107f;
            final C78142j c78142j = this.f320108g;
            C78140h.m245478p(interfaceC77835d, interfaceC84103o0, new Function1() { // from class: vo1.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C78140h.a.m245481n(c78142j, (String) obj2);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BookButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vo1.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f320109d;

        /* renamed from: e */
        public final /* synthetic */ CheckoutBookButtonData f320110e;

        /* renamed from: f */
        public final /* synthetic */ Context f320111f;

        /* renamed from: g */
        public final /* synthetic */ boolean f320112g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f320113h;

        public b(Modifier modifier, CheckoutBookButtonData checkoutBookButtonData, Context context, boolean z14, Function0<Unit> function0) {
            this.f320109d = modifier;
            this.f320110e = checkoutBookButtonData;
            this.f320111f = context;
            this.f320112g = z14;
            this.f320113h = function0;
        }

        /* renamed from: a */
        public final void m245482a(InterfaceC3048a interfaceC3048a, int i14) {
            String string;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(375115228, i14, -1, "com.eg.shareduicomponents.checkout.platformModules.bookButton.CheckoutExternalBookButton.<anonymous> (BookButton.kt:198)");
            }
            Modifier modifierThen = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null).then(this.f320109d);
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            UrlButtonParams urlButtonParams = this.f320110e.getUrlButtonParams();
            if (urlButtonParams == null || (string = urlButtonParams.getAltText()) == null) {
                string = this.f320111f.getString(C9031R.string.book_button_fallback_button_label);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(primary, AbstractC82436f.d.f340245d, string, false, this.f320112g, false, null, 104, null), this.f320113h, modifierThen, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m245482a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BookButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vo1.h$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f320114a;

        static {
            int[] iArr = new int[EnumC50153qu.values().length];
            try {
                iArr[EnumC50153qu.f198609h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f320114a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m245469g(final Modifier modifier, final boolean z14, final String str, final xx1 xx1Var, final CheckoutBookButtonData checkoutBookButtonData, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(915516371);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(xx1Var) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(checkoutBookButtonData) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(915516371, i15, -1, "com.eg.shareduicomponents.checkout.platformModules.bookButton.BookButton (BookButton.kt:111)");
            }
            final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, checkoutBookButtonData.getTestTag());
            interfaceC3048aMo12172C.mo12271u(-725913625);
            boolean zMo12203Q = ((i15 & 896) == 256) | ((57344 & i15) == 16384) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: vo1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C78140h.m245470h(interfaceC74589u, checkoutBookButtonData, str, xx1Var);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, "query_bound_book_button", false, true, (Function0) objMo12199O, 2, null);
            String primaryText = checkoutBookButtonData.getPrimaryText();
            if (c.f320114a[checkoutBookButtonData.getBookButtonType().ordinal()] == 1) {
                interfaceC3048aMo12172C.mo12271u(-1027898288);
                m245475m(checkoutBookButtonData, z14, modifier.then(modifierM245677h), function0, interfaceC3048aMo12172C, ((i15 >> 12) & 14) | (i15 & 112) | ((i15 >> 6) & 7168));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1027613522);
                EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), AbstractC82436f.d.f340245d, primaryText, false, z14, false, null, 104, null), function0, C2043r1.m7573h(modifier, 0.0f, 1, null).then(modifierM245677h), null, interfaceC3048aMo12172C, (i15 >> 12) & 112, 8);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vo1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78140h.m245471i(modifier, z14, str, xx1Var, checkoutBookButtonData, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m245470h(InterfaceC74589u interfaceC74589u, CheckoutBookButtonData checkoutBookButtonData, String str, xx1 xx1Var) {
        C37256n c37256n = C37256n.f143137a;
        String paymentMethod = checkoutBookButtonData.getPaymentMethod();
        if (paymentMethod == null) {
            paymentMethod = "payment_method_null";
        }
        c37256n.m111428d(interfaceC74589u, new ModulePresentedEvent("query_bound_book_button", paymentMethod, null, str, null, xx1Var, 20, null));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m245471i(Modifier modifier, boolean z14, String str, xx1 xx1Var, CheckoutBookButtonData checkoutBookButtonData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m245469g(modifier, z14, str, xx1Var, checkoutBookButtonData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011b  */
    /* JADX WARN: Type inference failed for: r4v12, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245472j(androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final java.lang.String r24, @org.jetbrains.annotations.NotNull final md0.xx1 r25, final boolean r26, final boolean r27, vo1.C78142j r28, p735xc.CheckoutDetailsBookButtonQuery.CheckoutBookButton r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vo1.C78140h.m245472j(androidx.compose.ui.Modifier, java.lang.String, md0.xx1, boolean, boolean, vo1.j, xc.a$c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m245473k(boolean z14, InterfaceC77835d interfaceC77835d) {
        if (!z14) {
            EnumC37215c2 enumC37215c2 = EnumC37215c2.f143012d;
            EnumC37291y1 enumC37291y1 = EnumC37291y1.f143205d;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            interfaceC77835d.publish(new C37293z0("checkout", new ValidationSignalPayload(null, enumC37215c2, enumC37291y1, null, string, 9, null)));
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m245474l(Modifier modifier, String str, xx1 xx1Var, boolean z14, boolean z15, C78142j c78142j, CheckoutDetailsBookButtonQuery.CheckoutBookButton checkoutBookButton, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m245472j(modifier, str, xx1Var, z14, z15, c78142j, checkoutBookButton, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m245475m(@NotNull final CheckoutBookButtonData checkoutBookButtonData, final boolean z14, @NotNull final Modifier modifier, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        String url;
        String string;
        Intrinsics.checkNotNullParameter(checkoutBookButtonData, "checkoutBookButtonData");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(27735098);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(checkoutBookButtonData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(27735098, i16, -1, "com.eg.shareduicomponents.checkout.platformModules.bookButton.CheckoutExternalBookButton (BookButton.kt:183)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            EGDSTeamExternalButtonAttributes eGDSTeamExternalButtonAttributes = new EGDSTeamExternalButtonAttributes(z14, new AbstractC62205g.FillMaxHeight(0.0f, 1, null), Integer.valueOf(EnumC85127e.f350476g.getDimens().getHeight()), null, EnumC85124b.f350448l, new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247586d, false, false, null, null, C76975c.m241308e(375115228, true, new b(modifier, checkoutBookButtonData, context, z14, onClick), interfaceC3048aMo12172C, 54), 1672, null);
            UrlButtonParams urlButtonParams = checkoutBookButtonData.getUrlButtonParams();
            if (urlButtonParams == null || (url = urlButtonParams.getUrl()) == null) {
                url = "";
            }
            UrlButtonParams urlButtonParams2 = checkoutBookButtonData.getUrlButtonParams();
            if (urlButtonParams2 == null || (string = urlButtonParams2.getAltText()) == null) {
                string = context.getString(C9031R.string.book_button_fallback_button_label);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            C71935a.m224517b(eGDSTeamExternalButtonAttributes, new EGDSTeamExternalButtonUrlData(url, string), onClick, Modifier.INSTANCE.then(modifier), null, 0, interfaceC3048aMo12172C, (i16 >> 3) & 896, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vo1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78140h.m245476n(checkoutBookButtonData, z14, modifier, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m245476n(CheckoutBookButtonData checkoutBookButtonData, boolean z14, Modifier modifier, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m245475m(checkoutBookButtonData, z14, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m245478p(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, final Function1<? super String, Unit> function1) {
        Function1 function12 = new Function1() { // from class: vo1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C78140h.m245479q(function1, (C37262p) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37262p.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
    }

    /* renamed from: q */
    public static final Unit m245479q(Function1 function1, C37262p signal) {
        CheckoutPlatformUpdateData payload;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if ((Intrinsics.m123810e(signal.getModuleName(), "payment") || Intrinsics.m123810e(signal.getModuleName(), "payment_collapsible")) && (payload = signal.getPayload()) != null && payload.getUpdateBookButton()) {
            function1.invoke(signal.getPayload().getPayload());
        }
        return Unit.f159932a;
    }
}
