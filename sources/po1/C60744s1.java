package po1;

import android.content.res.Resources;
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
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.C9031R;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm1.C37206a1;
import jm1.EnumC37215c2;
import jm1.EnumC37291y1;
import jm1.ValidationError;
import jm1.ValidationSignalPayload;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mo1.AbstractC52655i;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p513pi.PaymentOptionsLogoList;
import p607t1.C71330i;
import rz2.C66903q;
import vj0.InterfaceC77835d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PaymentCollapsibleModuleFullSheet.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0087\u0001\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0097\u0001\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0014\u001a\u00020\n2\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aW\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aS\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lmo1/i;", "paymentFormFields", "Lkotlin/Function0;", "", "onCancelButtonClick", "onSaveButtonClick", "onChangeFopClick", "", "shouldShowChangeFopButton", "Lpi/q4;", "logoList", "isDynamicErrorUpdateEnabled", "", "filterFOPList", "getBookingIdentifier", "j", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLpi/q4;ZLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "isFullSheetView", "q", "(Landroidx/compose/ui/Modifier;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLpi/q4;ZLjava/util/List;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "sections", "n", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lxv3/o0;", "scope", "Lvj0/d;", "signalProvider", Defaults.ABLY_VERSION_PARAM, "(Lxv3/o0;Ljava/util/List;Lkotlin/jvm/functions/Function0;ZLvj0/d;Lkotlin/jvm/functions/Function0;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: po1.s1 */
/* loaded from: classes18.dex */
public final class C60744s1 {

    /* compiled from: PaymentCollapsibleModuleFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: po1.s1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC52655i> f241574d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f241575e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f241576f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f241577g;

        /* renamed from: h */
        public final /* synthetic */ boolean f241578h;

        /* renamed from: i */
        public final /* synthetic */ PaymentOptionsLogoList f241579i;

        /* renamed from: j */
        public final /* synthetic */ boolean f241580j;

        /* renamed from: k */
        public final /* synthetic */ List<String> f241581k;

        /* renamed from: l */
        public final /* synthetic */ Function0<String> f241582l;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends AbstractC52655i> list, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, boolean z14, PaymentOptionsLogoList paymentOptionsLogoList, boolean z15, List<String> list2, Function0<String> function04) {
            this.f241574d = list;
            this.f241575e = function0;
            this.f241576f = function02;
            this.f241577g = function03;
            this.f241578h = z14;
            this.f241579i = paymentOptionsLogoList;
            this.f241580j = z15;
            this.f241581k = list2;
            this.f241582l = function04;
        }

        /* renamed from: a */
        public final void m189633a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-168466859, i14, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleModuleFullSheet.<anonymous> (PaymentCollapsibleModuleFullSheet.kt:57)");
            }
            C60744s1.m189627q(Modifier.INSTANCE, this.f241574d, true, this.f241575e, this.f241576f, this.f241577g, this.f241578h, this.f241579i, this.f241580j, this.f241581k, this.f241582l, interfaceC3048a, 390, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m189633a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PaymentCollapsibleModuleFullSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleModuleFullSheetKt$handleValidations$2", m123675f = "PaymentCollapsibleModuleFullSheet.kt", m123676l = {228}, m123677m = "invokeSuspend")
    /* renamed from: po1.s1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f241583d;

        /* renamed from: e */
        public final /* synthetic */ List<ValidationError> f241584e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<ValidationError> list, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f241584e = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f241584e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function1<Continuation<? super Unit>, Object> function1M111362a;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f241583d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ValidationError validationError = (ValidationError) CollectionsKt.firstOrNull(this.f241584e);
                if (validationError != null && (function1M111362a = validationError.m111362a()) != null) {
                    this.f241583d = 1;
                    if (function1M111362a.invoke(this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012a  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189620j(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final java.util.List<? extends mo1.AbstractC52655i> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, boolean r33, final p513pi.PaymentOptionsLogoList r34, final boolean r35, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: po1.C60744s1.m189620j(androidx.compose.ui.Modifier, java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, pi.q4, boolean, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m189621k(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m189622l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m189623m(Modifier modifier, List list, Function0 function0, Function0 function02, Function0 function03, boolean z14, PaymentOptionsLogoList paymentOptionsLogoList, boolean z15, List list2, Function0 function04, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m189620j(modifier, list, function0, function02, function03, z14, paymentOptionsLogoList, z15, list2, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Object, kotlin.jvm.internal.DefaultConstructorMarker, xb3.c] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* renamed from: n */
    public static final void m189624n(final Modifier modifier, final List<? extends AbstractC52655i> list, final Function0<Unit> function0, final Function0<Unit> function02, final boolean z14, final Function0<String> function03, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final Function0<Unit> function04;
        boolean z15;
        ?? r15;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1480342565);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function04 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 2048 : 1024;
        } else {
            function04 = function02;
        }
        if ((i14 & 24576) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z15 = z14;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 131072 : 65536;
        }
        int i17 = i15;
        if ((74899 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1480342565, i17, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.collapsible.PaymentCollapsibleSheetBottomButtons (PaymentCollapsibleModuleFullSheet.kt:154)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion4, c18518c.m48152F5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(c2044s.mo7548c(C2043r1.m7573h(companion4, 0.0f, 1, null), companion2.m12804g()), "PaymentCollapsibleCtaSaveButton");
            String strM223057b = C71330i.m223057b(C9031R.string.payment_collapsible_fullsheet_save_button_text, interfaceC3048aMo12172C, 0);
            EnumC82438h enumC82438h = EnumC82438h.f340254h;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(enumC82438h), null, strM223057b, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(1881430828);
            boolean zMo12203Q = ((i17 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(list) | ((57344 & i17) == 16384) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | ((458752 & i17) == 131072);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                final boolean z16 = z15;
                r15 = 0;
                i16 = 0;
                Function0 function05 = new Function0() { // from class: po1.n1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C60744s1.m189625o(coroutineScope, list, function04, z16, interfaceC77835d, function03);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function05);
                objMo12199O2 = function05;
            } else {
                r15 = 0;
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            int i19 = i16;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a, null, interfaceC3048a2, 0, 8);
            C2049t1.m7612a(C2043r1.m7574i(companion4, c18518c.m48128C5(interfaceC3048a2, i18)), interfaceC3048a2, i19);
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Tertiary(enumC82438h, r15, 2, r15), null, C71330i.m223057b(C9031R.string.payment_collapsible_fullsheet_cancel_button_text, interfaceC3048a2, i19), false, false, false, null, 122, null), function0, C3519q2.m15206a(c2044s.mo7548c(C2043r1.m7573h(companion4, 0.0f, 1, r15), companion2.m12804g()), "PaymentCollapsibleCtaCancelButton"), null, interfaceC3048a2, (i17 >> 3) & 112, 8);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: po1.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C60744s1.m189626p(modifier, list, function0, function02, z14, function03, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m189625o(InterfaceC84103o0 interfaceC84103o0, List list, Function0 function0, boolean z14, InterfaceC77835d interfaceC77835d, Function0 function02) {
        m189632v(interfaceC84103o0, list, function0, z14, interfaceC77835d, function02);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m189626p(Modifier modifier, List list, Function0 function0, Function0 function02, boolean z14, Function0 function03, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m189624n(modifier, list, function0, function02, z14, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c5 A[LOOP:0: B:189:0x03be->B:191:0x03c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m189627q(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r35, @org.jetbrains.annotations.NotNull final java.util.List<? extends mo1.AbstractC52655i> r36, final boolean r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, kotlin.jvm.functions.Function0<kotlin.Unit> r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, boolean r41, p513pi.PaymentOptionsLogoList r42, final boolean r43, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r44, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<java.lang.String> r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: po1.C60744s1.m189627q(androidx.compose.ui.Modifier, java.util.List, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, pi.q4, boolean, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m189628r() {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m189629s(Modifier modifier, List list, boolean z14, Function0 function0, Function0 function02, Function0 function03, boolean z15, PaymentOptionsLogoList paymentOptionsLogoList, boolean z16, List list2, Function0 function04, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m189627q(modifier, list, z14, function0, function02, function03, z15, paymentOptionsLogoList, z16, list2, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m189630t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m189631u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m189632v(InterfaceC84103o0 interfaceC84103o0, List<? extends AbstractC52655i> list, Function0<Unit> function0, boolean z14, InterfaceC77835d interfaceC77835d, Function0<String> function02) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Iterator<T> it4 = ((AbstractC52655i) it.next()).mo165394k().iterator();
                while (it4.hasNext()) {
                    arrayList.add((ValidationError) it4.next());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            C84086k.m264625d(interfaceC84103o0, null, null, new b(arrayList, null), 3, null);
        } else if (!z14) {
            function0.invoke();
        } else {
            interfaceC77835d.publish(new C37206a1("payment_collapsible", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, 0, function02.invoke(), 1, null)));
            function0.invoke();
        }
    }
}
