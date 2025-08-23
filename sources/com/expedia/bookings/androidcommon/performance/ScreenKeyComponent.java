package com.expedia.bookings.androidcommon.performance;

import kotlin.Metadata;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenKeyComponent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J+\u0010\u0006\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "", "Lma/u0$a;", "D", "Lma/u0;", "operation", "getKeyComponentByOperation", "(Lma/u0;)Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "getScreenId", "()Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "screenId", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "getComponentId", "()Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "componentId", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ScreenKeyComponent {
    @NotNull
    ComponentId getComponentId();

    <D extends InterfaceC46502u0.a> ScreenKeyComponent getKeyComponentByOperation(InterfaceC46502u0<D> operation);

    @NotNull
    ScreenIdentifier getScreenId();
}
