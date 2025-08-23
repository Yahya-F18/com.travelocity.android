package com.expedia.communications.dagger;

import com.expedia.communications.core.network.DownloadAttachmentsService;
import com.expedia.communications.core.network.UploadAttachmentsService;
import ns1.C55990j;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.communications.dagger.CommunicationCenterInboxModule_Companion_ProvideAttachmentViewModelFactoryFactory */
/* loaded from: classes5.dex */
public final class C14122x152d956b implements InterfaceC86007c<C55990j> {
    private final InterfaceC83974a<DownloadAttachmentsService> downloadAttachmentsServiceProvider;
    private final InterfaceC83974a<UploadAttachmentsService> uploadAttachmentsServiceProvider;

    public C14122x152d956b(InterfaceC83974a<DownloadAttachmentsService> interfaceC83974a, InterfaceC83974a<UploadAttachmentsService> interfaceC83974a2) {
        this.downloadAttachmentsServiceProvider = interfaceC83974a;
        this.uploadAttachmentsServiceProvider = interfaceC83974a2;
    }

    public static C14122x152d956b create(InterfaceC83974a<DownloadAttachmentsService> interfaceC83974a, InterfaceC83974a<UploadAttachmentsService> interfaceC83974a2) {
        return new C14122x152d956b(interfaceC83974a, interfaceC83974a2);
    }

    public static C55990j provideAttachmentViewModelFactory(DownloadAttachmentsService downloadAttachmentsService, UploadAttachmentsService uploadAttachmentsService) {
        return (C55990j) C86010f.m270122e(CommunicationCenterInboxModule.INSTANCE.provideAttachmentViewModelFactory(downloadAttachmentsService, uploadAttachmentsService));
    }

    @Override // xt3.InterfaceC83974a
    public C55990j get() {
        return provideAttachmentViewModelFactory(this.downloadAttachmentsServiceProvider.get(), this.uploadAttachmentsServiceProvider.get());
    }
}
