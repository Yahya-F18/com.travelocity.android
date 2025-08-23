package sg2;

import a03.InterfaceC0087n;
import ah1.ChoreographyConfig;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.C4124p0;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import du3.C23268a;
import ig2.PropertyUnitCategorizationFeatureConfig;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyTravelAdTrackingInfoInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p556qy.PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery;
import p662v4.C77249d;
import rz2.C66892f0;
import s72.UISPrimePageIdentity;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import w12.EnumC78671a;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyUnitCategorizationRapidInnovationWrapper.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aõ\u0002\u0010.\u001a\u00020#2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0006\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u001f2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0006\u0010&\u001a\u00020%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#0!2\u001e\u0010+\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020#0)2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0004\b.\u0010/\u001aõ\u0002\u00100\u001a\u00020#2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0006\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010 \u001a\u00020\u001f2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0006\u0010&\u001a\u00020%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020#0!2\u001e\u0010+\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020#0)2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0007¢\u0006\u0004\b0\u0010/\u001aÚ\u0001\u00107\u001a\u00020#2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00022\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00022\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00022\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00022\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00122)\u00106\u001a%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u000202\u0018\u000101¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020#0!H\u0003¢\u0006\u0004\b7\u00108\u001a\u0013\u0010:\u001a\u00020\u0012*\u000209H\u0002¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010<\u001a\u00020\u0012*\u000209H\u0002¢\u0006\u0004\b<\u0010;¨\u0006="}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "Lmd0/q13;", "marketing", "Lmd0/jx2;", "productIdentifier", "", "propertyId", "referrer", "Lmd0/w23;", "searchCriteria", "Lmd0/t83;", "searchOffer", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/m33;", "travelAdTrackingInfo", "", "includeCategorizedListings", "includeLodgingOffersPriceDetails", "includeFallback", "includeUnits", "includeAllOffersInclude", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "enableAutoPersistedQueries", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "", "", "onError", "Lig2/w6;", SatelliteFeatureConfigManager.PREFS_FILE_NAME, "Lrf2/e0;", "interaction", "Lkotlin/Function3;", "Lsy/np;", "onSuccess", "Ls72/s;", "oneKeyLoyaltyBannerPageIdentity", "e", "(Lmd0/u40;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZZLma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLah1/d;Lkotlin/jvm/functions/Function3;Lig2/w6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Ls72/s;Landroidx/compose/runtime/a;IIII)V", "g", "Luz2/d;", "Lqy/k$b;", "Lkotlin/ParameterName;", "name", "state", "onStateChanged", "j", "(Lmd0/u40;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/o;", "l", "(Ltz2/o;)Z", "m", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sg2.f */
/* loaded from: classes19.dex */
public final class C68680f {

