package qo2;

import a03.InterfaceC0087n;
import a10.FlightSearchFormQuery;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import c10.FlightSearchFormFragment;
import du3.C23268a;
import java.util.List;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightSearchCriteriaInput;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_FlightSearchFormQueryInternal.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0089\u0002\u0010!\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/uy0;", "flightSearchCriteria", "", "", "features", "", "fixedTravelers", "includeFlightType", "includeCabinClass", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/foundation/layout/f1;", "contentPaddingValues", "Lc10/a;", "addFlightTypeFragment", "Lkotlin/Function0;", "changeFirstLaunch", "Lqo2/b;", "formAction", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qo2.h1 */
/* loaded from: classes2.dex */
public final class C62798h1 {

    /* compiled from: QueryComponents_FlightSearchFormQueryInternal.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.flights.QueryComponents_FlightSearchFormQueryInternalKt$FlightSearchFormQueryInternal$1$1", m123675f = "QueryComponents_FlightSearchFormQueryInternal.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: qo2.h1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f250526d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<FlightSearchFormQuery.Data> f250527e;

        /* renamed from: f */
        public final /* synthetic */ FlightSearchFormQuery f250528f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f250529g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f250530h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f250531i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<FlightSearchFormQuery.Data> interfaceC0087n, FlightSearchFormQuery flightSearchFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f250527e = interfaceC0087n;
            this.f250528f = flightSearchFormQuery;
            this.f250529g = enumC81214a;
            this.f250530h = enumC76865f;
            this.f250531i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f250527e, this.f250528f, this.f250529g, this.f250530h, this.f250531i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f250526d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f250527e.mo242w(this.f250528f, this.f250529g, this.f250530h, false, this.f250531i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_FlightSearchFormQueryInternal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qo2.h1$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightSearchFormQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<FlightSearchFormQuery.Data>> f250532d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2006f1 f250533e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<Boolean> f250534f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<List<String>> f250535g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<Boolean> f250536h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC46506w0<Boolean> f250537i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC46506w0<FlightSearchCriteriaInput> f250538j;

        /* renamed from: k */
        public final /* synthetic */ Function1<FlightSearchFormFragment, Unit> f250539k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f250540l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC62778b, Unit> f250541m;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<FlightSearchFormQuery.Data>> interfaceC53426d3, InterfaceC2006f1 interfaceC2006f1, AbstractC46506w0<Boolean> abstractC46506w0, AbstractC46506w0<? extends List<String>> abstractC46506w02, AbstractC46506w0<Boolean> abstractC46506w03, AbstractC46506w0<Boolean> abstractC46506w04, AbstractC46506w0<FlightSearchCriteriaInput> abstractC46506w05, Function1<? super FlightSearchFormFragment, Unit> function1, Function0<Unit> function0, Function1<? super AbstractC62778b, Unit> function12) {
            this.f250532d = interfaceC53426d3;
            this.f250533e = interfaceC2006f1;
            this.f250534f = abstractC46506w0;
            this.f250535g = abstractC46506w02;
            this.f250536h = abstractC46506w03;
            this.f250537i = abstractC46506w04;
            this.f250538j = abstractC46506w05;
            this.f250539k = function1;
            this.f250540l = function0;
            this.f250541m = function12;
        }

        /* renamed from: a */
        public final void m195688a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<FlightSearchFormQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1517759348, i14, -1, "com.eg.shareduicomponents.searchtools.forms.flights.FlightSearchFormQueryInternal.<anonymous> (QueryComponents_FlightSearchFormQueryInternal.kt:99)");
            }
            C62786d1.m195564A0(this.f250532d, this.f250533e, this.f250534f, this.f250535g, this.f250536h, this.f250537i, this.f250538j, this.f250539k, this.f250540l, this.f250541m, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightSearchFormQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m195688a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:301:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m195686b(md0.ContextInput r36, ma.AbstractC46506w0<md0.FlightSearchCriteriaInput> r37, ma.AbstractC46506w0<? extends java.util.List<java.lang.String>> r38, ma.AbstractC46506w0<java.lang.Boolean> r39, ma.AbstractC46506w0<java.lang.Boolean> r40, ma.AbstractC46506w0<java.lang.Boolean> r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, vz2.AbstractC78634e r44, boolean r45, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, java.lang.String r47, java.lang.String r48, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c10.FlightSearchFormFragment, kotlin.Unit> r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super qo2.AbstractC62778b, kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qo2.C62798h1.m195686b(md0.u40, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m195687c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, InterfaceC2006f1 interfaceC2006f1, Function1 function1, Function0 function0, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m195686b(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, interfaceC2006f1, function1, function0, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
