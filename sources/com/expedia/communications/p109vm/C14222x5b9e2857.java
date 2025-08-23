package com.expedia.communications.p109vm;

import com.expedia.communications.data.model.CreateConversationTripInviteModel;
import io.branch.referral.C35128f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterCreateTripInvitationDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl$createListener$1$1", m123675f = "CommunicationCenterCreateTripInvitationDialogViewModel.kt", m123676l = {74, 76}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl$createListener$1$1 */
/* loaded from: classes5.dex */
public final class C14222x5b9e2857 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C35128f $error;
    final /* synthetic */ CreateConversationTripInviteModel $response;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ CommunicationCenterCreateTripInvitationDialogViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14222x5b9e2857(C35128f c35128f, CommunicationCenterCreateTripInvitationDialogViewModelImpl communicationCenterCreateTripInvitationDialogViewModelImpl, CreateConversationTripInviteModel createConversationTripInviteModel, String str, Continuation<? super C14222x5b9e2857> continuation) {
        super(2, continuation);
        this.$error = c35128f;
        this.this$0 = communicationCenterCreateTripInvitationDialogViewModelImpl;
        this.$response = createConversationTripInviteModel;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C14222x5b9e2857(this.$error, this.this$0, this.$response, this.$url, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
    
        if (r12.emit(r5, r11) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008a, code lost:
    
        if (r12.emit(r1, r11) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008c, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L17:
            kotlin.ResultKt.m122984b(r12)
            goto L8d
        L1b:
            kotlin.ResultKt.m122984b(r12)
            io.branch.referral.f r12 = r11.$error
            if (r12 != 0) goto L73
            com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl r12 = r11.this$0
            com.expedia.communications.data.model.CreateConversationTripInviteModel r1 = r11.$response
            java.lang.String r1 = r1.getMessage()
            kotlin.jvm.internal.Intrinsics.m123812g(r1)
            java.lang.String r2 = r11.$url
            kotlin.jvm.internal.Intrinsics.m123812g(r2)
            com.expedia.communications.data.model.CreateConversationTripInviteModel r4 = r11.$response
            java.lang.String r4 = r4.getExpirationMessage()
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            java.lang.String r9 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.access$shareText(r12, r1, r2, r4)
            java.lang.String r6 = r11.$url
            kotlin.jvm.internal.Intrinsics.m123812g(r6)
            com.expedia.communications.data.model.CreateConversationTripInviteModel r12 = r11.$response
            java.lang.String r12 = r12.getTitle()
            if (r12 != 0) goto L4e
            java.lang.String r12 = ""
        L4e:
            r7 = r12
            com.expedia.bookings.androidcommon.socialshare.ShareParams r5 = new com.expedia.bookings.androidcommon.socialshare.ShareParams
            java.lang.String r8 = "tripInvite"
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl r12 = r11.this$0
            com.expedia.analytics.tracking.GrowthTracking r12 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.access$getGrowthTracking$p(r12)
            java.lang.String r1 = "tripInvite"
            r12.trackGrowthShareInviteToTripClicked(r1)
            com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl r12 = r11.this$0
            aw3.d0 r12 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.access$get_launchShareIntent$p(r12)
            r11.label = r3
            java.lang.Object r11 = r12.emit(r5, r11)
            if (r11 != r0) goto L8d
            goto L8c
        L73:
            com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl r12 = r11.this$0
            aw3.d0 r12 = com.expedia.communications.p109vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl.access$get_error$p(r12)
            java.lang.Exception r1 = new java.lang.Exception
            io.branch.referral.f r3 = r11.$error
            java.lang.String r3 = r3.m105031b()
            r1.<init>(r3)
            r11.label = r2
            java.lang.Object r11 = r12.emit(r1, r11)
            if (r11 != r0) goto L8d
        L8c:
            return r0
        L8d:
            kotlin.Unit r11 = kotlin.Unit.f159932a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.p109vm.C14222x5b9e2857.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C14222x5b9e2857) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
