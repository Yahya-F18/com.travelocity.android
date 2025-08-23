package pw2;

import a03.C0083j;
import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import tv2.AbstractC74249l0;
import vu2.InterfaceC78415a;

/* compiled from: RefreshRemoveItineraryItemMutation.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001c\u0010\r\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n\u0012\u0004\u0012\u00020\f0\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R*\u0010\r\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lpw2/j;", "Lvu2/a;", "Lpw2/e;", "input", "Lkotlin/Function0;", "Lmd0/u40;", "contextInputProvider", "La03/j;", "mutationsViewModel", "Lkotlin/Function1;", "", "Ltv2/l0;", "", "signalsEmitter", "Landroid/content/Context;", "context", "<init>", "(Lpw2/e;Lkotlin/jvm/functions/Function0;La03/j;Lkotlin/jvm/functions/Function1;Landroid/content/Context;)V", "execute", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lpw2/e;", "b", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "d", "Lkotlin/jvm/functions/Function1;", "e", "Landroid/content/Context;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw2.j */
/* loaded from: classes2.dex */
public final class C61404j implements InterfaceC78415a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RefreshRemoveItineraryItemInput input;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<ContextInput> contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<? extends AbstractC74249l0<?>>, Unit> signalsEmitter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX WARN: Multi-variable type inference failed */
    public C61404j(@NotNull RefreshRemoveItineraryItemInput input, @NotNull Function0<ContextInput> contextInputProvider, @NotNull C0083j mutationsViewModel, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> signalsEmitter, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(signalsEmitter, "signalsEmitter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.input = input;
        this.contextInputProvider = contextInputProvider;
        this.mutationsViewModel = mutationsViewModel;
        this.signalsEmitter = signalsEmitter;
        this.context = context;
    }

    @Override // vu2.InterfaceC78415a
    public void execute() {
        if (this.input.getRefreshItineraryItemPrimer() != null) {
            C61397i.m191832f(this.contextInputProvider, this.input.getRefreshItineraryItemPrimer(), this.mutationsViewModel, this.signalsEmitter, this.context);
        } else if (this.input.getRemoveItineraryItemPrimer() != null) {
            C61397i.m191836j(this.contextInputProvider, this.input.getRemoveItineraryItemPrimer(), this.mutationsViewModel, this.signalsEmitter, this.context);
        }
    }
}
