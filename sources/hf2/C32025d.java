package hf2;

import cc3.EnumC7844b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import dc3.InterfaceC21615b;
import ec3.Selection;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import jb3.C36374c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyRateDateSelectionStrategy.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lhf2/d;", "Ldc3/b;", "", "maxNights", "<init>", "(J)V", "Ljava/time/LocalDate;", "selectedDate", "Lec3/c;", "currentSelection", "Lcc3/b;", "selectionMode", "", "isEndSelected", "isStartSelected", "", "k", "(Ljava/time/LocalDate;Lec3/c;Lcc3/b;ZZ)Ljava/util/List;", "date", "selection", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/time/LocalDate;Lec3/c;ZZ)Ljava/util/List;", "b", "(Lec3/c;Ljava/time/LocalDate;)Ljava/util/List;", "d", "J", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hf2.d */
/* loaded from: classes19.dex */
public final class C32025d implements InterfaceC21615b {

    /* renamed from: d, reason: from kotlin metadata */
    public final long maxNights;

    /* compiled from: PropertyRateDateSelectionStrategy.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hf2.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f120356a;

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
            f120356a = iArr;
        }
    }

    public C32025d(long j14) {
        this.maxNights = j14;
    }

    /* renamed from: a */
    public final List<LocalDate> m94831a(LocalDate date, Selection selection, boolean isEndSelected, boolean isStartSelected) {
        return (selection.m72622b().size() != 1 || selection.getStartEndRangeSameDate()) ? C41062e.m123518e(date) : (date.isAfter(C36374c.m108753d(selection.m72622b())) || isEndSelected) ? isStartSelected ? C41062e.m123518e(date) : m94832b(selection, date) : C41062e.m123518e(date);
    }

    /* renamed from: b */
    public final List<LocalDate> m94832b(Selection selection, LocalDate date) {
        LocalDate localDate = (LocalDate) CollectionsKt.m123361v0(selection.m72622b());
        if (ChronoUnit.DAYS.between(localDate, date) <= this.maxNights) {
            return C36374c.m108751b(selection.m72622b(), date);
        }
        List<LocalDate> listM72622b = selection.m72622b();
        LocalDate localDatePlusDays = localDate.plusDays(this.maxNights - 1);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return C36374c.m108751b(listM72622b, localDatePlusDays);
    }

    @Override // dc3.InterfaceC21615b
    @NotNull
    /* renamed from: k */
    public List<LocalDate> mo63516k(@NotNull LocalDate selectedDate, @NotNull Selection currentSelection, @NotNull EnumC7844b selectionMode, boolean isEndSelected, boolean isStartSelected) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(currentSelection, "currentSelection");
        Intrinsics.checkNotNullParameter(selectionMode, "selectionMode");
        int i14 = a.f120356a[selectionMode.ordinal()];
        if (i14 == 1) {
            return C41063f.m123527n();
        }
        if (i14 == 2) {
            return C41062e.m123518e(selectedDate);
        }
        if (i14 == 3) {
            return m94831a(selectedDate, currentSelection, isEndSelected, isStartSelected);
        }
        throw new NoWhenBranchMatchedException();
    }
}
