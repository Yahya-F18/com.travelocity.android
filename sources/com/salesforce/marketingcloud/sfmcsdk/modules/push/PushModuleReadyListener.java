package com.salesforce.marketingcloud.sfmcsdk.modules.push;

import com.salesforce.marketingcloud.sfmcsdk.modules.ModuleInterface;
import com.salesforce.marketingcloud.sfmcsdk.modules.ModuleReadyListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushModuleInterface.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/modules/push/PushModuleReadyListener;", "Lcom/salesforce/marketingcloud/sfmcsdk/modules/ModuleReadyListener;", "ready", "", "module", "Lcom/salesforce/marketingcloud/sfmcsdk/modules/ModuleInterface;", "Lcom/salesforce/marketingcloud/sfmcsdk/modules/push/PushModuleInterface;", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public interface PushModuleReadyListener extends ModuleReadyListener {

    /* compiled from: PushModuleInterface.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void ready(@NotNull PushModuleReadyListener pushModuleReadyListener, @NotNull ModuleInterface module) {
            Intrinsics.checkNotNullParameter(module, "module");
            pushModuleReadyListener.ready((PushModuleInterface) module);
        }
    }

    @Override // com.salesforce.marketingcloud.sfmcsdk.modules.ModuleReadyListener
    void ready(@NotNull ModuleInterface module);

    void ready(@NotNull PushModuleInterface module);
}
