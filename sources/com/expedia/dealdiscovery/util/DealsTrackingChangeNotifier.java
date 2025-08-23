package com.expedia.dealdiscovery.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTrackingChangeNotifier.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/DealsTrackingChangeNotifier;", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeListener;", "notify", "", "changeTrigger", "Lcom/expedia/dealdiscovery/util/DealsChangeNotifierTriggers;", "(Lcom/expedia/dealdiscovery/util/DealsChangeNotifierTriggers;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface DealsTrackingChangeNotifier extends DealsTrackingChangeListener {
    Object notify(@NotNull DealsChangeNotifierTriggers dealsChangeNotifierTriggers, @NotNull Continuation<? super Unit> continuation);
}
