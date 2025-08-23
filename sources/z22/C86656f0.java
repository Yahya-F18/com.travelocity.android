package z22;

import androidx.compose.material.C2770l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatDetailsUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lz22/f0;", "", "<init>", "()V", "Landroidx/compose/material/l;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z22.f0 */
/* loaded from: classes19.dex */
public final class C86656f0 {

    /* renamed from: a */
    @NotNull
    public static final C86656f0 f357631a = new C86656f0();

    /* renamed from: a */
    public final Object m272031a(@NotNull C2770l c2770l, @NotNull Continuation<? super Unit> continuation) {
        if (!c2770l.getBottomSheetState().m11004f()) {
            return Unit.f159932a;
        }
        Object objM10999a = c2770l.getBottomSheetState().m10999a(continuation);
        return objM10999a == C23268a.m68194g() ? objM10999a : Unit.f159932a;
    }

    /* renamed from: b */
    public final Object m272032b(@NotNull C2770l c2770l, @NotNull Continuation<? super Unit> continuation) {
        if (c2770l.getBottomSheetState().m11003e()) {
            Object objM11000b = c2770l.getBottomSheetState().m11000b(continuation);
            return objM11000b == C23268a.m68194g() ? objM11000b : Unit.f159932a;
        }
        Object objM10999a = c2770l.getBottomSheetState().m10999a(continuation);
        return objM10999a == C23268a.m68194g() ? objM10999a : Unit.f159932a;
    }
}
