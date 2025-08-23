package com.expedia.trips.provider;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.socialshare.StateShareParams;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.itin.tripstore.InviteToTripResponse;
import com.expedia.bookings.itin.tripstore.utils.TripsShareableLink;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.cars.utils.ReqResponseLog;
import du3.C23268a;
import io.branch.referral.C35122c;
import io.branch.referral.C35128f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.TripsCreateInviteResponse;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: TripInviteProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJF\u0010%\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u000e2\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u0002080;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006@"}, m122960d2 = {"Lcom/expedia/trips/provider/TripInviteProviderImpl;", "Lcom/expedia/trips/provider/TripInviteProvider;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "repo", "Lxv3/o0;", "coroutineScope", "Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;", "tripsShareableLink", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "<init>", "(Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;Lxv3/o0;Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;)V", "Ls30/b6;", "data", "", "pageName", "customerPlacementId", "", "handleSuccess", "(Ls30/b6;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/itin/tripstore/InviteToTripResponse;", ReqResponseLog.KEY_RESPONSE, "Lio/branch/referral/c$d;", "createListener", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/InviteToTripResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", GrowthMobileProviderImpl.MESSAGE, "deeplinkURL", "expirationMessage", "shareText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "onClear", "()V", "tripId", "filter", "Lma/w0;", "Lmd0/zl2;", "location", "createTripInvite", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "error", "logErrorToTelemetry", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "getRepo", "()Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "Lxv3/o0;", "Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lxv3/b2;", "job", "Lxv3/b2;", "getJob", "()Lxv3/b2;", "setJob", "(Lxv3/b2;)V", "Law3/d0;", "Lcom/expedia/bookings/androidcommon/socialshare/StateShareParams;", "_tripsShareData", "Law3/d0;", "Law3/i0;", "getTripsShareData", "()Law3/i0;", "tripsShareData", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripInviteProviderImpl extends TripInviteProvider {

    @NotNull
    public static final String DEFAULT_ERROR_MESSAGE = "Generic error";

    @NotNull
    public static final String INVITE_TRIPS_ERROR = "INVITE_TRIPS_ERROR";

    @NotNull
    public static final String TELEMETRY_GENERIC_ERROR = "TELEMETRY_GENERIC_ERROR";

    @NotNull
    private final InterfaceC5595d0<StateShareParams> _tripsShareData;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;
    private InterfaceC84046b2 job;

    @NotNull
    private final SDUITripsViewRepo repo;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TripsShareableLink tripsShareableLink;
    public static final int $stable = 8;

    /* compiled from: TripInviteProviderImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.trips.provider.TripInviteProviderImpl$createTripInvite$2", m123675f = "TripInviteProviderImpl.kt", m123676l = {53}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.trips.provider.TripInviteProviderImpl$createTripInvite$2 */
    public static final class C180732 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $customerPlacementId;
        final /* synthetic */ String $filter;
        final /* synthetic */ AbstractC46506w0<zl2> $location;
        final /* synthetic */ String $pageName;
        final /* synthetic */ String $tripId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C180732(String str, String str2, AbstractC46506w0<? extends zl2> abstractC46506w0, String str3, String str4, Continuation<? super C180732> continuation) {
            super(2, continuation);
            this.$tripId = str;
            this.$filter = str2;
            this.$location = abstractC46506w0;
            this.$pageName = str3;
            this.$customerPlacementId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripInviteProviderImpl.this.new C180732(this.$tripId, this.$filter, this.$location, this.$pageName, this.$customerPlacementId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<TripsCreateInviteResponse>> interfaceC5604iCreateInviteTrip = TripInviteProviderImpl.this.getRepo().createInviteTrip(this.$tripId, this.$filter, this.$location);
                final TripInviteProviderImpl tripInviteProviderImpl = TripInviteProviderImpl.this;
                final String str = this.$pageName;
                final String str2 = this.$customerPlacementId;
                InterfaceC5606j<? super EGResult<TripsCreateInviteResponse>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.provider.TripInviteProviderImpl.createTripInvite.2.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((EGResult<TripsCreateInviteResponse>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(EGResult<TripsCreateInviteResponse> eGResult, Continuation<? super Unit> continuation) {
                        if (eGResult instanceof EGResult.Loading) {
                            return Unit.f159932a;
                        }
                        if (eGResult instanceof EGResult.Success) {
                            Object objHandleSuccess = tripInviteProviderImpl.handleSuccess((TripsCreateInviteResponse) ((EGResult.Success) eGResult).getData(), str, str2, continuation);
                            return objHandleSuccess == C23268a.m68194g() ? objHandleSuccess : Unit.f159932a;
                        }
                        if (!(eGResult instanceof EGResult.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        TripInviteProviderImpl tripInviteProviderImpl2 = tripInviteProviderImpl;
                        EGResult.Error error = (EGResult.Error) eGResult;
                        String message = error.getThrowable().getMessage();
                        if (message == null) {
                            message = "TELEMETRY_GENERIC_ERROR";
                        }
                        tripInviteProviderImpl2.logErrorToTelemetry(message);
                        Object objEmit = tripInviteProviderImpl._tripsShareData.emit(new StateShareParams(null, new Exception(error.getThrowable()), null, 5, null), continuation);
                        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iCreateInviteTrip.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C180732) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripInviteProviderImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.trips.provider.TripInviteProviderImpl", m123675f = "TripInviteProviderImpl.kt", m123676l = {76}, m123677m = "handleSuccess")
    /* renamed from: com.expedia.trips.provider.TripInviteProviderImpl$handleSuccess$1 */
    public static final class C180741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C180741(Continuation<? super C180741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TripInviteProviderImpl.this.handleSuccess(null, null, null, this);
        }
    }

    public TripInviteProviderImpl(@NotNull SDUITripsViewRepo repo, @NotNull InterfaceC84103o0 coroutineScope, @NotNull TripsShareableLink tripsShareableLink, @NotNull SystemEventLogger systemEventLogger) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(tripsShareableLink, "tripsShareableLink");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        this.repo = repo;
        this.coroutineScope = coroutineScope;
        this.tripsShareableLink = tripsShareableLink;
        this.systemEventLogger = systemEventLogger;
        this._tripsShareData = C5609k0.m25715b(0, 0, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object createListener(final String str, final InviteToTripResponse inviteToTripResponse, Continuation<? super C35122c.d> continuation) {
        return new C35122c.d() { // from class: com.expedia.trips.provider.a
            @Override // io.branch.referral.C35122c.d
            /* renamed from: a */
            public final void mo41029a(String str2, C35128f c35128f) {
                TripInviteProviderImpl.createListener$lambda$0(this.f55135a, inviteToTripResponse, str, str2, c35128f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createListener$lambda$0(TripInviteProviderImpl tripInviteProviderImpl, InviteToTripResponse inviteToTripResponse, String str, String str2, C35128f c35128f) {
        C84086k.m264625d(tripInviteProviderImpl.coroutineScope, null, null, new TripInviteProviderImpl$createListener$2$1(c35128f, str2, tripInviteProviderImpl, inviteToTripResponse, str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleSuccess(s30.TripsCreateInviteResponse r14, java.lang.String r15, java.lang.String r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            r13 = this;
            r1 = r17
            boolean r2 = r1 instanceof com.expedia.trips.provider.TripInviteProviderImpl.C180741
            if (r2 == 0) goto L15
            r2 = r1
            com.expedia.trips.provider.TripInviteProviderImpl$handleSuccess$1 r2 = (com.expedia.trips.provider.TripInviteProviderImpl.C180741) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.label = r3
            goto L1a
        L15:
            com.expedia.trips.provider.TripInviteProviderImpl$handleSuccess$1 r2 = new com.expedia.trips.provider.TripInviteProviderImpl$handleSuccess$1
            r2.<init>(r1)
        L1a:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = du3.C23268a.m68194g()
            int r4 = r2.label
            java.lang.String r5 = ""
            r6 = 1
            if (r4 == 0) goto L43
            if (r4 != r6) goto L3b
            java.lang.Object r0 = r2.L$2
            com.expedia.bookings.itin.tripstore.InviteToTripResponse r0 = (com.expedia.bookings.itin.tripstore.InviteToTripResponse) r0
            java.lang.Object r3 = r2.L$1
            com.expedia.bookings.itin.tripstore.utils.TripsShareableLink r3 = (com.expedia.bookings.itin.tripstore.utils.TripsShareableLink) r3
            java.lang.Object r2 = r2.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.m122984b(r1)
            r7 = r0
            r6 = r3
            goto L9f
        L3b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L43:
            kotlin.ResultKt.m122984b(r1)
            s30.b6$c r1 = r14.getShareSheetButton()
            com.expedia.bookings.itin.tripstore.InviteToTripResponse r7 = new com.expedia.bookings.itin.tripstore.InviteToTripResponse
            s30.b6$b r4 = r1.getLink()
            ke.x1 r4 = r4.getHttpURI()
            java.lang.String r8 = r4.getValue()
            java.util.List r4 = r1.m210671c()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            r9 = r4
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = r1.getTripName()
            java.util.List r4 = r1.m210671c()
            java.lang.Object r4 = kotlin.collections.CollectionsKt.m123306I0(r4)
            r11 = r4
            java.lang.String r11 = (java.lang.String) r11
            s30.b6$a r1 = r1.getImage()
            if (r1 == 0) goto L7e
            java.lang.String r1 = r1.getUrl()
        L7c:
            r12 = r1
            goto L80
        L7e:
            r1 = 0
            goto L7c
        L80:
            r7.<init>(r8, r9, r10, r11, r12)
            com.expedia.bookings.itin.tripstore.utils.TripsShareableLink r1 = r13.tripsShareableLink
            if (r15 != 0) goto L8b
            r4 = r5
        L88:
            r8 = r16
            goto L8d
        L8b:
            r4 = r15
            goto L88
        L8d:
            r2.L$0 = r8
            r2.L$1 = r1
            r2.L$2 = r7
            r2.label = r6
            java.lang.Object r0 = r13.createListener(r4, r7, r2)
            if (r0 != r3) goto L9c
            return r3
        L9c:
            r6 = r1
            r2 = r8
            r1 = r0
        L9f:
            r8 = r1
            io.branch.referral.c$d r8 = (io.branch.referral.C35122c.d) r8
            if (r2 != 0) goto La6
            r9 = r5
            goto La7
        La6:
            r9 = r2
        La7:
            r11 = 8
            r12 = 0
            r10 = 0
            com.expedia.bookings.itin.tripstore.utils.TripsShareableLink.generateShortUrl$default(r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r0 = kotlin.Unit.f159932a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.trips.provider.TripInviteProviderImpl.handleSuccess(s30.b6, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object handleSuccess$default(TripInviteProviderImpl tripInviteProviderImpl, TripsCreateInviteResponse tripsCreateInviteResponse, String str, String str2, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = "";
        }
        return tripInviteProviderImpl.handleSuccess(tripsCreateInviteResponse, str, str2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shareText(String message, String deeplinkURL, String expirationMessage) {
        return message + " " + deeplinkURL + " " + expirationMessage;
    }

    @Override // com.expedia.trips.provider.TripInviteProvider
    public Object createTripInvite(@NotNull String str, String str2, @NotNull AbstractC46506w0<? extends zl2> abstractC46506w0, String str3, String str4, @NotNull Continuation<? super Unit> continuation) {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = C84086k.m264625d(this.coroutineScope, null, null, new C180732(str, str2, abstractC46506w0, str3, str4, null), 3, null);
        return Unit.f159932a;
    }

    public final InterfaceC84046b2 getJob() {
        return this.job;
    }

    @NotNull
    public final SDUITripsViewRepo getRepo() {
        return this.repo;
    }

    @Override // com.expedia.trips.provider.TripInviteProvider
    @NotNull
    public InterfaceC5605i0<StateShareParams> getTripsShareData() {
        return this._tripsShareData;
    }

    @Override // com.expedia.trips.provider.TripInviteProvider
    public void logErrorToTelemetry(String error) {
        if (error == null || error.length() == 0) {
            error = "TELEMETRY_GENERIC_ERROR";
        }
        SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, new TripInviteErrorEvent(), C41076s.m123584f(TuplesKt.m122991a(INVITE_TRIPS_ERROR, error)), null, 4, null);
    }

    @Override // com.expedia.trips.provider.TripInviteProvider
    public void onClear() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
    }

    public final void setJob(InterfaceC84046b2 interfaceC84046b2) {
        this.job = interfaceC84046b2;
    }
}
