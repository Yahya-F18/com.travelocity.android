package nn1;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.cars.utils.CarConstants;
import du3.C23268a;
import iz2.InterfaceC35841c;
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
import p539qh.LoyaltyEarnCalculationDetailsQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_LoyaltySaveYourWayModule.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÍ\u0001\u0010\u001c\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lmd0/u40;", "context", "", "checkoutSessionId", "Lma/w0;", "loyaltyDomainId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "withSaveYourWay", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "onShowToast", "Lnn1/w1;", "loyaltySYWViewModel", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lnn1/w1;Landroidx/compose/runtime/a;III)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn1.c2 */
/* loaded from: classes18.dex */
public final class C55565c2 {

    /* compiled from: QueryComponents_LoyaltySaveYourWayModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.QueryComponents_LoyaltySaveYourWayModuleKt$LoyaltySaveYourWayModule$1$1", m123675f = "QueryComponents_LoyaltySaveYourWayModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn1.c2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220035d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<LoyaltyEarnCalculationDetailsQuery.Data> f220036e;

        /* renamed from: f */
        public final /* synthetic */ LoyaltyEarnCalculationDetailsQuery f220037f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f220038g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f220039h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f220040i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<LoyaltyEarnCalculationDetailsQuery.Data> interfaceC0087n, LoyaltyEarnCalculationDetailsQuery loyaltyEarnCalculationDetailsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f220036e = interfaceC0087n;
            this.f220037f = loyaltyEarnCalculationDetailsQuery;
            this.f220038g = enumC81214a;
            this.f220039h = enumC76865f;
            this.f220040i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f220036e, this.f220037f, this.f220038g, this.f220039h, this.f220040i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f220035d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f220036e.mo242w(this.f220037f, this.f220038g, this.f220039h, false, this.f220040i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_LoyaltySaveYourWayModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.c2$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LoyaltyEarnCalculationDetailsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f220041d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data> f220042e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f220043f;

        /* renamed from: g */
        public final /* synthetic */ String f220044g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<xx1> f220045h;

        /* renamed from: i */
        public final /* synthetic */ C55625w1 f220046i;

        /* renamed from: j */
        public final /* synthetic */ c f220047j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ContextInput contextInput, AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data> abstractC76863d, Function1<? super String, Unit> function1, String str, AbstractC46506w0<? extends xx1> abstractC46506w0, C55625w1 c55625w1, c cVar) {
            this.f220041d = contextInput;
            this.f220042e = abstractC76863d;
            this.f220043f = function1;
            this.f220044g = str;
            this.f220045h = abstractC46506w0;
            this.f220046i = c55625w1;
            this.f220047j = cVar;
        }

        /* renamed from: a */
        public final void m173325a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(modifier) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(945929690, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltySaveYourWayModule.<anonymous> (QueryComponents_LoyaltySaveYourWayModule.kt:109)");
            }
            C55610r1.m173477g(modifier, this.f220041d, this.f220042e, this.f220043f, this.f220044g, this.f220045h, this.f220046i, this.f220047j, interfaceC3048a, (AbstractC76863d.f311893d << 6) | (i15 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LoyaltyEarnCalculationDetailsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m173325a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_LoyaltySaveYourWayModule.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"nn1/c2$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.c2$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<LoyaltyEarnCalculationDetailsQuery.Data> f220048a;

        /* renamed from: b */
        public final /* synthetic */ LoyaltyEarnCalculationDetailsQuery f220049b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f220050c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f220051d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f220052e;

        public c(InterfaceC0087n<LoyaltyEarnCalculationDetailsQuery.Data> interfaceC0087n, LoyaltyEarnCalculationDetailsQuery loyaltyEarnCalculationDetailsQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f220048a = interfaceC0087n;
            this.f220049b = loyaltyEarnCalculationDetailsQuery;
            this.f220050c = enumC81214a;
            this.f220051d = viewMetadata;
            this.f220052e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f220048a.mo242w(this.f220049b, this.f220050c, fetchStrategy, true, this.f220051d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f220048a.mo242w(this.f220049b, this.f220050c, this.f220052e, true, this.f220051d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173323b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final java.lang.String r35, ma.AbstractC46506w0<java.lang.String> r36, ma.AbstractC46506w0<? extends md0.xx1> r37, ma.AbstractC46506w0<java.lang.Boolean> r38, wz2.EnumC81214a r39, uz2.EnumC76865f r40, vz2.AbstractC78634e r41, boolean r42, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, java.lang.String r44, java.lang.String r45, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final nn1.C55625w1 r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51, final int r52) {
        /*
            Method dump skipped, instructions count: 1306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn1.C55565c2.m173323b(md0.u40, java.lang.String, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, nn1.w1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m173324c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str2, String str3, Modifier modifier, Function1 function1, C55625w1 c55625w1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m173323b(contextInput, str, abstractC46506w0, abstractC46506w02, abstractC46506w03, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str2, str3, modifier, function1, c55625w1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
