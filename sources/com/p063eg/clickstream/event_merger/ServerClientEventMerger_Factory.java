package com.p063eg.clickstream.event_merger;

import com.google.gson.C19427e;
import com.p063eg.clickstream.JsonMerger;
import com.p063eg.clickstream.serde.Packer;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes13.dex */
public final class ServerClientEventMerger_Factory implements InterfaceC86007c<ServerClientEventMerger> {
    private final InterfaceC83974a<Packer> eventPackerProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<JsonMerger> mergerProvider;

    public ServerClientEventMerger_Factory(InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<JsonMerger> interfaceC83974a2, InterfaceC83974a<Packer> interfaceC83974a3) {
        this.gsonProvider = interfaceC83974a;
        this.mergerProvider = interfaceC83974a2;
        this.eventPackerProvider = interfaceC83974a3;
    }

    public static ServerClientEventMerger_Factory create(InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<JsonMerger> interfaceC83974a2, InterfaceC83974a<Packer> interfaceC83974a3) {
        return new ServerClientEventMerger_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ServerClientEventMerger newInstance(C19427e c19427e, JsonMerger jsonMerger, Packer packer) {
        return new ServerClientEventMerger(c19427e, jsonMerger, packer);
    }

    @Override // xt3.InterfaceC83974a
    public ServerClientEventMerger get() {
        return newInstance(this.gsonProvider.get(), this.mergerProvider.get(), this.eventPackerProvider.get());
    }
}
