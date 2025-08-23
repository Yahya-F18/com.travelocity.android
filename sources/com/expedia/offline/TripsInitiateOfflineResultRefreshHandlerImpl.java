package com.expedia.offline;

import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookings.services.template.TemplateRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.offline.OfflineResult;
import com.expedia.offline.models.OfflineTrip;
import com.expedia.offline.models.OfflineTripItem;
import com.expedia.offline.models.TripsForOfflineView;
import com.expedia.offline.models.TripsForOfflineViewData;
import com.expedia.offline.models.TripsForOfflineViewError;
import com.expedia.offline.template.OfflineTripsTemplateManager;
import com.expedia.offline.util.OfflineNetworkUtil;
import com.expedia.trips.legacy.TripTemplateBlockState;
import com.expedia.trips.template.block.TripsTemplateBlocks;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import o80.SharedUIAndroid_TripsForOfflineViewQuery;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import q80.BookedTrip;
import q80.TripsForOfflineViewFailure;
import q80.TripsForOfflineViewSuccess;
import sw3.AbstractC70099b;
import sw3.C70105e;
import sw3.C70127v;
import uz2.AbstractC76863d;
import xj0.C83039b;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001YBM\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020#2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J%\u00101\u001a\u00020#2\f\u00100\u001a\b\u0012\u0004\u0012\u00020)0/2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b1\u00102J*\u00108\u001a\u0004\u0018\u0001072\u0006\u00104\u001a\u0002032\u0006\u0010,\u001a\u00020+2\u0006\u00106\u001a\u000205H\u0082@¢\u0006\u0004\b8\u00109J\"\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00104\u001a\u0002032\u0006\u0010,\u001a\u00020+H\u0082@¢\u0006\u0004\b;\u0010<J \u0010?\u001a\u00020#2\u0006\u0010=\u001a\u0002072\u0006\u0010>\u001a\u000203H\u0082@¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u0010\u0010E\u001a\u00020DH\u0096@¢\u0006\u0004\bE\u0010FJ\u001b\u0010J\u001a\u00020D2\n\u0010G\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0000¢\u0006\u0004\bH\u0010IJ#\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\u0010G\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0000¢\u0006\u0004\bK\u0010LJ\u0017\u0010P\u001a\u00020D2\u0006\u0010\u0015\u001a\u00020\u0017H\u0000¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010SR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010UR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010VR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010WR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010X¨\u0006Z"}, m122960d2 = {"Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandlerImpl;", "Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandler;", "Lcom/expedia/offline/TripsOfflineDataFetchHandler;", "legacyTripsOfflineDataFetchHandler", "Lcom/expedia/bookings/services/template/TemplateRepo;", "bexTemplateRepo", "Lxj0/b;", "remoteTemplateDataSource", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/offline/template/OfflineTripsTemplateManager;", "refreshTripsTemplateHandler", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "offlineUtil", "Lxv3/o0;", "backgroundScope", "<init>", "(Lcom/expedia/offline/TripsOfflineDataFetchHandler;Lcom/expedia/bookings/services/template/TemplateRepo;Lxj0/b;Lcom/expedia/bookings/platformfeatures/user/UserState;Lcom/expedia/offline/template/OfflineTripsTemplateManager;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/offline/util/OfflineNetworkUtil;Lxv3/o0;)V", "Lo80/a$b;", "data", "Luz2/d;", "Lcom/expedia/offline/models/TripsForOfflineView;", "processResult", "(Lo80/a$b;)Luz2/d;", "Lq80/j;", ReqResponseLog.KEY_RESPONSE, "Lcom/expedia/offline/models/TripsForOfflineViewData;", "adaptTripsForOfflineViewSuccessModel", "(Lq80/j;)Lcom/expedia/offline/models/TripsForOfflineViewData;", "Lq80/f;", "Lcom/expedia/offline/models/TripsForOfflineViewError;", "adaptTripsForOfflineViewFailureModel", "(Lq80/f;)Lcom/expedia/offline/models/TripsForOfflineViewError;", "", "fetchTripsList", "()V", "success", "manageFetchTrips", "(Lcom/expedia/offline/models/TripsForOfflineViewData;)V", "Lcom/expedia/offline/models/OfflineTrip;", UrlParamsAndKeys.tripParam, "", "userId", "fetchTripItems", "(Lcom/expedia/offline/models/OfflineTrip;Ljava/lang/String;)V", "", "trips", "fetchAllTrips", "(Ljava/util/List;Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "Lcom/expedia/trips/template/TripsScreen;", "screen", "Lcom/expedia/bookings/data/template/Template;", "fetchTemplate", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Ljava/lang/String;Lcom/expedia/trips/template/TripsScreen;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/eg/android/core/template/models/TemplateResponse;", "fetchTemplateFromCoreRepo", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "template", "tripsViewArgs", "manageTemplate", "(Lcom/expedia/bookings/data/template/Template;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldStopRefresh", "()Z", "Lcom/expedia/offline/OfflineResult;", "initiateOfflineResultRefresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "getOfflineResult$trips_release", "(Luz2/d;)Lcom/expedia/offline/OfflineResult;", "getOfflineResult", "onResult$trips_release", "(Luz2/d;)Luz2/d;", "onResult", "handleSuccess$trips_release", "(Lcom/expedia/offline/models/TripsForOfflineView;)Lcom/expedia/offline/OfflineResult;", "handleSuccess", "Lcom/expedia/offline/TripsOfflineDataFetchHandler;", "Lcom/expedia/bookings/services/template/TemplateRepo;", "Lxj0/b;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "Lcom/expedia/offline/template/OfflineTripsTemplateManager;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/offline/util/OfflineNetworkUtil;", "Lxv3/o0;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsInitiateOfflineResultRefreshHandlerImpl implements TripsInitiateOfflineResultRefreshHandler {

    @NotNull
    private final InterfaceC84103o0 backgroundScope;

    @NotNull
    private final TemplateRepo bexTemplateRepo;

    @NotNull
    private final TripsOfflineDataFetchHandler legacyTripsOfflineDataFetchHandler;

    @NotNull
    private final OfflineNetworkUtil offlineUtil;

    @NotNull
    private final OfflineTripsTemplateManager refreshTripsTemplateHandler;

    @NotNull
    private final C83039b remoteTemplateDataSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UserState userState;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final AbstractC70099b json = C70127v.m218836b(null, new Function1() { // from class: com.expedia.offline.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TripsInitiateOfflineResultRefreshHandlerImpl.json$lambda$13((C70105e) obj);
        }
    }, 1, null);

    /* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/offline/TripsInitiateOfflineResultRefreshHandlerImpl$Companion;", "", "<init>", "()V", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/b;", "getJson", "()Lsw3/b;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AbstractC70099b getJson() {
            return TripsInitiateOfflineResultRefreshHandlerImpl.json;
        }

        private Companion() {
        }
    }

    /* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl", m123675f = "TripsInitiateOfflineResultRefreshHandler.kt", m123676l = {218, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE}, m123677m = "fetchTemplate")
    /* renamed from: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTemplate$1 */
    public static final class C163751 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C163751(Continuation<? super C163751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsInitiateOfflineResultRefreshHandlerImpl.this.fetchTemplate(null, null, null, this);
        }
    }

    /* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl", m123675f = "TripsInitiateOfflineResultRefreshHandler.kt", m123676l = {228}, m123677m = "fetchTemplateFromCoreRepo")
    /* renamed from: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTemplateFromCoreRepo$1 */
    public static final class C163761 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C163761(Continuation<? super C163761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsInitiateOfflineResultRefreshHandlerImpl.this.fetchTemplateFromCoreRepo(null, null, this);
        }
    }

    /* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripsList$1", m123675f = "TripsInitiateOfflineResultRefreshHandler.kt", m123676l = {141, 142, 145}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripsList$1 */
    public static final class C163781 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TripsViewArgs.Trips $args;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C163781(TripsViewArgs.Trips trips, String str, Continuation<? super C163781> continuation) {
            super(2, continuation);
            this.$args = trips;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsInitiateOfflineResultRefreshHandlerImpl.this.new C163781(this.$args, this.$userId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
        
            if (r1.manageTemplate(r8, r2, r7) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r8.fetchViews(r1, r7) == r0) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 3
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                kotlin.ResultKt.m122984b(r8)
                goto L6f
            L1e:
                kotlin.ResultKt.m122984b(r8)
                goto L46
            L22:
                kotlin.ResultKt.m122984b(r8)
                com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl r8 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.this
                com.expedia.bookings.tnl.TnLEvaluator r8 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.access$getTnLEvaluator$p(r8)
                com.expedia.bookings.data.tnl.TnLMVTValue r1 = com.expedia.bookings.data.tnl.TnLMVTValue.TRIP_LISTING_TEMPLATE_RENDERER_V2
                r5 = 0
                r6 = 0
                boolean r8 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariant$default(r8, r1, r5, r4, r6)
                if (r8 == 0) goto L57
                com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl r8 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.this
                com.expedia.bookings.androidcommon.navigation.TripsViewArgs$Trips r1 = r7.$args
                java.lang.String r2 = r7.$userId
                com.expedia.trips.template.TripsScreen r5 = com.expedia.trips.template.TripsScreen.TRIP_LIST
                r7.label = r3
                java.lang.Object r8 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.access$fetchTemplate(r8, r1, r2, r5, r7)
                if (r8 != r0) goto L46
                goto L6e
            L46:
                com.expedia.bookings.data.template.Template r8 = (com.expedia.bookings.data.template.Template) r8
                if (r8 == 0) goto L6f
                com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl r1 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.this
                com.expedia.bookings.androidcommon.navigation.TripsViewArgs$Trips r2 = r7.$args
                r7.label = r4
                java.lang.Object r7 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.access$manageTemplate(r1, r8, r2, r7)
                if (r7 != r0) goto L6f
                goto L6e
            L57:
                com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl r8 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.this
                com.expedia.offline.TripsOfflineDataFetchHandler r8 = com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.access$getLegacyTripsOfflineDataFetchHandler$p(r8)
                com.expedia.offline.TripsOfflineFetchAction r1 = new com.expedia.offline.TripsOfflineFetchAction
                com.expedia.offline.TripsOfflineActionType r3 = com.expedia.offline.TripsOfflineActionType.TRIPS_LIST
                com.expedia.bookings.androidcommon.navigation.TripsViewArgs$Trips r4 = r7.$args
                r1.<init>(r3, r4)
                r7.label = r2
                java.lang.Object r7 = r8.fetchViews(r1, r7)
                if (r7 != r0) goto L6f
            L6e:
                return r0
            L6f:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.C163781.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C163781) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsInitiateOfflineResultRefreshHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl", m123675f = "TripsInitiateOfflineResultRefreshHandler.kt", m123676l = {64}, m123677m = "initiateOfflineResultRefresh")
    /* renamed from: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$initiateOfflineResultRefresh$1 */
    public static final class C163791 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C163791(Continuation<? super C163791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripsInitiateOfflineResultRefreshHandlerImpl.this.initiateOfflineResultRefresh(this);
        }
    }

    public TripsInitiateOfflineResultRefreshHandlerImpl(@NotNull TripsOfflineDataFetchHandler legacyTripsOfflineDataFetchHandler, @NotNull TemplateRepo bexTemplateRepo, @NotNull C83039b remoteTemplateDataSource, @NotNull UserState userState, @NotNull OfflineTripsTemplateManager refreshTripsTemplateHandler, @NotNull TnLEvaluator tnLEvaluator, @NotNull OfflineNetworkUtil offlineUtil, @NotNull InterfaceC84103o0 backgroundScope) {
        Intrinsics.checkNotNullParameter(legacyTripsOfflineDataFetchHandler, "legacyTripsOfflineDataFetchHandler");
        Intrinsics.checkNotNullParameter(bexTemplateRepo, "bexTemplateRepo");
        Intrinsics.checkNotNullParameter(remoteTemplateDataSource, "remoteTemplateDataSource");
        Intrinsics.checkNotNullParameter(userState, "userState");
        Intrinsics.checkNotNullParameter(refreshTripsTemplateHandler, "refreshTripsTemplateHandler");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(offlineUtil, "offlineUtil");
        Intrinsics.checkNotNullParameter(backgroundScope, "backgroundScope");
        this.legacyTripsOfflineDataFetchHandler = legacyTripsOfflineDataFetchHandler;
        this.bexTemplateRepo = bexTemplateRepo;
        this.remoteTemplateDataSource = remoteTemplateDataSource;
        this.userState = userState;
        this.refreshTripsTemplateHandler = refreshTripsTemplateHandler;
        this.tnLEvaluator = tnLEvaluator;
        this.offlineUtil = offlineUtil;
        this.backgroundScope = backgroundScope;
    }

    private final TripsForOfflineViewError adaptTripsForOfflineViewFailureModel(TripsForOfflineViewFailure response) {
        return new TripsForOfflineViewError(response.getError(), response.getMaxRetryCount());
    }

    private final TripsForOfflineViewData adaptTripsForOfflineViewSuccessModel(TripsForOfflineViewSuccess response) {
        List<TripsForOfflineViewSuccess.BookedTrip> listM193512a = response.m193512a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM193512a, 10));
        for (TripsForOfflineViewSuccess.BookedTrip bookedTrip : listM193512a) {
            String tripViewId = bookedTrip.getBookedTrip().getTripViewId();
            List<BookedTrip.OfflineTripItem> listM193490a = bookedTrip.getBookedTrip().m193490a();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM193490a, 10));
            for (BookedTrip.OfflineTripItem offlineTripItem : listM193490a) {
                arrayList2.add(new OfflineTripItem(offlineTripItem.getOfflineTripItem().getTripItemId(), offlineTripItem.getOfflineTripItem().getRefreshIntervalInMinutes(), offlineTripItem.getOfflineTripItem().m193500c()));
            }
            arrayList.add(new OfflineTrip(tripViewId, arrayList2));
        }
        return new TripsForOfflineViewData(arrayList);
    }

    private final void fetchAllTrips(List<OfflineTrip> trips, String userId) {
        List<OfflineTrip> list = trips;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TripsInitiateOfflineResultRefreshHandlerKt.getViewArgs((OfflineTrip) it.next()));
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            C84086k.m264625d(this.backgroundScope, null, null, new TripsInitiateOfflineResultRefreshHandlerImpl$fetchAllTrips$2$1(this, (TripsViewArgs.Overview) it4.next(), userId, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (r11 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchTemplate(com.expedia.bookings.androidcommon.navigation.TripsViewArgs r8, java.lang.String r9, com.expedia.trips.template.TripsScreen r10, kotlin.coroutines.Continuation<? super com.expedia.bookings.data.template.Template> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.C163751
            if (r0 == 0) goto L13
            r0 = r11
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTemplate$1 r0 = (com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.C163751) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTemplate$1 r0 = new com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTemplate$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r5) goto L2d
            kotlin.ResultKt.m122984b(r11)
            return r11
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.m122984b(r11)
            goto L50
        L39:
            kotlin.ResultKt.m122984b(r11)
            com.expedia.bookings.tnl.TnLEvaluator r11 = r7.tnLEvaluator
            com.expedia.bookings.data.tnl.TnLMVTValue r2 = com.expedia.bookings.data.tnl.TnLMVTValue.TRIPS_ANDROID_EG_CORE_TEMPLATE_API_MIGRATION
            r6 = 0
            boolean r11 = com.expedia.bookings.tnl.TnLEvaluator.DefaultImpls.isVariantOne$default(r11, r2, r6, r5, r3)
            if (r11 == 0) goto L5a
            r0.label = r4
            java.lang.Object r11 = r7.fetchTemplateFromCoreRepo(r8, r9, r0)
            if (r11 != r1) goto L50
            goto L6c
        L50:
            com.eg.android.core.template.models.TemplateResponse r11 = (com.p063eg.android.core.template.models.TemplateResponse) r11
            if (r11 == 0) goto L59
            com.expedia.bookings.data.template.Template r7 = com.expedia.common.TripsTemplateExtensionsKt.toBexTemplate(r11)
            return r7
        L59:
            return r3
        L5a:
            com.expedia.bookings.services.template.TemplateRepo r7 = r7.bexTemplateRepo
            java.lang.String r8 = com.expedia.common.TripsTemplateExtensionsKt.buildTripsPlatformURL(r8, r9)
            java.lang.String r10 = r10.getScreenName()
            r0.label = r5
            java.lang.Object r7 = r7.fetch(r8, r10, r9, r0)
            if (r7 != r1) goto L6d
        L6c:
            return r1
        L6d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.fetchTemplate(com.expedia.bookings.androidcommon.navigation.TripsViewArgs, java.lang.String, com.expedia.trips.template.TripsScreen, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchTemplateFromCoreRepo(com.expedia.bookings.androidcommon.navigation.TripsViewArgs r8, java.lang.String r9, kotlin.coroutines.Continuation<? super com.p063eg.android.core.template.models.TemplateResponse> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.C163761
            if (r0 == 0) goto L14
            r0 = r10
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTemplateFromCoreRepo$1 r0 = (com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.C163761) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTemplateFromCoreRepo$1 r0 = new com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$fetchTemplateFromCoreRepo$1
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.m122984b(r10)
            goto L56
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.m122984b(r10)
            xj0.b r1 = r7.remoteTemplateDataSource
            r7 = r2
            xj0.a r2 = xj0.EnumC83038a.f342675e
            java.lang.String r10 = "client-platform"
            java.lang.String r3 = "ANDROID"
            kotlin.Pair r10 = kotlin.TuplesKt.m122991a(r10, r3)
            java.util.Map r5 = kotlin.collections.C41076s.m123584f(r10)
            java.lang.String r4 = com.expedia.common.TripsTemplateExtensionsKt.buildTripsPlatformURL(r8, r9)
            r6.label = r7
            java.lang.String r3 = "trips-template-redirect"
            java.lang.Object r10 = r1.m262176b(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L56
            return r0
        L56:
            retrofit2.Response r10 = (retrofit2.Response) r10
            boolean r7 = r10.isSuccessful()
            if (r7 == 0) goto L65
            java.lang.Object r7 = r10.body()
            com.eg.android.core.template.models.TemplateResponse r7 = (com.p063eg.android.core.template.models.TemplateResponse) r7
            return r7
        L65:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.fetchTemplateFromCoreRepo(com.expedia.bookings.androidcommon.navigation.TripsViewArgs, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void fetchTripItems(OfflineTrip trip, String userId) {
        Collection collectionM123527n;
        TripsInitiateOfflineResultRefreshHandlerImpl tripsInitiateOfflineResultRefreshHandlerImpl = this;
        Iterator<T> it = trip.getOfflineTripItems().iterator();
        while (it.hasNext()) {
            C84086k.m264625d(tripsInitiateOfflineResultRefreshHandlerImpl.backgroundScope, null, null, new TripsInitiateOfflineResultRefreshHandlerImpl$fetchTripItems$1$1(tripsInitiateOfflineResultRefreshHandlerImpl, (OfflineTripItem) it.next(), trip, userId, null), 3, null);
        }
        List<OfflineTripItem> offlineTripItems = trip.getOfflineTripItems();
        ArrayList arrayList = new ArrayList();
        for (OfflineTripItem offlineTripItem : offlineTripItems) {
            List<String> essentialInfoIds = offlineTripItem.getEssentialInfoIds();
            if (essentialInfoIds != null) {
                List<String> list = essentialInfoIds;
                collectionM123527n = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    collectionM123527n.add(C84086k.m264625d(tripsInitiateOfflineResultRefreshHandlerImpl.backgroundScope, null, null, new C16377x86343aa5(tripsInitiateOfflineResultRefreshHandlerImpl, (String) it4.next(), trip, offlineTripItem, null), 3, null));
                    tripsInitiateOfflineResultRefreshHandlerImpl = this;
                }
            } else {
                collectionM123527n = C41063f.m123527n();
            }
            C41068k.m123544E(arrayList, collectionM123527n);
            tripsInitiateOfflineResultRefreshHandlerImpl = this;
        }
    }

    private final void fetchTripsList() {
        TripsViewArgs.Trips trips = new TripsViewArgs.Trips((List) null, false, 3, (DefaultConstructorMarker) null);
        String expediaUserId = this.userState.getExpediaUserId();
        if (expediaUserId == null) {
            expediaUserId = "";
        }
        C84086k.m264625d(this.backgroundScope, null, null, new C163781(trips, expediaUserId, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.expedia.offline.OfflineResult] */
    public static final Unit initiateOfflineResultRefresh$lambda$0(Ref.ObjectRef objectRef, TripsInitiateOfflineResultRefreshHandlerImpl tripsInitiateOfflineResultRefreshHandlerImpl, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.f160328d = tripsInitiateOfflineResultRefreshHandlerImpl.getOfflineResult$trips_release(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$13(C70105e Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m218767e(true);
        return Unit.f159932a;
    }

    private final void manageFetchTrips(TripsForOfflineViewData success) {
        if (!this.offlineUtil.isOverviewAndItemDetailsRefreshEnabled() || success.getTrips().isEmpty()) {
            return;
        }
        String expediaUserId = this.userState.getExpediaUserId();
        if (expediaUserId == null) {
            expediaUserId = "";
        }
        fetchAllTrips(success.getTrips(), expediaUserId);
        Iterator<T> it = success.getTrips().iterator();
        while (it.hasNext()) {
            fetchTripItems((OfflineTrip) it.next(), expediaUserId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object manageTemplate(Template template, TripsViewArgs tripsViewArgs, Continuation<? super Unit> continuation) {
        Object objHandleTemplate = this.refreshTripsTemplateHandler.handleTemplate(template, new TripTemplateBlockState(tripsViewArgs, (List) null, false, false, false, false, (String) null, WebSocketProtocol.PAYLOAD_SHORT, (DefaultConstructorMarker) null), TripsTemplateBlocks.INSTANCE.getBlockMap(), continuation);
        return objHandleTemplate == C23268a.m68194g() ? objHandleTemplate : Unit.f159932a;
    }

    private final AbstractC76863d<TripsForOfflineView> processResult(SharedUIAndroid_TripsForOfflineViewQuery.Data data) {
        TripsForOfflineViewSuccess tripsForOfflineViewSuccess = data.getTripsForOfflineView().getTripsForOfflineViewResponse().getTripsForOfflineViewSuccess();
        TripsForOfflineViewFailure tripsForOfflineViewFailure = data.getTripsForOfflineView().getTripsForOfflineViewResponse().getTripsForOfflineViewFailure();
        return new AbstractC76863d.Success(new TripsForOfflineView(tripsForOfflineViewSuccess != null ? adaptTripsForOfflineViewSuccessModel(tripsForOfflineViewSuccess) : null, tripsForOfflineViewFailure != null ? adaptTripsForOfflineViewFailureModel(tripsForOfflineViewFailure) : null), false, null, null, 14, null);
    }

    private final boolean shouldStopRefresh() {
        if (this.userState.isUserAuthenticated() && !Intrinsics.m123810e(this.userState.getExpediaUserId(), "-1")) {
            List<TnLMVTValue> backgroundRefreshTnLs = this.offlineUtil.getBackgroundRefreshTnLs();
            if (!(backgroundRefreshTnLs instanceof Collection) || !backgroundRefreshTnLs.isEmpty()) {
                Iterator<T> it = backgroundRefreshTnLs.iterator();
                while (it.hasNext()) {
                    if (this.tnLEvaluator.isVariantOne((TnLMVTValue) it.next(), true)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @NotNull
    public final OfflineResult getOfflineResult$trips_release(@NotNull AbstractC76863d<?> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC76863d<TripsForOfflineView> abstractC76863dOnResult$trips_release = onResult$trips_release(result);
        return abstractC76863dOnResult$trips_release instanceof AbstractC76863d.Success ? handleSuccess$trips_release((TripsForOfflineView) ((AbstractC76863d.Success) abstractC76863dOnResult$trips_release).mo240752a()) : OfflineResult.OfflineResultFailure.INSTANCE;
    }

    @NotNull
    public final OfflineResult handleSuccess$trips_release(@NotNull TripsForOfflineView data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getSuccess() == null) {
            return (data.getFailure() == null || data.getFailure().getMaxRetryCount() <= 0) ? OfflineResult.OfflineResultFailure.INSTANCE : new OfflineResult.OfflineResultRetry(data.getFailure().getMaxRetryCount());
        }
        fetchTripsList();
        manageFetchTrips(data.getSuccess());
        return OfflineResult.OfflineResultSuccess.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.expedia.offline.OfflineResult$OfflineResultSuccess] */
    @Override // com.expedia.offline.TripsInitiateOfflineResultRefreshHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object initiateOfflineResultRefresh(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.offline.OfflineResult> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.C163791
            if (r0 == 0) goto L13
            r0 = r12
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$initiateOfflineResultRefresh$1 r0 = (com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.C163791) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$initiateOfflineResultRefresh$1 r0 = new com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl$initiateOfflineResultRefresh$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r11 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref.ObjectRef) r11
            kotlin.ResultKt.m122984b(r12)
            goto L6e
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            kotlin.ResultKt.m122984b(r12)
            boolean r12 = r11.shouldStopRefresh()
            if (r12 == 0) goto L41
            com.expedia.offline.OfflineResult$OfflineResultFailure r11 = com.expedia.offline.OfflineResult.OfflineResultFailure.INSTANCE
            return r11
        L41:
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            com.expedia.offline.OfflineResult$OfflineResultSuccess r2 = com.expedia.offline.OfflineResult.OfflineResultSuccess.INSTANCE
            r12.f160328d = r2
            iv2.e r4 = new iv2.e
            iv2.d r5 = iv2.EnumC35661d.f136549d
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            com.expedia.offline.b r8 = new com.expedia.offline.b
            r8.<init>()
            r9 = 14
            r10 = 0
            r5 = 0
            iv2.f r11 = iv2.C35664g.m106712b(r4, r5, r6, r7, r8, r9, r10)
            r0.L$0 = r12
            r0.label = r3
            java.lang.Object r11 = r11.mo106710a(r0)
            if (r11 != r1) goto L6d
            return r1
        L6d:
            r11 = r12
        L6e:
            T r11 = r11.f160328d
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.offline.TripsInitiateOfflineResultRefreshHandlerImpl.initiateOfflineResultRefresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final AbstractC76863d<TripsForOfflineView> onResult$trips_release(@NotNull AbstractC76863d<?> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            Object objMo240752a = ((AbstractC76863d.Success) result).mo240752a();
            Intrinsics.m123813h(objMo240752a, "null cannot be cast to non-null type com.bex.graphqlmodels.trips.offline.SharedUIAndroid_TripsForOfflineViewQuery.Data");
            return processResult((SharedUIAndroid_TripsForOfflineViewQuery.Data) objMo240752a);
        }
        if (result instanceof AbstractC76863d.Error) {
            return new AbstractC76863d.Error(null, ((AbstractC76863d.Error) result).getThrowable(), null, null, 12, null);
        }
        if (result instanceof AbstractC76863d.Loading) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
