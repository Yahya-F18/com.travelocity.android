package s72;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53423d0;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LifecycleExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/lifecycle/q;", "Ln0/d3;", "Landroidx/lifecycle/q$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/lifecycle/q;Landroidx/compose/runtime/a;I)Ln0/d3;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s72.k */
/* loaded from: classes19.dex */
public final class C68035k {

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"s72/k$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: s72.k$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4126q f272073a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f272074b;

        public a(AbstractC4126q abstractC4126q, InterfaceC4139u interfaceC4139u) {
            this.f272073a = abstractC4126q;
            this.f272074b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f272073a.mo18746d(this.f272074b);
        }
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC53426d3<AbstractC4126q.a> m213514c(@NotNull final AbstractC4126q abstractC4126q, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(abstractC4126q, "<this>");
        interfaceC3048a.mo12271u(-529020614);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-529020614, i14, -1, "com.eg.shareduicomponents.helper.extensions.observeAsState (LifecycleExtensions.kt:11)");
        }
        interfaceC3048a.mo12271u(916020752);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(AbstractC4126q.a.ON_ANY, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(916023475);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(abstractC4126q);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: s72.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C68035k.m213515d(abstractC4126q, interfaceC53449i1, (C53423d0) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167423c(abstractC4126q, (Function1) objMo12199O2, interfaceC3048a, i14 & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* renamed from: d */
    public static final InterfaceC53418c0 m213515d(AbstractC4126q abstractC4126q, final InterfaceC53449i1 interfaceC53449i1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: s72.j
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                C68035k.m213516e(interfaceC53449i1, interfaceC4149x, aVar);
            }
        };
        abstractC4126q.mo18743a(interfaceC4139u);
        return new a(abstractC4126q, interfaceC4139u);
    }

    /* renamed from: e */
    public static final void m213516e(InterfaceC53449i1 interfaceC53449i1, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        interfaceC53449i1.setValue(event);
    }
}
