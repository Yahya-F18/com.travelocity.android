package le3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p724x1.TextStyle;

/* compiled from: EGDSMapPinType.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0010\u0017*(+\u0005\u001f,$\u0012\u000e&-.\"\t\u001aB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0014\u0010\u0019\u001a\u00020\u00168QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00168QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0014\u0010!\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0014\u0010%\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b$\u0010 R\u0014\u0010'\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0014\u0010)\u001a\u00020\u001e8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b(\u0010 \u0082\u0001\u0005/0123¨\u00064"}, m122960d2 = {"Lle3/c;", "", "<init>", "()V", "Lx1/v0;", "k", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "labelFont", "Landroidx/compose/ui/graphics/Color;", "l", "(Landroidx/compose/runtime/a;I)J", "labelTextColor", "r", "selectedLabelTextColor", PhoneLaunchActivity.TAG, "backgroundColor", "q", "selectedBackgroundColor", "m", "mapPinBorderColor", "s", "selectedMapPinBorderColor", "Ll2/h;", "p", "(Landroidx/compose/runtime/a;I)F", "pinSizing", "n", "mapPinBorderWidth", "t", "selectedMapPinBorderWidth", "", "j", "()Z", "hasTail", "o", "needsSavedIconPadding", "g", "canBeSaved", "h", "hasLabel", "i", "hasSubLabel", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "b", "Lle3/c$c;", "Lle3/c$i;", "Lle3/c$l;", "Lle3/c$m;", "Lle3/c$n;", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: le3.c */
/* loaded from: classes8.dex */
public abstract class AbstractC43729c {

