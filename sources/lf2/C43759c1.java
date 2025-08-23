package lf2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import hz2.C33413b;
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
import md0.PropertySearchCriteriaInput;
import p556qy.BottomBarQuery;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_BottomBar.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0089\u0002\u0010%\u001a\u00020\u001a2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00042\u0006\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\n2\u0006\u0010\"\u001a\u00020!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001a0\u0018H\u0007¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "referrer", "", "includeCategorizedListings", "includeLodgingOffersPriceDetails", "includeFallback", "includeUnitRatePlans", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "visibility", "Llf2/c;", "inputConfig", "Llf2/b;", "launchExternalComponent", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;ZZLma/w0;ZLwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZLlf2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;IIII)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf2.c1 */
/* loaded from: classes19.dex */
public final class C43759c1 {

    /* compiled from: QueryComponents_BottomBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.bottombar.QueryComponents_BottomBarKt$BottomBar$1$1", m123675f = "QueryComponents_BottomBar.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: lf2.c1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f175384d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<BottomBarQuery.Data> f175385e;

        /* renamed from: f */
        public final /* synthetic */ BottomBarQuery f175386f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f175387g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f175388h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f175389i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<BottomBarQuery.Data> interfaceC0087n, BottomBarQuery bottomBarQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f175385e = interfaceC0087n;
            this.f175386f = bottomBarQuery;
            this.f175387g = enumC81214a;
            this.f175388h = enumC76865f;
            this.f175389i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f175385e, this.f175386f, this.f175387g, this.f175388h, this.f175389i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f175384d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f175385e.mo242w(this.f175386f, this.f175387g, this.f175388h, false, this.f175389i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_BottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.c1$b */
    public static final class b implements Function3<AbstractC76863d<? extends BottomBarQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f175390d;

        /* renamed from: e */
        public final /* synthetic */ String f175391e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<BottomBarQuery.Data>> f175392f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f175393g;

        /* renamed from: h */
        public final /* synthetic */ String f175394h;

        /* renamed from: i */
        public final /* synthetic */ boolean f175395i;

        /* renamed from: j */
        public final /* synthetic */ boolean f175396j;

        /* renamed from: k */
        public final /* synthetic */ BottomBarInputConfig f175397k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AbstractC43754b, Unit> f175398l;

        /* compiled from: QueryComponents_BottomBar.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: lf2.c1$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BottomBarQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<BottomBarQuery.Data> f175399d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f175400e;

            /* renamed from: f */
            public final /* synthetic */ String f175401f;

            /* renamed from: g */
            public final /* synthetic */ boolean f175402g;

            /* renamed from: h */
            public final /* synthetic */ boolean f175403h;

            /* renamed from: i */
            public final /* synthetic */ BottomBarInputConfig f175404i;

            /* renamed from: j */
            public final /* synthetic */ Function1<AbstractC43754b, Unit> f175405j;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<BottomBarQuery.Data> abstractC76863d, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, String str, boolean z14, boolean z15, BottomBarInputConfig bottomBarInputConfig, Function1<? super AbstractC43754b, Unit> function1) {
                this.f175399d = abstractC76863d;
                this.f175400e = abstractC46506w0;
                this.f175401f = str;
                this.f175402g = z14;
                this.f175403h = z15;
                this.f175404i = bottomBarInputConfig;
                this.f175405j = function1;
            }

            /* renamed from: a */
            public final void m137581a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<BottomBarQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(-338377715, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBar.<anonymous>.<anonymous> (QueryComponents_BottomBar.kt:127)");
                }
                C43755b0.m137481A(this.f175399d, this.f175400e, this.f175401f, modifier, this.f175402g, this.f175403h, this.f175404i, this.f175405j, interfaceC3048a, ((i15 << 9) & 7168) | AbstractC76863d.f311893d, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BottomBarQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m137581a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<BottomBarQuery.Data>> interfaceC53426d3, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, String str2, boolean z14, boolean z15, BottomBarInputConfig bottomBarInputConfig, Function1<? super AbstractC43754b, Unit> function1) {
            this.f175390d = modifier;
            this.f175391e = str;
            this.f175392f = interfaceC53426d3;
            this.f175393g = abstractC46506w0;
            this.f175394h = str2;
            this.f175395i = z14;
            this.f175396j = z15;
            this.f175397k = bottomBarInputConfig;
            this.f175398l = function1;
        }

