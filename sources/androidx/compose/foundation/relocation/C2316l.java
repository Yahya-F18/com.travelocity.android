package androidx.compose.foundation.relocation;

import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p165d1.C21068n;
import p396l2.C42770s;
import p501p1.C59269h;
import p501p1.InterfaceC59266g;

/* compiled from: ScrollIntoViewRequester.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a \u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lp1/g;", "Ld1/i;", "rect", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/g;Ld1/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, m122961k = 5, m122962mv = {1, 8, 0}, m122964xi = 48, m122965xs = "androidx/compose/foundation/relocation/ScrollIntoView")
/* renamed from: androidx.compose.foundation.relocation.l */
/* loaded from: classes.dex */
public final /* synthetic */ class C2316l {

    /* compiled from: ScrollIntoViewRequester.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/i;", "g", "()Ld1/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.relocation.l$a */
    public static final class a extends Lambda implements Function0<C21063i> {

        /* renamed from: d */
        public final /* synthetic */ C21063i f11684d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3348w f11685e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C21063i c21063i, InterfaceC3348w interfaceC3348w) {
            super(0);
            this.f11684d = c21063i;
            this.f11685e = interfaceC3348w;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C21063i invoke() {
            C21063i c21063i = this.f11684d;
            if (c21063i != null) {
                return c21063i;
            }
            InterfaceC3348w interfaceC3348w = this.f11685e;
            if (!interfaceC3348w.isAttached()) {
                interfaceC3348w = null;
            }
            if (interfaceC3348w != null) {
                return C21068n.m61978c(C42770s.m134855e(interfaceC3348w.mo14052b()));
            }
            return null;
        }
    }

    /* renamed from: a */
    public static final Object m8670a(@NotNull InterfaceC59266g interfaceC59266g, C21063i c21063i, @NotNull Continuation<? super Unit> continuation) {
        if (!interfaceC59266g.getNode().getIsAttached()) {
            return Unit.f159932a;
        }
        InterfaceC3348w interfaceC3348wM185269k = C59269h.m185269k(interfaceC59266g);
        InterfaceC2305a interfaceC2305aM8651c = C2308d.m8651c(interfaceC59266g);
        if (interfaceC2305aM8651c == null) {
            return Unit.f159932a;
        }
        Object objMo8645L0 = interfaceC2305aM8651c.mo8645L0(interfaceC3348wM185269k, new a(c21063i, interfaceC3348wM185269k), continuation);
        return objMo8645L0 == C23268a.m68194g() ? objMo8645L0 : Unit.f159932a;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m8671b(InterfaceC59266g interfaceC59266g, C21063i c21063i, Continuation continuation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c21063i = null;
        }
        return C2315k.m8668a(interfaceC59266g, c21063i, continuation);
    }
}
