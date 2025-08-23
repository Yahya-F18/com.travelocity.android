package bd3;

import android.content.res.Resources;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;

/* compiled from: ScrimColors.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0019\u001a\u00020\u00078AX\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, m122960d2 = {"Lbd3/e;", "", "<init>", "()V", "", "colorsId", "", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;I)Ljava/util/List;", "e", "(Landroidx/compose/runtime/a;I)J", "overlayBackground", "b", "(Landroidx/compose/runtime/a;I)Ljava/util/List;", "bottomColors", PhoneLaunchActivity.TAG, "rightPrimaryColors", "g", "rightSecondaryColors", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "leftPrimaryColors", "d", "leftSecondaryColors", "h", OTUXParamsKeys.OT_UX_TEXT_COLOR, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bd3.e */
/* loaded from: classes7.dex */
public final class C6424e {

    /* renamed from: a */
    @NotNull
    public static final C6424e f33434a = new C6424e();

    @NotNull
    /* renamed from: a */
    public final List<Color> m27906a(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1511291051);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1511291051, i15, -1, "com.expediagroup.egds.components.core.model.scrim.ScrimColors.colorArrayToList (ScrimColors.kt:69)");
        }
        int[] iArrM223051b = C71327f.m223051b(i14, interfaceC3048a, i15 & 14);
        ArrayList arrayList = new ArrayList(iArrM223051b.length);
        for (int i16 : iArrM223051b) {
            arrayList.add(Color.m13116j(ColorKt.Color(i16)));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public final List<Color> m27907b(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1020039004);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1020039004, i14, -1, "com.expediagroup.egds.components.core.model.scrim.ScrimColors.<get-bottomColors> (ScrimColors.kt:21)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        List<Color> listM123530q = eGDSColorTheme != null ? C41063f.m123530q(Color.m13116j(eGDSColorTheme.getScrimOpacityNone()), Color.m13116j(eGDSColorTheme.getScrimOpacityXxLow()), Color.m13116j(eGDSColorTheme.getScrimOpacityLow()), Color.m13116j(eGDSColorTheme.getScrimOpacityHigh())) : null;
        if (listM123530q == null) {
            listM123530q = m27906a(C18376R.array.scrim__bottom__gradient_colors, interfaceC3048a, (i14 << 3) & 112);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123530q;
    }

    @JvmName
    @NotNull
    /* renamed from: c */
    public final List<Color> m27908c(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(12292292);
        if (C3049b.m12463J()) {
            C3049b.m12472S(12292292, i14, -1, "com.expediagroup.egds.components.core.model.scrim.ScrimColors.<get-leftPrimaryColors> (ScrimColors.kt:50)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        List<Color> listM123530q = eGDSColorTheme != null ? C41063f.m123530q(Color.m13116j(eGDSColorTheme.getSurfaceOpacityNone()), Color.m13116j(eGDSColorTheme.getSurface())) : null;
        if (listM123530q == null) {
            listM123530q = m27906a(C18376R.array.scrim__left__primary__gradient_colors, interfaceC3048a, (i14 << 3) & 112);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123530q;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public final List<Color> m27909d(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1953364988);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1953364988, i14, -1, "com.expediagroup.egds.components.core.model.scrim.ScrimColors.<get-leftSecondaryColors> (ScrimColors.kt:58)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        List<Color> listM123530q = eGDSColorTheme != null ? C41063f.m123530q(Color.m13116j(eGDSColorTheme.getSurfaceContainerVariantOpacityNone()), Color.m13116j(eGDSColorTheme.getSurfaceContainerVariant())) : null;
        if (listM123530q == null) {
            listM123530q = m27906a(C18376R.array.scrim__left__secondary__gradient_colors, interfaceC3048a, (i14 << 3) & 112);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123530q;
    }

    @JvmName
    /* renamed from: e */
    public final long m27910e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1544035839);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1544035839, i14, -1, "com.expediagroup.egds.components.core.model.scrim.ScrimColors.<get-overlayBackground> (ScrimColors.kt:14)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getScrimOpacityHigh()) : null;
        long jM46966In = colorM13116j == null ? C18516a.f60310a.m46966In(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46966In;
    }

    @JvmName
    @NotNull
    /* renamed from: f */
    public final List<Color> m27911f(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(901071570);
        if (C3049b.m12463J()) {
            C3049b.m12472S(901071570, i14, -1, "com.expediagroup.egds.components.core.model.scrim.ScrimColors.<get-rightPrimaryColors> (ScrimColors.kt:34)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        List<Color> listM123530q = eGDSColorTheme != null ? C41063f.m123530q(Color.m13116j(eGDSColorTheme.getSurfaceOpacityNone()), Color.m13116j(eGDSColorTheme.getSurface())) : null;
        if (listM123530q == null) {
            listM123530q = m27906a(C18376R.array.scrim__right__primary__gradient_colors, interfaceC3048a, (i14 << 3) & 112);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123530q;
    }

    @JvmName
    @NotNull
    /* renamed from: g */
    public final List<Color> m27912g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-369452682);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-369452682, i14, -1, "com.expediagroup.egds.components.core.model.scrim.ScrimColors.<get-rightSecondaryColors> (ScrimColors.kt:42)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        List<Color> listM123530q = eGDSColorTheme != null ? C41063f.m123530q(Color.m13116j(eGDSColorTheme.getSurfaceContainerVariantOpacityNone()), Color.m13116j(eGDSColorTheme.getSurfaceContainerVariant())) : null;
        if (listM123530q == null) {
            listM123530q = m27906a(C18376R.array.scrim__right__secondary__gradient_colors, interfaceC3048a, (i14 << 3) & 112);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123530q;
    }

    @JvmName
    /* renamed from: h */
    public final long m27913h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-245558479);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-245558479, i14, -1, "com.expediagroup.egds.components.core.model.scrim.ScrimColors.<get-textColor> (ScrimColors.kt:66)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnOverlay()) : null;
        long jM46940Hn = colorM13116j == null ? C18516a.f60310a.m46940Hn(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46940Hn;
    }
}
