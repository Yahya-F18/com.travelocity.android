package androidx.compose.foundation.text.input.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CodepointHelpers.jvm.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0004¨\u0006\t"}, m122960d2 = {"", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(Ljava/lang/CharSequence;I)I", "codePoint", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.n */
/* loaded from: classes.dex */
public final class C2477n {
    /* renamed from: a */
    public static final int m9557a(int i14) {
        return Character.charCount(i14);
    }

    /* renamed from: b */
    public static final int m9558b(@NotNull CharSequence charSequence, int i14) {
        return Character.codePointAt(charSequence, i14);
    }

    /* renamed from: c */
    public static final int m9559c(@NotNull CharSequence charSequence, int i14) {
        return Character.codePointBefore(charSequence, i14);
    }
}
