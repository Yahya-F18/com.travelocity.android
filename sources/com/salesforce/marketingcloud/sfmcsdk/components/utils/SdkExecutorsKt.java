package com.salesforce.marketingcloud.sfmcsdk.components.utils;

import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SdkExecutors.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¨\u0006\u0007"}, m122960d2 = {"namedRunnable", "", "Ljava/util/concurrent/ExecutorService;", "name", "", "block", "Lkotlin/Function0;", "sfmcsdk_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class SdkExecutorsKt {
    public static final void namedRunnable(@NotNull ExecutorService executorService, @NotNull String name, @NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(executorService, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        executorService.execute(new NamedRunnable(name, new Object[0]) { // from class: com.salesforce.marketingcloud.sfmcsdk.components.utils.SdkExecutorsKt.namedRunnable.1
            @Override // com.salesforce.marketingcloud.sfmcsdk.components.utils.NamedRunnable
            public void execute() {
                block.invoke();
            }
        });
    }
}
