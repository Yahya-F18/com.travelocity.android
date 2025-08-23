package es2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import c02.AbstractC7318s;
import du3.C23268a;
import iz2.InterfaceC35841c;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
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
import md0.MultiItemSearchContextInput;
import md0.SponsoredContentContextInput;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import x20.MultiListingAdQuery;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_SponsoredContentMultiListingAdContainer.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008f\u0002\u0010$\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00132\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00170\u00152\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00170\u00152\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/sl3;", "sponsoredContentContext", "Lmd0/nd2;", "searchCriteria", "Lma/w0;", "", "configurationIdentifier", "pageId", "minCarouselCards", "Lmd0/db3;", "shoppingContextInput", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "inLazyLoadWindow", "Lc02/s;", "discoveryInteraction", "Ljs2/f;", "sponsoredContentAction", "Ljs2/g;", "sponsoredContentInteraction", "Landroidx/compose/ui/Modifier;", "modifier", "b", "(Lmd0/u40;Lmd0/sl3;Lmd0/nd2;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;III)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: es2.c */
/* loaded from: classes2.dex */
public final class C25600c {

    /* compiled from: QueryComponents_SponsoredContentMultiListingAdContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sponsoredcontent.multiListing.home.QueryComponents_SponsoredContentMultiListingAdContainerKt$SponsoredContentMultiListingAdContainer$1$1", m123675f = "QueryComponents_SponsoredContentMultiListingAdContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: es2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92522d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<MultiListingAdQuery.Data> f92523e;

        /* renamed from: f */
        public final /* synthetic */ MultiListingAdQuery f92524f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f92525g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f92526h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f92527i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<MultiListingAdQuery.Data> interfaceC0087n, MultiListingAdQuery c81469f, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f92523e = interfaceC0087n;
            this.f92524f = c81469f;
            this.f92525g = enumC81214a;
            this.f92526h = enumC76865f;
            this.f92527i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f92523e, this.f92524f, this.f92525g, this.f92526h, this.f92527i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92522d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f92523e.mo242w(this.f92524f, this.f92525g, this.f92526h, false, this.f92527i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_SponsoredContentMultiListingAdContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: es2.c$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends MultiListingAdQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<MultiListingAdQuery.Data> f92528d;

        /* renamed from: e */
        public final /* synthetic */ c f92529e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<String> f92530f;

        /* renamed from: g */
        public final /* synthetic */ boolean f92531g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f92532h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC37958f, Unit> f92533i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC37959g, Unit> f92534j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<MultiListingAdQuery.Data> abstractC76863d, c cVar, AbstractC46506w0<String> abstractC46506w0, boolean z14, Function1<? super AbstractC7318s, Unit> function1, Function1<? super AbstractC37958f, Unit> function12, Function1<? super AbstractC37959g, Unit> function13) {
            this.f92528d = abstractC76863d;
            this.f92529e = cVar;
            this.f92530f = abstractC46506w0;
            this.f92531g = z14;
            this.f92532h = function1;
            this.f92533i = function12;
            this.f92534j = function13;
        }

        /* renamed from: a */
        public final void m76130a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<MultiListingAdQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-250674704, i15, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.home.SponsoredContentMultiListingAdContainer.<anonymous> (QueryComponents_SponsoredContentMultiListingAdContainer.kt:118)");
            }
            C25605h.m76135e(this.f92528d, this.f92529e, this.f92530f, this.f92531g, this.f92532h, this.f92533i, this.f92534j, modifier, interfaceC3048a, ((i15 << 21) & 29360128) | AbstractC76863d.f311893d, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends MultiListingAdQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m76130a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_SponsoredContentMultiListingAdContainer.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"es2/c$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: es2.c$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<MultiListingAdQuery.Data> f92535a;

        /* renamed from: b */
        public final /* synthetic */ MultiListingAdQuery f92536b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f92537c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f92538d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f92539e;

        public c(InterfaceC0087n<MultiListingAdQuery.Data> interfaceC0087n, MultiListingAdQuery c81469f, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f92535a = interfaceC0087n;
            this.f92536b = c81469f;
            this.f92537c = enumC81214a;
            this.f92538d = viewMetadata;
            this.f92539e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f92535a.mo242w(this.f92536b, this.f92537c, fetchStrategy, true, this.f92538d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f92535a.mo242w(this.f92536b, this.f92537c, this.f92539e, true, this.f92538d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:328:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76128b(md0.ContextInput r35, @org.jetbrains.annotations.NotNull final md0.SponsoredContentContextInput r36, @org.jetbrains.annotations.NotNull final md0.MultiItemSearchContextInput r37, ma.AbstractC46506w0<java.lang.String> r38, ma.AbstractC46506w0<java.lang.String> r39, ma.AbstractC46506w0<java.lang.String> r40, ma.AbstractC46506w0<md0.ShoppingContextInput> r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, vz2.AbstractC78634e r44, boolean r45, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, java.lang.String r47, java.lang.String r48, final boolean r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super js2.AbstractC37958f, kotlin.Unit> r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super js2.AbstractC37959g, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instructions count: 1478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: es2.C25600c.m76128b(md0.u40, md0.sl3, md0.nd2, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m76129c(ContextInput contextInput, SponsoredContentContextInput sponsoredContentContextInput, MultiItemSearchContextInput nd2Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, boolean z15, Function1 function1, Function1 function12, Function1 function13, Modifier modifier, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m76128b(contextInput, sponsoredContentContextInput, nd2Var, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, z15, function1, function12, function13, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
