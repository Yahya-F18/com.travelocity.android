package com.expedia.profile.transformer.action;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RewardProgramFormActionTransformer_Factory implements InterfaceC86007c<RewardProgramFormActionTransformer> {

    public static final class InstanceHolder {
        private static final RewardProgramFormActionTransformer_Factory INSTANCE = new RewardProgramFormActionTransformer_Factory();

        private InstanceHolder() {
        }
    }

    public static RewardProgramFormActionTransformer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RewardProgramFormActionTransformer newInstance() {
        return new RewardProgramFormActionTransformer();
    }

    @Override // xt3.InterfaceC83974a
    public RewardProgramFormActionTransformer get() {
        return newInstance();
    }
}
