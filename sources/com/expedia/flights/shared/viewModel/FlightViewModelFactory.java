package com.expedia.flights.shared.viewModel;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import xt3.InterfaceC83974a;

/* compiled from: FlightViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B0\b\u0007\u0012%\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR3\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "Landroidx/lifecycle/g1$c;", "", "Ljava/lang/Class;", "Landroidx/lifecycle/d1;", "Lxt3/a;", "Lkotlin/jvm/JvmSuppressWildcards;", "creators", "<init>", "(Ljava/util/Map;)V", "T", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Ljava/util/Map;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightViewModelFactory implements C4095g1.c {
    public static final int $stable = 8;

    @NotNull
    private final Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>> creators;

    public FlightViewModelFactory(@NotNull Map<Class<? extends AbstractC4086d1>, InterfaceC83974a<AbstractC4086d1>> creators) {
        Intrinsics.checkNotNullParameter(creators, "creators");
        this.creators = creators;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull Class cls, @NotNull AbstractC78835a abstractC78835a) {
        return super.create(cls, abstractC78835a);
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull KClass kClass, @NotNull AbstractC78835a abstractC78835a) {
        return super.create(kClass, abstractC78835a);
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Object next;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        InterfaceC83974a<AbstractC4086d1> interfaceC83974a = this.creators.get(modelClass);
        if (interfaceC83974a == null) {
            Iterator<T> it = this.creators.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (modelClass.isAssignableFrom((Class) ((Map.Entry) next).getKey())) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            interfaceC83974a = entry != null ? (InterfaceC83974a) entry.getValue() : null;
            if (interfaceC83974a == null) {
                throw new IllegalArgumentException("unknown model class " + modelClass);
            }
        }
        try {
            AbstractC4086d1 abstractC4086d1 = interfaceC83974a.get();
            Intrinsics.m123813h(abstractC4086d1, "null cannot be cast to non-null type T of com.expedia.flights.shared.viewModel.FlightViewModelFactory.create");
            return (T) abstractC4086d1;
        } catch (Exception e14) {
            throw new RuntimeException(e14);
        }
    }
}
