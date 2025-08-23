package com.expedia.bookings.dagger;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sg0.C68665a;

/* compiled from: DatadogModule.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/dagger/DatadogModule;", "", "<init>", "()V", "Lsg0/a$a;", "provideDatadogEventListenerFactory", "()Lsg0/a$a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DatadogModule {
    public static final int $stable = 0;

    @NotNull
    public static final DatadogModule INSTANCE = new DatadogModule();

    private DatadogModule() {
    }

    @NotNull
    public final C68665a.a provideDatadogEventListenerFactory() {
        return new C68665a.a(null, 1, null);
    }
}
