package com.expedia.cars.common;

import kb2.TripsSaveItemVM;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsSaveItem;

/* compiled from: TripsSaveItemVMProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"/\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001j\u0002`\u00040\u00008\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b*&\u0010\t\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¨\u0006\n"}, m122960d2 = {"Ln0/u1;", "Lkotlin/Function1;", "Ls30/zj;", "Lkb2/s1;", "Lcom/expedia/cars/common/TripsSaveItemVMProvider;", "LocalTripsSaveItemVMProvider", "Ln0/u1;", "getLocalTripsSaveItemVMProvider", "()Ln0/u1;", "TripsSaveItemVMProvider", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripsSaveItemVMProviderKt {

    @NotNull
    private static final AbstractC53500u1<Function1<TripsSaveItem, TripsSaveItemVM>> LocalTripsSaveItemVMProvider = C53482q.m167588d(null, new Function0() { // from class: com.expedia.cars.common.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsSaveItemVMProviderKt.LocalTripsSaveItemVMProvider$lambda$1();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 LocalTripsSaveItemVMProvider$lambda$1() {
        return new Function1() { // from class: com.expedia.cars.common.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripsSaveItemVMProviderKt.LocalTripsSaveItemVMProvider$lambda$1$lambda$0((TripsSaveItem) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsSaveItemVM LocalTripsSaveItemVMProvider$lambda$1$lambda$0(TripsSaveItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return null;
    }

    @NotNull
    public static final AbstractC53500u1<Function1<TripsSaveItem, TripsSaveItemVM>> getLocalTripsSaveItemVMProvider() {
        return LocalTripsSaveItemVMProvider;
    }
}
