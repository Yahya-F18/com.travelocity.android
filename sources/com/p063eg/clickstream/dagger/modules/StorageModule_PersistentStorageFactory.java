package com.p063eg.clickstream.dagger.modules;

import android.content.Context;
import com.p063eg.clickstream.storage.Persistence;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class StorageModule_PersistentStorageFactory implements InterfaceC86007c<Persistence<Long, String>> {
    private final InterfaceC83974a<Context> contextProvider;
    private final StorageModule module;

    public StorageModule_PersistentStorageFactory(StorageModule storageModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = storageModule;
        this.contextProvider = interfaceC83974a;
    }

    public static StorageModule_PersistentStorageFactory create(StorageModule storageModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new StorageModule_PersistentStorageFactory(storageModule, interfaceC83974a);
    }

    public static Persistence<Long, String> persistentStorage(StorageModule storageModule, Context context) {
        return (Persistence) C86010f.m270122e(storageModule.persistentStorage(context));
    }

    @Override // xt3.InterfaceC83974a
    public Persistence<Long, String> get() {
        return persistentStorage(this.module, this.contextProvider.get());
    }
}
