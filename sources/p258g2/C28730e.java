package p258g2;

import android.text.style.TtsSpan;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p724x1.AbstractC81441x0;
import p724x1.VerbatimTtsAnnotation;

/* compiled from: TtsAnnotationExtensions.android.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lx1/x0;", "Landroid/text/style/TtsSpan;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/x0;)Landroid/text/style/TtsSpan;", "Lx1/z0;", "b", "(Lx1/z0;)Landroid/text/style/TtsSpan;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: g2.e */
/* loaded from: classes.dex */
public final class C28730e {
    @NotNull
    /* renamed from: a */
    public static final TtsSpan m85667a(@NotNull AbstractC81441x0 abstractC81441x0) {
        if (abstractC81441x0 instanceof VerbatimTtsAnnotation) {
            return m85668b((VerbatimTtsAnnotation) abstractC81441x0);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: b */
    public static final TtsSpan m85668b(@NotNull VerbatimTtsAnnotation verbatimTtsAnnotation) {
        return new TtsSpan.VerbatimBuilder(verbatimTtsAnnotation.getVerbatim()).build();
    }
}
