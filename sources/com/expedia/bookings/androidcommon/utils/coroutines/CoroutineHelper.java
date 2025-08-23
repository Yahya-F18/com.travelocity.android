package com.expedia.bookings.androidcommon.utils.coroutines;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CoroutineHelper.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "", "Lxv3/k0;", "dispatcher", "Lxv3/b2;", "job", "Lxv3/o0;", "getCoroutineScope", "(Lxv3/k0;Lxv3/b2;)Lxv3/o0;", "", "cancelJob", "(Lxv3/b2;)V", "", "isJobActive", "(Lxv3/b2;)Z", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CoroutineHelper {

    /* compiled from: CoroutineHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ InterfaceC84103o0 getCoroutineScope$default(CoroutineHelper coroutineHelper, AbstractC84087k0 abstractC84087k0, InterfaceC84046b2 interfaceC84046b2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCoroutineScope");
            }
            if ((i14 & 2) != 0) {
                interfaceC84046b2 = null;
            }
            return coroutineHelper.getCoroutineScope(abstractC84087k0, interfaceC84046b2);
        }
    }

    void cancelJob(InterfaceC84046b2 job);

    @NotNull
    InterfaceC84103o0 getCoroutineScope(@NotNull AbstractC84087k0 dispatcher, InterfaceC84046b2 job);

    boolean isJobActive(InterfaceC84046b2 job);
}
