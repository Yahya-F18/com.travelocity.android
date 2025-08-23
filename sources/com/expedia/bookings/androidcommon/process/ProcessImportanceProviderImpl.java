package com.expedia.bookings.androidcommon.process;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p039b8.InterfaceC6142a;

/* compiled from: ProcessImportanceProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\f\b\u0001\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0002\u0018\u00010\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/process/ProcessImportanceProviderImpl;", "Lcom/expedia/bookings/androidcommon/process/ProcessImportanceProvider;", "Lb8/a;", "Lcom/expedia/bookings/androidcommon/process/ProcessImportance;", "<init>", "()V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)Lcom/expedia/bookings/androidcommon/process/ProcessImportance;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "_importance", "Lcom/expedia/bookings/androidcommon/process/ProcessImportance;", "getImportance", "()Lcom/expedia/bookings/androidcommon/process/ProcessImportance;", "importance", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ProcessImportanceProviderImpl implements ProcessImportanceProvider, InterfaceC6142a<ProcessImportance> {

    @NotNull
    public static final ProcessImportanceProviderImpl INSTANCE = new ProcessImportanceProviderImpl();

    @NotNull
    private static ProcessImportance _importance = ProcessImportance.UNKNOWN;
    public static final int $stable = 8;

    private ProcessImportanceProviderImpl() {
    }

    @Override // p039b8.InterfaceC6142a
    @NotNull
    public List<Class<? extends InterfaceC6142a<?>>> dependencies() {
        return C41063f.m123527n();
    }

    @Override // com.expedia.bookings.androidcommon.process.ProcessImportanceProvider
    @NotNull
    public ProcessImportance getImportance() {
        return _importance;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    @Override // p039b8.InterfaceC6142a
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.expedia.bookings.androidcommon.process.ProcessImportance create(@org.jetbrains.annotations.NotNull android.content.Context r4) {
        /*
            r3 = this;
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.lang.String r3 = "activity"
            java.lang.Object r3 = r4.getSystemService(r3)
            boolean r4 = r3 instanceof android.app.ActivityManager
            r0 = 0
            if (r4 == 0) goto L13
            android.app.ActivityManager r3 = (android.app.ActivityManager) r3
            goto L14
        L13:
            r3 = r0
        L14:
            int r4 = android.os.Process.myPid()
            if (r3 == 0) goto L3f
            java.util.List r3 = r3.getRunningAppProcesses()
            if (r3 == 0) goto L3f
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L26:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r3.next()
            r2 = r1
            android.app.ActivityManager$RunningAppProcessInfo r2 = (android.app.ActivityManager.RunningAppProcessInfo) r2
            int r2 = r2.pid
            if (r2 != r4) goto L26
            r0 = r1
        L38:
            android.app.ActivityManager$RunningAppProcessInfo r0 = (android.app.ActivityManager.RunningAppProcessInfo) r0
            if (r0 == 0) goto L3f
            int r3 = r0.importance
            goto L45
        L3f:
            com.expedia.bookings.androidcommon.process.ProcessImportance r3 = com.expedia.bookings.androidcommon.process.ProcessImportance.UNKNOWN
            int r3 = r3.getImportance()
        L45:
            com.expedia.bookings.androidcommon.process.ProcessImportance$Companion r4 = com.expedia.bookings.androidcommon.process.ProcessImportance.INSTANCE
            com.expedia.bookings.androidcommon.process.ProcessImportance r3 = r4.get(r3)
            com.expedia.bookings.androidcommon.process.ProcessImportanceProviderImpl._importance = r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.process.ProcessImportanceProviderImpl.create(android.content.Context):com.expedia.bookings.androidcommon.process.ProcessImportance");
    }
}
