package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0003\u001aC\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/lazy/layout/k;", "state", "Landroidx/compose/foundation/lazy/layout/i;", "beyondBoundsInfo", "", "reverseLayout", "Ll2/t;", "layoutDirection", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "enabled", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/k;Landroidx/compose/foundation/lazy/layout/i;ZLl2/t;Landroidx/compose/foundation/gestures/c0;ZLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Void;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.j */
/* loaded from: classes.dex */
public final class C2167j {
    @NotNull
    /* renamed from: b */
    public static final Modifier m8083b(@NotNull Modifier modifier, @NotNull InterfaceC2169k interfaceC2169k, @NotNull C2165i c2165i, boolean z14, @NotNull EnumC42771t enumC42771t, @NotNull EnumC1906c0 enumC1906c0, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1331498025, i14, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutBeyondBoundsModifier (LazyLayoutBeyondBoundsModifierLocal.kt:51)");
        }
        if (z15) {
            interfaceC3048a.mo12271u(-1890632411);
            boolean z16 = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(interfaceC2169k)) || (i14 & 48) == 32) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(c2165i)) || (i14 & 384) == 256) | ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12274v(z14)) || (i14 & 3072) == 2048) | ((((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(enumC42771t)) || (i14 & 24576) == 16384) | ((((458752 & i14) ^ 196608) > 131072 && interfaceC3048a.mo12268t(enumC1906c0)) || (i14 & 196608) == 131072);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                LazyLayoutBeyondBoundsModifierLocal lazyLayoutBeyondBoundsModifierLocal = new LazyLayoutBeyondBoundsModifierLocal(interfaceC2169k, c2165i, z14, enumC42771t, enumC1906c0);
                interfaceC3048a.mo12187I(lazyLayoutBeyondBoundsModifierLocal);
                objMo12199O = lazyLayoutBeyondBoundsModifierLocal;
            }
            modifier = modifier.then((LazyLayoutBeyondBoundsModifierLocal) objMo12199O);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-1890658823);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return modifier;
    }

    /* renamed from: c */
    public static final Void m8084c() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }
}
