package kotlin;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActualJvm.jvm.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\n\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011*\u001e\b\u0000\u0010\u0014\u001a\u0004\b\u0000\u0010\u0012\"\b\u0012\u0004\u0012\u00028\u00000\u00132\b\u0012\u0004\u0012\u00028\u00000\u0013*\f\b\u0000\u0010\u0015\"\u00020\u00002\u00020\u0000¨\u0006\u0016"}, m122960d2 = {"", "instance", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;)I", "Landroidx/compose/runtime/a;", "composer", "Lkotlin/Function0;", "", "composable", "d", "(Landroidx/compose/runtime/a;Lkotlin/jvm/functions/Function2;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "", "b", "()Ljava/lang/String;", "V", "Ljava/util/concurrent/atomic/AtomicReference;", "AtomicReference", "TestOnly", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.b */
/* loaded from: classes.dex */
public final class C53412b {
    /* renamed from: a */
    public static final long m167368a() {
        return Thread.currentThread().getId();
    }

    @NotNull
    /* renamed from: b */
    public static final String m167369b() {
        return Thread.currentThread().getName();
    }

    /* renamed from: c */
    public static final int m167370c(Object obj) {
        return System.identityHashCode(obj);
    }

    /* renamed from: d */
    public static final void m167371d(@NotNull InterfaceC3048a interfaceC3048a, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
        Intrinsics.m123813h(function2, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        ((Function2) TypeIntrinsics.m123877f(function2, 2)).invoke(interfaceC3048a, 1);
    }
}
