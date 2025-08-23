package qo1;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import iz2.InterfaceC35841c;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.xx1;
import ni.PaymentModuleQuery;
import so1.C69503m;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PaymentSavedCardContainer.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\u001aÿ\u0001\u0010\"\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lma/w0;", "", "sessionId", "Lmd0/u40;", "context", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "checkoutSessionId", "sessionToken", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "dropDownSelectionLoadedState", "Lso1/m;", "paymentViewModel", "domainUrl", "isProductionEnvironment", "", "filterFopList", "toggleBookingLoaderState", "toggleCentreLoadingSpinner", "b", "(Lma/w0;Lmd0/u40;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Lkotlin/jvm/functions/Function1;Lso1/m;Ljava/lang/String;ZLjava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qo1.b1 */
/* loaded from: classes18.dex */
public final class C62726b1 {

    /* compiled from: QueryComponents_PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.QueryComponents_PaymentSavedCardContainerKt$PaymentSavedCardContainer$1$1", m123675f = "QueryComponents_PaymentSavedCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo1.b1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250120d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PaymentModuleQuery.Data> f250121e;

        /* renamed from: f */
        public final /* synthetic */ PaymentModuleQuery f250122f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f250123g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f250124h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f250125i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PaymentModuleQuery.Data> interfaceC0087n, PaymentModuleQuery paymentModuleQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f250121e = interfaceC0087n;
            this.f250122f = paymentModuleQuery;
            this.f250123g = enumC81214a;
            this.f250124h = enumC76865f;
            this.f250125i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f250121e, this.f250122f, this.f250123g, this.f250124h, this.f250125i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250120d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f250121e.mo242w(this.f250122f, this.f250123g, this.f250124h, false, this.f250125i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PaymentSavedCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo1.b1$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PaymentModuleQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PaymentModuleQuery.Data> f250126d;

        /* renamed from: e */
        public final /* synthetic */ String f250127e;

        /* renamed from: f */
        public final /* synthetic */ String f250128f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f250129g;

        /* renamed from: h */
        public final /* synthetic */ c f250130h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f250131i;

        /* renamed from: j */
        public final /* synthetic */ C69503m f250132j;

        /* renamed from: k */
        public final /* synthetic */ String f250133k;

        /* renamed from: l */
        public final /* synthetic */ boolean f250134l;

        /* renamed from: m */
        public final /* synthetic */ List<String> f250135m;

        /* renamed from: n */
        public final /* synthetic */ Function1<Boolean, Unit> f250136n;

        /* renamed from: o */
        public final /* synthetic */ Function1<Boolean, Unit> f250137o;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<PaymentModuleQuery.Data> abstractC76863d, String str, String str2, xx1 xx1Var, c cVar, Function1<? super Boolean, Unit> function1, C69503m c69503m, String str3, boolean z14, List<String> list, Function1<? super Boolean, Unit> function12, Function1<? super Boolean, Unit> function13) {
            this.f250126d = abstractC76863d;
            this.f250127e = str;
            this.f250128f = str2;
            this.f250129g = xx1Var;
            this.f250130h = cVar;
            this.f250131i = function1;
            this.f250132j = c69503m;
            this.f250133k = str3;
            this.f250134l = z14;
            this.f250135m = list;
            this.f250136n = function12;
            this.f250137o = function13;
        }

        /* renamed from: a */
        public final void m195420a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PaymentModuleQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(modifier) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1282848947, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.variant.standard.PaymentSavedCardContainer.<anonymous> (QueryComponents_PaymentSavedCardContainer.kt:116)");
            }
            C62744k0.m195447O(modifier, this.f250126d, this.f250127e, this.f250128f, this.f250129g, this.f250130h, this.f250131i, this.f250132j, this.f250133k, this.f250134l, this.f250135m, this.f250136n, this.f250137o, interfaceC3048a, (AbstractC76863d.f311893d << 3) | (i15 & 14), 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PaymentModuleQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m195420a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PaymentSavedCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"qo1/b1$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo1.b1$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<PaymentModuleQuery.Data> f250138a;

        /* renamed from: b */
        public final /* synthetic */ PaymentModuleQuery f250139b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f250140c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f250141d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f250142e;

        public c(InterfaceC0087n<PaymentModuleQuery.Data> interfaceC0087n, PaymentModuleQuery paymentModuleQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f250138a = interfaceC0087n;
            this.f250139b = paymentModuleQuery;
            this.f250140c = enumC81214a;
            this.f250141d = viewMetadata;
            this.f250142e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f250138a.mo242w(this.f250139b, this.f250140c, fetchStrategy, true, this.f250141d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f250138a.mo242w(this.f250139b, this.f250140c, this.f250142e, true, this.f250141d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0162  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195418b(ma.AbstractC46506w0<java.lang.String> r36, md0.ContextInput r37, wz2.EnumC81214a r38, uz2.EnumC76865f r39, vz2.AbstractC78634e r40, boolean r41, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, java.lang.String r43, java.lang.String r44, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r45, @org.jetbrains.annotations.NotNull final java.lang.String r46, @org.jetbrains.annotations.NotNull final java.lang.String r47, @org.jetbrains.annotations.NotNull final md0.xx1 r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r49, @org.jetbrains.annotations.NotNull final so1.C69503m r50, @org.jetbrains.annotations.NotNull final java.lang.String r51, final boolean r52, @org.jetbrains.annotations.NotNull final java.util.List<java.lang.String> r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo1.C62726b1.m195418b(ma.w0, md0.u40, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, md0.xx1, kotlin.jvm.functions.Function1, so1.m, java.lang.String, boolean, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m195419c(AbstractC46506w0 abstractC46506w0, ContextInput contextInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, String str3, String str4, xx1 xx1Var, Function1 function1, C69503m c69503m, String str5, boolean z15, List list, Function1 function12, Function1 function13, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m195418b(abstractC46506w0, contextInput, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, str3, str4, xx1Var, function1, c69503m, str5, z15, list, function12, function13, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
