package wk0;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.EvaluationDataExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorScreenViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lwk0/b;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "d", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "", "e", "Lkotlin/Lazy;", "p3", "()Z", "shouldShowNewMessageModule", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk0.b */
/* loaded from: classes17.dex */
public final class C79947b extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy shouldShowNewMessageModule;

    public C79947b(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
        this.shouldShowNewMessageModule = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: wk0.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C79947b.m252227q3(this.f329949d));
            }
        });
    }

    /* renamed from: q3 */
    public static final boolean m252227q3(C79947b c79947b) {
        return EvaluationDataExtensionsKt.isVariant(c79947b.tnLEvaluator.evaluateAndLog(TnLMVTValue.CHECKOUT_ENABLE_NEW_MESSAGE_MODULE_ERROR_SCREEN.getExperimentId()));
    }

    /* renamed from: p3 */
    public final boolean m252228p3() {
        return ((Boolean) this.shouldShowNewMessageModule.getValue()).booleanValue();
    }
}
