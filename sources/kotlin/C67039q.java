package kotlin;

import a03.InterfaceC0078e;
import a03.InterfaceC0087n;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p353jl.SweepstakesDashboardQuery;
import p353jl.SweepstakesUpdateMutation;
import p353jl.TriviaStartMutation;
import p353jl.TriviaSubmitMutation;

/* compiled from: SweepstakesViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ls12/q;", "Landroidx/lifecycle/g1$c;", "La03/n;", "Ljl/d$b;", "sweepstakesDashboardViewModel", "La03/e;", "Ljl/e$b;", "sweepstakesUpdateViewModel", "Ljl/i$g;", "triviaStartMutationViewModel", "Ljl/j$d;", "triviaSubmitMutationViewModel", "Lmd0/u40;", "contextInput", "<init>", "(La03/n;La03/e;La03/e;La03/e;Lmd0/u40;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "b", "La03/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/e;", "d", "e", PhoneLaunchActivity.TAG, "Lmd0/u40;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s12.q */
/* loaded from: classes19.dex */
public final class C67039q implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0087n<SweepstakesDashboardQuery.Data> sweepstakesDashboardViewModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<SweepstakesUpdateMutation.Data> sweepstakesUpdateViewModel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<TriviaStartMutation.Data> triviaStartMutationViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0078e<TriviaSubmitMutation.Data> triviaSubmitMutationViewModel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    public C67039q(@NotNull InterfaceC0087n<SweepstakesDashboardQuery.Data> sweepstakesDashboardViewModel, @NotNull InterfaceC0078e<SweepstakesUpdateMutation.Data> sweepstakesUpdateViewModel, @NotNull InterfaceC0078e<TriviaStartMutation.Data> triviaStartMutationViewModel, @NotNull InterfaceC0078e<TriviaSubmitMutation.Data> triviaSubmitMutationViewModel, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(sweepstakesDashboardViewModel, "sweepstakesDashboardViewModel");
        Intrinsics.checkNotNullParameter(sweepstakesUpdateViewModel, "sweepstakesUpdateViewModel");
        Intrinsics.checkNotNullParameter(triviaStartMutationViewModel, "triviaStartMutationViewModel");
        Intrinsics.checkNotNullParameter(triviaSubmitMutationViewModel, "triviaSubmitMutationViewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        this.sweepstakesDashboardViewModel = sweepstakesDashboardViewModel;
        this.sweepstakesUpdateViewModel = sweepstakesUpdateViewModel;
        this.triviaStartMutationViewModel = triviaStartMutationViewModel;
        this.triviaSubmitMutationViewModel = triviaSubmitMutationViewModel;
        this.contextInput = contextInput;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C67040r(this.sweepstakesDashboardViewModel, this.sweepstakesUpdateViewModel, this.triviaStartMutationViewModel, this.triviaSubmitMutationViewModel, this.contextInput);
    }
}
