package nn1;

import androidx.view.AbstractC4086d1;
import jm1.EnumC37216d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BurnViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lnn1/a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Ljm1/d;", "signal", "", "moduleMessage", "", "o3", "(Ljm1/d;Ljava/lang/String;)V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nn1.a */
/* loaded from: classes18.dex */
public abstract class AbstractC55554a extends AbstractC4086d1 {
    /* renamed from: p3 */
    public static /* synthetic */ void m173310p3(AbstractC55554a abstractC55554a, EnumC37216d enumC37216d, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: publishSignals");
        }
        if ((i14 & 2) != 0) {
            str = "";
        }
        abstractC55554a.mo173311o3(enumC37216d, str);
    }

    /* renamed from: o3 */
    public abstract void mo173311o3(@NotNull EnumC37216d signal, String moduleMessage);
}
