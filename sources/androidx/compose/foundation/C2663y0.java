package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42776y;

/* compiled from: Overscroll.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/foundation/y0;", "Landroidx/compose/foundation/b1;", "<init>", "()V", "Ld1/g;", "delta", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "Lkotlin/Function1;", "performScroll", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JILkotlin/jvm/functions/Function1;)J", "Ll2/y;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "performFling", "", "d", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "isInProgress", "Landroidx/compose/ui/Modifier;", "b", "()Landroidx/compose/ui/Modifier;", "effectModifier", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.y0 */
/* loaded from: classes.dex */
public final class C2663y0 implements InterfaceC1870b1 {

    /* renamed from: a */
    @NotNull
    public static final C2663y0 f13800a = new C2663y0();

    @Override // androidx.compose.foundation.InterfaceC1870b1
    /* renamed from: a */
    public boolean mo6717a() {
        return false;
    }

    @Override // androidx.compose.foundation.InterfaceC1870b1
    @NotNull
    /* renamed from: b */
    public Modifier mo6718b() {
        return Modifier.INSTANCE;
    }

    @Override // androidx.compose.foundation.InterfaceC1870b1
    /* renamed from: c */
    public long mo6719c(long delta, int source, @NotNull Function1<? super C21061g, C21061g> performScroll) {
        return performScroll.invoke(C21061g.m61887d(delta)).getPackedValue();
    }

    @Override // androidx.compose.foundation.InterfaceC1870b1
    /* renamed from: d */
    public Object mo6720d(long j14, @NotNull Function2<? super C42776y, ? super Continuation<? super C42776y>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objInvoke = function2.invoke(C42776y.m134894b(j14), continuation);
        return objInvoke == C23268a.m68194g() ? objInvoke : Unit.f159932a;
    }
}
