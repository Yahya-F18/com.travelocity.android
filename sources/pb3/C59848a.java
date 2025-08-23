package pb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zb3.EnumC87076l;

/* compiled from: DaysOfWeekCalculator.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lzb3/l;", "weekDayFormat", "Ljava/time/DayOfWeek;", "firstDayOfTheWeek", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzb3/l;Ljava/time/DayOfWeek;)Ljava/util/List;", "T", "", "", "n", "b", "([Ljava/lang/Object;I)Ljava/util/List;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pb3.a */
/* loaded from: classes7.dex */
public final class C59848a {

    /* compiled from: DaysOfWeekCalculator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: pb3.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f237883a;

        static {
            int[] iArr = new int[EnumC87076l.values().length];
            try {
                iArr[EnumC87076l.f360015d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC87076l.f360016e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC87076l.f360017f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f237883a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final List<String> m187093a(@NotNull EnumC87076l weekDayFormat, @NotNull DayOfWeek firstDayOfTheWeek) {
        String displayName;
        Intrinsics.checkNotNullParameter(weekDayFormat, "weekDayFormat");
        Intrinsics.checkNotNullParameter(firstDayOfTheWeek, "firstDayOfTheWeek");
        Locale locale = Locale.getDefault();
        List<DayOfWeek> listM187094b = m187094b(DayOfWeek.values(), 7 - firstDayOfTheWeek.ordinal());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM187094b, 10));
        for (DayOfWeek dayOfWeek : listM187094b) {
            int i14 = a.f237883a[weekDayFormat.ordinal()];
            if (i14 == 1) {
                displayName = dayOfWeek.getDisplayName(TextStyle.NARROW, locale);
            } else if (i14 == 2) {
                displayName = dayOfWeek.getDisplayName(TextStyle.SHORT, locale);
            } else {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                displayName = dayOfWeek.getDisplayName(TextStyle.FULL, locale);
            }
            Intrinsics.m123812g(displayName);
            Intrinsics.m123812g(locale);
            String upperCase = displayName.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            arrayList.add(upperCase);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final <T> List<T> m187094b(@NotNull T[] tArr, int i14) {
        Intrinsics.checkNotNullParameter(tArr, "<this>");
        return CollectionsKt.m123319V0(ArraysKt___ArraysKt.m123232T0(tArr, i14), ArraysKt___ArraysKt.m123229S(tArr, i14));
    }
}
