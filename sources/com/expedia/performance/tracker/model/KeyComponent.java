package com.expedia.performance.tracker.model;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import com.expedia.bookings.androidcommon.performance.KeyComponentValidator;
import com.expedia.bookings.androidcommon.performance.ScreenIdentifier;
import com.expedia.bookings.androidcommon.performance.ScreenKeyComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyComponent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u0004\u0018\u00010\u0000\"\b\b\u0000\u0010\u000e*\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/performance/tracker/model/KeyComponent;", "Lcom/expedia/bookings/androidcommon/performance/ScreenKeyComponent;", "Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "screenId", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "componentId", "", "", "operations", "Lcom/expedia/bookings/androidcommon/performance/KeyComponentValidator;", "validator", "<init>", "(Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;Lcom/expedia/bookings/androidcommon/performance/ComponentId;Ljava/util/List;Lcom/expedia/bookings/androidcommon/performance/KeyComponentValidator;)V", "Lma/u0$a;", "D", "Lma/u0;", "operation", "getKeyComponentByOperation", "(Lma/u0;)Lcom/expedia/performance/tracker/model/KeyComponent;", "Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "getScreenId", "()Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "getComponentId", "()Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "Ljava/util/List;", "getOperations", "()Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/performance/KeyComponentValidator;", "getValidator", "()Lcom/expedia/bookings/androidcommon/performance/KeyComponentValidator;", "PerformanceTracker_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class KeyComponent implements ScreenKeyComponent {

    @NotNull
    private final ComponentId componentId;

    @NotNull
    private final List<String> operations;

    @NotNull
    private final ScreenIdentifier screenId;
    private final KeyComponentValidator validator;

    public KeyComponent(@NotNull ScreenIdentifier screenId, @NotNull ComponentId componentId, @NotNull List<String> operations, KeyComponentValidator keyComponentValidator) {
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(operations, "operations");
        this.screenId = screenId;
        this.componentId = componentId;
        this.operations = operations;
        this.validator = keyComponentValidator;
    }

    @Override // com.expedia.bookings.androidcommon.performance.ScreenKeyComponent
    @NotNull
    public ComponentId getComponentId() {
        return this.componentId;
    }

    @NotNull
    public final List<String> getOperations() {
        return this.operations;
    }

    @Override // com.expedia.bookings.androidcommon.performance.ScreenKeyComponent
    @NotNull
    public ScreenIdentifier getScreenId() {
        return this.screenId;
    }

    public final KeyComponentValidator getValidator() {
        return this.validator;
    }

    @Override // com.expedia.bookings.androidcommon.performance.ScreenKeyComponent
    public <D extends InterfaceC46502u0.a> KeyComponent getKeyComponentByOperation(InterfaceC46502u0<D> operation) {
        if (!CollectionsKt.m123339k0(this.operations, operation != null ? operation.name() : null)) {
            return null;
        }
        KeyComponentValidator keyComponentValidator = this.validator;
        if (keyComponentValidator == null || keyComponentValidator.isValid(operation)) {
            return this;
        }
        return null;
    }

    public /* synthetic */ KeyComponent(ScreenIdentifier screenIdentifier, ComponentId componentId, List list, KeyComponentValidator keyComponentValidator, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenIdentifier, componentId, list, (i14 & 8) != 0 ? null : keyComponentValidator);
    }
}
