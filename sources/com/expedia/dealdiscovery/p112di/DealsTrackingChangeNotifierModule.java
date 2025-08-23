package com.expedia.dealdiscovery.p112di;

import com.expedia.dealdiscovery.util.DealsTrackingChangeListener;
import com.expedia.dealdiscovery.util.DealsTrackingChangeNotifier;
import com.expedia.dealdiscovery.util.DealsTrackingChangeNotifierImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTrackingChangeNotifierModule.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H'¨\u0006\n"}, m122960d2 = {"Lcom/expedia/dealdiscovery/di/DealsTrackingChangeNotifierModule;", "", "<init>", "()V", "provideChangeNotifier", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeNotifier;", "impl", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeNotifierImpl;", "provideChangeNotifierListener", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeListener;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class DealsTrackingChangeNotifierModule {
    public static final int $stable = 0;

    @NotNull
    public abstract DealsTrackingChangeNotifier provideChangeNotifier(@NotNull DealsTrackingChangeNotifierImpl impl);

    @NotNull
    public abstract DealsTrackingChangeListener provideChangeNotifierListener(@NotNull DealsTrackingChangeNotifier impl);
}
