package zg2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import hz2.C33413b;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import p658v0.C76975c;
import p685vy.PropertyPriceSummaryQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PropertyPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0091\u0002\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00170\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170!H\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/w23;", "propertySearchCriteriaInput", "", "includeFallback", "includeCategorizedListings", "includeLodgingOffersPriceDetails", "includeLodgingOneKeyBurnSwitch", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "isLoyaltyActive", "showPriceSummarySelectors", "Lzg2/w;", "action", "Lkotlin/Function0;", "affirmComponent", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.o2 */
/* loaded from: classes19.dex */
public final class C87294o2 {

    /* compiled from: QueryComponents_PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.QueryComponents_PropertyPriceSummaryKt$PropertyPriceSummary$1$1", m123675f = "QueryComponents_PropertyPriceSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zg2.o2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361367d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyPriceSummaryQuery.Data> f361368e;

        /* renamed from: f */
        public final /* synthetic */ PropertyPriceSummaryQuery f361369f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f361370g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f361371h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f361372i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyPriceSummaryQuery.Data> interfaceC0087n, PropertyPriceSummaryQuery c78548b, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f361368e = interfaceC0087n;
            this.f361369f = c78548b;
            this.f361370g = enumC81214a;
            this.f361371h = enumC76865f;
            this.f361372i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f361368e, this.f361369f, this.f361370g, this.f361371h, this.f361372i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361367d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f361368e.mo242w(this.f361369f, this.f361370g, this.f361371h, false, this.f361372i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PropertyPriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.o2$b */
    public static final class b implements Function3<AbstractC76863d<? extends PropertyPriceSummaryQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f361373d;

        /* renamed from: e */
        public final /* synthetic */ String f361374e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyPriceSummaryQuery.Data>> f361375f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f361376g;

        /* renamed from: h */
        public final /* synthetic */ String f361377h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f361378i;

        /* renamed from: j */
        public final /* synthetic */ boolean f361379j;

        /* renamed from: k */
        public final /* synthetic */ boolean f361380k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AbstractC87321w, Unit> f361381l;

        /* renamed from: m */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f361382m;

        /* renamed from: n */
        public final /* synthetic */ d f361383n;

        /* compiled from: QueryComponents_PropertyPriceSummary.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zg2.o2$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyPriceSummaryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContextInput f361384d;

            /* renamed from: e */
            public final /* synthetic */ String f361385e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f361386f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC76863d<PropertyPriceSummaryQuery.Data> f361387g;

            /* renamed from: h */
            public final /* synthetic */ boolean f361388h;

            /* renamed from: i */
            public final /* synthetic */ boolean f361389i;

            /* renamed from: j */
            public final /* synthetic */ Function1<AbstractC87321w, Unit> f361390j;

            /* renamed from: k */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f361391k;

            /* renamed from: l */
            public final /* synthetic */ d f361392l;

            /* JADX WARN: Multi-variable type inference failed */
            public a(ContextInput contextInput, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC76863d<PropertyPriceSummaryQuery.Data> abstractC76863d, boolean z14, boolean z15, Function1<? super AbstractC87321w, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, d dVar) {
                this.f361384d = contextInput;
                this.f361385e = str;
                this.f361386f = abstractC46506w0;
                this.f361387g = abstractC76863d;
                this.f361388h = z14;
                this.f361389i = z15;
                this.f361390j = function1;
                this.f361391k = function2;
                this.f361392l = dVar;
            }

            /* renamed from: a */
            public final void m274183a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertyPriceSummaryQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(449290982, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummary.<anonymous>.<anonymous> (QueryComponents_PropertyPriceSummary.kt:139)");
                }
                C87297p1.m274202R(this.f361384d, this.f361385e, this.f361386f, this.f361387g, modifier, this.f361388h, this.f361389i, this.f361390j, this.f361391k, this.f361392l, interfaceC3048a, (AbstractC76863d.f311893d << 9) | ((i15 << 12) & 57344), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyPriceSummaryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m274183a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<PropertyPriceSummaryQuery.Data>> interfaceC53426d3, ContextInput contextInput, String str2, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, boolean z14, boolean z15, Function1<? super AbstractC87321w, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, d dVar) {
            this.f361373d = modifier;
            this.f361374e = str;
            this.f361375f = interfaceC53426d3;
            this.f361376g = contextInput;
            this.f361377h = str2;
            this.f361378i = abstractC46506w0;
            this.f361379j = z14;
            this.f361380k = z15;
            this.f361381l = function1;
            this.f361382m = function2;
            this.f361383n = dVar;
        }

        /* renamed from: a */
        public final void m274182a(AbstractC76863d<PropertyPriceSummaryQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1029013498, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummary.<anonymous> (QueryComponents_PropertyPriceSummary.kt:138)");
            }
            C33413b.m99013b(this.f361373d, true, this.f361374e, null, this.f361375f, C76975c.m241308e(449290982, true, new a(this.f361376g, this.f361377h, this.f361378i, result, this.f361379j, this.f361380k, this.f361381l, this.f361382m, this.f361383n), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends PropertyPriceSummaryQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m274182a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PropertyPriceSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.o2$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyPriceSummaryQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f361393d;

        /* renamed from: e */
        public final /* synthetic */ String f361394e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f361395f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC76863d<PropertyPriceSummaryQuery.Data> f361396g;

        /* renamed from: h */
        public final /* synthetic */ boolean f361397h;

        /* renamed from: i */
        public final /* synthetic */ boolean f361398i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC87321w, Unit> f361399j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f361400k;

        /* renamed from: l */
        public final /* synthetic */ d f361401l;

        /* JADX WARN: Multi-variable type inference failed */
        public c(ContextInput contextInput, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC76863d<PropertyPriceSummaryQuery.Data> abstractC76863d, boolean z14, boolean z15, Function1<? super AbstractC87321w, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, d dVar) {
            this.f361393d = contextInput;
            this.f361394e = str;
            this.f361395f = abstractC46506w0;
            this.f361396g = abstractC76863d;
            this.f361397h = z14;
            this.f361398i = z15;
            this.f361399j = function1;
            this.f361400k = function2;
            this.f361401l = dVar;
        }

        /* renamed from: a */
        public final void m274184a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertyPriceSummaryQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(748749978, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.PropertyPriceSummary.<anonymous> (QueryComponents_PropertyPriceSummary.kt:146)");
            }
            C87297p1.m274202R(this.f361393d, this.f361394e, this.f361395f, this.f361396g, modifier, this.f361397h, this.f361398i, this.f361399j, this.f361400k, this.f361401l, interfaceC3048a, (AbstractC76863d.f311893d << 9) | ((i15 << 12) & 57344), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyPriceSummaryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m274184a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PropertyPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"zg2/o2$d", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zg2.o2$d */
    public static final class d implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<PropertyPriceSummaryQuery.Data> f361402a;

        /* renamed from: b */
        public final /* synthetic */ PropertyPriceSummaryQuery f361403b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f361404c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f361405d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f361406e;

        public d(InterfaceC0087n<PropertyPriceSummaryQuery.Data> interfaceC0087n, PropertyPriceSummaryQuery c78548b, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f361402a = interfaceC0087n;
            this.f361403b = c78548b;
            this.f361404c = enumC81214a;
            this.f361405d = viewMetadata;
            this.f361406e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f361402a.mo242w(this.f361403b, this.f361404c, fetchStrategy, true, this.f361405d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f361402a.mo242w(this.f361403b, this.f361404c, this.f361406e, true, this.f361405d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:368:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274180b(md0.ContextInput r34, @org.jetbrains.annotations.NotNull final java.lang.String r35, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r36, ma.AbstractC46506w0<java.lang.Boolean> r37, ma.AbstractC46506w0<java.lang.Boolean> r38, ma.AbstractC46506w0<java.lang.Boolean> r39, ma.AbstractC46506w0<java.lang.Boolean> r40, wz2.EnumC81214a r41, uz2.EnumC76865f r42, vz2.AbstractC78634e r43, boolean r44, ah1.ChoreographyConfig r45, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r46, java.lang.String r47, java.lang.String r48, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r49, final boolean r50, final boolean r51, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super zg2.AbstractC87321w, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instructions count: 1790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.C87294o2.m274180b(md0.u40, java.lang.String, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m274181c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str2, String str3, Modifier modifier, boolean z15, boolean z16, Function1 function1, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274180b(contextInput, str, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str2, str3, modifier, z15, z16, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
