package com.expedia.bookings.androidcommon.utils;

import android.os.Build;
import du3.C23268a;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okio.Segment;
import xv3.InterfaceC84103o0;

/* compiled from: DeviceInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.utils.DeviceInfoProviderImpl$Companion$performRootCheck$2", m123675f = "DeviceInfoProvider.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class DeviceInfoProviderImpl$Companion$performRootCheck$2 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Runtime $runtime;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfoProviderImpl$Companion$performRootCheck$2(Runtime runtime, Continuation<? super DeviceInfoProviderImpl$Companion$performRootCheck$2> continuation) {
        super(2, continuation);
        this.$runtime = runtime;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeviceInfoProviderImpl$Companion$performRootCheck$2 deviceInfoProviderImpl$Companion$performRootCheck$2 = new DeviceInfoProviderImpl$Companion$performRootCheck$2(this.$runtime, continuation);
        deviceInfoProviderImpl$Companion$performRootCheck$2.L$0 = obj;
        return deviceInfoProviderImpl$Companion$performRootCheck$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InputStream inputStream;
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        List<String> listM123530q = C41063f.m123530q("/data/local", "/data/local/bin", "/data/local/xbin", "/sbin", "/su/bin", "/system", "/system/app", "/system/bin", "/system/bin/.ext", "/system/bin/failsafe", "/system/sd/xbin", "/system/usr/we-need-root", "/system/xbin");
        List listM123530q2 = C41063f.m123530q("magisk", "su", "su2", "superuser.apk", "Superuser.apk", "su-backup", ".su", "busybox", "busybox.apk");
        for (String str : listM123530q) {
            Iterator it = listM123530q2.iterator();
            while (it.hasNext()) {
                if (new File(str + AgentHeaderCreator.AGENT_DIVIDER + ((String) it.next())).exists()) {
                    return Boxing.m123669a(true);
                }
            }
        }
        String str2 = Build.TAGS;
        if (str2 != null && StringsKt.m130301U(str2, "test-keys", false, 2, null)) {
            return Boxing.m123669a(true);
        }
        Runtime runtime = this.$runtime;
        try {
            Result.Companion companion = Result.INSTANCE;
            inputStream = runtime.exec(new String[]{"/system/xbin/which", "su"}).getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m122974b(ResultKt.m122983a(th4));
        }
        if (new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8), Segment.SIZE).readLine() != null) {
            return Boxing.m123669a(true);
        }
        Result.m122974b(Unit.f159932a);
        return Boxing.m123669a(false);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Boolean> continuation) {
        return ((DeviceInfoProviderImpl$Companion$performRootCheck$2) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
