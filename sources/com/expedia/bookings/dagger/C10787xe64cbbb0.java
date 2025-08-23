package com.expedia.bookings.dagger;

import com.expedia.bookings.egtnl.ExperimentMetadataRepository;
import com.expedia.bookings.egtnl.ExperimentMetadataRepositoryNoOp;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DebugModule_ProvideExperimentMetadataRepository$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10787xe64cbbb0 implements InterfaceC86007c<ExperimentMetadataRepository> {
    private final InterfaceC83974a<ExperimentMetadataRepositoryNoOp> implProvider;
    private final DebugModule module;

    public C10787xe64cbbb0(DebugModule debugModule, InterfaceC83974a<ExperimentMetadataRepositoryNoOp> interfaceC83974a) {
        this.module = debugModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10787xe64cbbb0 create(DebugModule debugModule, InterfaceC83974a<ExperimentMetadataRepositoryNoOp> interfaceC83974a) {
        return new C10787xe64cbbb0(debugModule, interfaceC83974a);
    }

    public static ExperimentMetadataRepository provideExperimentMetadataRepository$project_travelocityRelease(DebugModule debugModule, ExperimentMetadataRepositoryNoOp experimentMetadataRepositoryNoOp) {
        return (ExperimentMetadataRepository) C86010f.m270122e(debugModule.provideExperimentMetadataRepository$project_travelocityRelease(experimentMetadataRepositoryNoOp));
    }

    @Override // xt3.InterfaceC83974a
    public ExperimentMetadataRepository get() {
        return provideExperimentMetadataRepository$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
