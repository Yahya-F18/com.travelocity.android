package androidx.compose.foundation.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p724x1.C81435u0;

/* compiled from: StringHelpers.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "", "startIndex", "b", "(Ljava/lang/CharSequence;I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lx1/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/CharSequence;I)J", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.b0 */
/* loaded from: classes.dex */
public final class C2368b0 {
    /* renamed from: a */
    public static final int m8906a(@NotNull CharSequence charSequence, int i14) {
        int length = charSequence.length();
        while (i14 < length) {
            if (charSequence.charAt(i14) == '\n') {
                return i14;
            }
            i14++;
        }
        return charSequence.length();
    }

    /* renamed from: b */
    public static final int m8907b(@NotNull CharSequence charSequence, int i14) {
        while (i14 > 0) {
            if (charSequence.charAt(i14 - 1) == '\n') {
                return i14;
            }
            i14--;
        }
        return 0;
    }

    /* renamed from: c */
    public static final long m8908c(@NotNull CharSequence charSequence, int i14) {
        return C81435u0.m257778b(m8907b(charSequence, i14), m8906a(charSequence, i14));
    }
}
