package com.expedia.bookings.androidcommon.utils.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CoroutineHelperImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelperImpl;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "<init>", "()V", "Lxv3/k0;", "dispatcher", "Lxv3/b2;", "job", "Lxv3/o0;", "getCoroutineScope", "(Lxv3/k0;Lxv3/b2;)Lxv3/o0;", "", "cancelJob", "(Lxv3/b2;)V", "", "isJobActive", "(Lxv3/b2;)Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CoroutineHelperImpl implements CoroutineHelper {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper
    public void cancelJob(InterfaceC84046b2 job) {
        if (job != null) {
            InterfaceC84046b2.a.m264439a(job, null, 1, null);
        }
    }

    @Override // com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper
    @NotNull
    public InterfaceC84103o0 getCoroutineScope(@NotNull AbstractC84087k0 dispatcher, InterfaceC84046b2 job) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return job != null ? C84107p0.m264714a(dispatcher.plus(job)) : C84107p0.m264714a(dispatcher);
    }

    @Override // com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper
    public boolean isJobActive(InterfaceC84046b2 job) {
        if (job != null) {
            return job.mo264413a();
        }
        return false;
    }
}
