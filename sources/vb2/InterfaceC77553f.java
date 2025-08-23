package vb2;

import android.content.Context;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md0.n22;
import md0.r22;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPriceAlertsActionHandler.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR,\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lvb2/f;", "", "Landroid/content/Context;", "context", "Lkotlin/Function2;", "Lmd0/r22;", "Lmd0/n22;", "", "completion", "onSubscriptionAction", "(Landroid/content/Context;Lkotlin/jvm/functions/Function2;)V", "Law3/i;", "", "isAbleToProceed", "()Law3/i;", "Law3/i0;", "getOnCompleteAction", "()Law3/i0;", "onCompleteAction", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vb2.f */
/* loaded from: classes19.dex */
public interface InterfaceC77553f {

    /* compiled from: LodgingPriceAlertsActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vb2.f$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ void m243363a(InterfaceC77553f interfaceC77553f, Context context, Function2 function2, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSubscriptionAction");
            }
            if ((i14 & 2) != 0) {
                function2 = null;
            }
            interfaceC77553f.onSubscriptionAction(context, function2);
        }
    }

    @NotNull
    InterfaceC5605i0<Function2<r22, n22, Unit>> getOnCompleteAction();

    @NotNull
    InterfaceC5604i<Boolean> isAbleToProceed();

    void onSubscriptionAction(@NotNull Context context, Function2<? super r22, ? super n22, Unit> completion);
}
