package androidx.compose.foundation.text.input.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: EditCommand.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\u0007\u001a#\u0010\u000f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000f\u0010\u000b\u001a#\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u000b\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "newCursorPosition", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/j0;Ljava/lang/String;I)V", "start", "end", "g", "(Landroidx/compose/foundation/text/input/internal/j0;II)V", "h", "lengthBeforeCursor", "lengthAfterCursor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "(Landroidx/compose/foundation/text/input/internal/j0;)V", "b", "", "high", "low", "", PhoneLaunchActivity.TAG, "(CC)Z", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.i0 */
/* loaded from: classes.dex */
public final class C2453i0 {
    /* renamed from: a */
    public static final void m9420a(@NotNull C2458j0 c2458j0, @NotNull String str, int i14) {
        if (c2458j0.m9456p()) {
            c2458j0.m9457q(c2458j0.getCompositionStart(), c2458j0.getCompositionEnd(), str);
        } else {
            c2458j0.m9457q(c2458j0.getSelectionStart(), c2458j0.getSelectionEnd(), str);
        }
        c2458j0.m9459s(C41123b.m123979q(i14 > 0 ? (r0 + i14) - 1 : (c2458j0.m9450j() + i14) - str.length(), 0, c2458j0.m9452l()));
    }

    /* renamed from: b */
    public static final void m9421b(@NotNull C2458j0 c2458j0) {
        c2458j0.m9457q(0, c2458j0.m9452l(), "");
    }

    /* renamed from: c */
    public static final void m9422c(@NotNull C2458j0 c2458j0, int i14, int i15) {
        if (i14 < 0 || i15 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i14 + " and " + i15 + " respectively.").toString());
        }
        int selectionEnd = c2458j0.getSelectionEnd();
        int iM9452l = selectionEnd + i15;
        if (((i15 ^ iM9452l) & (selectionEnd ^ iM9452l)) < 0) {
            iM9452l = c2458j0.m9452l();
        }
        c2458j0.m9444d(c2458j0.getSelectionEnd(), Math.min(iM9452l, c2458j0.m9452l()));
        int selectionStart = c2458j0.getSelectionStart();
        int i16 = selectionStart - i14;
        if (((i14 ^ selectionStart) & (selectionStart ^ i16)) < 0) {
            i16 = 0;
        }
        c2458j0.m9444d(Math.max(0, i16), c2458j0.getSelectionStart());
    }

    /* renamed from: d */
    public static final void m9423d(@NotNull C2458j0 c2458j0, int i14, int i15) {
        if (i14 < 0 || i15 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i14 + " and " + i15 + " respectively.").toString());
        }
        int i16 = 0;
        int i17 = 0;
        int selectionStart = 0;
        while (true) {
            if (i17 < i14) {
                int i18 = selectionStart + 1;
                if (c2458j0.getSelectionStart() <= i18) {
                    selectionStart = c2458j0.getSelectionStart();
                    break;
                } else {
                    selectionStart = m9425f(c2458j0.m9445e((c2458j0.getSelectionStart() - i18) + (-1)), c2458j0.m9445e(c2458j0.getSelectionStart() - i18)) ? selectionStart + 2 : i18;
                    i17++;
                }
            } else {
                break;
            }
        }
        int iM9452l = 0;
        while (true) {
            if (i16 >= i15) {
                break;
            }
            int i19 = iM9452l + 1;
            if (c2458j0.getSelectionEnd() + i19 >= c2458j0.m9452l()) {
                iM9452l = c2458j0.m9452l() - c2458j0.getSelectionEnd();
                break;
            } else {
                iM9452l = m9425f(c2458j0.m9445e((c2458j0.getSelectionEnd() + i19) + (-1)), c2458j0.m9445e(c2458j0.getSelectionEnd() + i19)) ? iM9452l + 2 : i19;
                i16++;
            }
        }
        c2458j0.m9444d(c2458j0.getSelectionEnd(), c2458j0.getSelectionEnd() + iM9452l);
        c2458j0.m9444d(c2458j0.getSelectionStart() - selectionStart, c2458j0.getSelectionStart());
    }

    /* renamed from: e */
    public static final void m9424e(@NotNull C2458j0 c2458j0) {
        c2458j0.m9443c();
    }

    /* renamed from: f */
    public static final boolean m9425f(char c14, char c15) {
        return Character.isHighSurrogate(c14) && Character.isLowSurrogate(c15);
    }

    /* renamed from: g */
    public static final void m9426g(@NotNull C2458j0 c2458j0, int i14, int i15) {
        if (c2458j0.m9456p()) {
            c2458j0.m9443c();
        }
        int iM123979q = C41123b.m123979q(i14, 0, c2458j0.m9452l());
        int iM123979q2 = C41123b.m123979q(i15, 0, c2458j0.m9452l());
        if (iM123979q != iM123979q2) {
            if (iM123979q < iM123979q2) {
                c2458j0.m9458r(iM123979q, iM123979q2);
            } else {
                c2458j0.m9458r(iM123979q2, iM123979q);
            }
        }
    }

    /* renamed from: h */
    public static final void m9427h(@NotNull C2458j0 c2458j0, @NotNull String str, int i14) {
        if (c2458j0.m9456p()) {
            int compositionStart = c2458j0.getCompositionStart();
            c2458j0.m9457q(compositionStart, c2458j0.getCompositionEnd(), str);
            if (str.length() > 0) {
                c2458j0.m9458r(compositionStart, str.length() + compositionStart);
            }
        } else {
            int selectionStart = c2458j0.getSelectionStart();
            c2458j0.m9457q(selectionStart, c2458j0.getSelectionEnd(), str);
            if (str.length() > 0) {
                c2458j0.m9458r(selectionStart, str.length() + selectionStart);
            }
        }
        c2458j0.m9459s(C41123b.m123979q(i14 > 0 ? (r0 + i14) - 1 : (c2458j0.m9450j() + i14) - str.length(), 0, c2458j0.m9452l()));
    }
}
