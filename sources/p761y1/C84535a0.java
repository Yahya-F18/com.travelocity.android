package p761y1;

import android.text.Layout;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayoutCompat.android.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroid/text/Layout;", "", "offset", "", "upstream", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/text/Layout;IZ)I", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y1.a0 */
/* loaded from: classes.dex */
public final class C84535a0 {
    /* renamed from: a */
    public static final int m266059a(@NotNull Layout layout, int i14, boolean z14) {
        if (i14 <= 0) {
            return 0;
        }
        if (i14 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i14);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i14 || lineEnd == i14) {
            if (lineStart == i14) {
                if (z14) {
                    return lineForOffset - 1;
                }
            } else if (!z14) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }
}
