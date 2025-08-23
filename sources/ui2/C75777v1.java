package ui2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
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
import md0.OffersInquiryFormInput;
import md0.PropertySearchCriteriaInput;
import md0.f40;
import md0.xa3;
import p658v0.C76975c;
import p699wb.ContactHostButtonQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_ContactHostCTAButton.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aß\u0001\u0010&\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001f2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00170\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00170$H\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lmd0/u40;", "context", "Lmd0/ug2;", "inquiryFormInput", "", "propertyId", "", "headerIncluded", "Lmd0/xa3;", "buttonType", "Lmd0/f40;", "location", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lui2/l0;", "inquiryDataProvider", "Lma/w0;", "Lmd0/w23;", "searchCriteria", "Lui2/k0;", "action", "Lkotlin/Function0;", "travelerQAComponent", "b", "(Lmd0/u40;Lmd0/ug2;Ljava/lang/String;ZLmd0/xa3;Lmd0/f40;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lui2/l0;Lma/w0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ui2.v1 */
/* loaded from: classes2.dex */
public final class C75777v1 {

    /* compiled from: QueryComponents_ContactHostCTAButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.offersinquiry.QueryComponents_ContactHostCTAButtonKt$ContactHostCTAButton$1$1", m123675f = "QueryComponents_ContactHostCTAButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ui2.v1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f306902d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<ContactHostButtonQuery.Data> f306903e;

        /* renamed from: f */
        public final /* synthetic */ ContactHostButtonQuery f306904f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f306905g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f306906h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f306907i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<ContactHostButtonQuery.Data> interfaceC0087n, ContactHostButtonQuery contactHostButtonQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f306903e = interfaceC0087n;
            this.f306904f = contactHostButtonQuery;
            this.f306905g = enumC81214a;
            this.f306906h = enumC76865f;
            this.f306907i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f306903e, this.f306904f, this.f306905g, this.f306906h, this.f306907i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f306902d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f306903e.mo242w(this.f306904f, this.f306905g, this.f306906h, false, this.f306907i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_ContactHostCTAButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.v1$b */
    public static final class b implements Function3<AbstractC76863d<? extends ContactHostButtonQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f306908d;

        /* renamed from: e */
        public final /* synthetic */ String f306909e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<ContactHostButtonQuery.Data>> f306910f;

        /* renamed from: g */
        public final /* synthetic */ OffersInquiryDataProvider f306911g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f306912h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306913i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306914j;

        /* renamed from: k */
        public final /* synthetic */ OffersInquiryFormInput f306915k;

        /* compiled from: QueryComponents_ContactHostCTAButton.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ui2.v1$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ContactHostButtonQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<ContactHostButtonQuery.Data> f306916d;

            /* renamed from: e */
            public final /* synthetic */ OffersInquiryDataProvider f306917e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f306918f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306919g;

            /* renamed from: h */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306920h;

            /* renamed from: i */
            public final /* synthetic */ OffersInquiryFormInput f306921i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<ContactHostButtonQuery.Data> abstractC76863d, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, OffersInquiryFormInput offersInquiryFormInput) {
                this.f306916d = abstractC76863d;
                this.f306917e = offersInquiryDataProvider;
                this.f306918f = abstractC46506w0;
                this.f306919g = function1;
                this.f306920h = function2;
                this.f306921i = offersInquiryFormInput;
            }