    /* renamed from: a */
    public static final int f175095a = 0;

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068gX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, m122960d2 = {"Lle3/c$a;", "", "", "getIcon", "()I", IconElement.JSON_PROPERTY_ICON, "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", OTUXParamsKeys.OT_UX_ICON_COLOR, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "selectedIconColor", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le3.c$a */
    public interface a {
        @JvmName
        /* renamed from: a */
        long mo137295a(InterfaceC3048a interfaceC3048a, int i14);

        @JvmName
        /* renamed from: c */
        long mo137296c(InterfaceC3048a interfaceC3048a, int i14);

        int getIcon();
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00118PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lle3/c$b;", "Lle3/c$c;", "Lle3/c$a;", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(I)V", "b", "I", "getIcon", "()I", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", OTUXParamsKeys.OT_UX_ICON_COLOR, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "selectedIconColor", "", "h", "()Z", "hasLabel", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$b */
    public static final class b extends c implements a {

        /* renamed from: b, reason: from kotlin metadata */
        public final int icon;

        public b(int i14) {
            this.icon = i14;
        }

        @Override // le3.AbstractC43729c.a
        @JvmName
        /* renamed from: a */
        public long mo137295a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(676117006);
            if (C3049b.m12463J()) {
                C3049b.m12472S(676117006, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlaceIcon.<get-selectedIconColor> (EGDSMapPinType.kt:138)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @Override // le3.AbstractC43729c.a
        @JvmName
        /* renamed from: c */
        public long mo137296c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2094573992);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2094573992, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlaceIcon.<get-iconColor> (EGDSMapPinType.kt:137)");
            }
            long jM47168Qh = C18516a.f60310a.m47168Qh(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47168Qh;
        }

        @Override // le3.AbstractC43729c.a
        public int getIcon() {
            return this.icon;
        }

        @Override // le3.AbstractC43729c
        /* renamed from: h */
        public boolean mo137282h() {
            return true;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0015\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\nR\u0014\u0010\u0017\u001a\u00020\u00048QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006¨\u0006\u001a"}, m122960d2 = {"Lle3/c$c;", "Lle3/c;", "<init>", "()V", "Ll2/h;", "p", "(Landroidx/compose/runtime/a;I)F", "pinSizing", "Landroidx/compose/ui/graphics/Color;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "q", "selectedBackgroundColor", "m", "mapPinBorderColor", "s", "selectedMapPinBorderColor", "l", "labelTextColor", "r", "selectedLabelTextColor", "n", "mapPinBorderWidth", "t", "selectedMapPinBorderWidth", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$c */
    public static abstract class c extends AbstractC43729c {
        public c() {
            super(null);
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: f */
        public long mo137280f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(2085900282);
            if (C3049b.m12463J()) {
                C3049b.m12472S(2085900282, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-backgroundColor> (EGDSMapPinType.kt:61)");
            }
            long jM47116Oh = C18516a.f60310a.m47116Oh(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47116Oh;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: l */
        public long mo137286l(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1509710724);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1509710724, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-labelTextColor> (EGDSMapPinType.kt:65)");
            }
            long jM47194Rh = C18516a.f60310a.m47194Rh(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47194Rh;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: m */
        public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-407585076);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-407585076, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-mapPinBorderColor> (EGDSMapPinType.kt:63)");
            }
            long jM47142Ph = C18516a.f60310a.m47142Ph(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47142Ph;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: n */
        public float mo137288n(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(542706173);
            if (C3049b.m12463J()) {
                C3049b.m12472S(542706173, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-mapPinBorderWidth> (EGDSMapPinType.kt:67)");
            }
            float fM48229P2 = C18518c.f60317a.m48229P2(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48229P2;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: p */
        public float mo137290p(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1102807997);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1102807997, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-pinSizing> (EGDSMapPinType.kt:60)");
            }
            float fM48245R2 = C18518c.f60317a.m48245R2(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48245R2;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: q */
        public long mo137291q(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-784690364);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-784690364, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-selectedBackgroundColor> (EGDSMapPinType.kt:62)");
            }
            long inverseSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseSurface;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: r */
        public long mo137292r(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1055146468);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1055146468, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-selectedLabelTextColor> (EGDSMapPinType.kt:66)");
            }
            long jM47324Wh = C18516a.f60310a.m47324Wh(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47324Wh;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: s */
        public long mo137293s(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1457596074);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1457596074, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-selectedMapPinBorderColor> (EGDSMapPinType.kt:64)");
            }
            long inverseSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseSurface;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: t */
        public float mo137294t(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1148083293);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1148083293, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlacePin.<get-selectedMapPinBorderWidth> (EGDSMapPinType.kt:68)");
            }
            float fM48237Q2 = C18518c.f60317a.m48237Q2(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48237Q2;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b¨\u0006\u000f"}, m122960d2 = {"Lle3/c$d;", "Lle3/c$c;", "Lle3/c$p;", "<init>", "()V", "Lx1/v0;", "e", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "pinTextFont", "Landroidx/compose/ui/graphics/Color;", "d", "(Landroidx/compose/runtime/a;I)J", "pinTextColor", "b", "selectedPinTextColor", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$d */
    public static final class d extends c implements p {

        /* renamed from: b */
        @NotNull
        public static final d f175097b = new d();

        @Override // le3.AbstractC43729c.p
        @JvmName
        /* renamed from: b */
        public long mo137297b(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(199679756);
            if (C3049b.m12463J()) {
                C3049b.m12472S(199679756, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlaceText.<get-selectedPinTextColor> (EGDSMapPinType.kt:132)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @Override // le3.AbstractC43729c.p
        @JvmName
        /* renamed from: d */
        public long mo137298d(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(270776556);
            if (C3049b.m12463J()) {
                C3049b.m12472S(270776556, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlaceText.<get-pinTextColor> (EGDSMapPinType.kt:131)");
            }
            long jM47220Sh = C18516a.f60310a.m47220Sh(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47220Sh;
        }

        @Override // le3.AbstractC43729c.p
        @JvmName
        @NotNull
        /* renamed from: e */
        public TextStyle mo137299e(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-656606763);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-656606763, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.PlaceText.<get-pinTextFont> (EGDSMapPinType.kt:130)");
            }
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228503j0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return textStyleM32277c;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0010X\u0090D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0010X\u0090D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, m122960d2 = {"Lle3/c$e;", "Lle3/c$k;", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "j", "()Z", "hasTail", "d", "g", "canBeSaved", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le3.c$e */
    public static final class e extends k {

        /* renamed from: b */
        @NotNull
        public static final e f175098b = new e();

        /* renamed from: c, reason: from kotlin metadata */
        public static final boolean hasTail = false;

        /* renamed from: d, reason: from kotlin metadata */
        public static final boolean canBeSaved = false;

        @Override // le3.AbstractC43729c
        /* renamed from: g */
        public boolean mo137281g() {
            return canBeSaved;
        }

        @Override // le3.AbstractC43729c
        /* renamed from: j */
        public boolean getHasTail() {
            return hasTail;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00148PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00148PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, m122960d2 = {"Lle3/c$f;", "Lle3/c$g;", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(I)V", "Ll2/h;", "p", "(Landroidx/compose/runtime/a;I)F", "pinSizing", "Lx1/v0;", "k", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "labelFont", "Landroidx/compose/ui/graphics/Color;", "m", "(Landroidx/compose/runtime/a;I)J", "mapPinBorderColor", "l", "labelTextColor", "", "o", "()Z", "needsSavedIconPadding", "h", "hasLabel", "i", "hasSubLabel", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$f */
    public static class f extends g {
        public f(int i14) {
            super(i14);
        }

        @Override // le3.AbstractC43729c.g, le3.AbstractC43729c
        /* renamed from: h */
        public boolean mo137282h() {
            return true;
        }

        @Override // le3.AbstractC43729c
        /* renamed from: i */
        public boolean mo137283i() {
            return true;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        @NotNull
        /* renamed from: k */
        public TextStyle mo137285k(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1701916623);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1701916623, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductFocal.<get-labelFont> (EGDSMapPinType.kt:117)");
            }
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228505k0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return textStyleM32277c;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: l */
        public long mo137286l(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1234426540);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1234426540, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductFocal.<get-labelTextColor> (EGDSMapPinType.kt:119)");
            }
            long jM47510di = C18516a.f60310a.m47510di(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47510di;
        }

        @Override // le3.AbstractC43729c.g, le3.AbstractC43729c
        @JvmName
        /* renamed from: m */
        public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(711432100);
            if (C3049b.m12463J()) {
                C3049b.m12472S(711432100, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductFocal.<get-mapPinBorderColor> (EGDSMapPinType.kt:118)");
            }
            long onSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return onSurface;
        }

        @Override // le3.AbstractC43729c
        /* renamed from: o */
        public boolean mo137289o() {
            return true;
        }

        @Override // le3.AbstractC43729c.g, le3.AbstractC43729c.i, le3.AbstractC43729c
        @JvmName
        /* renamed from: p */
        public float mo137290p(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-391087083);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-391087083, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductFocal.<get-pinSizing> (EGDSMapPinType.kt:115)");
            }
            float fM48261T2 = C18518c.f60317a.m48261T2(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48261T2;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00178PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lle3/c$g;", "Lle3/c$i;", "Lle3/c$a;", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(I)V", "b", "I", "getIcon", "()I", "Ll2/h;", "p", "(Landroidx/compose/runtime/a;I)F", "pinSizing", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", OTUXParamsKeys.OT_UX_ICON_COLOR, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "selectedIconColor", "m", "mapPinBorderColor", "", "h", "()Z", "hasLabel", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$g */
    public static class g extends i implements a {

        /* renamed from: b, reason: from kotlin metadata */
        public final int icon;

        public g(int i14) {
            this.icon = i14;
        }

        @Override // le3.AbstractC43729c.a
        @JvmName
        /* renamed from: a */
        public long mo137295a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1948310810);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1948310810, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductIcon.<get-selectedIconColor> (EGDSMapPinType.kt:95)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @Override // le3.AbstractC43729c.a
        @JvmName
        /* renamed from: c */
        public long mo137296c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1702636368);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1702636368, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductIcon.<get-iconColor> (EGDSMapPinType.kt:94)");
            }
            long onSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return onSurface;
        }

        @Override // le3.AbstractC43729c.a
        public int getIcon() {
            return this.icon;
        }

        @Override // le3.AbstractC43729c
        /* renamed from: h */
        public boolean mo137282h() {
            return true;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: m */
        public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1550701304);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1550701304, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductIcon.<get-mapPinBorderColor> (EGDSMapPinType.kt:96)");
            }
            long outline = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOutline();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return outline;
        }

        @Override // le3.AbstractC43729c.i, le3.AbstractC43729c
        @JvmName
        /* renamed from: p */
        public float mo137290p(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(491943543);
            if (C3049b.m12463J()) {
                C3049b.m12472S(491943543, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductIcon.<get-pinSizing> (EGDSMapPinType.kt:92)");
            }
            float fM48277V2 = C18518c.f60317a.m48277V2(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48277V2;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\f8\u0010X\u0090D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lle3/c$h;", "Lle3/c$f;", "", IconElement.JSON_PROPERTY_ICON, "Ll2/h;", "ringRadius", "<init>", "(IFLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "u", "()F", "", "d", "Z", "j", "()Z", "hasTail", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le3.c$h */
    public static final class h extends f {

        /* renamed from: c, reason: from kotlin metadata */
        public final float ringRadius;

        /* renamed from: d, reason: from kotlin metadata */
        public final boolean hasTail;

        public /* synthetic */ h(int i14, float f14, DefaultConstructorMarker defaultConstructorMarker) {
            this(i14, f14);
        }

        @Override // le3.AbstractC43729c
        /* renamed from: j, reason: from getter */
        public boolean getHasTail() {
            return this.hasTail;
        }

        /* renamed from: u, reason: from getter */
        public final float getRingRadius() {
            return this.ringRadius;
        }

        public h(int i14, float f14) {
            super(i14);
            this.ringRadius = f14;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u0011\u001a\u00020\u00048QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0014"}, m122960d2 = {"Lle3/c$i;", "Lle3/c;", "<init>", "()V", "Ll2/h;", "p", "(Landroidx/compose/runtime/a;I)F", "pinSizing", "Landroidx/compose/ui/graphics/Color;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "q", "selectedBackgroundColor", "s", "selectedMapPinBorderColor", "n", "mapPinBorderWidth", "t", "selectedMapPinBorderWidth", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$i */
    public static abstract class i extends AbstractC43729c {
        public i() {
            super(null);
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: f */
        public long mo137280f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2043934430);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2043934430, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductPin.<get-backgroundColor> (EGDSMapPinType.kt:51)");
            }
            long surface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return surface;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: n */
        public float mo137288n(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1005211237);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1005211237, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductPin.<get-mapPinBorderWidth> (EGDSMapPinType.kt:55)");
            }
            float fM48253S2 = C18518c.f60317a.m48253S2(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48253S2;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: p */
        public float mo137290p(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1902815195);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1902815195, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductPin.<get-pinSizing> (EGDSMapPinType.kt:50)");
            }
            float fM48285W2 = C18518c.f60317a.m48285W2(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48285W2;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: q */
        public long mo137291q(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(982426092);
            if (C3049b.m12463J()) {
                C3049b.m12472S(982426092, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductPin.<get-selectedBackgroundColor> (EGDSMapPinType.kt:52)");
            }
            long inverseSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseSurface;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: s */
        public long mo137293s(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1434866818);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1434866818, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductPin.<get-selectedMapPinBorderColor> (EGDSMapPinType.kt:54)");
            }
            long inverseSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseSurface;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: t */
        public float mo137294t(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1342928699);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1342928699, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductPin.<get-selectedMapPinBorderWidth> (EGDSMapPinType.kt:56)");
            }
            float fM48269U2 = C18518c.f60317a.m48269U2(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48269U2;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lle3/c$j;", "Lle3/c$k;", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/Integer;)V", "b", "Ljava/lang/Integer;", "u", "()Ljava/lang/Integer;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", OTUXParamsKeys.OT_UX_ICON_COLOR, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "selectedIconColor", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$j */
    public static final class j extends k {

        /* renamed from: b, reason: from kotlin metadata */
        public final Integer icon;

        /* JADX WARN: Multi-variable type inference failed */
        public j() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @JvmName
        /* renamed from: a */
        public final long m137301a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1991531954);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1991531954, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductText.<get-selectedIconColor> (EGDSMapPinType.kt:83)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @JvmName
        /* renamed from: c */
        public final long m137302c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2057760900);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2057760900, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductText.<get-iconColor> (EGDSMapPinType.kt:82)");
            }
            long onPrimary = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOnPrimary();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return onPrimary;
        }

        /* renamed from: u, reason: from getter */
        public final Integer getIcon() {
            return this.icon;
        }

        public j(Integer num) {
            this.icon = num;
        }

        public /* synthetic */ j(Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : num);
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\t8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lle3/c$k;", "Lle3/c$i;", "Lle3/c$p;", "<init>", "()V", "Lx1/v0;", "e", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "pinTextFont", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", "selectedPinTextColor", "d", "pinTextColor", PhoneLaunchActivity.TAG, "backgroundColor", "m", "mapPinBorderColor", "s", "selectedMapPinBorderColor", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$k */
    public static abstract class k extends i implements p {
        @Override // le3.AbstractC43729c.p
        @JvmName
        /* renamed from: b */
        public long mo137297b(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1677806419);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1677806419, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextBase.<get-selectedPinTextColor> (EGDSMapPinType.kt:74)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @Override // le3.AbstractC43729c.p
        @JvmName
        /* renamed from: d */
        public long mo137298d(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1125434061);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1125434061, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextBase.<get-pinTextColor> (EGDSMapPinType.kt:75)");
            }
            long onPrimary = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOnPrimary();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return onPrimary;
        }

        @Override // le3.AbstractC43729c.p
        @JvmName
        @NotNull
        /* renamed from: e */
        public TextStyle mo137299e(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(188771164);
            if (C3049b.m12463J()) {
                C3049b.m12472S(188771164, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextBase.<get-pinTextFont> (EGDSMapPinType.kt:73)");
            }
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228509m0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return textStyleM32277c;
        }

        @Override // le3.AbstractC43729c.i, le3.AbstractC43729c
        @JvmName
        /* renamed from: f */
        public long mo137280f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-612706603);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-612706603, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextBase.<get-backgroundColor> (EGDSMapPinType.kt:76)");
            }
            long primary = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getPrimary();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return primary;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: m */
        public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-602310717);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-602310717, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextBase.<get-mapPinBorderColor> (EGDSMapPinType.kt:77)");
            }
            long onPrimary = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOnPrimary();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return onPrimary;
        }

        @Override // le3.AbstractC43729c.i, le3.AbstractC43729c
        @JvmName
        /* renamed from: s */
        public long mo137293s(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1835027961);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1835027961, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextBase.<get-selectedMapPinBorderColor> (EGDSMapPinType.kt:78)");
            }
            long inverseSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseSurface;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00158QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lle3/c$l;", "Lle3/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/Color;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "m", "mapPinBorderColor", "Ll2/h;", "n", "(Landroidx/compose/runtime/a;I)F", "mapPinBorderWidth", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$l */
    public static final /* data */ class l extends AbstractC43729c {

        /* renamed from: b */
        @NotNull
        public static final l f175105b = new l();

        public l() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof l);
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: f */
        public long mo137280f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(684542863);
            if (C3049b.m12463J()) {
                C3049b.m12472S(684542863, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextMini.<get-backgroundColor> (EGDSMapPinType.kt:151)");
            }
            long primary = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getPrimary();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return primary;
        }

        public int hashCode() {
            return -996539213;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: m */
        public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(694938749);
            if (C3049b.m12463J()) {
                C3049b.m12472S(694938749, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextMini.<get-mapPinBorderColor> (EGDSMapPinType.kt:152)");
            }
            long onPrimary = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOnPrimary();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return onPrimary;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: n */
        public float mo137288n(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1970874324);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1970874324, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductTextMini.<get-mapPinBorderWidth> (EGDSMapPinType.kt:153)");
            }
            float fM48396k4 = C18518c.f60317a.m48396k4(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48396k4;
        }

        @NotNull
        public String toString() {
            return "ProductTextMini";
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001e\u001a\u00020\u000b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\rR\u0014\u0010 \u001a\u00020\u000b8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\r¨\u0006!"}, m122960d2 = {"Lle3/c$m;", "Lle3/c;", "Lle3/c$a;", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(I)V", "b", "I", "getIcon", "()I", "Ll2/h;", "p", "(Landroidx/compose/runtime/a;I)F", "pinSizing", "Landroidx/compose/ui/graphics/Color;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "q", "selectedBackgroundColor", "m", "mapPinBorderColor", "s", "selectedMapPinBorderColor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, OTUXParamsKeys.OT_UX_ICON_COLOR, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "selectedIconColor", "n", "mapPinBorderWidth", "t", "selectedMapPinBorderWidth", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$m */
    public static final class m extends AbstractC43729c implements a {

        /* renamed from: b, reason: from kotlin metadata */
        public final int icon;

        public m(int i14) {
            super(null);
            this.icon = i14;
        }

        @Override // le3.AbstractC43729c.a
        @JvmName
        /* renamed from: a */
        public long mo137295a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1422261051);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1422261051, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-selectedIconColor> (EGDSMapPinType.kt:108)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @Override // le3.AbstractC43729c.a
        @JvmName
        /* renamed from: c */
        public long mo137296c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-313159119);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-313159119, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-iconColor> (EGDSMapPinType.kt:107)");
            }
            long onSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return onSurface;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: f */
        public long mo137280f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(965875335);
            if (C3049b.m12463J()) {
                C3049b.m12472S(965875335, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-backgroundColor> (EGDSMapPinType.kt:102)");
            }
            long surface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return surface;
        }

        @Override // le3.AbstractC43729c.a
        public int getIcon() {
            return this.icon;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: m */
        public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1432069849);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1432069849, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-mapPinBorderColor> (EGDSMapPinType.kt:104)");
            }
            long outline = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOutline();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return outline;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: n */
        public float mo137288n(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1859884854);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1859884854, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-mapPinBorderWidth> (EGDSMapPinType.kt:109)");
            }
            float fM48315a3 = C18518c.f60317a.m48315a3(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48315a3;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: p */
        public float mo137290p(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1542868342);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1542868342, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-pinSizing> (EGDSMapPinType.kt:101)");
            }
            float fM48331c3 = C18518c.f60317a.m48331c3(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48331c3;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: q */
        public long mo137291q(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(198985041);
            if (C3049b.m12463J()) {
                C3049b.m12472S(198985041, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-selectedBackgroundColor> (EGDSMapPinType.kt:103)");
            }
            long inverseSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseSurface;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: s */
        public long mo137293s(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1471519971);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1471519971, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-selectedMapPinBorderColor> (EGDSMapPinType.kt:105)");
            }
            long inverseSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseSurface;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: t */
        public float mo137294t(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1979597610);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1979597610, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailable.<get-selectedMapPinBorderWidth> (EGDSMapPinType.kt:111)");
            }
            float fM48323b3 = C18518c.f60317a.m48323b3(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48323b3;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00158QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lle3/c$n;", "Lle3/c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/Color;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", "m", "mapPinBorderColor", "Ll2/h;", "n", "(Landroidx/compose/runtime/a;I)F", "mapPinBorderWidth", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$n */
    public static final /* data */ class n extends AbstractC43729c {

        /* renamed from: b */
        @NotNull
        public static final n f175107b = new n();

        public n() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof n);
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: f */
        public long mo137280f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-848688720);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-848688720, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailableMini.<get-backgroundColor> (EGDSMapPinType.kt:157)");
            }
            long surface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return surface;
        }

        public int hashCode() {
            return 100578392;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: m */
        public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-831577854);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-831577854, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailableMini.<get-mapPinBorderColor> (EGDSMapPinType.kt:158)");
            }
            long outline = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOutline();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return outline;
        }

        @Override // le3.AbstractC43729c
        @JvmName
        /* renamed from: n */
        public float mo137288n(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1825340813);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1825340813, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.ProductUnavailableMini.<get-mapPinBorderWidth> (EGDSMapPinType.kt:159)");
            }
            float fM48396k4 = C18518c.f60317a.m48396k4(interfaceC3048a, C18518c.f60318b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM48396k4;
        }

        @NotNull
        public String toString() {
            return "ProductUnavailableMini";
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0014\u0010\u0014\u001a\u00020\n8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006\u0015"}, m122960d2 = {"Lle3/c$o;", "Lle3/c$f;", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getIcon", "()I", "Landroidx/compose/ui/graphics/Color;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)J", "backgroundColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "selectedIconColor", OTUXParamsKeys.OT_UX_ICON_COLOR, "m", "mapPinBorderColor", "s", "selectedMapPinBorderColor", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: le3.c$o */
    public static final class o extends f {

        /* renamed from: d */
        public static final int f175108d = 0;

        /* renamed from: c, reason: from kotlin metadata */
        public final int icon;

        public o(int i14) {
            super(i14);
            this.icon = i14;
        }

        @Override // le3.AbstractC43729c.g, le3.AbstractC43729c.a
        @JvmName
        /* renamed from: a */
        public long mo137295a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1150979674);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1150979674, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.Spotlight.<get-selectedIconColor> (EGDSMapPinType.kt:144)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @Override // le3.AbstractC43729c.g, le3.AbstractC43729c.a
        @JvmName
        /* renamed from: c */
        public long mo137296c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1619711324);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1619711324, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.Spotlight.<get-iconColor> (EGDSMapPinType.kt:145)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @Override // le3.AbstractC43729c.i, le3.AbstractC43729c
        @JvmName
        /* renamed from: f */
        public long mo137280f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(62934414);
            if (C3049b.m12463J()) {
                C3049b.m12472S(62934414, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.Spotlight.<get-backgroundColor> (EGDSMapPinType.kt:143)");
            }
            long jM47536ei = C18516a.f60310a.m47536ei(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47536ei;
        }

        @Override // le3.AbstractC43729c.g, le3.AbstractC43729c.a
        public int getIcon() {
            return this.icon;
        }

        @Override // le3.AbstractC43729c.f, le3.AbstractC43729c.g, le3.AbstractC43729c
        @JvmName
        /* renamed from: m */
        public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(74299644);
            if (C3049b.m12463J()) {
                C3049b.m12472S(74299644, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.Spotlight.<get-mapPinBorderColor> (EGDSMapPinType.kt:146)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }

        @Override // le3.AbstractC43729c.i, le3.AbstractC43729c
        @JvmName
        /* renamed from: s */
        public long mo137293s(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1883697074);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1883697074, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.Spotlight.<get-selectedMapPinBorderColor> (EGDSMapPinType.kt:147)");
            }
            long inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }
    }

    /* compiled from: EGDSMapPinType.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068gX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, m122960d2 = {"Lle3/c$p;", "", "Lx1/v0;", "e", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "pinTextFont", "Landroidx/compose/ui/graphics/Color;", "d", "(Landroidx/compose/runtime/a;I)J", "pinTextColor", "b", "selectedPinTextColor", "maps_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le3.c$p */
    public interface p {
        @JvmName
        /* renamed from: b */
        long mo137297b(InterfaceC3048a interfaceC3048a, int i14);

        @JvmName
        /* renamed from: d */
        long mo137298d(InterfaceC3048a interfaceC3048a, int i14);

        @JvmName
        @NotNull
        /* renamed from: e */
        TextStyle mo137299e(InterfaceC3048a interfaceC3048a, int i14);
    }

    public /* synthetic */ AbstractC43729c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmName
    /* renamed from: f */
    public long mo137280f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(664909982);
        if (C3049b.m12463J()) {
            C3049b.m12472S(664909982, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-backgroundColor> (EGDSMapPinType.kt:23)");
        }
        long jM13138h = Color.INSTANCE.m13138h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13138h;
    }

    /* renamed from: g */
    public boolean mo137281g() {
        return true;
    }

    /* renamed from: h */
    public boolean mo137282h() {
        return false;
    }

    /* renamed from: i */
    public boolean mo137283i() {
        return false;
    }

    /* renamed from: j */
    public boolean getHasTail() {
        return true;
    }

    @JvmName
    @NotNull
    /* renamed from: k */
    public TextStyle mo137285k(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1609177537);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1609177537, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-labelFont> (EGDSMapPinType.kt:20)");
        }
        TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228501i0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM32277c;
    }

    @JvmName
    /* renamed from: l */
    public long mo137286l(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(194523228);
        if (C3049b.m12463J()) {
            C3049b.m12472S(194523228, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-labelTextColor> (EGDSMapPinType.kt:21)");
        }
        long jM47038Lh = C18516a.f60310a.m47038Lh(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47038Lh;
    }

    @JvmName
    /* renamed from: m */
    public long mo137287m(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-700465140);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-700465140, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-mapPinBorderColor> (EGDSMapPinType.kt:25)");
        }
        long jM13138h = Color.INSTANCE.m13138h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13138h;
    }

    @JvmName
    /* renamed from: n */
    public float mo137288n(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-868312837);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-868312837, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-mapPinBorderWidth> (EGDSMapPinType.kt:28)");
        }
        float fM134762p = C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: o */
    public boolean mo137289o() {
        return false;
    }

