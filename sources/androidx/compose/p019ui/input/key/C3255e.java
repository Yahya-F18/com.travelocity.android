package androidx.compose.p019ui.input.key;

import android.view.KeyEvent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyEvent.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0015\u0010\u000b\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007\"\u0015\u0010\u000f\u001a\u00020\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0015\u0010\u0011\u001a\u00020\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e\"\u0015\u0010\u0013\u001a\u00020\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e*\n\u0010\u0015\"\u00020\u00142\u00020\u0014¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "Landroidx/compose/ui/input/key/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/KeyEvent;)J", Element.JSON_PROPERTY_KEY, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/KeyEvent;)I", "utf16CodePoint", "Landroidx/compose/ui/input/key/d;", "b", "type", "", "d", "(Landroid/view/KeyEvent;)Z", "isAltPressed", "e", "isCtrlPressed", PhoneLaunchActivity.TAG, "isShiftPressed", "Landroid/view/KeyEvent;", "NativeKeyEvent", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.input.key.e */
/* loaded from: classes.dex */
public final class C3255e {
    /* renamed from: a */
    public static final long m13823a(@NotNull KeyEvent keyEvent) {
        return C3259i.m13833a(keyEvent.getKeyCode());
    }

    /* renamed from: b */
    public static final int m13824b(@NotNull KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        return action != 0 ? action != 1 ? C3254d.INSTANCE.m13822c() : C3254d.INSTANCE.m13821b() : C3254d.INSTANCE.m13820a();
    }

    /* renamed from: c */
    public static final int m13825c(@NotNull KeyEvent keyEvent) {
        return keyEvent.getUnicodeChar();
    }

    /* renamed from: d */
    public static final boolean m13826d(@NotNull KeyEvent keyEvent) {
        return keyEvent.isAltPressed();
    }

    /* renamed from: e */
    public static final boolean m13827e(@NotNull KeyEvent keyEvent) {
        return keyEvent.isCtrlPressed();
    }

    /* renamed from: f */
    public static final boolean m13828f(@NotNull KeyEvent keyEvent) {
        return keyEvent.isShiftPressed();
    }
}
