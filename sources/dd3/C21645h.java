package dd3;

import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ba3.C6280b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.List;
import kotlin.C76914j;
import kotlin.C76956u0;
import kotlin.C76959v0;
import kotlin.C76962w0;
import kotlin.Deprecated;
import kotlin.EnumC76908h1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;

/* compiled from: SkeletonColors.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0001¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Ldd3/h;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", "e", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Ljava/util/List;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/runtime/a;I)J", "", "animatedOpacity", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dd3.h */
/* loaded from: classes7.dex */
public final class C21645h {

    /* renamed from: a */
    @NotNull
    public static final C21645h f74859a = new C21645h();

    /* renamed from: d */
    public static final float m63572d(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    @Deprecated
    @NotNull
    /* renamed from: a */
    public final List<Color> m63573a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1906106295);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1906106295, i14, -1, "com.expediagroup.egds.components.core.model.skeleton.SkeletonColors.shimmerColors (SkeletonColors.kt:42)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        List<Color> listM123530q = eGDSColorTheme != null ? C41063f.m123530q(Color.m13116j(eGDSColorTheme.getSurfaceOpacityNone()), Color.m13116j(eGDSColorTheme.getSurfaceOpacityMid()), Color.m13116j(eGDSColorTheme.getSurfaceOpacityNone())) : null;
        if (listM123530q == null) {
            listM123530q = C57260b.m178528a(C18376R.array.skeleton__shimmer__gradient_colors, interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123530q;
    }

    @Deprecated
    /* renamed from: b */
    public final long m63574b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1840188241);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1840188241, i14, -1, "com.expediagroup.egds.components.core.model.skeleton.SkeletonColors.skeletonBackgroundColor (SkeletonColors.kt:26)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceContainer()) : null;
        long jM47226Sn = colorM13116j == null ? C18516a.f60310a.m47226Sn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47226Sn;
    }

    /* renamed from: c */
    public final long m63575c(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(1474899518);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1474899518, i15, -1, "com.expediagroup.egds.components.core.model.skeleton.SkeletonColors.skeletonBackgroundColor (SkeletonColors.kt:59)");
        }
        long jM13120n = Color.m13120n(m63576e(interfaceC3048a, (i15 >> 3) & 14), m63572d(C76962w0.m241252a(C76962w0.m241254c("skeletonBackgroundColor", interfaceC3048a, 6, 0), 1.0f, 0.5f, C76914j.m240965e(C76914j.m240973m(1000, i14 * 200, C6280b.f32621a.m27576b(interfaceC3048a, 6)), EnumC76908h1.Reverse, 0L, 4, null), "skeletonBackgroundColorOpacity", interfaceC3048a, C76959v0.f312392f | 25008 | (C76956u0.f312377d << 9), 0)), 0.0f, 0.0f, 0.0f, 14, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13120n;
    }

    /* renamed from: e */
    public final long m63576e(InterfaceC3048a interfaceC3048a, int i14) {
        long jM47016Kl;
        interfaceC3048a.mo12271u(-225404978);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-225404978, i14, -1, "com.expediagroup.egds.components.core.model.skeleton.SkeletonColors.skeletonBaseColor (SkeletonColors.kt:32)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(-358174275);
            jM47016Kl = C18516a.f60310a.m47250Tl(interfaceC3048a, C18516a.f60311b);
        } else {
            interfaceC3048a.mo12271u(-358173379);
            jM47016Kl = C18516a.f60310a.m47016Kl(interfaceC3048a, C18516a.f60311b);
        }
        interfaceC3048a.mo12262r();
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (eGDSColorTheme != null) {
            jM47016Kl = eGDSColorTheme.getSurfaceContainer();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47016Kl;
    }
}
