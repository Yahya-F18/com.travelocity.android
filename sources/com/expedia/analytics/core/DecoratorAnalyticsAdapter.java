package com.expedia.analytics.core;

import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pj0.InterfaceC60320a;
import pj0.InterfaceC60321b;
import pj0.InterfaceC60322c;

/* compiled from: DecoratorAnalyticsAdapter.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/analytics/core/DecoratorAnalyticsAdapter;", "Lpj0/c;", "", "providersSet", "<init>", "(Ljava/util/Set;)V", "Lpj0/b;", "event", "Lpj0/a;", "context", "", "trackEvent", "(Lpj0/b;Lpj0/a;)V", "Ljava/util/Set;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class DecoratorAnalyticsAdapter implements InterfaceC60322c {

    @NotNull
    private final Set<InterfaceC60322c> providersSet;

    /* JADX WARN: Multi-variable type inference failed */
    public DecoratorAnalyticsAdapter(@NotNull Set<? extends InterfaceC60322c> providersSet) {
        Intrinsics.checkNotNullParameter(providersSet, "providersSet");
        this.providersSet = providersSet;
    }

    @Override // pj0.InterfaceC60322c
    public void trackEvent(@NotNull InterfaceC60321b event, InterfaceC60320a context) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = this.providersSet.iterator();
        while (it.hasNext()) {
            ((InterfaceC60322c) it.next()).trackEvent(event, context);
        }
    }
}
