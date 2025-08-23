package m02;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b02.CollectionTabCarouselUIConfiguration;
import bk0.ViewMetadata;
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
import md0.CollectionPaginationContextInput;
import md0.ContextInput;
import n02.InterfaceC53526a;
import na3.AbstractC53901a;
import p046bu.DiscoveryFlightCollectionQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_DiscoveryFlightModule.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÃ\u0002\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00062\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00062\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00062\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00062\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\f2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001b0\u00192\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001b0\u0019H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lmd0/u40;", "context", "", "collectionId", "Lmd0/u10;", "paginationContext", "Lma/w0;", "Lmd0/wl2;", "pageContext", "", "collectionGroupsPageSize", "collectionItemsPerGroupPageSize", "", "hideCollectionHeaderTitle", "hideCollectionHeaderSubTitle", "hideCollectionHeaderDescription", "hideCollectionTermsAndConditions", "hideCollectionSummary", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lb02/g;", "uiConfiguration", "Ln02/a;", "onClickstreamEvent", "Lm02/n0;", "onInteraction", "b", "(Lmd0/u40;Ljava/lang/String;Lmd0/u10;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lb02/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.r2 */
/* loaded from: classes19.dex */
public final class C45803r2 {

    /* compiled from: QueryComponents_DiscoveryFlightModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.modules.QueryComponents_DiscoveryFlightModuleKt$DiscoveryFlightModule$1$1", m123675f = "QueryComponents_DiscoveryFlightModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: m02.r2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f183971d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<DiscoveryFlightCollectionQuery.Data> f183972e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryFlightCollectionQuery f183973f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f183974g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f183975h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f183976i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<DiscoveryFlightCollectionQuery.Data> interfaceC0087n, DiscoveryFlightCollectionQuery discoveryFlightCollectionQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f183972e = interfaceC0087n;
            this.f183973f = discoveryFlightCollectionQuery;
            this.f183974g = enumC81214a;
            this.f183975h = enumC76865f;
            this.f183976i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f183972e, this.f183973f, this.f183974g, this.f183975h, this.f183976i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f183971d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f183972e.mo242w(this.f183973f, this.f183974g, this.f183975h, false, this.f183976i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_DiscoveryFlightModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.r2$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends DiscoveryFlightCollectionQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<DiscoveryFlightCollectionQuery.Data> f183977d;

        /* renamed from: e */
        public final /* synthetic */ CollectionTabCarouselUIConfiguration f183978e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC53526a, Unit> f183979f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC45785n0, Unit> f183980g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<DiscoveryFlightCollectionQuery.Data> abstractC76863d, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, Function1<? super InterfaceC53526a, Unit> function1, Function1<? super InterfaceC45785n0, Unit> function12) {
            this.f183977d = abstractC76863d;
            this.f183978e = collectionTabCarouselUIConfiguration;
            this.f183979f = function1;
            this.f183980g = function12;
        }

        /* renamed from: a */
        public final void m144287a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<DiscoveryFlightCollectionQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(574306299, i14, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryFlightModule.<anonymous> (QueryComponents_DiscoveryFlightModule.kt:106)");
            }
            C45781m0.m144197G(modifier, this.f183977d, this.f183978e, this.f183979f, this.f183980g, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 3) | (AbstractC53901a.f216053a << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends DiscoveryFlightCollectionQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m144287a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:385:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144285b(md0.ContextInput r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, @org.jetbrains.annotations.NotNull final md0.CollectionPaginationContextInput r34, ma.AbstractC46506w0<md0.PageContextInput> r35, ma.AbstractC46506w0<java.lang.Integer> r36, ma.AbstractC46506w0<java.lang.Integer> r37, ma.AbstractC46506w0<java.lang.Boolean> r38, ma.AbstractC46506w0<java.lang.Boolean> r39, ma.AbstractC46506w0<java.lang.Boolean> r40, ma.AbstractC46506w0<java.lang.Boolean> r41, ma.AbstractC46506w0<java.lang.Boolean> r42, wz2.EnumC81214a r43, uz2.EnumC76865f r44, vz2.AbstractC78634e r45, boolean r46, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, java.lang.String r48, java.lang.String r49, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r50, @org.jetbrains.annotations.NotNull final b02.CollectionTabCarouselUIConfiguration r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super n02.InterfaceC53526a, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super m02.InterfaceC45785n0, kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45803r2.m144285b(md0.u40, java.lang.String, md0.u10, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, b02.g, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m144286c(ContextInput contextInput, String str, CollectionPaginationContextInput collectionPaginationContextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str2, String str3, Modifier modifier, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, Function1 function1, Function1 function12, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m144285b(contextInput, str, collectionPaginationContextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, abstractC46506w08, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str2, str3, modifier, collectionTabCarouselUIConfiguration, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
