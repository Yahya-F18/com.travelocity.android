package dl1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.foundation.ScrollState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import hm1.AbstractC32390b;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.BookingServicingChangeCriteriaInput;
import md0.ContextInput;
import p061cj.BookingServicingChangePresentationQuery;
import re.BookingServicingChangePresentation;
import re.BookingServicingClientActionFragment;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_BookingChangeQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÙ\u0001\u0010\"\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u001a\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010!\u001a\u00020\nH\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/dp;", "input", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Lhm1/b;", "handler", "Lkotlin/Function2;", "Lre/g3;", "onAction", "Landroidx/compose/ui/Modifier;", "modifier", "allowTelemetry", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlin/Function0;", "onHeadsUpDismissAction", "Lre/l2;", "onQuerySuccess", "isE2EUIFeatureEnabled", "b", "(Lmd0/u40;Lmd0/dp;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lhm1/b;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;III)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dl1.r0 */
/* loaded from: classes18.dex */
public final class C22295r0 {

    /* compiled from: QueryComponents_BookingChangeQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.bookingchange.QueryComponents_BookingChangeQueryKt$BookingChangeQuery$1$1", m123675f = "QueryComponents_BookingChangeQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dl1.r0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f77007d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<BookingServicingChangePresentationQuery.Data> f77008e;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingChangePresentationQuery f77009f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f77010g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f77011h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f77012i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<BookingServicingChangePresentationQuery.Data> interfaceC0087n, BookingServicingChangePresentationQuery bookingServicingChangePresentationQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f77008e = interfaceC0087n;
            this.f77009f = bookingServicingChangePresentationQuery;
            this.f77010g = enumC81214a;
            this.f77011h = enumC76865f;
            this.f77012i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f77008e, this.f77009f, this.f77010g, this.f77011h, this.f77012i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f77007d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f77008e.mo242w(this.f77009f, this.f77010g, this.f77011h, false, this.f77012i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_BookingChangeQuery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl1.r0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BookingServicingChangePresentationQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BookingServicingChangePresentationQuery.Data>> f77013d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC32390b f77014e;

        /* renamed from: f */
        public final /* synthetic */ Function2<BookingServicingClientActionFragment, BookingServicingChangeCriteriaInput, Unit> f77015f;

        /* renamed from: g */
        public final /* synthetic */ boolean f77016g;

        /* renamed from: h */
        public final /* synthetic */ ScrollState f77017h;

        /* renamed from: i */
        public final /* synthetic */ c f77018i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f77019j;

        /* renamed from: k */
        public final /* synthetic */ Function1<BookingServicingChangePresentation, Unit> f77020k;

        /* renamed from: l */
        public final /* synthetic */ boolean f77021l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<BookingServicingChangePresentationQuery.Data>> interfaceC53426d3, AbstractC32390b abstractC32390b, Function2<? super BookingServicingClientActionFragment, ? super BookingServicingChangeCriteriaInput, Unit> function2, boolean z14, ScrollState scrollState, c cVar, Function0<Unit> function0, Function1<? super BookingServicingChangePresentation, Unit> function1, boolean z15) {
            this.f77013d = interfaceC53426d3;
            this.f77014e = abstractC32390b;
            this.f77015f = function2;
            this.f77016g = z14;
            this.f77017h = scrollState;
            this.f77018i = cVar;
            this.f77019j = function0;
            this.f77020k = function1;
            this.f77021l = z15;
        }

        /* renamed from: a */
        public final void m65173a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<BookingServicingChangePresentationQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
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
                C3049b.m12472S(-525168630, i15, -1, "com.eg.shareduicomponents.bookingservicing.bookingchange.BookingChangeQuery.<anonymous> (QueryComponents_BookingChangeQuery.kt:114)");
            }
            C22289o0.m65162e(this.f77013d, this.f77014e, this.f77015f, modifier, this.f77016g, this.f77017h, this.f77018i, this.f77019j, this.f77020k, this.f77021l, interfaceC3048a, (i15 << 9) & 7168, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BookingServicingChangePresentationQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m65173a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_BookingChangeQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"dl1/r0$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dl1.r0$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<BookingServicingChangePresentationQuery.Data> f77022a;

        /* renamed from: b */
        public final /* synthetic */ BookingServicingChangePresentationQuery f77023b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f77024c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f77025d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f77026e;

        public c(InterfaceC0087n<BookingServicingChangePresentationQuery.Data> interfaceC0087n, BookingServicingChangePresentationQuery bookingServicingChangePresentationQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f77022a = interfaceC0087n;
            this.f77023b = bookingServicingChangePresentationQuery;
            this.f77024c = enumC81214a;
            this.f77025d = viewMetadata;
            this.f77026e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f77022a.mo242w(this.f77023b, this.f77024c, fetchStrategy, true, this.f77025d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f77022a.mo242w(this.f77023b, this.f77024c, this.f77026e, true, this.f77025d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:284:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0144  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m65171b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final md0.BookingServicingChangeCriteriaInput r35, wz2.EnumC81214a r36, uz2.EnumC76865f r37, vz2.AbstractC78634e r38, boolean r39, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r40, java.lang.String r41, java.lang.String r42, @org.jetbrains.annotations.NotNull final hm1.AbstractC32390b r43, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super re.BookingServicingClientActionFragment, ? super md0.BookingServicingChangeCriteriaInput, kotlin.Unit> r44, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r45, final boolean r46, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.ScrollState r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingChangePresentation, kotlin.Unit> r49, final boolean r50, androidx.compose.runtime.InterfaceC3048a r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl1.C22295r0.m65171b(md0.u40, md0.dp, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, hm1.b, kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, boolean, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m65172c(ContextInput contextInput, BookingServicingChangeCriteriaInput bookingServicingChangeCriteriaInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, AbstractC32390b abstractC32390b, Function2 function2, Modifier modifier, boolean z15, ScrollState scrollState, Function0 function0, Function1 function1, boolean z16, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m65171b(contextInput, bookingServicingChangeCriteriaInput, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, abstractC32390b, function2, modifier, z15, scrollState, function0, function1, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
