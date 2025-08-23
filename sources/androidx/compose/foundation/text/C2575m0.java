package androidx.compose.foundation.text;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3111e;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.input.key.C3253c;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.C3256f;
import androidx.compose.p019ui.input.key.C3259i;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextFieldFocusModifier.android.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "state", "Landroidx/compose/ui/focus/m;", "focusManager", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/ui/focus/m;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/input/key/c;", "", "keyCode", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/KeyEvent;I)Z", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.m0 */
/* loaded from: classes.dex */
public final class C2575m0 {

    /* compiled from: TextFieldFocusModifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "keyEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.m0$a */
    public static final class a extends Lambda implements Function1<C3253c, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3127m f13108d;

        /* renamed from: e */
        public final /* synthetic */ LegacyTextFieldState f13109e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3127m interfaceC3127m, LegacyTextFieldState legacyTextFieldState) {
            super(1);
            this.f13108d = interfaceC3127m;
            this.f13109e = legacyTextFieldState;
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m9833a(@NotNull KeyEvent keyEvent) {
            InputDevice device = keyEvent.getDevice();
            boolean zMo12894i = false;
            if (device != null && device.supportsSource(513) && !device.isVirtual() && C3254d.m13819e(C3255e.m13824b(keyEvent), C3254d.INSTANCE.m13820a()) && keyEvent.getSource() != 257) {
                if (C2575m0.m9832c(keyEvent, 19)) {
                    zMo12894i = this.f13108d.mo12894i(C3111e.INSTANCE.m12964h());
                } else if (C2575m0.m9832c(keyEvent, 20)) {
                    zMo12894i = this.f13108d.mo12894i(C3111e.INSTANCE.m12957a());
                } else if (C2575m0.m9832c(keyEvent, 21)) {
                    zMo12894i = this.f13108d.mo12894i(C3111e.INSTANCE.m12960d());
                } else if (C2575m0.m9832c(keyEvent, 22)) {
                    zMo12894i = this.f13108d.mo12894i(C3111e.INSTANCE.m12963g());
                } else if (C2575m0.m9832c(keyEvent, 23)) {
                    InterfaceC3514p2 keyboardController = this.f13109e.getKeyboardController();
                    if (keyboardController != null) {
                        keyboardController.mo14994a();
                    }
                    zMo12894i = true;
                }
            }
            return Boolean.valueOf(zMo12894i);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(C3253c c3253c) {
            return m9833a(c3253c.getNativeKeyEvent());
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m9831b(@NotNull Modifier modifier, @NotNull LegacyTextFieldState legacyTextFieldState, @NotNull InterfaceC3127m interfaceC3127m) {
        return C3256f.m13830b(modifier, new a(interfaceC3127m, legacyTextFieldState));
    }

    /* renamed from: c */
    public static final boolean m9832c(KeyEvent keyEvent, int i14) {
        return C3259i.m13834b(C3255e.m13823a(keyEvent)) == i14;
    }
}
