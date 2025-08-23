package androidx.compose.foundation.text;

import androidx.emoji2.text.C3948c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.text.BreakIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringHelpers.android.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(Ljava/lang/String;I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/emoji2/text/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/emoji2/text/c;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.c0 */
/* loaded from: classes.dex */
public final class C2371c0 {
    /* renamed from: a */
    public static final int m8938a(@NotNull String str, int i14) {
        C3948c c3948cM8940c = m8940c();
        Integer num = null;
        if (c3948cM8940c != null) {
            Integer numValueOf = Integer.valueOf(c3948cM8940c.m17959d(str, i14));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i14);
    }

    /* renamed from: b */
    public static final int m8939b(@NotNull String str, int i14) {
        C3948c c3948cM8940c = m8940c();
        Integer num = null;
        if (c3948cM8940c != null) {
            Integer numValueOf = Integer.valueOf(c3948cM8940c.m17961f(str, Math.max(0, i14 - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i14);
    }

    /* renamed from: c */
    public static final C3948c m8940c() {
        if (C3948c.m17958k()) {
            C3948c c3948cM17954c = C3948c.m17954c();
            if (c3948cM17954c.m17962g() == 1) {
                return c3948cM17954c;
            }
        }
        return null;
    }
}
