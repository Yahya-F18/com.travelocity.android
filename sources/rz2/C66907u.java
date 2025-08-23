package rz2;

import a03.C0074a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedUIUtils.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR'\u0010\u0004\u001a\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lrz2/u;", "Landroidx/lifecycle/g1$c;", "Lkotlin/Function0;", "La03/a;", PhoneLaunchActivity.TAG, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Lkotlin/jvm/functions/Function0;", "getF", "()Lkotlin/jvm/functions/Function0;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rz2.u */
/* loaded from: classes2.dex */
public final class C66907u implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<C0074a<?, ?>> f;

    /* JADX WARN: Multi-variable type inference failed */
    public C66907u(@NotNull Function0<? extends C0074a<?, ?>> f14) {
        Intrinsics.checkNotNullParameter(f14, "f");
        this.f = f14;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C0074a<?, ?> c0074aInvoke = this.f.invoke();
        Intrinsics.m123813h(c0074aInvoke, "null cannot be cast to non-null type T of com.eg.shareduicore.internal.FactoryShared.create");
        return c0074aInvoke;
    }
}
