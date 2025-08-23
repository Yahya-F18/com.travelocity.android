package a03;

import aw3.InterfaceC5625s0;
import bk0.ViewMetadata;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.InterfaceC46494q0;
import ma.InterfaceC46494q0.a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: SharedUIViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J1\u0010\n\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\b\u0002\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H'¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u000e\u001a\u00020\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0012\b\u0002\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00110\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"La03/e;", "Lma/q0$a;", "D", "", "Lma/q0;", "mutation", "", "Lma/y0;", "refetchQueries", "", "r", "(Lma/q0;Ljava/util/List;)V", "Lbk0/d;", "viewMetadata", "a2", "(Lma/q0;Ljava/util/List;Lbk0/d;)V", "Law3/s0;", "Luz2/d;", "getState", "()Law3/s0;", "state", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a03.e */
/* loaded from: classes2.dex */
public interface InterfaceC0078e<D extends InterfaceC46494q0.a> {

    /* compiled from: SharedUIViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a03.e$a */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static /* synthetic */ void m222a(InterfaceC0078e interfaceC0078e, InterfaceC46494q0 interfaceC46494q0, List list, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putData");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            interfaceC0078e.mo221r(interfaceC46494q0, list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ void m223b(InterfaceC0078e interfaceC0078e, InterfaceC46494q0 interfaceC46494q0, List list, ViewMetadata viewMetadata, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putData");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            interfaceC0078e.mo220a2(interfaceC46494q0, list, viewMetadata);
        }
    }

    /* renamed from: a2 */
    void mo220a2(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<? extends InterfaceC46510y0<?>> refetchQueries, ViewMetadata viewMetadata);

    @NotNull
    InterfaceC5625s0<AbstractC76863d<D>> getState();

    @Deprecated
    /* renamed from: r */
    void mo221r(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<? extends InterfaceC46510y0<?>> refetchQueries);
}
