package kotlin;

import aw3.InterfaceC5625s0;
import java.util.List;
import kotlin.Metadata;
import md0.TriviaAnswerSubmitInput;
import md0.TriviaStartRequestInput;
import md0.xy4;
import n12.SweepstakesDashboardData;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaStartMutation;
import p353jl.TriviaSubmitMutation;
import uz2.AbstractC76863d;

/* compiled from: SweepstakesViewModel.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H&¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, m122960d2 = {"Ls12/p;", "", "", "Lmd0/aq4;", "answers", "", "T", "(Ljava/util/List;)V", "j3", "()V", "Lmd0/xy4;", "updateAction", "U0", "(Lmd0/xy4;)V", "z1", "A2", "Lmd0/fq4;", "N1", "()Lmd0/fq4;", "Law3/s0;", "Luz2/d;", "Ln12/h;", "getState", "()Law3/s0;", "state", "Ljl/i$g;", "B1", "triviaStartState", "Ljl/j$d;", "g3", "triviaSubmitState", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s12.p */
/* loaded from: classes19.dex */
public interface InterfaceC67038p {
    /* renamed from: A2 */
    void mo210171A2();

    @NotNull
    /* renamed from: B1 */
    InterfaceC5625s0<AbstractC76863d<TriviaStartMutation.Data>> mo210172B1();

    @NotNull
    /* renamed from: N1 */
    TriviaStartRequestInput mo210173N1();

    /* renamed from: T */
    void mo210174T(@NotNull List<TriviaAnswerSubmitInput> answers);

    /* renamed from: U0 */
    void mo210175U0(@NotNull xy4 updateAction);

    @NotNull
    /* renamed from: g3 */
    InterfaceC5625s0<AbstractC76863d<TriviaSubmitMutation.Data>> mo210176g3();

    @NotNull
    InterfaceC5625s0<AbstractC76863d<SweepstakesDashboardData>> getState();

    /* renamed from: j3 */
    void mo210177j3();

    /* renamed from: z1 */
    void mo210178z1();
}
