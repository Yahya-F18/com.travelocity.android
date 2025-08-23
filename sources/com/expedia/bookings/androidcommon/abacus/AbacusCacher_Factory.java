package com.expedia.bookings.androidcommon.abacus;

import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.util.ForceBucketPreferencesHelper;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.google.gson.C19427e;
import java.util.List;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AbacusCacher_Factory implements InterfaceC86007c<AbacusCacher> {
    private final InterfaceC83974a<List<Integer>> abTestsProvider;
    private final InterfaceC83974a<AbacusResponseUtil> abacusResponseUtilProvider;
    private final InterfaceC83974a<C10185Db> dbProvider;
    private final InterfaceC83974a<ForceBucketPreferencesHelper> forceBucketPreferencesHelperProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<Boolean> isDebugModeProvider;
    private final InterfaceC83974a<PersistenceProvider> persistenceProvider;

    public AbacusCacher_Factory(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<C10185Db> interfaceC83974a3, InterfaceC83974a<AbacusResponseUtil> interfaceC83974a4, InterfaceC83974a<ForceBucketPreferencesHelper> interfaceC83974a5, InterfaceC83974a<Boolean> interfaceC83974a6, InterfaceC83974a<List<Integer>> interfaceC83974a7) {
        this.persistenceProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
        this.dbProvider = interfaceC83974a3;
        this.abacusResponseUtilProvider = interfaceC83974a4;
        this.forceBucketPreferencesHelperProvider = interfaceC83974a5;
        this.isDebugModeProvider = interfaceC83974a6;
        this.abTestsProvider = interfaceC83974a7;
    }

    public static AbacusCacher_Factory create(InterfaceC83974a<PersistenceProvider> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<C10185Db> interfaceC83974a3, InterfaceC83974a<AbacusResponseUtil> interfaceC83974a4, InterfaceC83974a<ForceBucketPreferencesHelper> interfaceC83974a5, InterfaceC83974a<Boolean> interfaceC83974a6, InterfaceC83974a<List<Integer>> interfaceC83974a7) {
        return new AbacusCacher_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static AbacusCacher newInstance(PersistenceProvider persistenceProvider, C19427e c19427e, C10185Db c10185Db, AbacusResponseUtil abacusResponseUtil, ForceBucketPreferencesHelper forceBucketPreferencesHelper, boolean z14, List<Integer> list) {
        return new AbacusCacher(persistenceProvider, c19427e, c10185Db, abacusResponseUtil, forceBucketPreferencesHelper, z14, list);
    }

    @Override // xt3.InterfaceC83974a
    public AbacusCacher get() {
        return newInstance(this.persistenceProvider.get(), this.gsonProvider.get(), this.dbProvider.get(), this.abacusResponseUtilProvider.get(), this.forceBucketPreferencesHelperProvider.get(), this.isDebugModeProvider.get().booleanValue(), this.abTestsProvider.get());
    }
}
