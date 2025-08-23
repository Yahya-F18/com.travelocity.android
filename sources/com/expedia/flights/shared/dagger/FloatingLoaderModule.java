package com.expedia.flights.shared.dagger;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FloatingLoaderModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/flights/shared/dagger/FloatingLoaderModule;", "", "<init>", "()V", "Lvt3/b;", "", "provideFloatingLoaderSubject", "()Lvt3/b;", "floatingLoader", "Lvt3/b;", "getFloatingLoader", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FloatingLoaderModule {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Boolean> floatingLoader;

    public FloatingLoaderModule() {
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.floatingLoader = c78332bM246056c;
    }

    @NotNull
    public final C78332b<Boolean> getFloatingLoader() {
        return this.floatingLoader;
    }

    @NotNull
    public final C78332b<Boolean> provideFloatingLoaderSubject() {
        return this.floatingLoader;
    }
}
