package hb3;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TalkbackStateSource.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ln0/d3;", "", "b", "(Landroidx/compose/runtime/a;I)Ln0/d3;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb3.g */
/* loaded from: classes7.dex */
public final class C31810g {

    /* compiled from: TalkbackStateSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: hb3.g$a */
    public static final class a extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ AccessibilityManager f119547d;

        /* renamed from: e */
        public final /* synthetic */ AccessibilityManager.TouchExplorationStateChangeListener f119548e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"hb3/g$a$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hb3.g$a$a, reason: collision with other inner class name */
        public static final class C89754a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ AccessibilityManager f119549a;

            /* renamed from: b */
            public final /* synthetic */ AccessibilityManager.TouchExplorationStateChangeListener f119550b;

            public C89754a(AccessibilityManager accessibilityManager, AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener) {
                this.f119549a = accessibilityManager;
                this.f119550b = touchExplorationStateChangeListener;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f119549a.removeTouchExplorationStateChangeListener(this.f119550b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AccessibilityManager accessibilityManager, AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener) {
            super(1);
            this.f119547d = accessibilityManager;
            this.f119548e = touchExplorationStateChangeListener;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f119547d.addTouchExplorationStateChangeListener(this.f119548e);
            return new C89754a(this.f119547d, this.f119548e);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC53426d3<Boolean> m94419b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1131205691);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1131205691, i14, -1, "com.expediagroup.egds.components.core.composables.util.rememberTalkbackEnabled (TalkbackStateSource.kt:12)");
        }
        final AccessibilityManager accessibilityManager = (AccessibilityManager) ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSystemService(AccessibilityManager.class);
        interfaceC3048a.mo12271u(1899979127);
        if (accessibilityManager == null) {
            interfaceC3048a.mo12271u(1899981917);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC53449i1;
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1899999735);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(m94420c(accessibilityManager)), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        C90423g0.m167423c(accessibilityManager, new a(accessibilityManager, new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: hb3.f
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z14) {
                C31810g.m94421d(interfaceC53449i12, accessibilityManager, z14);
            }
        }), interfaceC3048a, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i12;
    }

    /* renamed from: c */
    public static final boolean m94420c(AccessibilityManager accessibilityManager) {
        if (accessibilityManager.getEnabledAccessibilityServiceList(1) != null) {
            return !r1.isEmpty();
        }
        return false;
    }

    /* renamed from: d */
    public static final void m94421d(InterfaceC53449i1 accessibilityServiceEnabled, AccessibilityManager accessibilityManager, boolean z14) {
        Intrinsics.checkNotNullParameter(accessibilityServiceEnabled, "$accessibilityServiceEnabled");
        Intrinsics.checkNotNullParameter(accessibilityManager, "$accessibilityManager");
        accessibilityServiceEnabled.setValue(Boolean.valueOf(z14 && m94420c(accessibilityManager)));
    }
}
