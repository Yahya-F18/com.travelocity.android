package androidx.compose.p019ui.input.key;

import android.view.KeyEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyEvent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u0088\u0001\u0004\u0092\u0001\u00060\u0002j\u0002`\u0003¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/input/key/c;", "", "Landroid/view/KeyEvent;", "Landroidx/compose/ui/input/key/NativeKeyEvent;", "nativeKeyEvent", "b", "(Landroid/view/KeyEvent;)Landroid/view/KeyEvent;", "", "e", "(Landroid/view/KeyEvent;)Ljava/lang/String;", "", "d", "(Landroid/view/KeyEvent;)I", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/KeyEvent;Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/KeyEvent;", "getNativeKeyEvent", "()Landroid/view/KeyEvent;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.ui.input.key.c */
/* loaded from: classes.dex */
public final class C3253c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final KeyEvent nativeKeyEvent;

    public /* synthetic */ C3253c(KeyEvent keyEvent) {
        this.nativeKeyEvent = keyEvent;
    }

    /* renamed from: a */
    public static final /* synthetic */ C3253c m13809a(KeyEvent keyEvent) {
        return new C3253c(keyEvent);
    }

    /* renamed from: c */
    public static boolean m13811c(KeyEvent keyEvent, Object obj) {
        return (obj instanceof C3253c) && Intrinsics.m123810e(keyEvent, ((C3253c) obj).getNativeKeyEvent());
    }

    /* renamed from: d */
    public static int m13812d(KeyEvent keyEvent) {
        return keyEvent.hashCode();
    }

    /* renamed from: e */
    public static String m13813e(KeyEvent keyEvent) {
        return "KeyEvent(nativeKeyEvent=" + keyEvent + ')';
    }

    public boolean equals(Object obj) {
        return m13811c(this.nativeKeyEvent, obj);
    }

    /* renamed from: f, reason: from getter */
    public final /* synthetic */ KeyEvent getNativeKeyEvent() {
        return this.nativeKeyEvent;
    }

    public int hashCode() {
        return m13812d(this.nativeKeyEvent);
    }

    public String toString() {
        return m13813e(this.nativeKeyEvent);
    }

    @NotNull
    /* renamed from: b */
    public static KeyEvent m13810b(@NotNull KeyEvent keyEvent) {
        return keyEvent;
    }
}
