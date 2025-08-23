package ev2;

import a03.C0083j;
import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import tv2.AbstractC74267u0;
import vu2.InterfaceC78415a;

/* compiled from: SaveUnsaveTripItemMutation.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BC\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u001c\u0010\f\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R*\u0010\f\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lev2/f;", "Lkotlin/Function1;", "Ltv2/u0;", "Lvu2/a;", "La03/j;", "mutationsViewModel", "Lkotlin/Function0;", "Lmd0/u40;", "contextInputProvider", "", "Ltv2/l0;", "", "signalsEmitter", "Landroid/content/Context;", "context", "<init>", "(La03/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroid/content/Context;)V", "payload", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltv2/u0;)Lvu2/a;", "d", "La03/j;", "e", "Lkotlin/jvm/functions/Function0;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "g", "Landroid/content/Context;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ev2.f */
/* loaded from: classes2.dex */
public final class C25780f implements Function1<AbstractC74267u0, InterfaceC78415a> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<ContextInput> contextInputProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<List<? extends AbstractC74249l0<?>>, Unit> signalsEmitter;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX WARN: Multi-variable type inference failed */
    public C25780f(@NotNull C0083j mutationsViewModel, @NotNull Function0<ContextInput> contextInputProvider, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> signalsEmitter, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(signalsEmitter, "signalsEmitter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mutationsViewModel = mutationsViewModel;
        this.contextInputProvider = contextInputProvider;
        this.signalsEmitter = signalsEmitter;
        this.context = context;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InterfaceC78415a invoke(@NotNull AbstractC74267u0 payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return new C25779e(payload, this.contextInputProvider, this.mutationsViewModel, this.signalsEmitter, this.context);
    }
}
