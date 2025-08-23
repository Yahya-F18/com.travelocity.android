package com.expedia.bookings.util;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: delegates.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u001aI\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\b\b\u0000\u0010\u0003*\u00020\u00022#\b\u0004\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u0011H\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0005H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, m122960d2 = {"notNullAndObservable", "Lkotlin/properties/ReadWriteProperty;", "", "T", "onChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "newValue", "", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DelegatesKt {
    @NotNull
    public static final <T> ReadWriteProperty<Object, T> notNullAndObservable(@NotNull final Function1<? super T, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return new NotNullObservableProperty<T>() { // from class: com.expedia.bookings.util.DelegatesKt.notNullAndObservable.1
            @Override // com.expedia.bookings.util.NotNullObservableProperty
            public void afterChange(T newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                onChange.invoke(newValue);
            }
        };
    }
}