        /* renamed from: a */
        public final void m137580a(AbstractC76863d<BottomBarQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i15 = ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2033682311, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBar.<anonymous> (QueryComponents_BottomBar.kt:126)");
            }
            C33413b.m99013b(this.f175390d, true, this.f175391e, null, this.f175392f, C76975c.m241308e(-338377715, true, new a(result, this.f175393g, this.f175394h, this.f175395i, this.f175396j, this.f175397k, this.f175398l), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends BottomBarQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m137580a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_BottomBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lf2.c1$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BottomBarQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<BottomBarQuery.Data> f175406d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f175407e;

        /* renamed from: f */
        public final /* synthetic */ String f175408f;

        /* renamed from: g */
        public final /* synthetic */ boolean f175409g;

        /* renamed from: h */
        public final /* synthetic */ boolean f175410h;

        /* renamed from: i */
        public final /* synthetic */ BottomBarInputConfig f175411i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC43754b, Unit> f175412j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<BottomBarQuery.Data> abstractC76863d, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, String str, boolean z14, boolean z15, BottomBarInputConfig bottomBarInputConfig, Function1<? super AbstractC43754b, Unit> function1) {
            this.f175406d = abstractC76863d;
            this.f175407e = abstractC46506w0;
            this.f175408f = str;
            this.f175409g = z14;
            this.f175410h = z15;
            this.f175411i = bottomBarInputConfig;
            this.f175412j = function1;
        }

        /* renamed from: a */
        public final void m137582a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<BottomBarQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-739115047, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.bottombar.BottomBar.<anonymous> (QueryComponents_BottomBar.kt:134)");
            }
            C43755b0.m137481A(this.f175406d, this.f175407e, this.f175408f, modifier, this.f175409g, this.f175410h, this.f175411i, this.f175412j, interfaceC3048a, ((i15 << 9) & 7168) | AbstractC76863d.f311893d, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends BottomBarQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m137582a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:377:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m137578b(md0.ContextInput r36, @org.jetbrains.annotations.NotNull final java.lang.String r37, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r38, ma.AbstractC46506w0<md0.ShoppingContextInput> r39, ma.AbstractC46506w0<java.lang.String> r40, final boolean r41, final boolean r42, ma.AbstractC46506w0<java.lang.Boolean> r43, final boolean r44, wz2.EnumC81214a r45, uz2.EnumC76865f r46, vz2.AbstractC78634e r47, boolean r48, ah1.ChoreographyConfig r49, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r50, java.lang.String r51, java.lang.String r52, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r53, final boolean r54, @org.jetbrains.annotations.NotNull final lf2.BottomBarInputConfig r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super lf2.AbstractC43754b, kotlin.Unit> r56, androidx.compose.runtime.InterfaceC3048a r57, final int r58, final int r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lf2.C43759c1.m137578b(md0.u40, java.lang.String, ma.w0, ma.w0, ma.w0, boolean, boolean, ma.w0, boolean, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, boolean, lf2.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m137579c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, boolean z14, boolean z15, AbstractC46506w0 abstractC46506w04, boolean z16, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z17, ChoreographyConfig choreographyConfig, Function3 function3, String str2, String str3, Modifier modifier, boolean z18, BottomBarInputConfig bottomBarInputConfig, Function1 function1, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m137578b(contextInput, str, abstractC46506w0, abstractC46506w02, abstractC46506w03, z14, z15, abstractC46506w04, z16, enumC81214a, enumC76865f, abstractC78634e, z17, choreographyConfig, function3, str2, str3, modifier, z18, bottomBarInputConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
