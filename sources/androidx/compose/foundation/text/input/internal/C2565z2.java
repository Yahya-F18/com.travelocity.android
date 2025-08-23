package androidx.compose.foundation.text.input.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CodepointTransformation.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/z2;", "Landroidx/compose/foundation/text/input/internal/o;", "<init>", "()V", "", "codepointIndex", "codepoint", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)I", "", "toString", "()Ljava/lang/String;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.z2 */
/* loaded from: classes.dex */
public final class C2565z2 implements InterfaceC2482o {

    /* renamed from: a */
    @NotNull
    public static final C2565z2 f13070a = new C2565z2();

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2482o
    /* renamed from: a */
    public int mo9567a(int codepointIndex, int codepoint) {
        if (codepoint == 10) {
            return 32;
        }
        if (codepoint == 13) {
            return 65279;
        }
        return codepoint;
    }

    @NotNull
    public String toString() {
        return "SingleLineCodepointTransformation";
    }
}
