package dc3;

import cc3.EnumC7844b;
import ec3.Selection;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalculationStrategy.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J=\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ldc3/b;", "Ljava/io/Serializable;", "Ljava/time/LocalDate;", "selectedDate", "Lec3/c;", "currentSelection", "Lcc3/b;", "selectionMode", "", "isEndSelected", "isStartSelected", "", "k", "(Ljava/time/LocalDate;Lec3/c;Lcc3/b;ZZ)Ljava/util/List;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: dc3.b */
/* loaded from: classes7.dex */
public interface InterfaceC21615b extends Serializable {
    @NotNull
    /* renamed from: k */
    List<LocalDate> mo63516k(@NotNull LocalDate selectedDate, @NotNull Selection currentSelection, @NotNull EnumC7844b selectionMode, boolean isEndSelected, boolean isStartSelected);
}
