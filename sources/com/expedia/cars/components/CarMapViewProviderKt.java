package com.expedia.cars.components;

import android.content.Context;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarMapViewProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\")\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ln0/u1;", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcom/expedia/cars/components/CarMapView;", "LocalCarMapViewFactory", "Ln0/u1;", "getLocalCarMapViewFactory", "()Ln0/u1;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarMapViewProviderKt {

    @NotNull
    private static final AbstractC53500u1<Function1<Context, CarMapView>> LocalCarMapViewFactory = C53482q.m167590f(new Function0() { // from class: com.expedia.cars.components.m1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CarMapViewProviderKt.LocalCarMapViewFactory$lambda$1();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 LocalCarMapViewFactory$lambda$1() {
        return new Function1() { // from class: com.expedia.cars.components.n1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarMapViewProviderKt.LocalCarMapViewFactory$lambda$1$lambda$0((Context) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CarMapView LocalCarMapViewFactory$lambda$1$lambda$0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CarMapView(context, null, 2, null);
    }

    @NotNull
    public static final AbstractC53500u1<Function1<Context, CarMapView>> getLocalCarMapViewFactory() {
        return LocalCarMapViewFactory;
    }
}
