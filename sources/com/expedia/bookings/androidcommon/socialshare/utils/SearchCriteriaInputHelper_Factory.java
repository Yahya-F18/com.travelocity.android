package com.expedia.bookings.androidcommon.socialshare.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SearchCriteriaInputHelper_Factory implements InterfaceC86007c<SearchCriteriaInputHelper> {

    public static final class InstanceHolder {
        private static final SearchCriteriaInputHelper_Factory INSTANCE = new SearchCriteriaInputHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static SearchCriteriaInputHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SearchCriteriaInputHelper newInstance() {
        return new SearchCriteriaInputHelper();
    }

    @Override // xt3.InterfaceC83974a
    public SearchCriteriaInputHelper get() {
        return newInstance();
    }
}
