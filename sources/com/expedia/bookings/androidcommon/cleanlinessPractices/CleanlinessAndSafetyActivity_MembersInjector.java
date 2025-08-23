package com.expedia.bookings.androidcommon.cleanlinessPractices;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class CleanlinessAndSafetyActivity_MembersInjector implements InterfaceC53110b<CleanlinessAndSafetyActivity> {
    private final InterfaceC83974a<CleanlinessAndSafetyActivityVM> activityVMProvider;

    public CleanlinessAndSafetyActivity_MembersInjector(InterfaceC83974a<CleanlinessAndSafetyActivityVM> interfaceC83974a) {
        this.activityVMProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<CleanlinessAndSafetyActivity> create(InterfaceC83974a<CleanlinessAndSafetyActivityVM> interfaceC83974a) {
        return new CleanlinessAndSafetyActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectActivityVM(CleanlinessAndSafetyActivity cleanlinessAndSafetyActivity, CleanlinessAndSafetyActivityVM cleanlinessAndSafetyActivityVM) {
        cleanlinessAndSafetyActivity.activityVM = cleanlinessAndSafetyActivityVM;
    }

    public void injectMembers(CleanlinessAndSafetyActivity cleanlinessAndSafetyActivity) {
        injectActivityVM(cleanlinessAndSafetyActivity, this.activityVMProvider.get());
    }
}
