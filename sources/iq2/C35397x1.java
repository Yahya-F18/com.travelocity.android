package iq2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import hq2.InterfaceC32732k;
import hq2.LodgingSupportFallbackConfig;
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
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import x10.LodgingSearchFormQuery;
import xv3.InterfaceC84103o0;
import z10.LodgingSearchFormFragment;

/* compiled from: QueryComponents_RequestLodgingSearchFormQueryInternal.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0085\u0002\u0010\"\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\b2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/w23;", "propertySearchCriteriaInput", "", "", "features", "", "includeProductSelector", "Lmd0/zl2;", "pageLocation", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Lhq2/s;", "lodgingSupportFallbackConfig", "Lkotlin/Function0;", "internalOnLoadingStartedAction", "Lz10/q;", "internalOnLoadedAction", "internalOnFallbackLoadedAction", "Lhq2/k;", "publicAction", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lhq2/s;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iq2.x1 */
/* loaded from: classes2.dex */
public final class C35397x1 {

    /* compiled from: QueryComponents_RequestLodgingSearchFormQueryInternal.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.QueryComponents_RequestLodgingSearchFormQueryInternalKt$RequestLodgingSearchFormQueryInternal$1$1", m123675f = "QueryComponents_RequestLodgingSearchFormQueryInternal.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: iq2.x1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f135231d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<LodgingSearchFormQuery.Data> f135232e;

        /* renamed from: f */
        public final /* synthetic */ LodgingSearchFormQuery f135233f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f135234g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f135235h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f135236i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<LodgingSearchFormQuery.Data> interfaceC0087n, LodgingSearchFormQuery lodgingSearchFormQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f135232e = interfaceC0087n;
            this.f135233f = lodgingSearchFormQuery;
            this.f135234g = enumC81214a;
            this.f135235h = enumC76865f;
            this.f135236i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f135232e, this.f135233f, this.f135234g, this.f135235h, this.f135236i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f135231d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f135232e.mo242w(this.f135233f, this.f135234g, this.f135235h, false, this.f135236i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_RequestLodgingSearchFormQueryInternal.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iq2.x1$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingSearchFormQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<LodgingSearchFormQuery.Data>> f135237d;

        /* renamed from: e */
        public final /* synthetic */ LodgingSupportFallbackConfig f135238e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f135239f;

        /* renamed from: g */
        public final /* synthetic */ Function1<LodgingSearchFormFragment, Unit> f135240g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f135241h;

        /* renamed from: i */
        public final /* synthetic */ Function1<InterfaceC32732k, Unit> f135242i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<LodgingSearchFormQuery.Data>> interfaceC53426d3, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, Function0<Unit> function0, Function1<? super LodgingSearchFormFragment, Unit> function1, Function0<Unit> function02, Function1<? super InterfaceC32732k, Unit> function12) {
            this.f135237d = interfaceC53426d3;
            this.f135238e = lodgingSupportFallbackConfig;
            this.f135239f = function0;
            this.f135240g = function1;
            this.f135241h = function02;
            this.f135242i = function12;
        }

        /* renamed from: a */
        public final void m105763a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<LodgingSearchFormQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1217013923, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lodging.v2.ui.RequestLodgingSearchFormQueryInternal.<anonymous> (QueryComponents_RequestLodgingSearchFormQueryInternal.kt:101)");
            }
            C35403z1.m105775b(this.f135237d, this.f135238e, this.f135239f, this.f135240g, this.f135241h, this.f135242i, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingSearchFormQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m105763a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:294:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0128  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105761b(md0.ContextInput r37, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r38, ma.AbstractC46506w0<? extends java.util.List<java.lang.String>> r39, ma.AbstractC46506w0<java.lang.Boolean> r40, ma.AbstractC46506w0<? extends md0.zl2> r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, vz2.AbstractC78634e r44, boolean r45, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, java.lang.String r47, java.lang.String r48, @org.jetbrains.annotations.NotNull final hq2.LodgingSupportFallbackConfig r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super z10.LodgingSearchFormFragment, kotlin.Unit> r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super hq2.InterfaceC32732k, kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instructions count: 1302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: iq2.C35397x1.m105761b(md0.u40, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, hq2.s, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m105762c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, LodgingSupportFallbackConfig lodgingSupportFallbackConfig, Function0 function0, Function1 function1, Function0 function02, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m105761b(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, lodgingSupportFallbackConfig, function0, function1, function02, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
