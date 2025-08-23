package com.p063eg.clickstream.time;

import kotlin.Metadata;

/* compiled from: DateTimeProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m122960d2 = {"Lcom/eg/clickstream/time/DateTimeProvider;", "Lcom/eg/clickstream/time/DateTimeSource;", "()V", "now", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class DateTimeProvider implements DateTimeSource {
    @Override // com.p063eg.clickstream.time.DateTimeSource
    public long now() {
        return System.currentTimeMillis();
    }
}
