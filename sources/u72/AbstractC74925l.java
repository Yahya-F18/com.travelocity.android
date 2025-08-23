package u72;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.C2654u;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThirdPartySignInButtonType.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0007\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H!¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u000b\u0010\bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H!¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u0006H!¢\u0006\u0004\b\u0010\u0010\n\u0082\u0001\u0002\u0011\u0012¨\u0006\u0013"}, m122960d2 = {"Lu72/l;", "", "<init>", "()V", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "d", "Landroidx/compose/foundation/j;", "b", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", PhoneLaunchActivity.TAG, "e", "Lu72/l$a;", "Lu72/l$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u72.l */
/* loaded from: classes19.dex */
public abstract class AbstractC74925l {

    /* compiled from: ThirdPartySignInButtonType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0011¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011¢\u0006\u0004\b\u000b\u0010\bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0011¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0011¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0011¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, m122960d2 = {"Lu72/l$a;", "Lu72/l;", "<init>", "()V", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "d", "Landroidx/compose/foundation/j;", "b", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", PhoneLaunchActivity.TAG, "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: u72.l$a */
    public static final class a extends AbstractC74925l {

        /* renamed from: a */
        @NotNull
        public static final a f302936a = new a();

        public a() {
            super(null);
        }

        @Override // u72.AbstractC74925l
        /* renamed from: a */
        public long mo235285a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47049M2;
            interfaceC3048a.mo12271u(-853685664);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-853685664, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.PRIMARY.backgroundColor (ThirdPartySignInButtonType.kt:39)");
            }
            if (z14) {
                interfaceC3048a.mo12271u(217489645);
                jM47049M2 = C18516a.f60310a.m46971J2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(217564076);
                jM47049M2 = C18516a.f60310a.m47049M2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47049M2;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: b */
        public BorderStroke mo235286b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1049194738);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1049194738, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.PRIMARY.border (ThirdPartySignInButtonType.kt:58)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: c */
        public long mo235287c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2143491643);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2143491643, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.PRIMARY.iconColor (ThirdPartySignInButtonType.kt:46)");
            }
            long jM47433am = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47433am;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: d */
        public long mo235288d(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47101O2;
            interfaceC3048a.mo12271u(-541549514);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-541549514, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.PRIMARY.labelColor (ThirdPartySignInButtonType.kt:51)");
            }
            if (z14) {
                interfaceC3048a.mo12271u(-1725351377);
                jM47101O2 = C18516a.f60310a.m47023L2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1725282898);
                jM47101O2 = C18516a.f60310a.m47101O2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47101O2;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: e */
        public long mo235289e(InterfaceC3048a interfaceC3048a, int i14) {
            long onPrimaryContainer;
            interfaceC3048a.mo12271u(90156183);
            if (C3049b.m12463J()) {
                C3049b.m12472S(90156183, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.PRIMARY.loadingSpinnerBackgroundColor (ThirdPartySignInButtonType.kt:75)");
            }
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-2050908869);
                onPrimaryContainer = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getPrimaryContainer();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-2050819527);
                onPrimaryContainer = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getOnPrimaryContainer();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return onPrimaryContainer;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: f */
        public long mo235290f(InterfaceC3048a interfaceC3048a, int i14) {
            long inverseOnSurface;
            interfaceC3048a.mo12271u(1760270601);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1760270601, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.PRIMARY.loadingSpinnerColor (ThirdPartySignInButtonType.kt:65)");
            }
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-1632788433);
                inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseSurface();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1632701075);
                inverseOnSurface = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getInverseOnSurface();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return inverseOnSurface;
        }
    }

    /* compiled from: ThirdPartySignInButtonType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0011¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011¢\u0006\u0004\b\u000b\u0010\bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0011¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0011¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0011¢\u0006\u0004\b\u0010\u0010\n¨\u0006\u0011"}, m122960d2 = {"Lu72/l$b;", "Lu72/l;", "<init>", "()V", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", "d", "Landroidx/compose/foundation/j;", "b", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", PhoneLaunchActivity.TAG, "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: u72.l$b */
    public static final class b extends AbstractC74925l {

        /* renamed from: a */
        @NotNull
        public static final b f302937a = new b();

        public b() {
            super(null);
        }

        @Override // u72.AbstractC74925l
        /* renamed from: a */
        public long mo235285a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47387Z2;
            interfaceC3048a.mo12271u(589593874);
            if (C3049b.m12463J()) {
                C3049b.m12472S(589593874, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.SECONDARY.backgroundColor (ThirdPartySignInButtonType.kt:88)");
            }
            if (z14) {
                interfaceC3048a.mo12271u(1006632537);
                jM47387Z2 = C18516a.f60310a.m47283V2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1006708952);
                jM47387Z2 = C18516a.f60310a.m47387Z2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47387Z2;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: b */
        public BorderStroke mo235286b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47414a3;
            interfaceC3048a.mo12271u(-398407900);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-398407900, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.SECONDARY.border (ThirdPartySignInButtonType.kt:107)");
            }
            if (z14) {
                interfaceC3048a.mo12271u(-1561148776);
                jM47414a3 = C18516a.f60310a.m47309W2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1561068393);
                jM47414a3 = C18516a.f60310a.m47414a3(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            BorderStroke borderStrokeM7183a = C1962k.m7183a(C18518c.f60317a.m48344e0(interfaceC3048a, C18518c.f60318b), jM47414a3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return borderStrokeM7183a;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: c */
        public long mo235287c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1963370697);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1963370697, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.SECONDARY.iconColor (ThirdPartySignInButtonType.kt:95)");
            }
            long jM47433am = C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47433am;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: d */
        public long mo235288d(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47468c3;
            interfaceC3048a.mo12271u(-95276696);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-95276696, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.SECONDARY.labelColor (ThirdPartySignInButtonType.kt:100)");
            }
            if (z14) {
                interfaceC3048a.mo12271u(-1025250241);
                jM47468c3 = C18516a.f60310a.m47361Y2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1025179778);
                jM47468c3 = C18516a.f60310a.m47468c3(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return jM47468c3;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: e */
        public long mo235289e(InterfaceC3048a interfaceC3048a, int i14) {
            long secondaryContainer;
            interfaceC3048a.mo12271u(1383509385);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1383509385, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.SECONDARY.loadingSpinnerBackgroundColor (ThirdPartySignInButtonType.kt:129)");
            }
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-1870106816);
                secondaryContainer = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSecondaryContainerVariant();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1870008825);
                secondaryContainer = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSecondaryContainer();
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return secondaryContainer;
        }

        @Override // u72.AbstractC74925l
        /* renamed from: f */
        public long mo235290f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(45696379);
            if (C3049b.m12463J()) {
                C3049b.m12472S(45696379, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButtonType.SECONDARY.loadingSpinnerColor (ThirdPartySignInButtonType.kt:124)");
            }
            long secondary = ((EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d())).getSecondary();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return secondary;
        }
    }

    public /* synthetic */ AbstractC74925l(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract long mo235285a(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: b */
    public abstract BorderStroke mo235286b(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: c */
    public abstract long mo235287c(InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: d */
    public abstract long mo235288d(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: e */
    public abstract long mo235289e(InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: f */
    public abstract long mo235290f(InterfaceC3048a interfaceC3048a, int i14);

    public AbstractC74925l() {
    }
}
