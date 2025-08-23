package com.expedia.profile.helpfeedback.actionhandler;

import tz2.AbstractC74583o;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class HelpFeedbackActionHandlerImpl_Factory implements InterfaceC86007c<HelpFeedbackActionHandlerImpl> {
    private final InterfaceC83974a<AbstractC74583o> experimentProvider;

    public HelpFeedbackActionHandlerImpl_Factory(InterfaceC83974a<AbstractC74583o> interfaceC83974a) {
        this.experimentProvider = interfaceC83974a;
    }

    public static HelpFeedbackActionHandlerImpl_Factory create(InterfaceC83974a<AbstractC74583o> interfaceC83974a) {
        return new HelpFeedbackActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static HelpFeedbackActionHandlerImpl newInstance(AbstractC74583o abstractC74583o) {
        return new HelpFeedbackActionHandlerImpl(abstractC74583o);
    }

    @Override // xt3.InterfaceC83974a
    public HelpFeedbackActionHandlerImpl get() {
        return newInstance(this.experimentProvider.get());
    }
}
