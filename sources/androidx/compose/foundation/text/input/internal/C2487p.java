package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.C2374d0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;

/* compiled from: CodepointTransformation.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lb0/d;", "Landroidx/compose/foundation/text/input/internal/o;", "codepointTransformation", "Landroidx/compose/foundation/text/input/internal/t2;", "offsetMappingCalculator", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lb0/d;Landroidx/compose/foundation/text/input/internal/o;Landroidx/compose/foundation/text/input/internal/t2;)Ljava/lang/CharSequence;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.p */
/* loaded from: classes.dex */
public final class C2487p {
    @NotNull
    /* renamed from: a */
    public static final CharSequence m9576a(@NotNull C5808d c5808d, @NotNull InterfaceC2482o interfaceC2482o, @NotNull C2541t2 c2541t2) {
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        boolean z14 = false;
        int i15 = 0;
        while (i14 < c5808d.length()) {
            int iM9558b = C2477n.m9558b(c5808d, i14);
            int iMo9567a = interfaceC2482o.mo9567a(i15, iM9558b);
            int iM9557a = C2477n.m9557a(iM9558b);
            if (iMo9567a != iM9558b) {
                c2541t2.m9745e(sb4.length(), sb4.length() + iM9557a, C2477n.m9557a(iMo9567a));
                z14 = true;
            }
            C2374d0.m8961a(sb4, iMo9567a);
            i14 += iM9557a;
            i15++;
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return z14 ? string : c5808d;
    }
}
