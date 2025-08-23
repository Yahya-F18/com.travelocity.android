package w13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import o03.CommonWordsValidation;
import org.jetbrains.annotations.NotNull;
import w13.AbstractC78679h;

/* compiled from: CommonWordsInputValidation.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lo03/u;", "", "value", "commonWords", "Lw13/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/u;Ljava/lang/String;Ljava/lang/String;)Lw13/h;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: w13.a */
/* loaded from: classes3.dex */
public final class C78672a {
    @NotNull
    /* renamed from: a */
    public static final AbstractC78679h m247024a(@NotNull CommonWordsValidation commonWordsValidation, @NotNull String value, String str) {
        Intrinsics.checkNotNullParameter(commonWordsValidation, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (str != null) {
            AbstractC78679h aVar = StringsKt.m130301U(str, value, false, 2, null) ? new AbstractC78679h.a(commonWordsValidation.getErrorMessage()) : AbstractC78679h.b.f322605a;
            if (aVar != null) {
                return aVar;
            }
        }
        return AbstractC78679h.b.f322605a;
    }
}
