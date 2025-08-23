package com.expedia.bookings.androidcommon.util;

import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;

/* compiled from: DebounceProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/util/DebounceProvider;", "T", "", "debounceTime", "", Navigation.CAR_SEARCH_PARAMS, "(Ljava/lang/Object;)J", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface DebounceProvider<T> {
    long debounceTime(T params);
}
