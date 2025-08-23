package com.expedia.bookings.egtnl;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ExperimentMetadataRepositoryNoOp_Factory implements InterfaceC86007c<ExperimentMetadataRepositoryNoOp> {

    public static final class InstanceHolder {
        private static final ExperimentMetadataRepositoryNoOp_Factory INSTANCE = new ExperimentMetadataRepositoryNoOp_Factory();

        private InstanceHolder() {
        }
    }

    public static ExperimentMetadataRepositoryNoOp_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ExperimentMetadataRepositoryNoOp newInstance() {
        return new ExperimentMetadataRepositoryNoOp();
    }

    @Override // xt3.InterfaceC83974a
    public ExperimentMetadataRepositoryNoOp get() {
        return newInstance();
    }
}
