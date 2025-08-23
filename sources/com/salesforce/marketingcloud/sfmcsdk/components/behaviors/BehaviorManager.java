package com.salesforce.marketingcloud.sfmcsdk.components.behaviors;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.EnumSet;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BehaviorManager.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\n"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/components/behaviors/BehaviorManager;", "", "registerForBehaviors", "", "behaviorTypes", "Ljava/util/EnumSet;", "Lcom/salesforce/marketingcloud/sfmcsdk/components/behaviors/BehaviorType;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/salesforce/marketingcloud/sfmcsdk/components/behaviors/BehaviorListener;", "unregisterForAllBehaviors", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public interface BehaviorManager {
    void registerForBehaviors(@NotNull EnumSet<BehaviorType> behaviorTypes, @NotNull BehaviorListener listener);

    void unregisterForAllBehaviors(@NotNull BehaviorListener listener);
}
