package com.expedia.bookings.sdui.bottomSheet;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: TripsDrawerDismissObserver.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bR)\u0010\u0010\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00050\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserverImpl;", "Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawerDismissObserver;", "<init>", "()V", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "watch", "()Lvt3/b;", "action", "", "emit", "(Lcom/expedia/bookings/androidcommon/navigation/TripsAction;)V", "kotlin.jvm.PlatformType", "listener$delegate", "Lkotlin/Lazy;", "getListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TripsDrawerDismissObserverImpl implements TripsDrawerDismissObserver {
    public static final int $stable = 8;

    /* renamed from: listener$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy listener = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.bottomSheet.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C78332b.m246056c();
        }
    });

    private final C78332b<TripsAction> getListener() {
        return (C78332b) this.listener.getValue();
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.TripsDrawerDismissObserver
    public void emit(@NotNull TripsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        getListener().onNext(action);
    }

    @Override // com.expedia.bookings.sdui.bottomSheet.TripsDrawerDismissObserver
    @NotNull
    public C78332b<TripsAction> watch() {
        return getListener();
    }
}