            /* renamed from: a */
            public final void m237423a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ContactHostButtonQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(1116623487, i15, -1, "com.eg.shareduicomponents.offersinquiry.ContactHostCTAButton.<anonymous>.<anonymous> (QueryComponents_ContactHostCTAButton.kt:127)");
                }
                C75740j0.m237238E(modifier, this.f306916d, this.f306917e, this.f306918f, this.f306919g, this.f306920h, this.f306921i, interfaceC3048a, (AbstractC76863d.f311893d << 3) | (i15 & 14), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ContactHostButtonQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m237423a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<ContactHostButtonQuery.Data>> interfaceC53426d3, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, OffersInquiryFormInput offersInquiryFormInput) {
            this.f306908d = modifier;
            this.f306909e = str;
            this.f306910f = interfaceC53426d3;
            this.f306911g = offersInquiryDataProvider;
            this.f306912h = abstractC46506w0;
            this.f306913i = function1;
            this.f306914j = function2;
            this.f306915k = offersInquiryFormInput;
        }

        /* renamed from: a */
        public final void m237422a(AbstractC76863d<ContactHostButtonQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1660450925, i15, -1, "com.eg.shareduicomponents.offersinquiry.ContactHostCTAButton.<anonymous> (QueryComponents_ContactHostCTAButton.kt:126)");
            }
            C33413b.m99013b(this.f306908d, true, this.f306909e, null, this.f306910f, C76975c.m241308e(1116623487, true, new a(result, this.f306911g, this.f306912h, this.f306913i, this.f306914j, this.f306915k), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends ContactHostButtonQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m237422a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ContactHostCTAButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui2.v1$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ContactHostButtonQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ContactHostButtonQuery.Data> f306922d;

        /* renamed from: e */
        public final /* synthetic */ OffersInquiryDataProvider f306923e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f306924f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f306925g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f306926h;

        /* renamed from: i */
        public final /* synthetic */ OffersInquiryFormInput f306927i;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<ContactHostButtonQuery.Data> abstractC76863d, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, Function1<? super AbstractC75743k0, Unit> function1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, OffersInquiryFormInput offersInquiryFormInput) {
            this.f306922d = abstractC76863d;
            this.f306923e = offersInquiryDataProvider;
            this.f306924f = abstractC46506w0;
            this.f306925g = function1;
            this.f306926h = function2;
            this.f306927i = offersInquiryFormInput;
        }

        /* renamed from: a */
        public final void m237424a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<ContactHostButtonQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1762276301, i15, -1, "com.eg.shareduicomponents.offersinquiry.ContactHostCTAButton.<anonymous> (QueryComponents_ContactHostCTAButton.kt:134)");
            }
            C75740j0.m237238E(modifier, this.f306922d, this.f306923e, this.f306924f, this.f306925g, this.f306926h, this.f306927i, interfaceC3048a, (AbstractC76863d.f311893d << 3) | (i15 & 14), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends ContactHostButtonQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m237424a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237420b(md0.ContextInput r39, @org.jetbrains.annotations.NotNull final md0.OffersInquiryFormInput r40, @org.jetbrains.annotations.NotNull final java.lang.String r41, final boolean r42, @org.jetbrains.annotations.NotNull final md0.xa3 r43, @org.jetbrains.annotations.NotNull final md0.f40 r44, wz2.EnumC81214a r45, uz2.EnumC76865f r46, vz2.AbstractC78634e r47, boolean r48, ah1.ChoreographyConfig r49, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r50, java.lang.String r51, java.lang.String r52, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r53, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r54, @org.jetbrains.annotations.NotNull final ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r57, androidx.compose.runtime.InterfaceC3048a r58, final int r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui2.C75777v1.m237420b(md0.u40, md0.ug2, java.lang.String, boolean, md0.xa3, md0.f40, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, ui2.l0, ma.w0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m237421c(ContextInput contextInput, OffersInquiryFormInput offersInquiryFormInput, String str, boolean z14, xa3 xa3Var, f40 f40Var, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z15, ChoreographyConfig choreographyConfig, Function3 function3, String str2, String str3, Modifier modifier, OffersInquiryDataProvider offersInquiryDataProvider, AbstractC46506w0 abstractC46506w0, Function1 function1, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m237420b(contextInput, offersInquiryFormInput, str, z14, xa3Var, f40Var, enumC81214a, enumC76865f, abstractC78634e, z15, choreographyConfig, function3, str2, str3, modifier, offersInquiryDataProvider, abstractC46506w0, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
