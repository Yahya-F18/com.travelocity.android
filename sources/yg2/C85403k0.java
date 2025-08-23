package yg2;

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
import p556qy.PropertyOffersQuery;
import p658v0.C76975c;
import s72.UISPrimePageIdentity;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PropertyOffers.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aù\u0002\u00100\u001a\u00020$2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00042\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00042\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010!\u001a\u00020 2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\"2\b\b\u0002\u0010&\u001a\u00020\u00022\b\b\u0002\u0010'\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020$0\"2\b\u0010/\u001a\u0004\u0018\u00010.H\u0007¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/jx2;", "productIdentifier", "Lmd0/w23;", "searchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/m33;", "travelAdTrackingInfo", "Lmd0/t83;", "searchOffer", "referrer", "Lmd0/q13;", "marketing", "", "includeCategorizedListings", "includeLodgingOffersPriceDetails", "includeFallback", "includeUnits", "includeAllOffersInclude", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "allowPartialSuccess", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Landroidx/compose/ui/Modifier;", "modifier", "Lyg2/d;", "config", "Lyg2/g0;", "launchExternal", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "b", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZZLma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lyg2/d;Lkotlin/jvm/functions/Function1;Ls72/s;Landroidx/compose/runtime/a;IIII)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yg2.k0 */
/* loaded from: classes19.dex */
public final class C85403k0 {

    /* compiled from: QueryComponents_PropertyOffers.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.QueryComponents_PropertyOffersKt$PropertyOffers$1$1", m123675f = "QueryComponents_PropertyOffers.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yg2.k0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f352479d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyOffersQuery.Data> f352480e;

        /* renamed from: f */
        public final /* synthetic */ PropertyOffersQuery f352481f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f352482g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f352483h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f352484i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyOffersQuery.Data> interfaceC0087n, PropertyOffersQuery c63390j, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f352480e = interfaceC0087n;
            this.f352481f = c63390j;
            this.f352482g = enumC81214a;
            this.f352483h = enumC76865f;
            this.f352484i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f352480e, this.f352481f, this.f352482g, this.f352483h, this.f352484i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f352479d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f352480e.mo242w(this.f352481f, this.f352482g, this.f352483h, false, this.f352484i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PropertyOffers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg2.k0$b */
    public static final class b implements Function3<AbstractC76863d<? extends PropertyOffersQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f352485d;

        /* renamed from: e */
        public final /* synthetic */ String f352486e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<PropertyOffersQuery.Data>> f352487f;

        /* renamed from: g */
        public final /* synthetic */ LodgingPropertyOffersConfig f352488g;

        /* renamed from: h */
        public final /* synthetic */ Function3<Throwable, InterfaceC3048a, Integer, Unit> f352489h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC85395g0, Unit> f352490i;

        /* renamed from: j */
        public final /* synthetic */ UISPrimePageIdentity f352491j;

        /* compiled from: QueryComponents_PropertyOffers.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: yg2.k0$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyOffersQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<PropertyOffersQuery.Data> f352492d;

            /* renamed from: e */
            public final /* synthetic */ LodgingPropertyOffersConfig f352493e;

            /* renamed from: f */
            public final /* synthetic */ Function3<Throwable, InterfaceC3048a, Integer, Unit> f352494f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC85395g0, Unit> f352495g;

            /* renamed from: h */
            public final /* synthetic */ UISPrimePageIdentity f352496h;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<PropertyOffersQuery.Data> abstractC76863d, LodgingPropertyOffersConfig lodgingPropertyOffersConfig, Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function1<? super AbstractC85395g0, Unit> function1, UISPrimePageIdentity uISPrimePageIdentity) {
                this.f352492d = abstractC76863d;
                this.f352493e = lodgingPropertyOffersConfig;
                this.f352494f = function3;
                this.f352495g = function1;
                this.f352496h = uISPrimePageIdentity;
            }