    /* compiled from: PropertyUnitCategorizationRapidInnovationWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.rapidinnovation.PropertyUnitCategorizationRapidInnovationWrapperKt$UpgradeNudgesStateCollector$1$1", m123675f = "PropertyUnitCategorizationRapidInnovationWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sg2.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275267d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> f275268e;

        /* renamed from: f */
        public final /* synthetic */ PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery f275269f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f275270g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f275271h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> interfaceC0087n, PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery c63391k, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f275268e = interfaceC0087n;
            this.f275269f = c63391k;
            this.f275270g = enumC81214a;
            this.f275271h = enumC76865f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f275268e, this.f275269f, this.f275270g, this.f275271h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f275267d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f275268e.mo242w(this.f275269f, this.f275270g, this.f275271h, false, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyUnitCategorizationRapidInnovationWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.rapidinnovation.PropertyUnitCategorizationRapidInnovationWrapperKt$UpgradeNudgesStateCollector$2$1", m123675f = "PropertyUnitCategorizationRapidInnovationWrapper.kt", m123676l = {312}, m123677m = "invokeSuspend")
    /* renamed from: sg2.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275272d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC4126q f275273e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0087n<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> f275274f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data>, Unit> f275275g;

        /* compiled from: PropertyUnitCategorizationRapidInnovationWrapper.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.rapidinnovation.PropertyUnitCategorizationRapidInnovationWrapperKt$UpgradeNudgesStateCollector$2$1$1", m123675f = "PropertyUnitCategorizationRapidInnovationWrapper.kt", m123676l = {313}, m123677m = "invokeSuspend")
        /* renamed from: sg2.f$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f275276d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC0087n<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> f275277e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data>, Unit> f275278f;

            /* compiled from: PropertyUnitCategorizationRapidInnovationWrapper.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: sg2.f$b$a$a, reason: collision with other inner class name */
            public static final class C90127a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ Function1<AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data>, Unit> f275279d;

                /* JADX WARN: Multi-variable type inference failed */
                public C90127a(Function1<? super AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data>, Unit> function1) {
                    this.f275279d = function1;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                    this.f275279d.invoke(abstractC76863d);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC0087n<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> interfaceC0087n, Function1<? super AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data>, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f275277e = interfaceC0087n;
                this.f275278f = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f275277e, this.f275278f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f275276d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5605i0 state = this.f275277e.getState();
                    C90127a c90127a = new C90127a(this.f275278f);
                    this.f275276d = 1;
                    if (state.collect(c90127a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC4126q abstractC4126q, InterfaceC0087n<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data> interfaceC0087n, Function1<? super AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data>, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f275273e = abstractC4126q;
            this.f275274f = interfaceC0087n;
            this.f275275g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f275273e, this.f275274f, this.f275275g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f275272d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC4126q abstractC4126q = this.f275273e;
                AbstractC4126q.b bVar = AbstractC4126q.b.STARTED;
                a aVar = new a(this.f275274f, this.f275275g, null);
                this.f275272d = 1;
                if (C4124p0.m18741a(abstractC4126q, bVar, aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:396:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214691e(md0.ContextInput r33, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r34, ma.AbstractC46506w0<md0.ProductIdentifierInput> r35, @org.jetbrains.annotations.NotNull final java.lang.String r36, ma.AbstractC46506w0<java.lang.String> r37, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r38, ma.AbstractC46506w0<md0.SearchOfferInput> r39, ma.AbstractC46506w0<md0.ShoppingContextInput> r40, ma.AbstractC46506w0<md0.PropertyTravelAdTrackingInfoInput> r41, final boolean r42, final boolean r43, ma.AbstractC46506w0<java.lang.Boolean> r44, ma.AbstractC46506w0<java.lang.Boolean> r45, ma.AbstractC46506w0<java.lang.Boolean> r46, wz2.EnumC81214a r47, uz2.EnumC76865f r48, vz2.AbstractC78634e r49, boolean r50, ah1.ChoreographyConfig r51, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final ig2.PropertyUnitCategorizationFeatureConfig r53, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super sy.PropertyUnitCategorization, kotlin.Unit> r55, s72.UISPrimePageIdentity r56, androidx.compose.runtime.InterfaceC3048a r57, final int r58, final int r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg2.C68680f.m214691e(md0.u40, ma.w0, ma.w0, java.lang.String, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, boolean, boolean, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, ig2.w6, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, s72.s, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m214692f(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, String str, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, boolean z14, boolean z15, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z16, ChoreographyConfig choreographyConfig, Function3 function3, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function1 function1, Function3 function32, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m214691e(contextInput, abstractC46506w0, abstractC46506w02, str, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, z14, z15, abstractC46506w08, abstractC46506w09, abstractC46506w010, enumC81214a, enumC76865f, abstractC78634e, z16, choreographyConfig, function3, propertyUnitCategorizationFeatureConfig, function1, function32, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:414:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214693g(md0.ContextInput r34, ma.AbstractC46506w0<md0.PropertyMarketingInfoInput> r35, ma.AbstractC46506w0<md0.ProductIdentifierInput> r36, @org.jetbrains.annotations.NotNull final java.lang.String r37, ma.AbstractC46506w0<java.lang.String> r38, ma.AbstractC46506w0<md0.PropertySearchCriteriaInput> r39, ma.AbstractC46506w0<md0.SearchOfferInput> r40, ma.AbstractC46506w0<md0.ShoppingContextInput> r41, ma.AbstractC46506w0<md0.PropertyTravelAdTrackingInfoInput> r42, final boolean r43, final boolean r44, ma.AbstractC46506w0<java.lang.Boolean> r45, ma.AbstractC46506w0<java.lang.Boolean> r46, ma.AbstractC46506w0<java.lang.Boolean> r47, wz2.EnumC81214a r48, uz2.EnumC76865f r49, vz2.AbstractC78634e r50, boolean r51, ah1.ChoreographyConfig r52, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r53, @org.jetbrains.annotations.NotNull final ig2.PropertyUnitCategorizationFeatureConfig r54, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r55, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super sy.PropertyUnitCategorization, kotlin.Unit> r56, s72.UISPrimePageIdentity r57, androidx.compose.runtime.InterfaceC3048a r58, final int r59, final int r60, final int r61, final int r62) {
        /*
            Method dump skipped, instructions count: 1679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg2.C68680f.m214693g(md0.u40, ma.w0, ma.w0, java.lang.String, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, boolean, boolean, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, ah1.d, kotlin.jvm.functions.Function3, ig2.w6, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, s72.s, androidx.compose.runtime.a, int, int, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m214694h(InterfaceC53449i1 interfaceC53449i1, AbstractC76863d abstractC76863d) {
        interfaceC53449i1.setValue(abstractC76863d);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m214695i(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, String str, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, boolean z14, boolean z15, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z16, ChoreographyConfig choreographyConfig, Function3 function3, PropertyUnitCategorizationFeatureConfig propertyUnitCategorizationFeatureConfig, Function1 function1, Function3 function32, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m214693g(contextInput, abstractC46506w0, abstractC46506w02, str, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, z14, z15, abstractC46506w08, abstractC46506w09, abstractC46506w010, enumC81214a, enumC76865f, abstractC78634e, z16, choreographyConfig, function3, propertyUnitCategorizationFeatureConfig, function1, function32, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m214696j(final ContextInput contextInput, final AbstractC46506w0<PropertyMarketingInfoInput> abstractC46506w0, final AbstractC46506w0<ProductIdentifierInput> abstractC46506w02, final String str, final AbstractC46506w0<String> abstractC46506w03, final AbstractC46506w0<PropertySearchCriteriaInput> abstractC46506w04, final AbstractC46506w0<SearchOfferInput> abstractC46506w05, final AbstractC46506w0<ShoppingContextInput> abstractC46506w06, final AbstractC46506w0<PropertyTravelAdTrackingInfoInput> abstractC46506w07, final EnumC81214a enumC81214a, final EnumC76865f enumC76865f, final AbstractC78634e abstractC78634e, final boolean z14, final Function1<? super AbstractC76863d<PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery.Data>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        Object c63391k;
        int i18;
        int i19;
        int i24;
        InterfaceC3048a interfaceC3048a2;
        PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery c63391k2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1733113043);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(contextInput) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w02) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w03) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w04) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w05) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w06) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w07) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC81214a) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(enumC76865f) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 |= (i15 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC78634e) : interfaceC3048aMo12172C.mo12203Q(abstractC78634e) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        int i25 = i17;
        if ((i16 & 306783379) == 306783378 && (i25 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1733113043, i16, i25, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.rapidinnovation.UpgradeNudgesStateCollector (PropertyUnitCategorizationRapidInnovationWrapper.kt:267)");
            }
            interfaceC3048aMo12172C.mo12271u(1516095652);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(contextInput) | interfaceC3048aMo12172C.mo12268t(abstractC46506w0) | interfaceC3048aMo12172C.mo12268t(abstractC46506w02) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12268t(abstractC46506w03) | interfaceC3048aMo12172C.mo12268t(abstractC46506w04) | interfaceC3048aMo12172C.mo12268t(abstractC46506w05) | interfaceC3048aMo12172C.mo12268t(abstractC46506w06) | interfaceC3048aMo12172C.mo12268t(abstractC46506w07);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                i18 = i16;
                i19 = i25;
                i24 = 2048;
                c63391k = new PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery(contextInput, abstractC46506w0, abstractC46506w02, str, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07);
                interfaceC3048aMo12172C.mo12187I(c63391k);
            } else {
                i19 = i25;
                i18 = i16;
                c63391k = objMo12199O;
                i24 = 2048;
            }
            PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery c63391k3 = (PropertyOffersRoomsAndRatesUpgradeNudgeRoomQuery) c63391k;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            InterfaceC0087n interfaceC0087nM209700y = C66892f0.m209700y(abstractC78634e, false, z14, interfaceC3048a2, AbstractC78634e.f322198a | 48 | ((i19 >> 3) & 14) | (i19 & 896), 0);
            interfaceC3048a2.mo12271u(1516125765);
            boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC0087nM209700y) | interfaceC3048a2.mo12203Q(c63391k3) | ((i18 & 1879048192) == 536870912) | ((i19 & 14) == 4);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(interfaceC0087nM209700y, c63391k3, enumC81214a, enumC76865f, null);
                c63391k2 = c63391k3;
                interfaceC3048a2.mo12187I(objMo12199O2);
            } else {
                c63391k2 = c63391k3;
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167426f(c63391k2, interfaceC0087nM209700y, (Function2) objMo12199O2, interfaceC3048a2, 0);
            AbstractC4126q lifecycle = ((InterfaceC4149x) interfaceC3048a2.mo12231e(C77249d.m242502a())).getLifecycle();
            interfaceC3048a2.mo12271u(1516136046);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(lifecycle) | interfaceC3048a2.mo12203Q(interfaceC0087nM209700y) | ((i19 & 7168) == i24);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new b(lifecycle, interfaceC0087nM209700y, function1, null);
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167426f(lifecycle, interfaceC0087nM209700y, (Function2) objMo12199O3, interfaceC3048a2, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sg2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68680f.m214697k(contextInput, abstractC46506w0, abstractC46506w02, str, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, enumC81214a, enumC76865f, abstractC78634e, z14, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m214697k(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, String str, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214696j(contextInput, abstractC46506w0, abstractC46506w02, str, abstractC46506w03, abstractC46506w04, abstractC46506w05, abstractC46506w06, abstractC46506w07, enumC81214a, enumC76865f, abstractC78634e, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final boolean m214698l(AbstractC74583o abstractC74583o) {
        return abstractC74583o.resolveExperiment(EnumC78671a.f322552o3.getId()).isControl();
    }

    /* renamed from: m */
    public static final boolean m214699m(AbstractC74583o abstractC74583o) {
        return !abstractC74583o.resolveExperiment(EnumC78671a.f322548n3.getId()).isControl();
    }
}
