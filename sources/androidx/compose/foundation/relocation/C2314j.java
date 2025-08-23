package androidx.compose.foundation.relocation;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p501p1.C59272i;
import p501p1.InterfaceC59266g;

/* compiled from: BringIntoViewResponder.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lp1/g;", "Landroidx/compose/foundation/relocation/a;", "b", "(Lp1/g;)Landroidx/compose/foundation/relocation/a;", "Ld1/i;", "Landroid/graphics/Rect;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld1/i;)Landroid/graphics/Rect;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.relocation.j */
/* loaded from: classes.dex */
public final class C2314j {

    /* compiled from: BringIntoViewResponder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "childCoordinates", "Lkotlin/Function0;", "Ld1/i;", "boundsProvider", "", "L0", "(Landroidx/compose/ui/layout/w;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.relocation.j$a */
    public static final class a implements InterfaceC2305a {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC59266g f11683d;

        public a(InterfaceC59266g interfaceC59266g) {
            this.f11683d = interfaceC59266g;
        }

        @Override // androidx.compose.foundation.relocation.InterfaceC2305a
        /* renamed from: L0 */
        public final Object mo8645L0(@NotNull InterfaceC3348w interfaceC3348w, @NotNull Function0<C21063i> function0, @NotNull Continuation<? super Unit> continuation) {
            View viewM185276a = C59272i.m185276a(this.f11683d);
            long jM14161f = C3350x.m14161f(interfaceC3348w);
            C21063i c21063iInvoke = function0.invoke();
            C21063i c21063iM61917B = c21063iInvoke != null ? c21063iInvoke.m61917B(jM14161f) : null;
            if (c21063iM61917B != null) {
                viewM185276a.requestRectangleOnScreen(C2314j.m8667c(c21063iM61917B), false);
            }
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC2305a m8666b(@NotNull InterfaceC59266g interfaceC59266g) {
        return new a(interfaceC59266g);
    }

    /* renamed from: c */
    public static final Rect m8667c(C21063i c21063i) {
        return new Rect((int) c21063i.m61930o(), (int) c21063i.m61933r(), (int) c21063i.m61931p(), (int) c21063i.m61924i());
    }
}
