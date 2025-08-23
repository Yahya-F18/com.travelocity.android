package sz1;

import a03.C0083j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.DirectFeedbackValuesInput;
import org.jetbrains.annotations.NotNull;
import tn.DirectFeedbackSubmitMutation;
import uz2.AbstractC76863d;
import uz2.EGError;

/* compiled from: DirectFeedbackService.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007Jl\u0010\u0018\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\f2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00110\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lsz1/f;", "Lsz1/d;", "Lmd0/u40;", "context", "La03/j;", "viewModel", "<init>", "(Lmd0/u40;La03/j;)V", "", "promptId", "Lmd0/dh0;", "feedback", "Lkotlin/Function1;", "Ltn/b$b;", "Lkotlin/ParameterName;", "name", "data", "", "onSuccess", "", "Luz2/b;", "onError", "Lkotlin/Function0;", "onLoading", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lmd0/dh0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lmd0/u40;", "getContext", "()Lmd0/u40;", "b", "La03/j;", "getViewModel", "()La03/j;", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sz1.f */
/* loaded from: classes18.dex */
public final class C71246f implements InterfaceC71244d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0083j viewModel;

    public C71246f(@NotNull ContextInput context, @NotNull C0083j viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.context = context;
        this.viewModel = viewModel;
    }

    /* renamed from: c */
    public static final Unit m222900c(Function1 function1, Function1 function12, Function0 function0, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            function1.invoke(((AbstractC76863d.Success) it).mo240752a());
        } else if (it instanceof AbstractC76863d.Error) {
            function12.invoke(((AbstractC76863d.Error) it).m240754c());
        } else {
            if (!(it instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            function0.invoke();
        }
        return Unit.f159932a;
    }

    @Override // sz1.InterfaceC71244d
    /* renamed from: a */
    public void mo222891a(@NotNull String promptId, @NotNull DirectFeedbackValuesInput feedback, @NotNull final Function1<? super DirectFeedbackSubmitMutation.Data, Unit> onSuccess, @NotNull final Function1<? super List<EGError>, Unit> onError, @NotNull final Function0<Unit> onLoading) {
        Intrinsics.checkNotNullParameter(promptId, "promptId");
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onLoading, "onLoading");
        C0083j.m233s3(this.viewModel, new DirectFeedbackSubmitMutation(this.context, promptId, feedback), null, new Function1() { // from class: sz1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C71246f.m222900c(onSuccess, onError, onLoading, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
