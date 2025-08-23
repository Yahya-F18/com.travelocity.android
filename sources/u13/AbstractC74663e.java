package u13;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1962k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sb3.AbstractC68185j;

/* compiled from: ThirdPartySignInButtonType.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0007\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H!ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H!ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H!ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH!¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0011\u0012\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m122960d2 = {"Lu13/e;", "", "<init>", "()V", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Landroidx/compose/foundation/j;", "b", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "Lsb3/j;", "e", "(Landroidx/compose/runtime/a;I)Lsb3/j;", "Lu13/e$a;", "Lu13/e$b;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: u13.e */
/* loaded from: classes3.dex */
public abstract class AbstractC74663e {

    /* compiled from: ThirdPartySignInButtonType.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0011¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0011¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m122960d2 = {"Lu13/e$a;", "Lu13/e;", "<init>", "()V", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Landroidx/compose/foundation/j;", "b", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "Lsb3/j;", "e", "(Landroidx/compose/runtime/a;I)Lsb3/j;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u13.e$a */
    public static final class a extends AbstractC74663e {

        /* renamed from: a */
        @NotNull
        public static final a f301884a = new a();

        public a() {
            super(null);
        }

        @Override // u13.AbstractC74663e
        /* renamed from: a */
        public long mo234842a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47049M2;
            interfaceC3048a.mo12197N(-252872166);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-252872166, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.PRIMARY.backgroundColor (ThirdPartySignInButtonType.kt:31)");
            }
            if (z14) {
                interfaceC3048a.mo12197N(-1260875352);
                jM47049M2 = C18516a.f60310a.m46971J2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1260875277);
                jM47049M2 = C18516a.f60310a.m47049M2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return jM47049M2;
        }

        @Override // u13.AbstractC74663e
        /* renamed from: b */
        public BorderStroke mo234843b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12197N(891647176);
            if (C3049b.m12463J()) {
                C3049b.m12472S(891647176, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.PRIMARY.border (ThirdPartySignInButtonType.kt:52)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return null;
        }

        @Override // u13.AbstractC74663e
        /* renamed from: c */
        public long mo234844c(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47075N2;
            interfaceC3048a.mo12197N(-581544859);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-581544859, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.PRIMARY.iconColor (ThirdPartySignInButtonType.kt:38)");
            }
            if (z14) {
                interfaceC3048a.mo12197N(-1021911841);
                jM47075N2 = C18516a.f60310a.m46997K2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1021911768);
                jM47075N2 = C18516a.f60310a.m47075N2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return jM47075N2;
        }

        @Override // u13.AbstractC74663e
        /* renamed from: d */
        public long mo234845d(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47101O2;
            interfaceC3048a.mo12197N(-452476924);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-452476924, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.PRIMARY.labelColor (ThirdPartySignInButtonType.kt:45)");
            }
            if (z14) {
                interfaceC3048a.mo12197N(1970165701);
                jM47101O2 = C18516a.f60310a.m47023L2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(1970165770);
                jM47101O2 = C18516a.f60310a.m47101O2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return jM47101O2;
        }

        @Override // u13.AbstractC74663e
        @NotNull
        /* renamed from: e */
        public AbstractC68185j mo234846e(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12197N(1086730381);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1086730381, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.PRIMARY.loadingSpinnerType (ThirdPartySignInButtonType.kt:56)");
            }
            AbstractC68185j.f fVar = AbstractC68185j.f.f272783i;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return fVar;
        }
    }

    /* compiled from: ThirdPartySignInButtonType.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0011¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0011¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m122960d2 = {"Lu13/e$b;", "Lu13/e;", "<init>", "()V", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Landroidx/compose/foundation/j;", "b", "(ZLandroidx/compose/runtime/a;I)Landroidx/compose/foundation/j;", "Lsb3/j;", "e", "(Landroidx/compose/runtime/a;I)Lsb3/j;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u13.e$b */
    public static final class b extends AbstractC74663e {

        /* renamed from: a */
        @NotNull
        public static final b f301885a = new b();

        public b() {
            super(null);
        }

        @Override // u13.AbstractC74663e
        /* renamed from: a */
        public long mo234842a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47387Z2;
            interfaceC3048a.mo12197N(-401908568);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-401908568, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.SECONDARY.backgroundColor (ThirdPartySignInButtonType.kt:62)");
            }
            if (z14) {
                interfaceC3048a.mo12197N(-2131002481);
                jM47387Z2 = C18516a.f60310a.m47283V2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-2131002404);
                jM47387Z2 = C18516a.f60310a.m47387Z2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return jM47387Z2;
        }

        @Override // u13.AbstractC74663e
        /* renamed from: b */
        public BorderStroke mo234843b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47414a3;
            interfaceC3048a.mo12197N(-30448682);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-30448682, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.SECONDARY.border (ThirdPartySignInButtonType.kt:83)");
            }
            if (z14) {
                interfaceC3048a.mo12197N(1427885982);
                jM47414a3 = C18516a.f60310a.m47309W2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(1427886063);
                jM47414a3 = C18516a.f60310a.m47414a3(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            }
            BorderStroke borderStrokeM7183a = C1962k.m7183a(C18518c.f60317a.m48344e0(interfaceC3048a, C18518c.f60318b), jM47414a3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return borderStrokeM7183a;
        }

        @Override // u13.AbstractC74663e
        /* renamed from: c */
        public long mo234844c(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47075N2;
            interfaceC3048a.mo12197N(1571213363);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1571213363, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.SECONDARY.iconColor (ThirdPartySignInButtonType.kt:69)");
            }
            if (z14) {
                interfaceC3048a.mo12197N(-2069173942);
                jM47075N2 = C18516a.f60310a.m46997K2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-2069173869);
                jM47075N2 = C18516a.f60310a.m47075N2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return jM47075N2;
        }

        @Override // u13.AbstractC74663e
        /* renamed from: d */
        public long mo234845d(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            long jM47468c3;
            interfaceC3048a.mo12197N(1051447314);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1051447314, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.SECONDARY.labelColor (ThirdPartySignInButtonType.kt:76)");
            }
            if (z14) {
                interfaceC3048a.mo12197N(-430218028);
                jM47468c3 = C18516a.f60310a.m47361Y2(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-430217957);
                jM47468c3 = C18516a.f60310a.m47468c3(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return jM47468c3;
        }

        @Override // u13.AbstractC74663e
        @NotNull
        /* renamed from: e */
        public AbstractC68185j mo234846e(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12197N(-1534049701);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1534049701, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButtonType.SECONDARY.loadingSpinnerType (ThirdPartySignInButtonType.kt:97)");
            }
            AbstractC68185j.e eVar = AbstractC68185j.e.f272781i;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return eVar;
        }
    }

    public /* synthetic */ AbstractC74663e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: a */
    public abstract long mo234842a(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: b */
    public abstract BorderStroke mo234843b(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: c */
    public abstract long mo234844c(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: d */
    public abstract long mo234845d(boolean z14, InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    /* renamed from: e */
    public abstract AbstractC68185j mo234846e(InterfaceC3048a interfaceC3048a, int i14);

    public AbstractC74663e() {
    }
}
