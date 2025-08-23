package bp1;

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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.xx1;
import si.PriceDetailsQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PriceDetailsContainer.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aË\u0001\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "", "entityToken", "cartId", "orderId", "sessionId", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "isPriceDetailsOptimisationEnabled", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd0/xx1;ZLandroidx/compose/runtime/a;III)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bp1.v */
/* loaded from: classes18.dex */
public final class C6831v {

    /* compiled from: QueryComponents_PriceDetailsContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.priceDetails.QueryComponents_PriceDetailsContainerKt$PriceDetailsContainer$1$1", m123675f = "QueryComponents_PriceDetailsContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bp1.v$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f35691d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PriceDetailsQuery.Data> f35692e;

        /* renamed from: f */
        public final /* synthetic */ PriceDetailsQuery f35693f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f35694g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f35695h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f35696i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PriceDetailsQuery.Data> interfaceC0087n, PriceDetailsQuery priceDetailsQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35692e = interfaceC0087n;
            this.f35693f = priceDetailsQuery;
            this.f35694g = enumC81214a;
            this.f35695h = enumC76865f;
            this.f35696i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f35692e, this.f35693f, this.f35694g, this.f35695h, this.f35696i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f35691d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f35692e.mo242w(this.f35693f, this.f35694g, this.f35695h, false, this.f35696i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PriceDetailsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bp1.v$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PriceDetailsQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PriceDetailsQuery.Data> f35697d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<String> f35698e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f35699f;

        /* renamed from: g */
        public final /* synthetic */ c f35700g;

        /* renamed from: h */
        public final /* synthetic */ boolean f35701h;

        public b(AbstractC76863d<PriceDetailsQuery.Data> abstractC76863d, AbstractC46506w0<String> abstractC46506w0, xx1 xx1Var, c cVar, boolean z14) {
            this.f35697d = abstractC76863d;
            this.f35698e = abstractC46506w0;
            this.f35699f = xx1Var;
            this.f35700g = cVar;
            this.f35701h = z14;
        }

        /* renamed from: a */
        public final void m29449a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PriceDetailsQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(modifier, "modifier");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
            }
            if ((i14 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(489089491, i14, -1, "com.eg.shareduicomponents.checkout.priceDetails.PriceDetailsContainer.<anonymous> (QueryComponents_PriceDetailsContainer.kt:108)");
            }
            C6822m.m29399k(this.f35697d, modifier, this.f35698e, this.f35699f, this.f35700g, this.f35701h, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PriceDetailsQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m29449a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PriceDetailsContainer.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"bp1/v$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bp1.v$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<PriceDetailsQuery.Data> f35702a;

        /* renamed from: b */
        public final /* synthetic */ PriceDetailsQuery f35703b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f35704c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f35705d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f35706e;

        public c(InterfaceC0087n<PriceDetailsQuery.Data> interfaceC0087n, PriceDetailsQuery priceDetailsQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f35702a = interfaceC0087n;
            this.f35703b = priceDetailsQuery;
            this.f35704c = enumC81214a;
            this.f35705d = viewMetadata;
            this.f35706e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f35702a.mo242w(this.f35703b, this.f35704c, fetchStrategy, true, this.f35705d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f35702a.mo242w(this.f35703b, this.f35704c, this.f35706e, true, this.f35705d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29447b(md0.ContextInput r35, ma.AbstractC46506w0<java.lang.String> r36, ma.AbstractC46506w0<java.lang.String> r37, ma.AbstractC46506w0<java.lang.String> r38, ma.AbstractC46506w0<java.lang.String> r39, wz2.EnumC81214a r40, uz2.EnumC76865f r41, vz2.AbstractC78634e r42, boolean r43, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, java.lang.String r45, java.lang.String r46, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r47, @org.jetbrains.annotations.NotNull final md0.xx1 r48, final boolean r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bp1.C6831v.m29447b(md0.u40, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, md0.xx1, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m29448c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, xx1 xx1Var, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m29447b(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, xx1Var, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
