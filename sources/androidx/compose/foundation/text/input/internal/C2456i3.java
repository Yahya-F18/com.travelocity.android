package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.C3259i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextFieldKeyEventHandler.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001e\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0018\u0010\u000b\u001a\u00020\u0006*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/h3;", "b", "()Landroidx/compose/foundation/text/input/internal/h3;", "Landroidx/compose/ui/input/key/c;", "", "keyCode", "", "d", "(Landroid/view/KeyEvent;I)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/KeyEvent;)Z", "isFromSoftKeyboard", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.i3 */
/* loaded from: classes.dex */
public final class C2456i3 {
    @NotNull
    /* renamed from: b */
    public static final AbstractC2451h3 m9434b() {
        return new C2417b();
    }

    /* renamed from: c */
    public static final boolean m9435c(@NotNull KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }

    /* renamed from: d */
    public static final boolean m9436d(KeyEvent keyEvent, int i14) {
        return C3259i.m13834b(C3255e.m13823a(keyEvent)) == i14;
    }
}
