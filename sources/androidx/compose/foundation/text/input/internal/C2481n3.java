package androidx.compose.foundation.text.input.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;

/* compiled from: ToCharArray.android.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\r\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "", "destination", "", "destinationOffset", "startIndex", "endIndex", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/CharSequence;[CIII)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.n3 */
/* loaded from: classes.dex */
public final class C2481n3 {
    /* renamed from: a */
    public static final void m9566a(@NotNull CharSequence charSequence, @NotNull char[] cArr, int i14, int i15, int i16) {
        if (charSequence instanceof C5808d) {
            ((C5808d) charSequence).m26277i(cArr, i14, i15, i16);
            return;
        }
        while (i15 < i16) {
            cArr[i14] = charSequence.charAt(i15);
            i15++;
            i14++;
        }
    }
}
