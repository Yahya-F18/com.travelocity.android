package u12;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import f12.Button;
import f12.InterfaceC26255c;
import f12.Option;
import f12.TriviaQuestion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C38614f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import md0.EnumC50719tl;
import md0.TriviaAnswerSubmitInput;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TriviaViewModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J!\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR&\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\b0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lu12/h;", "Lu12/g;", "Lkotlin/sequences/Sequence;", "Lf12/d;", "triviaScreenStateSequence", "Lkotlin/Function1;", "", "Lmd0/aq4;", "", "onTriviaGameplayCompletion", "<init>", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)V", "o3", "()V", "", "id", "p3", "(Ljava/lang/String;)V", "Ltz2/v;", "tracking", "s3", "(Ljava/lang/String;Ltz2/v;)V", "q3", "(Ltz2/v;)V", "r3", "idCurrent", "idSelected", "Lf12/c;", "t3", "(Ljava/lang/String;Ljava/lang/String;)Lf12/c;", "d", "Lkotlin/jvm/functions/Function1;", "", "e", "Ljava/util/Iterator;", "data", "Law3/e0;", PhoneLaunchActivity.TAG, "Law3/e0;", "_state", "Law3/s0;", "g", "Law3/s0;", "getState", "()Law3/s0;", "state", "", "h", "Ljava/util/List;", "answers", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u12.h */
/* loaded from: classes19.dex */
public final class C74658h extends AbstractC74657g {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<TriviaAnswerSubmitInput>, Unit> onTriviaGameplayCompletion;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Iterator<TriviaQuestion> data;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<TriviaQuestion> _state;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<TriviaQuestion> state;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<TriviaAnswerSubmitInput> answers;

    /* JADX WARN: Multi-variable type inference failed */
    public C74658h(@NotNull Sequence<TriviaQuestion> triviaScreenStateSequence, @NotNull Function1<? super List<TriviaAnswerSubmitInput>, Unit> onTriviaGameplayCompletion) {
        Intrinsics.checkNotNullParameter(triviaScreenStateSequence, "triviaScreenStateSequence");
        Intrinsics.checkNotNullParameter(onTriviaGameplayCompletion, "onTriviaGameplayCompletion");
        this.onTriviaGameplayCompletion = onTriviaGameplayCompletion;
        Iterator<TriviaQuestion> it = triviaScreenStateSequence.iterator();
        this.data = it;
        InterfaceC5597e0<TriviaQuestion> interfaceC5597e0M25784a = C5629u0.m25784a(it.next());
        this._state = interfaceC5597e0M25784a;
        this.state = interfaceC5597e0M25784a;
        this.answers = new ArrayList();
    }

    @Override // u12.AbstractC74657g
    @NotNull
    public InterfaceC5625s0<TriviaQuestion> getState() {
        return this.state;
    }

    @Override // u12.AbstractC74657g
    /* renamed from: o3 */
    public void mo234817o3() {
        if (this.data.hasNext() && getState().getValue().getButton().getActionType() == EnumC50719tl.f201617t) {
            this._state.setValue(this.data.next());
        } else if (getState().getValue().getButton().getActionType() == EnumC50719tl.f201615r) {
            this.onTriviaGameplayCompletion.invoke(this.answers);
        }
    }

    @Override // u12.AbstractC74657g
    /* renamed from: p3 */
    public void mo234818p3(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.answers.add(new TriviaAnswerSubmitInput(id4, this._state.getValue().getQuestionId()));
        List<Option> listM77937f = this._state.getValue().m77937f();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM77937f, 10));
        for (Option option : listM77937f) {
            arrayList.add(Option.m77923b(option, null, null, Intrinsics.m123810e(option.getId(), id4), false, m234822t3(option.getId(), id4), null, 35, null));
        }
        Button buttonM77918b = Button.m77918b(this._state.getValue().getButton(), null, true, null, 5, null);
        InterfaceC5597e0<TriviaQuestion> interfaceC5597e0 = this._state;
        interfaceC5597e0.setValue(TriviaQuestion.m77932b(interfaceC5597e0.getValue(), null, null, null, arrayList, buttonM77918b, null, null, 103, null));
    }

    @Override // u12.AbstractC74657g
    /* renamed from: q3 */
    public void mo234819q3(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        ClientSideAnalytics pageButton = getState().getValue().getAnalytics().getPageButton();
        if (pageButton != null) {
            C38614f.m115481a(pageButton, tracking);
        }
    }

    @Override // u12.AbstractC74657g
    /* renamed from: r3 */
    public void mo234820r3(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        ClientSideAnalytics toolbarClose = getState().getValue().getAnalytics().getToolbarClose();
        if (toolbarClose != null) {
            C38614f.m115481a(toolbarClose, tracking);
        }
    }

    @Override // u12.AbstractC74657g
    /* renamed from: s3 */
    public void mo234821s3(@NotNull String id4, @NotNull InterfaceC74590v tracking) {
        Object next;
        ClientSideAnalytics analytics;
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Iterator<T> it = getState().getValue().m77937f().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((Option) next).getId(), id4)) {
                    break;
                }
            }
        }
        Option option = (Option) next;
        if (option == null || (analytics = option.getAnalytics()) == null) {
            return;
        }
        C38614f.m115481a(analytics, tracking);
    }

    /* renamed from: t3 */
    public final InterfaceC26255c m234822t3(String idCurrent, String idSelected) {
        if (Intrinsics.m123810e(idCurrent, idSelected) && StringsKt.m130301U(this._state.getValue().getCorrectAnswer(), idSelected, false, 2, null)) {
            return InterfaceC26255c.a.f95235a;
        }
        if (Intrinsics.m123810e(idCurrent, idSelected)) {
            return InterfaceC26255c.b.f95238a;
        }
        if (StringsKt.m130301U(this._state.getValue().getCorrectAnswer(), idCurrent, false, 2, null)) {
            return InterfaceC26255c.a.f95235a;
        }
        return null;
    }
}
