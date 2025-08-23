package com.expedia.flights.flightsInfoSite.utils;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInfoSitePrefetchManager.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R,\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/utils/FlightsInfoSitePrefetchManager;", "", "Lxv3/o0;", "coroutineScope", "<init>", "(Lxv3/o0;)V", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "prefetchOnce", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "cancelAllPrefetches", "()V", "Lxv3/o0;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lxv3/b2;", "prefetchJobs", "Ljava/util/concurrent/ConcurrentHashMap;", "getPrefetchJobs", "()Ljava/util/concurrent/ConcurrentHashMap;", "getPrefetchJobs$annotations", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSitePrefetchManager {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC84103o0 coroutineScope;

    @NotNull
    private final ConcurrentHashMap<String, InterfaceC84046b2> prefetchJobs;

    public FlightsInfoSitePrefetchManager(@NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.prefetchJobs = new ConcurrentHashMap<>();
    }

    public final void cancelAllPrefetches() {
        Collection<InterfaceC84046b2> collectionValues = this.prefetchJobs.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            InterfaceC84046b2.a.m264439a((InterfaceC84046b2) it.next(), null, 1, null);
        }
        this.prefetchJobs.clear();
    }

    @NotNull
    public final ConcurrentHashMap<String, InterfaceC84046b2> getPrefetchJobs() {
        return this.prefetchJobs;
    }

    public final void prefetchOnce(@NotNull String key, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.prefetchJobs.containsKey(key)) {
            return;
        }
        this.prefetchJobs.put(key, C84086k.m264625d(this.coroutineScope, null, null, new FlightsInfoSitePrefetchManager$prefetchOnce$job$1(block, null), 3, null));
    }

    public static /* synthetic */ void getPrefetchJobs$annotations() {
    }
}
