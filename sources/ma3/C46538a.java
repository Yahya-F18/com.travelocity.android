package ma3;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;

/* compiled from: CarouselA11yUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroid/content/Context;", "context", "", "currentIndex", "itemCount", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;II)Ljava/lang/String;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "b", "(IILandroidx/compose/runtime/a;I)Ljava/lang/String;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ma3.a */
/* loaded from: classes7.dex */
public final class C46538a {
    @NotNull
    /* renamed from: a */
    public static final String m146563a(@NotNull Context context, int i14, int i15) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C37921a.m113651c(context, C18376R.string.accessibility_pagination_dots_associated_pager_position).m113662l("position", String.valueOf(i14 + 1)).m113662l("total", String.valueOf(i15)).m113657b().toString();
    }

    @NotNull
    /* renamed from: b */
    public static final String m146564b(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1577082177);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1577082177, i16, -1, "com.expediagroup.egds.components.core.composables.carousel.carouselStateDescription (CarouselA11yUtils.kt:24)");
        }
        boolean z14 = i15 == i14 - 1;
        boolean z15 = i15 == 0;
        String strM223057b = C71330i.m223057b(C18376R.string.accessibility_pagination_dots_carousel_end_announcement_label, interfaceC3048a, 0);
        String strM223057b2 = C71330i.m223057b(C18376R.string.accessibility_pagination_dots_carousel_start_announcement_label, interfaceC3048a, 0);
        if (z15) {
            strM223057b = strM223057b2;
        } else if (!z14) {
            strM223057b = "";
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }
}
