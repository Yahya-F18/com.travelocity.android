package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3129n;
import androidx.compose.p019ui.focus.C3138t;
import androidx.compose.p019ui.focus.InterfaceC3136r;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.p019ui.platform.InspectableModifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;

/* compiled from: Focusable.kt */
@Metadata(m122959d1 = {"\u0000!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\f\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "La0/l;", "interactionSource", "b", "(Landroidx/compose/ui/Modifier;ZLa0/l;)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/platform/InspectableModifier;", "Landroidx/compose/ui/platform/InspectableModifier;", "focusGroupInspectorInfo", "androidx/compose/foundation/FocusableKt$FocusableInNonTouchModeElement$1", "Landroidx/compose/foundation/FocusableKt$FocusableInNonTouchModeElement$1;", "FocusableInNonTouchModeElement", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class FocusableKt {

    /* renamed from: a */
    @NotNull
    public static final InspectableModifier f9016a;

    /* renamed from: b */
    @NotNull
    public static final FocusableKt$FocusableInNonTouchModeElement$1 f9017b;

    /* compiled from: Focusable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/focus/r;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/r;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.FocusableKt$a */
    public static final class C1852a extends Lambda implements Function1<InterfaceC3136r, Unit> {

        /* renamed from: d */
        public static final C1852a f9018d = new C1852a();

        public C1852a() {
            super(1);
        }

        /* renamed from: a */
        public final void m6658a(@NotNull InterfaceC3136r interfaceC3136r) {
            interfaceC3136r.mo13073r(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3136r interfaceC3136r) {
            m6658a(interfaceC3136r);
            return Unit.f159932a;
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.FocusableKt$b */
    public static final class C1853b extends Lambda implements Function1<C3523r1, Unit> {
        public C1853b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("focusGroup");
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1] */
    static {
        f9016a = new InspectableModifier(C3513p1.m15203b() ? new C1853b() : C3513p1.m15202a());
        f9017b = new ModifierNodeElement<C1869b0>() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            @Override // androidx.compose.p019ui.node.ModifierNodeElement
            public boolean equals(Object other) {
                return this == other;
            }

            @Override // androidx.compose.p019ui.node.ModifierNodeElement
            public int hashCode() {
                return C1886f0.m6793a(this);
            }

            @Override // androidx.compose.p019ui.node.ModifierNodeElement
            public void inspectableProperties(@NotNull C3523r1 c3523r1) {
                c3523r1.m15214d("focusableInNonTouchMode");
            }

            @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
            @NotNull
            public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
                return super.then(modifier);
            }

            @Override // androidx.compose.p019ui.node.ModifierNodeElement
            public void update(@NotNull C1869b0 node) {
            }

            @Override // androidx.compose.p019ui.node.ModifierNodeElement
            @NotNull
            /* renamed from: create */
            public C1869b0 getNode() {
                return new C1869b0();
            }
        };
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m6655a(@NotNull Modifier modifier) {
        return C3129n.m13031a(C3138t.m13085a(modifier.then(f9016a), C1852a.f9018d));
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m6656b(@NotNull Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l) {
        return modifier.then(z14 ? new FocusableElement(interfaceC0016l) : Modifier.INSTANCE);
    }

    /* renamed from: c */
    public static /* synthetic */ Modifier m6657c(Modifier modifier, boolean z14, InterfaceC0016l interfaceC0016l, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        if ((i14 & 2) != 0) {
            interfaceC0016l = null;
        }
        return m6656b(modifier, z14, interfaceC0016l);
    }
}
