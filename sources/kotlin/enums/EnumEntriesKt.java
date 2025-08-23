package kotlin.enums;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fu3.C28049a;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EnumEntries.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "E", "", "entries", "Lkotlin/enums/EnumEntries;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class EnumEntriesKt {
    @SinceKotlin
    @PublishedApi
    @NotNull
    /* renamed from: a */
    public static final <E extends Enum<E>> EnumEntries<E> m123683a(@NotNull E[] entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new C28049a(entries);
    }
}
