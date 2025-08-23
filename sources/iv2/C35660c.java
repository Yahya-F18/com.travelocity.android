package iv2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import o80.SharedUIAndroid_TripsForOfflineViewQuery;
import org.jetbrains.annotations.NotNull;

/* compiled from: QueryResolver.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Liv2/e;", "queryArguments", "Lmd0/u40;", "context", "Lma/y0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Liv2/e;Lmd0/u40;)Lma/y0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iv2.c */
/* loaded from: classes2.dex */
public final class C35660c {

    /* compiled from: QueryResolver.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: iv2.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f136548a;

        static {
            int[] iArr = new int[EnumC35661d.values().length];
            try {
                iArr[EnumC35661d.f136549d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f136548a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC46510y0<?> m106707a(@NotNull TripsOfflineQueryArguments queryArguments, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(queryArguments, "queryArguments");
        Intrinsics.checkNotNullParameter(context, "context");
        if (a.f136548a[queryArguments.getQueryType().ordinal()] == 1) {
            return new SharedUIAndroid_TripsForOfflineViewQuery(context);
        }
        throw new NoWhenBranchMatchedException();
    }
}
