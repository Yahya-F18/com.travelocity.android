package ui2;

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
import p658v0.C76975c;
import p699wb.OffersContactHostQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_OffersInquiry.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aÇ\u0002\u0010-\u001a\u00020 2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0006\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\b\b\u0002\u0010\"\u001a\u00020\t2\b\b\u0002\u0010#\u001a\u00020\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020 0\u001e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020 0*2\u0006\u0010,\u001a\u00020\u001aH\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/ug2;", "inquiryFormInput", "Lmd0/q13;", "marketing", "Lmd0/yg2;", "prominence", "", "propertyId", "referrer", "Lmd0/w23;", "searchCriteria", "Lmd0/t83;", "searchOffer", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/m33;", "travelAdTrackingInfo", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lui2/l0;", "inquiryDataProvider", "Lui2/k0;", "action", "Lkotlin/Function0;", "travelerQAComponent", "showHeader", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lui2/l0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;IIII)V", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ui2.x1 */
/* loaded from: classes2.dex */
public final class C75783x1 {

    /* compiled from: QueryComponents_OffersInquiry.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.offersinquiry.QueryComponents_OffersInquiryKt$OffersInquiry$1$1", m123675f = "QueryComponents_OffersInquiry.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ui2.x1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f306962d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<OffersContactHostQuery.Data> f306963e;

        /* renamed from: f */
        public final /* synthetic */ OffersContactHostQuery f306964f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f306965g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f306966h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f306967i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<OffersContactHostQuery.Data> interfaceC0087n, OffersContactHostQuery offersContactHostQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f306963e = interfaceC0087n;
            this.f306964f = offersContactHostQuery;
            this.f306965g = enumC81214a;
            this.f306966h = enumC76865f;
            this.f306967i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f306963e, this.f306964f, this.f306965g, this.f306966h, this.f306967i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f306962d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f306963e.mo242w(this.f306964f, this.f306965g, this.f306966h, false, this.f306967i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_OffersInquiry.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.x1$b */
    public static final class b implements Function3<AbstractC76863d<? extends OffersContactHostQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f306968d;

        /* renamed from: e */
        public final /* synthetic */ String f306969e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<OffersContactHostQuery.Data>> f306970f;

        /* renamed from: g */
        public final /* synthetic */ OffersInquiryDataProvider f306971g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f306972h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306973i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306974j;

        /* renamed from: k */
        public final /* synthetic */ boolean f306975k;

        /* compiled from: QueryComponents_OffersInquiry.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ui2.x1$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends OffersContactHostQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<OffersContactHostQuery.Data> f306976d;

            /* renamed from: e */
            public final /* synthetic */ OffersInquiryDataProvider f306977e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f306978f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306979g;

            /* renamed from: h */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306980h;

            /* renamed from: i */
            public final /* synthetic */ boolean f306981i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<OffersContactHostQuery.Data> abstractC76863d, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14) {
                this.f306976d = abstractC76863d;
                this.f306977e = offersInquiryDataProvider;
                this.f306978f = abstractC46506w0;
                this.f306979g = function1;
                this.f306980h = function2;
                this.f306981i = z14;
            }

            /* renamed from: a */
            public final void m237429a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<OffersContactHostQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(352461768, i15, -1, "com.eg.shareduicomponents.offersinquiry.OffersInquiry.<anonymous>.<anonymous> (QueryComponents_OffersInquiry.kt:134)");
                }
                C75753n1.m237334B(modifier, this.f306976d, this.f306977e, this.f306978f, this.f306979g, this.f306980h, this.f306981i, interfaceC3048a, (AbstractC76863d.f311893d << 3) | (i15 & 14), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends OffersContactHostQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m237429a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<OffersContactHostQuery.Data>> interfaceC53426d3, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14) {
            this.f306968d = modifier;
            this.f306969e = str;
            this.f306970f = interfaceC53426d3;
            this.f306971g = offersInquiryDataProvider;
            this.f306972h = abstractC46506w0;
            this.f306973i = function1;
            this.f306974j = function2;
            this.f306975k = z14;
        }

        /* renamed from: a */
        public final void m237428a(AbstractC76863d<OffersContactHostQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(932184284, i15, -1, "com.eg.shareduicomponents.offersinquiry.OffersInquiry.<anonymous> (QueryComponents_OffersInquiry.kt:133)");
            }
            C33413b.m99013b(this.f306968d, true, this.f306969e, null, this.f306970f, C76975c.m241308e(352461768, true, new a(result, this.f306971g, this.f306972h, this.f306973i, this.f306974j, this.f306975k), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends OffersContactHostQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m237428a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_OffersInquiry.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.x1$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends OffersContactHostQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<OffersContactHostQuery.Data> f306982d;

        /* renamed from: e */
        public final /* synthetic */ OffersInquiryDataProvider f306983e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f306984f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306985g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306986h;

        /* renamed from: i */
        public final /* synthetic */ boolean f306987i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<OffersContactHostQuery.Data> abstractC76863d, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14) {
            this.f306982d = abstractC76863d;
            this.f306983e = offersInquiryDataProvider;
            this.f306984f = abstractC46506w0;
            this.f306985g = function1;
            this.f306986h = function2;
            this.f306987i = z14;
        }

        /* renamed from: a */
        public final void m237430a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<OffersContactHostQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(651920764, i15, -1, "com.eg.shareduicomponents.offersinquiry.OffersInquiry.<anonymous> (QueryComponents_OffersInquiry.kt:141)");
            }
            C75753n1.m237334B(modifier, this.f306982d, this.f306983e, this.f306984f, this.f306985g, this.f306986h, this.f306987i, interfaceC3048a, (AbstractC76863d.f311893d << 3) | (i15 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends OffersContactHostQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m237430a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x076c  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:414:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237426b(md0.ContextInput r36, ma.AbstractC46506w0<md0.OffersInquiryFormInput> r37, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r38, ma.AbstractC46506w0<? extends md0.yg2> r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, ma.AbstractC46506w0<java.lang.String> r41, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r42, ma.AbstractC46506w0<md0.SearchOfferInput> r43, ma.AbstractC46506w0<md0.ShoppingContextInput> r44, ma.AbstractC46506w0<md0.PropertyTravelAdTrackingInfoInput> r45, wz2.EnumC81214a r46, uz2.EnumC76865f r47, vz2.AbstractC78634e r48, boolean r49, ah1.ChoreographyConfig r50, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r51, java.lang.String r52, java.lang.String r53, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r54, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r57, final boolean r58, androidx.compose.runtime.InterfaceC3048a r59, final int r60, final int r61, final int r62, final int r63) {
        /*
            Method dump skipped, instructions count: 1974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75783x1.m237426b(md0.u40, ma.w0, ma.w0, ma.w0, java.lang.String, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, ui2.l0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m237427c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, String str, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, ChoreographyConfig choreographyConfig, Function3 function3, String str2, String str3, Modifier modifier, OffersInquiryDataProvider offersInquiryDataProvider, Function1 function1, Function2 function2, boolean z15, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m237426b(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, str, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, abstractC46506w08, enumC81214a, enumC76865f, abstractC78634e, z14, choreographyConfig, function3, str2, str3, modifier, offersInquiryDataProvider, function1, function2, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
