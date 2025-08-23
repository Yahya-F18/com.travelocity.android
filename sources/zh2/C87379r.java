package zh2;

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
import md0.PropertyNaturalKeyInput;
import md0.PropertySearchCriteriaInput;
import md0.SearchOfferInput;
import mk.LodgingProductCardQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_LodgingProductSummaryContainer.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a÷\u0001\u0010%\u001a\u00020\u00182\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00180\u00162\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00180 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00180\u0016H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lmd0/w23;", "searchCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/t83;", "searchOffer", "", "includeCancellationInfo", "Lmd0/t13;", "propertyNaturalKeyInput", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lzh2/h;", "launchExternalComponent", "Lkotlin/Function2;", "Lmk/a$i;", "onSuccess", "Lzh2/i;", "lodgingProductCardInteractions", "b", "(Lmd0/u40;Ljava/lang/String;Lmd0/w23;Lma/w0;Lmd0/t83;Lma/w0;Lmd0/t13;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zh2.r */
/* loaded from: classes19.dex */
public final class C87379r {

    /* compiled from: QueryComponents_LodgingProductSummaryContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodgingProductCard.QueryComponents_LodgingProductSummaryContainerKt$LodgingProductSummaryContainer$1$1", m123675f = "QueryComponents_LodgingProductSummaryContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zh2.r$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361781d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<LodgingProductCardQuery.Data> f361782e;

        /* renamed from: f */
        public final /* synthetic */ LodgingProductCardQuery f361783f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f361784g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f361785h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f361786i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<LodgingProductCardQuery.Data> interfaceC0087n, LodgingProductCardQuery lodgingProductCardQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f361782e = interfaceC0087n;
            this.f361783f = lodgingProductCardQuery;
            this.f361784g = enumC81214a;
            this.f361785h = enumC76865f;
            this.f361786i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f361782e, this.f361783f, this.f361784g, this.f361785h, this.f361786i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361781d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f361782e.mo242w(this.f361783f, this.f361784g, this.f361785h, false, this.f361786i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_LodgingProductSummaryContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh2.r$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingProductCardQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<LodgingProductCardQuery.Data> f361787d;

        /* renamed from: e */
        public final /* synthetic */ String f361788e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC87369h, Unit> f361789f;

        /* renamed from: g */
        public final /* synthetic */ Function2<String, LodgingProductCardQuery.PropertyInfo, Unit> f361790g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC87370i, Unit> f361791h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC76863d<LodgingProductCardQuery.Data> abstractC76863d, String str, Function1<? super AbstractC87369h, Unit> function1, Function2<? super String, ? super LodgingProductCardQuery.PropertyInfo, Unit> function2, Function1<? super AbstractC87370i, Unit> function12) {
            this.f361787d = abstractC76863d;
            this.f361788e = str;
            this.f361789f = function1;
            this.f361790g = function2;
            this.f361791h = function12;
        }

        /* renamed from: a */
        public final void m274446a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<LodgingProductCardQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(314238622, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.LodgingProductSummaryContainer.<anonymous> (QueryComponents_LodgingProductSummaryContainer.kt:101)");
            }
            C87368g.m274410f(modifier, this.f361787d, this.f361788e, this.f361789f, this.f361790g, this.f361791h, interfaceC3048a, (i14 & 14) | (AbstractC76863d.f311893d << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends LodgingProductCardQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m274446a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0149  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274444b(md0.ContextInput r35, @org.jetbrains.annotations.NotNull final java.lang.String r36, @org.jetbrains.annotations.NotNull final md0.PropertySearchCriteriaInput r37, ma.AbstractC46506w0<md0.ShoppingContextInput> r38, @org.jetbrains.annotations.NotNull final md0.SearchOfferInput r39, ma.AbstractC46506w0<java.lang.Boolean> r40, @org.jetbrains.annotations.NotNull final md0.PropertyNaturalKeyInput r41, wz2.EnumC81214a r42, uz2.EnumC76865f r43, vz2.AbstractC78634e r44, boolean r45, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, java.lang.String r47, java.lang.String r48, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zh2.AbstractC87369h, kotlin.Unit> r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super mk.LodgingProductCardQuery.PropertyInfo, kotlin.Unit> r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zh2.AbstractC87370i, kotlin.Unit> r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zh2.C87379r.m274444b(md0.u40, java.lang.String, md0.w23, ma.w0, md0.t83, ma.w0, md0.t13, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m274445c(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, AbstractC46506w0 abstractC46506w0, SearchOfferInput searchOfferInput, AbstractC46506w0 abstractC46506w02, PropertyNaturalKeyInput propertyNaturalKeyInput, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str2, String str3, Modifier modifier, Function1 function1, Function2 function2, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274444b(contextInput, str, propertySearchCriteriaInput, abstractC46506w0, searchOfferInput, abstractC46506w02, propertyNaturalKeyInput, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str2, str3, modifier, function1, function2, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
