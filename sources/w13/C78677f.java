package w13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import o03.RegexInputValidation;
import org.jetbrains.annotations.NotNull;
import w13.AbstractC78679h;

/* compiled from: RegexInputValidation.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lo03/p8;", "", "value", "Lw13/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/p8;Ljava/lang/String;)Lw13/h;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: w13.f */
/* loaded from: classes3.dex */
public final class C78677f {
    @NotNull
    /* renamed from: a */
    public static final AbstractC78679h m247029a(@NotNull RegexInputValidation regexInputValidation, @NotNull String value) {
        Intrinsics.checkNotNullParameter(regexInputValidation, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        return new Regex(regexInputValidation.getPattern()).m130253h(value) ? AbstractC78679h.b.f322605a : new AbstractC78679h.a(regexInputValidation.getErrorMessage());
    }
}
