package v03;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULExperimentProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lv03/u;", "", "Lv03/t;", "experiment", "", "shouldReport", "isControl", "(Lv03/t;Z)Z", "isVariant", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.u */
/* loaded from: classes3.dex */
public interface InterfaceC77015u {

    /* compiled from: ULExperimentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v03.u$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ boolean m241401a(InterfaceC77015u interfaceC77015u, EnumC77014t enumC77014t, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isControl");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return interfaceC77015u.isControl(enumC77014t, z14);
        }

        /* renamed from: b */
        public static /* synthetic */ boolean m241402b(InterfaceC77015u interfaceC77015u, EnumC77014t enumC77014t, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isVariant");
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            return interfaceC77015u.isVariant(enumC77014t, z14);
        }
    }

    boolean isControl(@NotNull EnumC77014t experiment, boolean shouldReport);

    boolean isVariant(@NotNull EnumC77014t experiment, boolean shouldReport);
}
