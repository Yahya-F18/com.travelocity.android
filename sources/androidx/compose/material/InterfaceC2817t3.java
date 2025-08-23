package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;

/* compiled from: TextFieldDefaults.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0007J-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0012\u0010\u000eJ%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0011J-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0014\u0010\u000eJ-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0015\u0010\u000eJ\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/material/t3;", "", "", "enabled", "Ln0/d3;", "Landroidx/compose/ui/graphics/Color;", "h", "(ZLandroidx/compose/runtime/a;I)Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "error", "La0/j;", "interactionSource", "e", "(ZZLa0/j;Landroidx/compose/runtime/a;I)Ln0/d3;", "isError", "b", "(ZZLandroidx/compose/runtime/a;I)Ln0/d3;", "i", PhoneLaunchActivity.TAG, "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "j", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.t3 */
/* loaded from: classes.dex */
public interface InterfaceC2817t3 {
    @NotNull
    /* renamed from: a */
    InterfaceC53426d3<Color> mo11108a(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    @Deprecated
    @NotNull
    /* renamed from: b */
    InterfaceC53426d3<Color> mo11109b(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    /* renamed from: c */
    InterfaceC53426d3<Color> mo11110c(boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    /* renamed from: d */
    default InterfaceC53426d3<Color> mo11111d(boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(454310320);
        if (C3049b.m12463J()) {
            C3049b.m12472S(454310320, i14, -1, "androidx.compose.material.TextFieldColors.trailingIconColor (TextFieldDefaults.kt:161)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3Mo11113f = mo11113f(z14, z15, interfaceC3048a, (i14 & WebSocketProtocol.PAYLOAD_SHORT) | ((i14 >> 3) & 896));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3Mo11113f;
    }

    @NotNull
    /* renamed from: e */
    InterfaceC53426d3<Color> mo11112e(boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14);

    @Deprecated
    @NotNull
    /* renamed from: f */
    InterfaceC53426d3<Color> mo11113f(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    /* renamed from: g */
    InterfaceC53426d3<Color> mo11114g(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    /* renamed from: h */
    InterfaceC53426d3<Color> mo11115h(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    /* renamed from: i */
    default InterfaceC53426d3<Color> mo11116i(boolean z14, boolean z15, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1036335134);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1036335134, i14, -1, "androidx.compose.material.TextFieldColors.leadingIconColor (TextFieldDefaults.kt:128)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3Mo11109b = mo11109b(z14, z15, interfaceC3048a, (i14 & WebSocketProtocol.PAYLOAD_SHORT) | ((i14 >> 3) & 896));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3Mo11109b;
    }

    @NotNull
    /* renamed from: j */
    InterfaceC53426d3<Color> mo11117j(boolean z14, InterfaceC3048a interfaceC3048a, int i14);
}
