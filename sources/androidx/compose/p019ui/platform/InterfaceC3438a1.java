package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;

/* compiled from: ClipboardManager.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/platform/a1;", "", "Lx1/d;", "annotatedString", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx1/d;)V", "getText", "()Lx1/d;", "", "b", "()Z", "Landroidx/compose/ui/platform/y0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/platform/y0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.a1 */
/* loaded from: classes.dex */
public interface InterfaceC3438a1 {
    /* renamed from: a */
    default C3550y0 mo14887a() {
        return null;
    }

    /* renamed from: b */
    default boolean mo14888b() {
        C81400d text = getText();
        return text != null && text.length() > 0;
    }

    /* renamed from: c */
    void mo14889c(@NotNull C81400d annotatedString);

    C81400d getText();
}
