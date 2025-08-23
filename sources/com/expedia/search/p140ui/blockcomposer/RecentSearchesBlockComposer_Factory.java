package com.expedia.search.p140ui.blockcomposer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RecentSearchesBlockComposer_Factory implements InterfaceC86007c<RecentSearchesBlockComposer> {

    public static final class InstanceHolder {
        private static final RecentSearchesBlockComposer_Factory INSTANCE = new RecentSearchesBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static RecentSearchesBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecentSearchesBlockComposer newInstance() {
        return new RecentSearchesBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchesBlockComposer get() {
        return newInstance();
    }
}
