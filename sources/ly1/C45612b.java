package ly1;

import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45612b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import sb3.EnumC68193r;

/* compiled from: DisplayWishlistMutationToast.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly1.b */
/* loaded from: classes18.dex */
public final class C45612b {

    /* renamed from: a */
    @NotNull
    public static final C45612b f183188a = new C45612b();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> f183189b = C76975c.m241306c(-1278598089, false, a.f183190d);

    /* compiled from: DisplayWishlistMutationToast.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ly1.b$a */
    public static final class a implements Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f183190d = new a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m143611h(InterfaceC2728d3 interfaceC2728d3) {
            interfaceC2728d3.performAction();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m143612g(final InterfaceC2728d3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1278598089, i14, -1, "com.eg.shareduicomponents.destination.common.ComposableSingletons$DisplayWishlistMutationToastKt.lambda-1.<anonymous> (DisplayWishlistMutationToast.kt:182)");
            }
            EnumC68193r enumC68193r = EnumC68193r.f272843e;
            float fM134762p = C42759h.m134762p(0);
            interfaceC3048a.mo12271u(852644118);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(it);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ly1.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45612b.a.m143611h(it);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18467w0.m46479a(it, enumC68193r, fM134762p, (Function0) objMo12199O, interfaceC3048a, (i14 & 14) | 432);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2728d3 interfaceC2728d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m143612g(interfaceC2728d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> m143609a() {
        return f183189b;
    }
}
