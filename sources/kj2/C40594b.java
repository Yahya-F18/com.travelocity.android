package kj2;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContentShareInteractionRequestInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p408lh.ContentShareInteractionMutation;
import uz2.AbstractC76863d;

/* compiled from: ContentShareInteractionViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR*\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016¨\u0006\u001d"}, m122960d2 = {"Lkj2/b;", "Landroidx/lifecycle/d1;", "La03/j;", "sharedUIMutationsViewModel", "<init>", "(La03/j;)V", "Lmd0/u40;", "contextInput", "Lmd0/r40;", "contentShareInteractionRequestInput", "", "p3", "(Lmd0/u40;Lmd0/r40;)V", "d", "La03/j;", "Ln0/i1;", "", "e", "Ln0/i1;", "r3", "()Ln0/i1;", "setExceptionState", "(Ln0/i1;)V", "exceptionState", "", PhoneLaunchActivity.TAG, "s3", "setSuccessState", "successState", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kj2.b */
/* loaded from: classes2.dex */
public final class C40594b extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Throwable> exceptionState;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Boolean> successState;

    public C40594b(@NotNull C0083j sharedUIMutationsViewModel) {
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.exceptionState = C53513x2.m167685f(null, null, 2, null);
        this.successState = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: q3 */
    public static final Unit m121917q3(C40594b c40594b, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Success) {
            c40594b.successState = C53513x2.m167685f(Boolean.valueOf(((ContentShareInteractionMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getContentShareInteraction().getIsSuccess()), null, 2, null);
        } else if (result instanceof AbstractC76863d.Error) {
            c40594b.exceptionState.setValue(((AbstractC76863d.Error) result).getThrowable());
        }
        return Unit.f159932a;
    }

    /* renamed from: p3 */
    public final void m121918p3(@NotNull ContextInput contextInput, @NotNull ContentShareInteractionRequestInput contentShareInteractionRequestInput) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(contentShareInteractionRequestInput, "contentShareInteractionRequestInput");
        C0083j.m233s3(this.sharedUIMutationsViewModel, new ContentShareInteractionMutation(contextInput, contentShareInteractionRequestInput), null, new Function1() { // from class: kj2.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C40594b.m121917q3(this.f158003d, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC53449i1<Throwable> m121919r3() {
        return this.exceptionState;
    }

    @NotNull
    /* renamed from: s3 */
    public final InterfaceC53449i1<Boolean> m121920s3() {
        return this.successState;
    }
}
