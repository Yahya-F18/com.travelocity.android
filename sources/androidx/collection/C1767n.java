package androidx.collection;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntList.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00020\u0000\"\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006¨\u0006\b"}, m122960d2 = {"", "", "elements", "Landroidx/collection/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([I)Landroidx/collection/m;", "Landroidx/collection/m;", "EmptyIntList", "collection"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.collection.n */
/* loaded from: classes.dex */
public final class C1767n {

    /* renamed from: a */
    @NotNull
    public static final AbstractC1765m f8547a = new C1747d0(0);

    @NotNull
    /* renamed from: a */
    public static final AbstractC1765m m6165a(@NotNull int... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        C1747d0 c1747d0 = new C1747d0(elements.length);
        c1747d0.m6027l(elements);
        return c1747d0;
    }
}
