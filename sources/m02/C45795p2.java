package m02;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import c02.AbstractC7318s;
import du3.C23268a;
import fo.CollectionLodgingCarouselComponentLoadQuery;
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
import md0.CollectionPaginationContextInput;
import md0.ContextInput;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_CollectionDiscoveryModule.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a±\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00052\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180\u00162\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00180\u0016H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lmd0/u40;", "context", "", "collectionId", "Lma/w0;", "", "hideHeaderTitle", "hideHeaderSubtitle", "hideHeaderDescription", "hideSummary", "hideTermsAndConditions", "Lmd0/u10;", "paginationContext", "Lmd0/wl2;", "pageContext", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "componentName", "pageName", "Lm02/k;", "style", "onLoaded", "Lc02/s;", "interaction", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lmd0/u10;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lm02/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.p2 */
/* loaded from: classes19.dex */
public final class C45795p2 {

    /* compiled from: QueryComponents_CollectionDiscoveryModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.QueryComponents_CollectionDiscoveryModuleKt$CollectionDiscoveryModule$1$1", m123675f = "QueryComponents_CollectionDiscoveryModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: m02.p2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f183912d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<CollectionLodgingCarouselComponentLoadQuery.Data> f183913e;

        /* renamed from: f */
        public final /* synthetic */ CollectionLodgingCarouselComponentLoadQuery f183914f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f183915g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f183916h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f183917i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<CollectionLodgingCarouselComponentLoadQuery.Data> interfaceC0087n, CollectionLodgingCarouselComponentLoadQuery collectionLodgingCarouselComponentLoadQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f183913e = interfaceC0087n;
            this.f183914f = collectionLodgingCarouselComponentLoadQuery;
            this.f183915g = enumC81214a;
            this.f183916h = enumC76865f;
            this.f183917i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f183913e, this.f183914f, this.f183915g, this.f183916h, this.f183917i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f183912d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f183913e.mo242w(this.f183914f, this.f183915g, this.f183916h, false, this.f183917i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_CollectionDiscoveryModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.p2$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends CollectionLodgingCarouselComponentLoadQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data>> f183918d;

        /* renamed from: e */
        public final /* synthetic */ String f183919e;

        /* renamed from: f */
        public final /* synthetic */ String f183920f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC45772k f183921g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f183922h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f183923i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data>> interfaceC53426d3, String str, String str2, InterfaceC45772k interfaceC45772k, Function1<? super Boolean, Unit> function1, Function1<? super AbstractC7318s, Unit> function12) {
            this.f183918d = interfaceC53426d3;
            this.f183919e = str;
            this.f183920f = str2;
            this.f183921g = interfaceC45772k;
            this.f183922h = function1;
            this.f183923i = function12;
        }

        /* renamed from: a */
        public final void m144277a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-2113325667, i15, -1, "com.eg.shareduicomponents.discovery.modules.CollectionDiscoveryModule.<anonymous> (QueryComponents_CollectionDiscoveryModule.kt:104)");
            }
            C45764i.m144151f(this.f183918d, modifier, this.f183919e, this.f183920f, this.f183921g, this.f183922h, this.f183923i, interfaceC3048a, (i15 << 3) & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends CollectionLodgingCarouselComponentLoadQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m144277a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:368:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144275b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final java.lang.String r35, ma.AbstractC46506w0<java.lang.Boolean> r36, ma.AbstractC46506w0<java.lang.Boolean> r37, ma.AbstractC46506w0<java.lang.Boolean> r38, ma.AbstractC46506w0<java.lang.Boolean> r39, ma.AbstractC46506w0<java.lang.Boolean> r40, @org.jetbrains.annotations.NotNull final md0.CollectionPaginationContextInput r41, ma.AbstractC46506w0<md0.PageContextInput> r42, wz2.EnumC81214a r43, uz2.EnumC76865f r44, vz2.AbstractC78634e r45, boolean r46, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, java.lang.String r48, java.lang.String r49, final androidx.compose.p019ui.Modifier r50, @org.jetbrains.annotations.NotNull final java.lang.String r51, @org.jetbrains.annotations.NotNull final java.lang.String r52, @org.jetbrains.annotations.NotNull final m02.InterfaceC45772k r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r55, androidx.compose.runtime.InterfaceC3048a r56, final int r57, final int r58, final int r59, final int r60) {
        /*
            Method dump skipped, instructions count: 1580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45795p2.m144275b(md0.u40, java.lang.String, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, md0.u10, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, m02.k, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m144276c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, CollectionPaginationContextInput collectionPaginationContextInput, AbstractC46506w0 abstractC46506w06, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str2, String str3, Modifier modifier, String str4, String str5, InterfaceC45772k interfaceC45772k, Function1 function1, Function1 function12, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m144275b(contextInput, str, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, collectionPaginationContextInput, abstractC46506w06, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str2, str3, modifier, str4, str5, interfaceC45772k, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