            /* renamed from: a */
            public final void m268386a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertyOffersQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                    C3049b.m12472S(1751620754, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyOffers.<anonymous>.<anonymous> (QueryComponents_PropertyOffers.kt:139)");
                }
                C85387c0.m268306O(this.f352492d, modifier, this.f352493e, this.f352494f, this.f352495g, this.f352496h, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112) | (UISPrimePageIdentity.f272094d << 15), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyOffersQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m268386a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, String str, InterfaceC53426d3<? extends AbstractC76863d<PropertyOffersQuery.Data>> interfaceC53426d3, LodgingPropertyOffersConfig lodgingPropertyOffersConfig, Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function1<? super AbstractC85395g0, Unit> function1, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f352485d = modifier;
            this.f352486e = str;
            this.f352487f = interfaceC53426d3;
            this.f352488g = lodgingPropertyOffersConfig;
            this.f352489h = function3;
            this.f352490i = function1;
            this.f352491j = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m268385a(AbstractC76863d<PropertyOffersQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(8575398, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyOffers.<anonymous> (QueryComponents_PropertyOffers.kt:138)");
            }
            C33413b.m99013b(this.f352485d, true, this.f352486e, null, this.f352487f, C76975c.m241308e(1751620754, true, new a(result, this.f352488g, this.f352489h, this.f352490i, this.f352491j), interfaceC3048a, 54), interfaceC3048a, 196656, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends PropertyOffersQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m268385a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PropertyOffers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg2.k0$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyOffersQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PropertyOffersQuery.Data> f352497d;

        /* renamed from: e */
        public final /* synthetic */ LodgingPropertyOffersConfig f352498e;

        /* renamed from: f */
        public final /* synthetic */ Function3<Throwable, InterfaceC3048a, Integer, Unit> f352499f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC85395g0, Unit> f352500g;

        /* renamed from: h */
        public final /* synthetic */ UISPrimePageIdentity f352501h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<PropertyOffersQuery.Data> abstractC76863d, LodgingPropertyOffersConfig lodgingPropertyOffersConfig, Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function1<? super AbstractC85395g0, Unit> function1, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f352497d = abstractC76863d;
            this.f352498e = lodgingPropertyOffersConfig;
            this.f352499f = function3;
            this.f352500g = function1;
            this.f352501h = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m268387a(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<PropertyOffersQuery.Data>> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(1767464518, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyoffers.PropertyOffers.<anonymous> (QueryComponents_PropertyOffers.kt:146)");
            }
            C85387c0.m268306O(this.f352497d, modifier, this.f352498e, this.f352499f, this.f352500g, this.f352501h, interfaceC3048a, AbstractC76863d.f311893d | ((i14 << 3) & 112) | (UISPrimePageIdentity.f272094d << 15), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends PropertyOffersQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m268387a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:487:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m268383b(md0.ContextInput r39, @org.jetbrains.annotations.NotNull final java.lang.String r40, ma.AbstractC46506w0<md0.ProductIdentifierInput> r41, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r42, ma.AbstractC46506w0<md0.ShoppingContextInput> r43, ma.AbstractC46506w0<md0.PropertyTravelAdTrackingInfoInput> r44, ma.AbstractC46506w0<md0.SearchOfferInput> r45, ma.AbstractC46506w0<java.lang.String> r46, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r47, final boolean r48, final boolean r49, ma.AbstractC46506w0<java.lang.Boolean> r50, ma.AbstractC46506w0<java.lang.Boolean> r51, ma.AbstractC46506w0<java.lang.Boolean> r52, wz2.EnumC81214a r53, uz2.EnumC76865f r54, vz2.AbstractC78634e r55, boolean r56, boolean r57, ah1.ChoreographyConfig r58, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r59, java.lang.String r60, java.lang.String r61, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r62, @org.jetbrains.annotations.NotNull final yg2.LodgingPropertyOffersConfig r63, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super yg2.AbstractC85395g0, kotlin.Unit> r64, final s72.UISPrimePageIdentity r65, androidx.compose.runtime.InterfaceC3048a r66, final int r67, final int r68, final int r69, final int r70) {
        /*
            Method dump skipped, instructions count: 2209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yg2.C85403k0.m268383b(md0.u40, java.lang.String, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, boolean, boolean, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, androidx.compose.ui.Modifier, yg2.d, kotlin.jvm.functions.Function1, s72.s, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m268384c(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, boolean z14, boolean z15, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z16, boolean z17, ChoreographyConfig choreographyConfig, Function3 function3, String str2, String str3, Modifier modifier, LodgingPropertyOffersConfig lodgingPropertyOffersConfig, Function1 function1, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m268383b(contextInput, str, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, z14, z15, abstractC46506w08, abstractC46506w09, abstractC46506w010, enumC81214a, enumC76865f, abstractC78634e, z16, z17, choreographyConfig, function3, str2, str3, modifier, lodgingPropertyOffersConfig, function1, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
