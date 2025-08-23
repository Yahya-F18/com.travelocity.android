package rl1;

import a03.InterfaceC0087n;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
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
import md0.BookingServicingHeadsUpCriteriaInput;
import md0.BookingServicingStrategyInput;
import md0.ContextInput;
import p061cj.BookingServicingHeadsUpQuery;
import re.BookingServicingClientActionFragment;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_BookingServicingHeadsUpQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u00ad\u0001\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000e2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/jr;", "criteriaInput", "Lmd0/nt;", "strategy", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lre/g3;", "onAction", "Lcj/n$d;", "onQuerySuccess", "b", "(Lmd0/u40;Lmd0/jr;Lmd0/nt;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "booking-servicing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rl1.q */
/* loaded from: classes18.dex */
public final class C65690q {

    /* compiled from: QueryComponents_BookingServicingHeadsUpQuery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.bookingservicing.common.view.headsup.QueryComponents_BookingServicingHeadsUpQueryKt$BookingServicingHeadsUpQuery$1$1", m123675f = "QueryComponents_BookingServicingHeadsUpQuery.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: rl1.q$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f263611d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<BookingServicingHeadsUpQuery.Data> f263612e;

        /* renamed from: f */
        public final /* synthetic */ BookingServicingHeadsUpQuery f263613f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f263614g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f263615h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f263616i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<BookingServicingHeadsUpQuery.Data> interfaceC0087n, BookingServicingHeadsUpQuery bookingServicingHeadsUpQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f263612e = interfaceC0087n;
            this.f263613f = bookingServicingHeadsUpQuery;
            this.f263614g = enumC81214a;
            this.f263615h = enumC76865f;
            this.f263616i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f263612e, this.f263613f, this.f263614g, this.f263615h, this.f263616i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f263611d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f263612e.mo242w(this.f263613f, this.f263614g, this.f263615h, false, this.f263616i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_BookingServicingHeadsUpQuery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl1.q$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BookingServicingHeadsUpQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BookingServicingHeadsUpQuery.Data>> f263617d;

        /* renamed from: e */
        public final /* synthetic */ c f263618e;

        /* renamed from: f */
        public final /* synthetic */ Function1<BookingServicingClientActionFragment, Unit> f263619f;

        /* renamed from: g */
        public final /* synthetic */ Function1<BookingServicingHeadsUpQuery.Presentation, Unit> f263620g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<BookingServicingHeadsUpQuery.Data>> interfaceC53426d3, c cVar, Function1<? super BookingServicingClientActionFragment, Unit> function1, Function1<? super BookingServicingHeadsUpQuery.Presentation, Unit> function12) {
            this.f263617d = interfaceC53426d3;
            this.f263618e = cVar;
            this.f263619f = function1;
            this.f263620g = function12;
        }

        /* renamed from: a */
        public final void m205878a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<BookingServicingHeadsUpQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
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
                C3049b.m12472S(-747995570, i14, -1, "com.eg.shareduicomponents.bookingservicing.common.view.headsup.BookingServicingHeadsUpQuery.<anonymous> (QueryComponents_BookingServicingHeadsUpQuery.kt:108)");
            }
            C65681h.m205856e(this.f263617d, modifier, this.f263618e, this.f263619f, this.f263620g, interfaceC3048a, (i14 << 3) & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BookingServicingHeadsUpQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m205878a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_BookingServicingHeadsUpQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"rl1/q$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rl1.q$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<BookingServicingHeadsUpQuery.Data> f263621a;

        /* renamed from: b */
        public final /* synthetic */ BookingServicingHeadsUpQuery f263622b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f263623c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f263624d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f263625e;

        public c(InterfaceC0087n<BookingServicingHeadsUpQuery.Data> interfaceC0087n, BookingServicingHeadsUpQuery bookingServicingHeadsUpQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f263621a = interfaceC0087n;
            this.f263622b = bookingServicingHeadsUpQuery;
            this.f263623c = enumC81214a;
            this.f263624d = viewMetadata;
            this.f263625e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f263621a.mo242w(this.f263622b, this.f263623c, fetchStrategy, true, this.f263624d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f263621a.mo242w(this.f263622b, this.f263623c, this.f263625e, true, this.f263624d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m205876b(md0.ContextInput r31, @org.jetbrains.annotations.NotNull final md0.BookingServicingHeadsUpCriteriaInput r32, @org.jetbrains.annotations.NotNull final md0.BookingServicingStrategyInput r33, wz2.EnumC81214a r34, uz2.EnumC76865f r35, vz2.AbstractC78634e r36, boolean r37, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r38, java.lang.String r39, java.lang.String r40, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.BookingServicingClientActionFragment, kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super p061cj.BookingServicingHeadsUpQuery.Presentation, kotlin.Unit> r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 1120
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rl1.C65690q.m205876b(md0.u40, md0.jr, md0.nt, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m205877c(ContextInput contextInput, BookingServicingHeadsUpCriteriaInput bookingServicingHeadsUpCriteriaInput, BookingServicingStrategyInput bookingServicingStrategyInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Modifier modifier, Function1 function1, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m205876b(contextInput, bookingServicingHeadsUpCriteriaInput, bookingServicingStrategyInput, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
