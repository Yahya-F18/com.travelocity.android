package ig2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.flights.shared.FlightsConstants;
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
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import p556qy.AndroidPropertyOffersPropertyInfoQuery;
import p556qy.PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery;
import p658v0.C76975c;
import rf2.AbstractC65360e0;
import s72.UISPrimePageIdentity;
import sy.PropertyUnitCategorization;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PropertyUnitCategorization.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0097\u0003\u00103\u001a\u00020#2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0006\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u001f2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\b\b\u0002\u0010%\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020#0!2\u001e\u0010-\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020#0+2\b\u0010/\u001a\u0004\u0018\u00010.2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0007¢\u0006\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/q13;", "marketing", "Lmd0/jx2;", "productIdentifier", "", "propertyId", "referrer", "Lmd0/w23;", "searchCriteria", "Lmd0/t83;", "searchOffer", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/m33;", "travelAdTrackingInfo", "", "includeCategorizedListings", "includeLodgingOffersPriceDetails", "includeFallback", "includeUnits", "includeAllOffersInclude", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Lig2/w6;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lrf2/e0;", "interaction", "Lkotlin/Function3;", "Lsy/np;", "onSuccess", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "Luz2/d;", "Lqy/k$b;", "upgradeNudgesResult", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZZLma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lig2/w6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Ls72/s;Luz2/d;Landroidx/compose/runtime/a;IIII)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.i7 */
/* loaded from: classes19.dex */
public final class C34325i7 {

    /* compiled from: QueryComponents_PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.QueryComponents_PropertyUnitCategorizationKt$PropertyUnitCategorization$1$1", m123675f = "QueryComponents_PropertyUnitCategorization.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ig2.i7$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f130477d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<AndroidPropertyOffersPropertyInfoQuery.Data> f130478e;

        /* renamed from: f */
        public final /* synthetic */ AndroidPropertyOffersPropertyInfoQuery f130479f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f130480g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f130481h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f130482i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<AndroidPropertyOffersPropertyInfoQuery.Data> interfaceC0087n, AndroidPropertyOffersPropertyInfoQuery androidPropertyOffersPropertyInfoQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f130478e = interfaceC0087n;
            this.f130479f = androidPropertyOffersPropertyInfoQuery;
            this.f130480g = enumC81214a;
            this.f130481h = enumC76865f;
            this.f130482i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f130478e, this.f130479f, this.f130480g, this.f130481h, this.f130482i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f130477d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f130478e.mo242w(this.f130479f, this.f130480g, this.f130481h, false, this.f130482i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.i7$b */
    public static final class b implements Function3<AbstractC76863d<? extends AndroidPropertyOffersPropertyInfoQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f130483d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data>> f130484e;

        /* renamed from: f */
        public final /* synthetic */ String f130485f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f130486g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC46506w0<ProductIdentifierInput> f130487h;

        /* renamed from: i */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f130488i;

        /* renamed from: j */
        public final /* synthetic */ d f130489j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f130490k;

        /* renamed from: l */
        public final /* synthetic */ Function3<String, Boolean, PropertyUnitCategorization, Unit> f130491l;

        /* renamed from: m */
        public final /* synthetic */ UISPrimePageIdentity f130492m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> f130493n;

        /* compiled from: QueryComponents_PropertyUnitCategorization.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ig2.i7$b$a */
        public static final class a implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidPropertyOffersPropertyInfoQuery.Data>>, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> f130494d;

            /* renamed from: e */
            public final /* synthetic */ String f130495e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f130496f;

            /* renamed from: g */
            public final /* synthetic */ AbstractC46506w0<ProductIdentifierInput> f130497g;

            /* renamed from: h */
            public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f130498h;

            /* renamed from: i */
            public final /* synthetic */ d f130499i;

            /* renamed from: j */
            public final /* synthetic */ Function1<AbstractC65360e0, Unit> f130500j;

            /* renamed from: k */
            public final /* synthetic */ Function3<String, Boolean, PropertyUnitCategorization, Unit> f130501k;

            /* renamed from: l */
            public final /* synthetic */ UISPrimePageIdentity f130502l;

            /* renamed from: m */
            public final /* synthetic */ AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> f130503m;

            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> abstractC76863d, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC46506w0<ProductIdentifierInput> abstractC46506w02, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, d dVar, Function1<? super AbstractC65360e0, Unit> function1, Function3<? super String, ? super Boolean, ? super PropertyUnitCategorization, Unit> function3, UISPrimePageIdentity uISPrimePageIdentity, AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> abstractC76863d2) {
                this.f130494d = abstractC76863d;
                this.f130495e = str;
                this.f130496f = abstractC46506w0;
                this.f130497g = abstractC46506w02;
                this.f130498h = propertyUnitCategorizationFeatureConfig;
                this.f130499i = dVar;
                this.f130500j = function1;
                this.f130501k = function3;
                this.f130502l = uISPrimePageIdentity;
                this.f130503m = abstractC76863d2;
            }

