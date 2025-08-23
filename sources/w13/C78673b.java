package w13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.ForbiddenInputsValidation;
import org.jetbrains.annotations.NotNull;
import w13.AbstractC78679h;

/* compiled from: ForbiddenInputsValidation.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lo03/x0;", "", "value", "", "forbiddenValues", "Lw13/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/x0;Ljava/lang/String;Ljava/util/List;)Lw13/h;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w13.b */
/* loaded from: classes3.dex */
public final class C78673b {
    @NotNull
    /* renamed from: a */
    public static final AbstractC78679h m247025a(@NotNull ForbiddenInputsValidation forbiddenInputsValidation, @NotNull String value, @NotNull List<String> forbiddenValues) {
        Intrinsics.checkNotNullParameter(forbiddenInputsValidation, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(forbiddenValues, "forbiddenValues");
        Iterator<T> it = forbiddenValues.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m123810e(value, (String) it.next())) {
                return new AbstractC78679h.a(forbiddenInputsValidation.getErrorMessage());
            }
        }
        return AbstractC78679h.b.f322605a;
    }
}
