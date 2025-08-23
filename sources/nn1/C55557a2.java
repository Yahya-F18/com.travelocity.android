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

/* compiled from: QueryComponents_LoyaltyModule.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÅ\u0001\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u0011H\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lmd0/u40;", "context", "", "checkoutSessionId", "Lma/w0;", "loyaltyDomainId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "withSaveYourWay", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "onRedirectLinkAction", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn1.a2 */
/* loaded from: classes18.dex */
public final class C55557a2 {

    /* compiled from: QueryComponents_LoyaltyModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.loyalty.QueryComponents_LoyaltyModuleKt$LoyaltyModule$1$1", m123675f = "QueryComponents_LoyaltyModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: nn1.a2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f219978d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<LoyaltyEarnCalculationDetailsQuery.Data> f219979e;

        /* renamed from: f */
        public final /* synthetic */ LoyaltyEarnCalculationDetailsQuery f219980f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f219981g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f219982h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f219983i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<LoyaltyEarnCalculationDetailsQuery.Data> interfaceC0087n, LoyaltyEarnCalculationDetailsQuery loyaltyEarnCalculationDetailsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f219979e = interfaceC0087n;
            this.f219980f = loyaltyEarnCalculationDetailsQuery;
            this.f219981g = enumC81214a;
            this.f219982h = enumC76865f;
            this.f219983i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f219979e, this.f219980f, this.f219981g, this.f219982h, this.f219983i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f219978d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f219979e.mo242w(this.f219980f, this.f219981g, this.f219982h, false, this.f219983i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_LoyaltyModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.a2$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LoyaltyEarnCalculationDetailsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f219984d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data> f219985e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f219986f;

        /* renamed from: g */
        public final /* synthetic */ String f219987g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<xx1> f219988h;

        /* renamed from: i */
        public final /* synthetic */ c f219989i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ContextInput contextInput, AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data> abstractC76863d, Function1<? super String, Unit> function1, String str, AbstractC46506w0<? extends xx1> abstractC46506w0, c cVar) {
            this.f219984d = contextInput;
            this.f219985e = abstractC76863d;
            this.f219986f = function1;
            this.f219987g = str;
            this.f219988h = abstractC46506w0;
            this.f219989i = cVar;
        }

        /* renamed from: a */
        public final void m173315a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<LoyaltyEarnCalculationDetailsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-556158251, i15, -1, "com.eg.shareduicomponents.checkout.loyalty.LoyaltyModule.<anonymous> (QueryComponents_LoyaltyModule.kt:108)");
            }
            C55580h1.m173348o(modifier, this.f219984d, this.f219985e, this.f219986f, this.f219987g, this.f219988h, this.f219989i, interfaceC3048a, (AbstractC76863d.f311893d << 6) | (i15 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LoyaltyEarnCalculationDetailsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m173315a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_LoyaltyModule.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"nn1/a2$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn1.a2$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<LoyaltyEarnCalculationDetailsQuery.Data> f219990a;

        /* renamed from: b */
        public final /* synthetic */ LoyaltyEarnCalculationDetailsQuery f219991b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f219992c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f219993d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f219994e;

        public c(InterfaceC0087n<LoyaltyEarnCalculationDetailsQuery.Data> interfaceC0087n, LoyaltyEarnCalculationDetailsQuery loyaltyEarnCalculationDetailsQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f219990a = interfaceC0087n;
            this.f219991b = loyaltyEarnCalculationDetailsQuery;
            this.f219992c = enumC81214a;
            this.f219993d = viewMetadata;
            this.f219994e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f219990a.mo242w(this.f219991b, this.f219992c, fetchStrategy, true, this.f219993d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f219990a.mo242w(this.f219991b, this.f219992c, this.f219994e, true, this.f219993d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m173313b(md0.ContextInput r33, @org.jetbrains.annotations.NotNull final java.lang.String r34, ma.AbstractC46506w0<java.lang.String> r35, ma.AbstractC46506w0<? extends md0.xx1> r36, ma.AbstractC46506w0<java.lang.Boolean> r37, wz2.EnumC81214a r38, uz2.EnumC76865f r39, vz2.AbstractC78634e r40, boolean r41, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r42, java.lang.String r43, java.lang.String r44, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 1271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nn1.C55557a2.m173313b(md0.u40, java.lang.String, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m173314c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str2, String str3, Modifier modifier, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m173313b(contextInput, str, abstractC46506w0, abstractC46506w02, abstractC46506w03, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str2, str3, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
