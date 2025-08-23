package hk2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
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
import p699wb.FlightsProductCardQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_FlightsProductCardContainer.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0089\u0002\u0010#\u001a\u00020\u001a2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00022\u0006\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\r2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001a0\u0018H\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/i91;", "queryState", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/hq1;", "insuranceCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "", "faresOnSearchResultsEnabled", "hideDetailsExpando", "showDetailsLink", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lhk2/f;", "flightsProductCardInteraction", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZLma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hk2.n */
/* loaded from: classes2.dex */
public final class C32335n {

    /* compiled from: QueryComponents_FlightsProductCardContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.packages.udp.flightsProductCard.QueryComponents_FlightsProductCardContainerKt$FlightsProductCardContainer$1$1", m123675f = "QueryComponents_FlightsProductCardContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hk2.n$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f121612d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<FlightsProductCardQuery.Data> f121613e;

        /* renamed from: f */
        public final /* synthetic */ FlightsProductCardQuery f121614f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f121615g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f121616h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f121617i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<FlightsProductCardQuery.Data> interfaceC0087n, FlightsProductCardQuery flightsProductCardQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f121613e = interfaceC0087n;
            this.f121614f = flightsProductCardQuery;
            this.f121615g = enumC81214a;
            this.f121616h = enumC76865f;
            this.f121617i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f121613e, this.f121614f, this.f121615g, this.f121616h, this.f121617i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f121612d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f121613e.mo242w(this.f121614f, this.f121615g, this.f121616h, false, this.f121617i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_FlightsProductCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hk2.n$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightsProductCardQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<FlightsProductCardQuery.Data> f121618d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC32327f, Unit> f121619e;

        /* renamed from: f */
        public final /* synthetic */ Function3<Throwable, InterfaceC3048a, Integer, Unit> f121620f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<FlightsProductCardQuery.Data> abstractC76863d, Function1<? super AbstractC32327f, Unit> function1, Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f121618d = abstractC76863d;
            this.f121619e = function1;
            this.f121620f = function3;
        }

        /* renamed from: a */
        public final void m95729a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<FlightsProductCardQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(1863106666, i14, -1, "com.eg.shareduicomponents.packages.udp.flightsProductCard.FlightsProductCardContainer.<anonymous> (QueryComponents_FlightsProductCardContainer.kt:102)");
            }
            C32326e.m95704c(modifier, this.f121618d, this.f121619e, this.f121620f, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightsProductCardQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m95729a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:328:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m95727b(md0.ContextInput r38, ma.AbstractC46506w0<? extends md0.i91> r39, ma.AbstractC46506w0<md0.FlightsDetailCriteriaInput> r40, ma.AbstractC46506w0<md0.FlightsDetailComponentsCriteriaInput> r41, ma.AbstractC46506w0<md0.InsuranceCriteriaInput> r42, ma.AbstractC46506w0<md0.ShoppingContextInput> r43, final boolean r44, ma.AbstractC46506w0<java.lang.Boolean> r45, ma.AbstractC46506w0<java.lang.Boolean> r46, wz2.EnumC81214a r47, uz2.EnumC76865f r48, vz2.AbstractC78634e r49, boolean r50, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r51, java.lang.String r52, java.lang.String r53, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super hk2.AbstractC32327f, kotlin.Unit> r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59) {
        /*
            Method dump skipped, instructions count: 1401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hk2.C32335n.m95727b(md0.u40, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, boolean, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m95728c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, boolean z14, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z15, Function3 function3, String str, String str2, Modifier modifier, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m95727b(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, z14, abstractC46506w06, abstractC46506w07, enumC81214a, enumC76865f, abstractC78634e, z15, function3, str, str2, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