            /* renamed from: a */
            public final void m102175a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
                Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
                if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(95990663, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyUnitCategorization.<anonymous>.<anonymous> (QueryComponents_PropertyUnitCategorization.kt:158)");
                }
                AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> abstractC76863d = this.f130494d;
                String str = this.f130495e;
                AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.f130496f;
                AbstractC46506w0<ProductIdentifierInput> abstractC46506w02 = this.f130497g;
                PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig = this.f130498h;
                d dVar = this.f130499i;
                Function1<AbstractC65360e0, Unit> function1 = this.f130500j;
                Function3<String, Boolean, PropertyUnitCategorization, Unit> function3 = this.f130501k;
                UISPrimePageIdentity uISPrimePageIdentity = this.f130502l;
                AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> abstractC76863d2 = this.f130503m;
                int i15 = AbstractC76863d.f311893d;
                C34457u3.m102453V1(abstractC76863d, str, abstractC46506w0, abstractC46506w02, propertyUnitCategorizationFeatureConfig, dVar, function1, function3, uISPrimePageIdentity, abstractC76863d2, interfaceC3048a, (UISPrimePageIdentity.f272094d << 24) | i15 | (i15 << 27), 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidPropertyOffersPropertyInfoQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
                m102175a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, InterfaceC53426d3<? extends AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data>> interfaceC53426d3, String str2, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC46506w0<ProductIdentifierInput> abstractC46506w02, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, d dVar, Function1<? super AbstractC65360e0, Unit> function1, Function3<? super String, ? super Boolean, ? super PropertyUnitCategorization, Unit> function3, UISPrimePageIdentity uISPrimePageIdentity, AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> abstractC76863d) {
            this.f130483d = str;
            this.f130484e = interfaceC53426d3;
            this.f130485f = str2;
            this.f130486g = abstractC46506w0;
            this.f130487h = abstractC46506w02;
            this.f130488i = propertyUnitCategorizationFeatureConfig;
            this.f130489j = dVar;
            this.f130490k = function1;
            this.f130491l = function3;
            this.f130492m = uISPrimePageIdentity;
            this.f130493n = abstractC76863d;
        }

