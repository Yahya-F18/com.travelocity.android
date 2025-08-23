package vi1;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXReviewsViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lvi1/b;", "Landroidx/lifecycle/g1$c;", "Lvi1/a;", "viewModel", "<init>", "(Lvi1/a;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "Lvi1/a;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vi1.b */
/* loaded from: classes18.dex */
public final class C77827b implements C4095g1.c {

    /* renamed from: c */
    public static final int f318842c = 8;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C77826a viewModel;

    public C77827b(@NotNull C77826a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(C77826a.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        C77826a c77826a = this.viewModel;
        Intrinsics.m123813h(c77826a, "null cannot be cast to non-null type T of com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.viewmodel.LXReviewsViewModelFactory.create");
        return c77826a;
    }
}