    @JvmName
    /* renamed from: p */
    public float mo137290p(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(183490363);
        if (C3049b.m12463J()) {
            C3049b.m12472S(183490363, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-pinSizing> (EGDSMapPinType.kt:27)");
        }
        float fM134762p = C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    @JvmName
    /* renamed from: q */
    public long mo137291q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(235571860);
        if (C3049b.m12463J()) {
            C3049b.m12472S(235571860, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-selectedBackgroundColor> (EGDSMapPinType.kt:24)");
        }
        long jM13138h = Color.INSTANCE.m13138h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13138h;
    }

    @JvmName
    /* renamed from: r */
    public long mo137292r(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(583273148);
        if (C3049b.m12463J()) {
            C3049b.m12472S(583273148, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-selectedLabelTextColor> (EGDSMapPinType.kt:22)");
        }
        long jM47038Lh = C18516a.f60310a.m47038Lh(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47038Lh;
    }

    @JvmName
    /* renamed from: s */
    public long mo137293s(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(878256834);
        if (C3049b.m12463J()) {
            C3049b.m12472S(878256834, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-selectedMapPinBorderColor> (EGDSMapPinType.kt:26)");
        }
        long jM13138h = Color.INSTANCE.m13138h();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM13138h;
    }

    @JvmName
    /* renamed from: t */
    public float mo137294t(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1715131035);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1715131035, i14, -1, "com.expediagroup.egds.components.maps.model.mappin.EGDSMapPinType.<get-selectedMapPinBorderWidth> (EGDSMapPinType.kt:29)");
        }
        float fM134762p = C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    public AbstractC43729c() {
    }
}