        /* renamed from: a */
        public final void m102174a(AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(772342683, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyUnitCategorization.<anonymous> (QueryComponents_PropertyUnitCategorization.kt:157)");
            }
            C33413b.m99013b(null, true, this.f130483d, null, this.f130484e, C76975c.m241308e(95990663, true, new a(result, this.f130485f, this.f130486g, this.f130487h, this.f130488i, this.f130489j, this.f130490k, this.f130491l, this.f130492m, this.f130493n), interfaceC3048a, 54), interfaceC3048a, 196656, 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends AndroidPropertyOffersPropertyInfoQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m102174a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PropertyUnitCategorization.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.i7$c */
    public static final class c implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidPropertyOffersPropertyInfoQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> f130504d;

        /* renamed from: e */
        public final /* synthetic */ String f130505e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<PropertySearchCriteriaInput> f130506f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<ProductIdentifierInput> f130507g;

        /* renamed from: h */
        public final /* synthetic */ PropertyUnitCategorizationFeatureConfig f130508h;

        /* renamed from: i */
        public final /* synthetic */ d f130509i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f130510j;

        /* renamed from: k */
        public final /* synthetic */ Function3<String, Boolean, PropertyUnitCategorization, Unit> f130511k;

        /* renamed from: l */
        public final /* synthetic */ UISPrimePageIdentity f130512l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> f130513m;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> abstractC76863d, String str, AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0, AbstractC46506w0<ProductIdentifierInput> abstractC46506w02, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, d dVar, Function1<? super AbstractC65360e0, Unit> function1, Function3<? super String, ? super Boolean, ? super PropertyUnitCategorization, Unit> function3, UISPrimePageIdentity uISPrimePageIdentity, AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> abstractC76863d2) {
            this.f130504d = abstractC76863d;
            this.f130505e = str;
            this.f130506f = abstractC46506w0;
            this.f130507g = abstractC46506w02;
            this.f130508h = propertyUnitCategorizationFeatureConfig;
            this.f130509i = dVar;
            this.f130510j = function1;
            this.f130511k = function3;
            this.f130512l = uISPrimePageIdentity;
            this.f130513m = abstractC76863d2;
        }

        /* renamed from: a */
        public final void m102176a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1739137083, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PropertyUnitCategorization.<anonymous> (QueryComponents_PropertyUnitCategorization.kt:165)");
            }
            AbstractC76863d<AndroidPropertyOffersPropertyInfoQuery.Data> abstractC76863d = this.f130504d;
            String str = this.f130505e;
            AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w0 = this.f130506f;
            AbstractC46506w0<ProductIdentifierInput> abstractC46506w02 = this.f130507g;
            PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig = this.f130508h;
            d dVar = this.f130509i;
            Function1<AbstractC65360e0, Unit> function1 = this.f130510j;
            Function3<String, Boolean, PropertyUnitCategorization, Unit> function3 = this.f130511k;
            UISPrimePageIdentity uISPrimePageIdentity = this.f130512l;
            AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> abstractC76863d2 = this.f130513m;
            int i15 = AbstractC76863d.f311893d;
            C34457u3.m102453V1(abstractC76863d, str, abstractC46506w0, abstractC46506w02, propertyUnitCategorizationFeatureConfig, dVar, function1, function3, uISPrimePageIdentity, abstractC76863d2, interfaceC3048a, (UISPrimePageIdentity.f272094d << 24) | i15 | (i15 << 27), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends AndroidPropertyOffersPropertyInfoQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m102176a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_PropertyUnitCategorization.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"ig2/i7$d", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.i7$d */
    public static final class d implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<AndroidPropertyOffersPropertyInfoQuery.Data> f130514a;

        /* renamed from: b */
        public final /* synthetic */ AndroidPropertyOffersPropertyInfoQuery f130515b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f130516c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f130517d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f130518e;

        public d(InterfaceC0087n<AndroidPropertyOffersPropertyInfoQuery.Data> interfaceC0087n, AndroidPropertyOffersPropertyInfoQuery androidPropertyOffersPropertyInfoQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f130514a = interfaceC0087n;
            this.f130515b = androidPropertyOffersPropertyInfoQuery;
            this.f130516c = enumC81214a;
            this.f130517d = viewMetadata;
            this.f130518e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f130514a.mo242w(this.f130515b, this.f130516c, fetchStrategy, true, this.f130517d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f130514a.mo242w(this.f130515b, this.f130516c, this.f130518e, true, this.f130517d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x08c0  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:503:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102172b(md0.ContextInput r41, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r42, ma.AbstractC46506w0<md0.ProductIdentifierInput> r43, @org.jetbrains.annotations.NotNull final java.lang.String r44, ma.AbstractC46506w0<java.lang.String> r45, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r46, ma.AbstractC46506w0<md0.SearchOfferInput> r47, ma.AbstractC46506w0<md0.ShoppingContextInput> r48, ma.AbstractC46506w0<md0.PropertyTravelAdTrackingInfoInput> r49, final boolean r50, final boolean r51, ma.AbstractC46506w0<java.lang.Boolean> r52, ma.AbstractC46506w0<java.lang.Boolean> r53, ma.AbstractC46506w0<java.lang.Boolean> r54, wz2.EnumC81214a r55, uz2.EnumC76865f r56, vz2.AbstractC78634e r57, boolean r58, ah1.ChoreographyConfig r59, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r60, java.lang.String r61, java.lang.String r62, @org.jetbrains.annotations.NotNull final ig2.PropertyUnitCategorizationFeatureConfig r63, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r64, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super sy.PropertyUnitCategorization, kotlin.Unit> r65, final s72.UISPrimePageIdentity r66, final uz2.AbstractC76863d<p556qy.PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> r67, androidx.compose.runtime.InterfaceC3048a r68, final int r69, final int r70, final int r71, final int r72) {
        /*
            Method dump skipped, instructions count: 2321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34325i7.m102172b(md0.u40, ma.w0, ma.w0, java.lang.String, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, boolean, boolean, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, ig2.w6, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, s72.s, uz2.d, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m102173c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, String str, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, boolean z14, boolean z15, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z16, ChoreographyConfig choreographyConfig, Function3 function3, String str2, String str3, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function1 function1, Function3 function32, UISPrimePageIdentity uISPrimePageIdentity, AbstractC76863d abstractC76863d, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m102172b(contextInput, abstractC46506w0, abstractC46506w02, str, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, z14, z15, abstractC46506w08, abstractC46506w09, abstractC46506w010, enumC81214a, enumC76865f, abstractC78634e, z16, choreographyConfig, function3, str2, str3, propertyUnitCategorizationFeatureConfig, function1, function32, uISPrimePageIdentity, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
