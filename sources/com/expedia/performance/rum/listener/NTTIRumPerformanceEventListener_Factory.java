package com.expedia.performance.rum.listener;

import com.expedia.performance.rum.reportable.Reportable;
import com.expedia.performance.rum.traceable.Traceable;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class NTTIRumPerformanceEventListener_Factory implements InterfaceC86007c<NTTIRumPerformanceEventListener> {
    private final InterfaceC83974a<List<? extends Reportable>> reportersProvider;
    private final InterfaceC83974a<List<? extends Traceable>> tracersProvider;

    public NTTIRumPerformanceEventListener_Factory(InterfaceC83974a<List<? extends Reportable>> interfaceC83974a, InterfaceC83974a<List<? extends Traceable>> interfaceC83974a2) {
        this.reportersProvider = interfaceC83974a;
        this.tracersProvider = interfaceC83974a2;
    }

    public static NTTIRumPerformanceEventListener_Factory create(InterfaceC83974a<List<? extends Reportable>> interfaceC83974a, InterfaceC83974a<List<? extends Traceable>> interfaceC83974a2) {
        return new NTTIRumPerformanceEventListener_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static NTTIRumPerformanceEventListener newInstance(List<? extends Reportable> list, List<? extends Traceable> list2) {
        return new NTTIRumPerformanceEventListener(list, list2);
    }

    @Override // xt3.InterfaceC83974a
    public NTTIRumPerformanceEventListener get() {
        return newInstance(this.reportersProvider.get(), this.tracersProvider.get());
    }
}
