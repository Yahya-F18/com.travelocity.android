package com.expedia.cars.network.carapi;

import kotlin.Metadata;

/* compiled from: Result.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/network/carapi/Failure;", "T", "Lcom/expedia/cars/network/carapi/Result;", "error", "", "<init>", "(Ljava/lang/Throwable;)V", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class Failure<T> extends Result<T> {
    public static final int $stable = 0;

    public Failure(Throwable th4) {
        super(null, th4, null);
    }
}
