package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import du3.C23268a;
import dw3.C23606b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: Supervisor.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aL\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\nH\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lxv3/b2;", LocalState.JSON_PROPERTY_PARENT, "Lxv3/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/b2;)Lxv3/a0;", "R", "Lkotlin/Function2;", "Lxv3/o0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.w2 */
/* loaded from: classes11.dex */
public final class C84137w2 {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC84039a0 m264751a(InterfaceC84046b2 interfaceC84046b2) {
        return new C84133v2(interfaceC84046b2);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC84039a0 m264752b(InterfaceC84046b2 interfaceC84046b2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC84046b2 = null;
        }
        return m264751a(interfaceC84046b2);
    }

    /* renamed from: c */
    public static final <R> Object m264753c(@NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        C84129u2 c84129u2 = new C84129u2(continuation.getContext(), continuation);
        Object objM69408b = C23606b.m69408b(c84129u2, c84129u2, function2);
        if (objM69408b == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM69408b;
    }
}
