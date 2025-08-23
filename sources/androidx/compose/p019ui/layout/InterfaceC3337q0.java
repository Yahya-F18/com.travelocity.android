package androidx.compose.p019ui.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;

/* compiled from: MultiContentMeasurePolicy.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bç\u0080\u0001\u0018\u00002\u00020\u0001J2\u0010\t\u001a\u00020\b*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J/\u0010\u0013\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J/\u0010\u0014\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0010ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/layout/q0;", "", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "e", "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "d", "h", PhoneLaunchActivity.TAG, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.q0 */
/* loaded from: classes.dex */
public interface InterfaceC3337q0 {
    @NotNull
    /* renamed from: c */
    InterfaceC3324l0 mo7474c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends List<? extends InterfaceC3318j0>> list, long j14);

    /* renamed from: d */
    default int mo7475d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends List<? extends InterfaceC3338r>> list, int i14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            List<? extends InterfaceC3338r> list2 = list.get(i15);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                arrayList2.add(new C3329n(list2.get(i16), EnumC3342t.Min, EnumC3344u.Height));
            }
            arrayList.add(arrayList2);
        }
        return mo7474c(new C3346v(interfaceC3340s, interfaceC3340s.getLayoutDirection()), arrayList, C42754c.m134740b(0, i14, 0, 0, 13, null)).getHeight();
    }

    /* renamed from: e */
    default int mo7476e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends List<? extends InterfaceC3338r>> list, int i14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            List<? extends InterfaceC3338r> list2 = list.get(i15);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                arrayList2.add(new C3329n(list2.get(i16), EnumC3342t.Min, EnumC3344u.Width));
            }
            arrayList.add(arrayList2);
        }
        return mo7474c(new C3346v(interfaceC3340s, interfaceC3340s.getLayoutDirection()), arrayList, C42754c.m134740b(0, 0, 0, i14, 7, null)).getWidth();
    }

    /* renamed from: f */
    default int mo7477f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends List<? extends InterfaceC3338r>> list, int i14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            List<? extends InterfaceC3338r> list2 = list.get(i15);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                arrayList2.add(new C3329n(list2.get(i16), EnumC3342t.Max, EnumC3344u.Height));
            }
            arrayList.add(arrayList2);
        }
        return mo7474c(new C3346v(interfaceC3340s, interfaceC3340s.getLayoutDirection()), arrayList, C42754c.m134740b(0, i14, 0, 0, 13, null)).getHeight();
    }

    /* renamed from: h */
    default int mo7478h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends List<? extends InterfaceC3338r>> list, int i14) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            List<? extends InterfaceC3338r> list2 = list.get(i15);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                arrayList2.add(new C3329n(list2.get(i16), EnumC3342t.Max, EnumC3344u.Width));
            }
            arrayList.add(arrayList2);
        }
        return mo7474c(new C3346v(interfaceC3340s, interfaceC3340s.getLayoutDirection()), arrayList, C42754c.m134740b(0, 0, 0, i14, 7, null)).getWidth();
    }
}
