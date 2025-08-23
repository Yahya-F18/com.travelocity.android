package com.expedia.bookings.sdui.dialog;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.itin.tripstore.InviteToTripResponse;
import com.expedia.bookings.itin.tripstore.utils.TripsShareableLink;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.repo.SDUITripsViewRepo;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.trips.provider.TripInviteProvider;
import du3.C23268a;
import io.branch.referral.C35122c;
import io.branch.referral.C35128f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import s30.TripsCreateInviteResponse;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsShareDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b!\u0010\"J+\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001e\u00103\u001a\f\u0012\b\u0012\u000601j\u0002`20-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020.048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u001e\u0010 \u001a\f\u0012\b\u0012\u000601j\u0002`2048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00106¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/sdui/dialog/TripsShareDialogViewModelImpl;", "Lcom/expedia/bookings/sdui/dialog/TripsShareDialogViewModel;", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "repo", "Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;", "tripsShareableLink", "Lcom/expedia/analytics/tracking/GrowthTracking;", "growthTracking", "Lcom/expedia/trips/provider/TripInviteProvider;", "tripInviteProvider", "<init>", "(Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;Lcom/expedia/analytics/tracking/GrowthTracking;Lcom/expedia/trips/provider/TripInviteProvider;)V", "Ls30/b6;", "data", "", "refId", "", "handleSuccess", "(Ls30/b6;Ljava/lang/String;)V", "getPageNameForTracking", "(Ljava/lang/String;)Ljava/lang/String;", "pageName", "Lcom/expedia/bookings/itin/tripstore/InviteToTripResponse;", ReqResponseLog.KEY_RESPONSE, "Lio/branch/referral/c$d;", "createListener", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/InviteToTripResponse;)Lio/branch/referral/c$d;", GrowthMobileProviderImpl.MESSAGE, "deeplinkURL", "expirationMessage", "shareText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "error", "logErrorToTelemetry", "(Ljava/lang/String;)V", "tripId", "filter", "loadIntent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "getRepo", "()Lcom/expedia/bookings/sdui/repo/SDUITripsViewRepo;", "Lcom/expedia/bookings/itin/tripstore/utils/TripsShareableLink;", "Lcom/expedia/analytics/tracking/GrowthTracking;", "Lcom/expedia/trips/provider/TripInviteProvider;", "Law3/d0;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "_launchShareIntent", "Law3/d0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "_error", "Law3/i0;", "getLaunchShareIntent", "()Law3/i0;", "launchShareIntent", "getError", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsShareDialogViewModelImpl extends TripsShareDialogViewModel {

    @NotNull
    public static final String PAGE_NAME_TL = "TL";

    @NotNull
    public static final String PAGE_NAME_TO = "TO";

    @NotNull
    public static final String PAGE_NAME_TO_USERICON = "TO.Travelers";

    @NotNull
    public static final String REFID_MANAGEGROUP = "ManageGroup";

    @NotNull
    public static final String REFID_TOOLBAR = "Toolbar";

    @NotNull
    private final InterfaceC5595d0<Exception> _error;

    @NotNull
    private final InterfaceC5595d0<ShareParams> _launchShareIntent;

    @NotNull
    private final GrowthTracking growthTracking;

    @NotNull
    private final SDUITripsViewRepo repo;

    @NotNull
    private final TripInviteProvider tripInviteProvider;

    @NotNull
    private final TripsShareableLink tripsShareableLink;
    public static final int $stable = 8;

    /* compiled from: TripsShareDialogViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1", m123675f = "TripsShareDialogViewModel.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1 */
    public static final class C122891 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $filter;
        final /* synthetic */ String $refId;
        final /* synthetic */ String $tripId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C122891(String str, String str2, String str3, Continuation<? super C122891> continuation) {
            super(2, continuation);
            this.$tripId = str;
            this.$filter = str2;
            this.$refId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsShareDialogViewModelImpl.this.new C122891(this.$tripId, this.$filter, this.$refId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i<EGResult<TripsCreateInviteResponse>> interfaceC5604iCreateInviteTrip = TripsShareDialogViewModelImpl.this.getRepo().createInviteTrip(this.$tripId, this.$filter, AbstractC46506w0.INSTANCE.m146518b(zl2.f207721q));
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(TripsShareDialogViewModelImpl.this, this.$refId);
                this.label = 1;
                if (interfaceC5604iCreateInviteTrip.collect(anonymousClass1, this) == objM68194g) {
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
            return ((C122891) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: TripsShareDialogViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC5606j {
            final /* synthetic */ String $refId;
            final /* synthetic */ TripsShareDialogViewModelImpl this$0;

            public AnonymousClass1(TripsShareDialogViewModelImpl tripsShareDialogViewModelImpl, String str) {
                this.this$0 = tripsShareDialogViewModelImpl;
                this.$refId = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.expedia.bookings.platformfeatures.result.EGResult<s30.TripsCreateInviteResponse> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1$1$emit$1 r0 = (com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1$1$emit$1 r0 = new com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1$1$emit$1
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L3a
                    if (r2 != r3) goto L32
                    java.lang.Object r5 = r0.L$1
                    r6 = r5
                    com.expedia.bookings.platformfeatures.result.EGResult r6 = (com.expedia.bookings.platformfeatures.result.EGResult) r6
                    java.lang.Object r5 = r0.L$0
                    com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl$loadIntent$1$1 r5 = (com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl.C122891.AnonymousClass1) r5
                    kotlin.ResultKt.m122984b(r7)
                    goto L7b
                L32:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L3a:
                    kotlin.ResultKt.m122984b(r7)
                    boolean r7 = r6 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Loading
                    if (r7 == 0) goto L44
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                L44:
                    boolean r7 = r6 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                    if (r7 == 0) goto L58
                    com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl r7 = r5.this$0
                    com.expedia.bookings.platformfeatures.result.EGResult$Success r6 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r6
                    java.lang.Object r6 = r6.getData()
                    s30.b6 r6 = (s30.TripsCreateInviteResponse) r6
                    java.lang.String r5 = r5.$refId
                    com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl.access$handleSuccess(r7, r6, r5)
                    goto L8e
                L58:
                    boolean r7 = r6 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                    if (r7 == 0) goto L91
                    com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl r7 = r5.this$0
                    aw3.d0 r7 = com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl.access$get_error$p(r7)
                    java.lang.Exception r2 = new java.lang.Exception
                    r4 = r6
                    com.expedia.bookings.platformfeatures.result.EGResult$Error r4 = (com.expedia.bookings.platformfeatures.result.EGResult.Error) r4
                    java.lang.Throwable r4 = r4.getThrowable()
                    r2.<init>(r4)
                    r0.L$0 = r5
                    r0.L$1 = r6
                    r0.label = r3
                    java.lang.Object r7 = r7.emit(r2, r0)
                    if (r7 != r1) goto L7b
                    return r1
                L7b:
                    com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl r5 = r5.this$0
                    com.expedia.bookings.platformfeatures.result.EGResult$Error r6 = (com.expedia.bookings.platformfeatures.result.EGResult.Error) r6
                    java.lang.Throwable r6 = r6.getThrowable()
                    java.lang.String r6 = r6.getMessage()
                    if (r6 != 0) goto L8b
                    java.lang.String r6 = "TELEMETRY_GENERIC_ERROR"
                L8b:
                    com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl.access$logErrorToTelemetry(r5, r6)
                L8e:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                L91:
                    kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                    r5.<init>()
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl.C122891.AnonymousClass1.emit(com.expedia.bookings.platformfeatures.result.EGResult, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((EGResult<TripsCreateInviteResponse>) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    public TripsShareDialogViewModelImpl(@NotNull SDUITripsViewRepo repo, @NotNull TripsShareableLink tripsShareableLink, @NotNull GrowthTracking growthTracking, @NotNull TripInviteProvider tripInviteProvider) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(tripsShareableLink, "tripsShareableLink");
        Intrinsics.checkNotNullParameter(growthTracking, "growthTracking");
        Intrinsics.checkNotNullParameter(tripInviteProvider, "tripInviteProvider");
        this.repo = repo;
        this.tripsShareableLink = tripsShareableLink;
        this.growthTracking = growthTracking;
        this.tripInviteProvider = tripInviteProvider;
        this._launchShareIntent = C5609k0.m25715b(0, 0, null, 7, null);
        this._error = C5609k0.m25715b(0, 0, null, 7, null);
    }

    private final C35122c.d createListener(final String pageName, final InviteToTripResponse response) {
        return new C35122c.d() { // from class: com.expedia.bookings.sdui.dialog.h
            @Override // io.branch.referral.C35122c.d
            /* renamed from: a */
            public final void mo41029a(String str, C35128f c35128f) {
                TripsShareDialogViewModelImpl.createListener$lambda$0(this.f49027a, response, pageName, str, c35128f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createListener$lambda$0(TripsShareDialogViewModelImpl tripsShareDialogViewModelImpl, InviteToTripResponse inviteToTripResponse, String str, String str2, C35128f c35128f) {
        C84086k.m264625d(C4089e1.m18680a(tripsShareDialogViewModelImpl), null, null, new TripsShareDialogViewModelImpl$createListener$1$1(c35128f, str2, tripsShareDialogViewModelImpl, inviteToTripResponse, str, null), 3, null);
    }

    private final String getPageNameForTracking(String refId) {
        return (refId == null || !StringsKt.m130301U(refId, REFID_TOOLBAR, false, 2, null)) ? (refId == null || !StringsKt.m130301U(refId, "TL", false, 2, null)) ? (refId == null || !StringsKt.m130301U(refId, Constants.PAGE_NAME_TRIP_ITEM_DETAILS, false, 2, null)) ? (refId == null || !StringsKt.m130301U(refId, Constants.PAGE_NAME_ITIN_CONFIRMATION, false, 2, null)) ? PAGE_NAME_TO_USERICON : Constants.PAGE_NAME_ITIN_CONFIRMATION : Constants.PAGE_NAME_TRIP_ITEM_DETAILS : "TL" : "TO";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccess(TripsCreateInviteResponse data, String refId) {
        TripsCreateInviteResponse.ShareSheetButton shareSheetButton = data.getShareSheetButton();
        String value = shareSheetButton.getLink().getHttpURI().getValue();
        String str = (String) CollectionsKt.firstOrNull(shareSheetButton.m210671c());
        String tripName = shareSheetButton.getTripName();
        String str2 = (String) CollectionsKt.m123306I0(shareSheetButton.m210671c());
        TripsCreateInviteResponse.Image image = shareSheetButton.getImage();
        InviteToTripResponse inviteToTripResponse = new InviteToTripResponse(value, str, tripName, str2, image != null ? image.getUrl() : null);
        String pageNameForTracking = getPageNameForTracking(refId);
        TripsShareableLink.generateShortUrl$default(this.tripsShareableLink, inviteToTripResponse, createListener(pageNameForTracking, inviteToTripResponse), null, pageNameForTracking, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logErrorToTelemetry(String error) {
        TripInviteProvider tripInviteProvider = this.tripInviteProvider;
        if (error == null) {
            error = "TELEMETRY_GENERIC_ERROR";
        }
        tripInviteProvider.logErrorToTelemetry(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shareText(String message, String deeplinkURL, String expirationMessage) {
        return message + " " + deeplinkURL + " " + expirationMessage;
    }

    @Override // com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<Exception> getError() {
        return this._error;
    }

    @Override // com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<ShareParams> getLaunchShareIntent() {
        return this._launchShareIntent;
    }

    @NotNull
    public final SDUITripsViewRepo getRepo() {
        return this.repo;
    }

    @Override // com.expedia.bookings.sdui.dialog.TripsShareDialogViewModel
    public void loadIntent(@NotNull String tripId, String filter, String refId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C122891(tripId, filter, refId, null), 3, null);
    }
}
