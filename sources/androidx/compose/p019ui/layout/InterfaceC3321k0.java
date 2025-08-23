package androidx.compose.p019ui.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;

/* compiled from: MeasurePolicy.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ)\u0010\f\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tJ)\u0010\r\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ,\u0010\u0013\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0006\u0010\u0011\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/k0;", "", "Landroidx/compose/ui/layout/s;", "", "Landroidx/compose/ui/layout/r;", "measurables", "", OTUXParamsKeys.OT_UX_HEIGHT, "e", "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "d", "h", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure", "(Landroidx/compose/ui/layout/m0;Ljava/util/List;Ll2/b;)Landroidx/compose/ui/layout/l0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.k0 */
/* loaded from: classes.dex */
public interface InterfaceC3321k0 {

    /* compiled from: MeasurePolicy.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.k0$a */
    public static final class a {
        @Deprecated
        /* renamed from: a */
        public static int m14095a(@NotNull InterfaceC3321k0 interfaceC3321k0, @NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
            return InterfaceC3321k0.super.mo6309f(interfaceC3340s, list, i14);
        }

        @Deprecated
        /* renamed from: b */
        public static int m14096b(@NotNull InterfaceC3321k0 interfaceC3321k0, @NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
            return InterfaceC3321k0.super.mo6310h(interfaceC3340s, list, i14);
        }

        @Deprecated
        /* renamed from: c */
        public static int m14097c(@NotNull InterfaceC3321k0 interfaceC3321k0, @NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
            return InterfaceC3321k0.super.mo6307d(interfaceC3340s, list, i14);
        }

        @Deprecated
        /* renamed from: d */
        public static int m14098d(@NotNull InterfaceC3321k0 interfaceC3321k0, @NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
            return InterfaceC3321k0.super.mo6308e(interfaceC3340s, list, i14);
        }
    }

    @NotNull
    /* renamed from: c */
    InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14);

    /* renamed from: d */
    default int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            arrayList.add(new C3329n(list.get(i15), EnumC3342t.Min, EnumC3344u.Height));
        }
        return mo6306c(new C3346v(interfaceC3340s, interfaceC3340s.getLayoutDirection()), arrayList, C42754c.m134740b(0, i14, 0, 0, 13, null)).getF18908b();
    }

    /* renamed from: e */
    default int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            arrayList.add(new C3329n(list.get(i15), EnumC3342t.Min, EnumC3344u.Width));
        }
        return mo6306c(new C3346v(interfaceC3340s, interfaceC3340s.getLayoutDirection()), arrayList, C42754c.m134740b(0, 0, 0, i14, 7, null)).getF18907a();
    }

    /* renamed from: f */
    default int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            arrayList.add(new C3329n(list.get(i15), EnumC3342t.Max, EnumC3344u.Height));
        }
        return mo6306c(new C3346v(interfaceC3340s, interfaceC3340s.getLayoutDirection()), arrayList, C42754c.m134740b(0, i14, 0, 0, 13, null)).getF18908b();
    }

    /* renamed from: h */
    default int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            arrayList.add(new C3329n(list.get(i15), EnumC3342t.Max, EnumC3344u.Width));
        }
        return mo6306c(new C3346v(interfaceC3340s, interfaceC3340s.getLayoutDirection()), arrayList, C42754c.m134740b(0, 0, 0, i14, 7, null)).getF18907a();
    }
}
