package androidx.compose.p019ui.platform;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccessibilityIterators.android.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0004¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\bR\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/platform/a;", "Landroidx/compose/ui/platform/f;", "<init>", "()V", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "e", "(Ljava/lang/String;)V", "", "start", "end", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(II)[I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "[I", "segment", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.a */
/* loaded from: classes.dex */
public abstract class AbstractC3436a implements InterfaceC3461f {

    /* renamed from: a, reason: from kotlin metadata */
    public String text;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final int[] segment = new int[2];

    /* renamed from: c */
    public final int[] m14882c(int start, int end) {
        if (start < 0 || end < 0 || start == end) {
            return null;
        }
        int[] iArr = this.segment;
        iArr[0] = start;
        iArr[1] = end;
        return iArr;
    }

    @NotNull
    /* renamed from: d */
    public final String m14883d() {
        String str = this.text;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w(TextNodeElement.JSON_PROPERTY_TEXT);
        return null;
    }

    /* renamed from: e */
    public void mo14884e(@NotNull String text) {
        m14885f(text);
    }

    /* renamed from: f */
    public final void m14885f(@NotNull String str) {
        this.text = str;
    }
}
