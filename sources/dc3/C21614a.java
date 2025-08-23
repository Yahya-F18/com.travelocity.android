package dc3;

import cc3.EnumC7844b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ec3.Selection;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.List;
import jb3.C36374c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalculationStrategy.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ldc3/a;", "Ldc3/b;", "<init>", "()V", "Ljava/time/LocalDate;", "date", "Lec3/c;", "selection", "", "isEndSelected", "isStartSelected", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/LocalDate;Lec3/c;ZZ)Ljava/util/List;", "selectedDate", "currentSelection", "Lcc3/b;", "selectionMode", "k", "(Ljava/time/LocalDate;Lec3/c;Lcc3/b;ZZ)Ljava/util/List;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: dc3.a */
/* loaded from: classes7.dex */
public final class C21614a implements InterfaceC21615b {

    /* renamed from: d */
    @NotNull
    public static final C21614a f74754d = new C21614a();

    /* compiled from: CalculationStrategy.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: dc3.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f74755a;

        static {
            int[] iArr = new int[EnumC7844b.values().length];
            try {
                iArr[EnumC7844b.f40262d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7844b.f40263e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7844b.f40264f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f74755a = iArr;
        }
    }

    /* renamed from: a */
    private final List<LocalDate> m63515a(LocalDate date, Selection selection, boolean isEndSelected, boolean isStartSelected) {
        return ((selection.m72622b().size() == 1 && !selection.getStartEndRangeSameDate() && date.isAfter(C36374c.m108753d(selection.m72622b()))) || isEndSelected) ? isStartSelected ? C41062e.m123518e(date) : C36374c.m108751b(selection.m72622b(), date) : (selection.m72622b().size() <= 1 || selection.getStartEndRangeSameDate() || !date.isBefore((ChronoLocalDate) CollectionsKt.m123304G0(selection.m72622b())) || !isStartSelected) ? C41062e.m123518e(date) : C36374c.m108750a(date, (LocalDate) CollectionsKt.m123304G0(selection.m72622b()));
    }

    @Override // dc3.InterfaceC21615b
    @NotNull
    /* renamed from: k */
    public List<LocalDate> mo63516k(@NotNull LocalDate selectedDate, @NotNull Selection currentSelection, @NotNull EnumC7844b selectionMode, boolean isEndSelected, boolean isStartSelected) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(currentSelection, "currentSelection");
        Intrinsics.checkNotNullParameter(selectionMode, "selectionMode");
        int i14 = a.f74755a[selectionMode.ordinal()];
        if (i14 == 1) {
            return C41063f.m123527n();
        }
        if (i14 == 2) {
            return C41062e.m123518e(selectedDate);
        }
        if (i14 == 3) {
            return m63515a(selectedDate, currentSelection, isEndSelected, isStartSelected);
        }
        throw new NoWhenBranchMatchedException();
    }
}
