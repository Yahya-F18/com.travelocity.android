package com.expedia.communications.p109vm;

import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.communications.data.model.CreateConversationTripInviteModel;
import com.expedia.communications.domain.CreateConversationTripInvitationUseCase;
import com.expedia.communications.domain.GenerateShortUrlUseCase;
import du3.C23268a;
import io.branch.referral.C35122c;
import io.branch.referral.C35128f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterCreateTripInvitationDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u001e\u0010#\u001a\f\u0012\b\u0012\u00060!j\u0002`\"0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010&\u001a\f\u0012\b\u0012\u00060!j\u0002`\"0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020*0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010$R \u0010,\u001a\b\u0012\u0004\u0012\u00020*0%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)¨\u0006/"}, m122960d2 = {"Lcom/expedia/communications/vm/CommunicationCenterCreateTripInvitationDialogViewModelImpl;", "Lcom/expedia/communications/vm/CommunicationCenterCreateTripInvitationDialogViewModel;", "Lcom/expedia/communications/domain/CreateConversationTripInvitationUseCase;", "createConversationTripInvitationUseCase", "Lcom/expedia/communications/domain/GenerateShortUrlUseCase;", "generateShortUrlUseCase", "Lcom/expedia/analytics/tracking/GrowthTracking;", "growthTracking", "<init>", "(Lcom/expedia/communications/domain/CreateConversationTripInvitationUseCase;Lcom/expedia/communications/domain/GenerateShortUrlUseCase;Lcom/expedia/analytics/tracking/GrowthTracking;)V", "Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;", ReqResponseLog.KEY_RESPONSE, "", "handleSuccess", "(Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;)V", "Lio/branch/referral/c$d;", "createListener", "(Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;)Lio/branch/referral/c$d;", "", GrowthMobileProviderImpl.MESSAGE, "deeplinkURL", "expirationMessage", "shareText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "tripViewId", "loadIntent", "(Ljava/lang/String;)V", "triggerError", "()V", "Lcom/expedia/communications/domain/CreateConversationTripInvitationUseCase;", "Lcom/expedia/communications/domain/GenerateShortUrlUseCase;", "Lcom/expedia/analytics/tracking/GrowthTracking;", "Law3/d0;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "_error", "Law3/d0;", "Law3/i0;", "error", "Law3/i0;", "getError", "()Law3/i0;", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "_launchShareIntent", "launchShareIntent", "getLaunchShareIntent", "Companion", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterCreateTripInvitationDialogViewModelImpl extends CommunicationCenterCreateTripInvitationDialogViewModel {

    @NotNull
    public static final String PAGE_NAME = "tripInvite";

    @NotNull
    private final InterfaceC5595d0<Exception> _error;

    @NotNull
    private final InterfaceC5595d0<ShareParams> _launchShareIntent;

    @NotNull
    private final CreateConversationTripInvitationUseCase createConversationTripInvitationUseCase;

    @NotNull
    private final InterfaceC5605i0<Exception> error;

    @NotNull
    private final GenerateShortUrlUseCase generateShortUrlUseCase;

    @NotNull
    private final GrowthTracking growthTracking;

    @NotNull
    private final InterfaceC5605i0<ShareParams> launchShareIntent;
    public static final int $stable = 8;

    /* compiled from: CommunicationCenterCreateTripInvitationDialogViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl$loadIntent$1", m123675f = "CommunicationCenterCreateTripInvitationDialogViewModel.kt", m123676l = {44, 48}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl$loadIntent$1 */
    public static final class C142231 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $tripViewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C142231(String str, Continuation<? super C142231> continuation) {
            super(2, continuation);
            this.$tripViewId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterCreateTripInvitationDialogViewModelImpl.this.new C142231(this.$tripViewId, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L50
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L32
            L1e:
                kotlin.ResultKt.m122984b(r5)
                com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl r5 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.this
                com.expedia.communications.domain.CreateConversationTripInvitationUseCase r5 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.access$getCreateConversationTripInvitationUseCase$p(r5)
                java.lang.String r1 = r4.$tripViewId
                r4.label = r3
                java.lang.Object r5 = r5.invoke(r1, r4)
                if (r5 != r0) goto L32
                goto L4f
            L32:
                com.expedia.communications.data.model.CreateConversationTripInviteModel r5 = (com.expedia.communications.data.model.CreateConversationTripInviteModel) r5
                if (r5 == 0) goto L3c
                com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl r4 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.this
                com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.access$handleSuccess(r4, r5)
                goto L50
            L3c:
                com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl r5 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.this
                aw3.d0 r5 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.access$get_error$p(r5)
                java.lang.Exception r1 = new java.lang.Exception
                r1.<init>()
                r4.label = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L50
            L4f:
                return r0
            L50:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.C142231.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C142231) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CommunicationCenterCreateTripInvitationDialogViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl$triggerError$1", m123675f = "CommunicationCenterCreateTripInvitationDialogViewModel.kt", m123676l = {54}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl$triggerError$1 */
    public static final class C142241 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C142241(Continuation<? super C142241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterCreateTripInvitationDialogViewModelImpl.this.new C142241(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = CommunicationCenterCreateTripInvitationDialogViewModelImpl.this._error;
                Exception exc = new Exception();
                this.label = 1;
                if (interfaceC5595d0.emit(exc, this) == objM68194g) {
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
            return ((C142241) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CommunicationCenterCreateTripInvitationDialogViewModelImpl(@NotNull CreateConversationTripInvitationUseCase createConversationTripInvitationUseCase, @NotNull GenerateShortUrlUseCase generateShortUrlUseCase, @NotNull GrowthTracking growthTracking) {
        Intrinsics.checkNotNullParameter(createConversationTripInvitationUseCase, "createConversationTripInvitationUseCase");
        Intrinsics.checkNotNullParameter(generateShortUrlUseCase, "generateShortUrlUseCase");
        Intrinsics.checkNotNullParameter(growthTracking, "growthTracking");
        this.createConversationTripInvitationUseCase = createConversationTripInvitationUseCase;
        this.generateShortUrlUseCase = generateShortUrlUseCase;
        this.growthTracking = growthTracking;
        InterfaceC5595d0<Exception> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._error = interfaceC5595d0M25715b;
        this.error = interfaceC5595d0M25715b;
        InterfaceC5595d0<ShareParams> interfaceC5595d0M25715b2 = C5609k0.m25715b(0, 0, null, 7, null);
        this._launchShareIntent = interfaceC5595d0M25715b2;
        this.launchShareIntent = interfaceC5595d0M25715b2;
    }

    private final C35122c.d createListener(final CreateConversationTripInviteModel response) {
        return new C35122c.d() { // from class: com.expedia.communications.vm.a
            @Override // io.branch.referral.C35122c.d
            /* renamed from: a */
            public final void mo41029a(String str, C35128f c35128f) {
                CommunicationCenterCreateTripInvitationDialogViewModelImpl.createListener$lambda$0(this.f51526a, response, str, c35128f);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createListener$lambda$0(CommunicationCenterCreateTripInvitationDialogViewModelImpl communicationCenterCreateTripInvitationDialogViewModelImpl, CreateConversationTripInviteModel createConversationTripInviteModel, String str, C35128f c35128f) {
        C84086k.m264625d(C4089e1.m18680a(communicationCenterCreateTripInvitationDialogViewModelImpl), null, null, new C14222x5b9e2857(c35128f, communicationCenterCreateTripInvitationDialogViewModelImpl, createConversationTripInviteModel, str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccess(CreateConversationTripInviteModel response) {
        this.generateShortUrlUseCase.invoke(response, createListener(response));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shareText(String message, String deeplinkURL, String expirationMessage) {
        return message + " " + deeplinkURL + " " + expirationMessage;
    }

    @Override // com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<Exception> getError() {
        return this.error;
    }

    @Override // com.expedia.bookings.androidcommon.trips.AbstractTripsShareDialogFragmentViewModel
    @NotNull
    public InterfaceC5605i0<ShareParams> getLaunchShareIntent() {
        return this.launchShareIntent;
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModel
    public void loadIntent(@NotNull String tripViewId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142231(tripViewId, null), 3, null);
    }

    @Override // com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModel
    public void triggerError() {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C142241(null), 3, null);
    }
}
