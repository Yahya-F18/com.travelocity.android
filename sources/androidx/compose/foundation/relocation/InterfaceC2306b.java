package androidx.compose.foundation.relocation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;

/* compiled from: BringIntoViewRequester.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J\u001c\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0001\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/relocation/b;", "", "Ld1/i;", "rect", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/relocation/c;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.relocation.b */
/* loaded from: classes.dex */
public interface InterfaceC2306b {
    /* renamed from: b */
    static /* synthetic */ Object m8646b(InterfaceC2306b interfaceC2306b, C21063i c21063i, Continuation continuation, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bringIntoView");
        }
        if ((i14 & 1) != 0) {
            c21063i = null;
        }
        return interfaceC2306b.mo8647a(c21063i, continuation);
    }

    /* renamed from: a */
    Object mo8647a(C21063i c21063i, @NotNull Continuation<? super Unit> continuation);
}
