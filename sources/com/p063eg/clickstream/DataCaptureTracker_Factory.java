package com.p063eg.clickstream;

import com.p063eg.clickstream.event.DataCaptureEvent;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class DataCaptureTracker_Factory implements InterfaceC86007c<DataCaptureTracker> {
    private final InterfaceC83974a<DataCaptureEvent.Builder> dataCaptureEventBuilderProvider;

    public DataCaptureTracker_Factory(InterfaceC83974a<DataCaptureEvent.Builder> interfaceC83974a) {
        this.dataCaptureEventBuilderProvider = interfaceC83974a;
    }

    public static DataCaptureTracker_Factory create(InterfaceC83974a<DataCaptureEvent.Builder> interfaceC83974a) {
        return new DataCaptureTracker_Factory(interfaceC83974a);
    }

    public static DataCaptureTracker newInstance(DataCaptureEvent.Builder builder) {
        return new DataCaptureTracker(builder);
    }

    @Override // xt3.InterfaceC83974a
    public DataCaptureTracker get() {
        return newInstance(this.dataCaptureEventBuilderProvider.get());
    }
}
