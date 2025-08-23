package com.expedia.communications.p109vm;

import com.expedia.analytics.tracking.GrowthTracking;
import com.expedia.communications.domain.CreateConversationTripInvitationUseCase;
import com.expedia.communications.domain.GenerateShortUrlUseCase;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.vm.CommunicationCenterCreateTripInvitationDialogViewModelImpl_Factory */
/* loaded from: classes5.dex */
public final class C14225xcaa561c2 implements InterfaceC86007c<CommunicationCenterCreateTripInvitationDialogViewModelImpl> {
    private final InterfaceC83974a<CreateConversationTripInvitationUseCase> createConversationTripInvitationUseCaseProvider;
    private final InterfaceC83974a<GenerateShortUrlUseCase> generateShortUrlUseCaseProvider;
    private final InterfaceC83974a<GrowthTracking> growthTrackingProvider;

    public C14225xcaa561c2(InterfaceC83974a<CreateConversationTripInvitationUseCase> interfaceC83974a, InterfaceC83974a<GenerateShortUrlUseCase> interfaceC83974a2, InterfaceC83974a<GrowthTracking> interfaceC83974a3) {
        this.createConversationTripInvitationUseCaseProvider = interfaceC83974a;
        this.generateShortUrlUseCaseProvider = interfaceC83974a2;
        this.growthTrackingProvider = interfaceC83974a3;
    }

    public static C14225xcaa561c2 create(InterfaceC83974a<CreateConversationTripInvitationUseCase> interfaceC83974a, InterfaceC83974a<GenerateShortUrlUseCase> interfaceC83974a2, InterfaceC83974a<GrowthTracking> interfaceC83974a3) {
        return new C14225xcaa561c2(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CommunicationCenterCreateTripInvitationDialogViewModelImpl newInstance(CreateConversationTripInvitationUseCase createConversationTripInvitationUseCase, GenerateShortUrlUseCase generateShortUrlUseCase, GrowthTracking growthTracking) {
        return new CommunicationCenterCreateTripInvitationDialogViewModelImpl(createConversationTripInvitationUseCase, generateShortUrlUseCase, growthTracking);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterCreateTripInvitationDialogViewModelImpl get() {
        return newInstance(this.createConversationTripInvitationUseCaseProvider.get(), this.generateShortUrlUseCaseProvider.get(), this.growthTrackingProvider.get());
    }
}
