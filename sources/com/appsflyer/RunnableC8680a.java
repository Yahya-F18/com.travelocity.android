package com.appsflyer;

import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* renamed from: com.appsflyer.a */
/* loaded from: classes12.dex */
public final /* synthetic */ class RunnableC8680a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Function1 f43845d;

    public /* synthetic */ RunnableC8680a(Function1 function1) {
        this.f43845d = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AFLogger.getMediationNetwork(this.f43845d);
    }
}
