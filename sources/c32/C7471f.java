package c32;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B#\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\u00028\u0001\"\b\b\u0001\u0010\u0002*\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lc32/f;", "Landroidx/lifecycle/d1;", "T", "Landroidx/lifecycle/g1$c;", "Ljava/lang/Class;", "viewModelClass", "Lkotlin/Function0;", "provider", "<init>", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function0;)V", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Ljava/lang/Class;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c32.f */
/* loaded from: classes19.dex */
public final class C7471f<T extends AbstractC4086d1> implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Class<T> viewModelClass;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<T> provider;

    /* JADX WARN: Multi-variable type inference failed */
    public C7471f(@NotNull Class<T> viewModelClass, @NotNull Function0<? extends T> provider) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.viewModelClass = viewModelClass;
        this.provider = provider;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(this.viewModelClass)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        T tInvoke = this.provider.invoke();
        Intrinsics.m123813h(tInvoke, "null cannot be cast to non-null type T of com.eg.shareduicomponents.flights.common.FlightsViewModelFactory.create");
        return tInvoke;
    }
}
