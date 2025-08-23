package androidx.compose.foundation.pager;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PagerSnapDistance.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ7\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/pager/y;", "", "", "startPage", "suggestedTargetPage", "", "velocity", "pageSize", "pageSpacing", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIFII)I", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.y */
/* loaded from: classes.dex */
public interface InterfaceC2300y {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f11621a;

    /* compiled from: PagerSnapDistance.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/pager/y$a;", "", "<init>", "()V", "", "pages", "Landroidx/compose/foundation/pager/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/foundation/pager/y;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.pager.y$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f11621a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC2300y m8617a(int pages) {
            if (pages >= 0) {
                return new C2301z(pages);
            }
            throw new IllegalArgumentException(("pages should be greater than or equal to 0. You have used " + pages + '.').toString());
        }
    }

    /* renamed from: a */
    int mo8616a(int startPage, int suggestedTargetPage, float velocity, int pageSize, int pageSpacing);
}
