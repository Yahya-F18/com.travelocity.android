package uc3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p724x1.TextStyle;

/* compiled from: EGDSListSize.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u000e\n\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\u0006J\u0015\u0010\b\u001a\u00020\u0004H\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\u0006R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0003\u0011\u0012\u0013\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"Luc3/i;", "", "<init>", "()V", "Ll2/h;", "e", "(Landroidx/compose/runtime/a;I)F", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "b", "()Z", "useAlternateIconSizing", "Lx1/v0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "Luc3/i$a;", "Luc3/i$b;", "Luc3/i$c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uc3.i */
/* loaded from: classes7.dex */
public abstract class AbstractC75457i {

    /* compiled from: EGDSListSize.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luc3/i$a;", "Luc3/i;", "", "useAlternateIconSizing", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: uc3.i$a, reason: from toString */
    public static final /* data */ class List1 extends AbstractC75457i {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean useAlternateIconSizing;

        public List1() {
            this(false, 1, null);
        }

        @Override // uc3.AbstractC75457i
        /* renamed from: b, reason: from getter */
        public boolean getUseAlternateIconSizing() {
            return this.useAlternateIconSizing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof List1) && this.useAlternateIconSizing == ((List1) other).useAlternateIconSizing;
        }

        public int hashCode() {
            return Boolean.hashCode(this.useAlternateIconSizing);
        }

        @NotNull
        public String toString() {
            return "List1(useAlternateIconSizing=" + this.useAlternateIconSizing + ")";
        }

        public List1(boolean z14) {
            super(null);
            this.useAlternateIconSizing = z14;
        }

        public /* synthetic */ List1(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    /* compiled from: EGDSListSize.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luc3/i$b;", "Luc3/i;", "", "useAlternateIconSizing", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: uc3.i$b, reason: from toString */
    public static final /* data */ class List2 extends AbstractC75457i {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean useAlternateIconSizing;

        public List2() {
            this(false, 1, null);
        }

        @Override // uc3.AbstractC75457i
        /* renamed from: b, reason: from getter */
        public boolean getUseAlternateIconSizing() {
            return this.useAlternateIconSizing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof List2) && this.useAlternateIconSizing == ((List2) other).useAlternateIconSizing;
        }

        public int hashCode() {
            return Boolean.hashCode(this.useAlternateIconSizing);
        }

        @NotNull
        public String toString() {
            return "List2(useAlternateIconSizing=" + this.useAlternateIconSizing + ")";
        }

        public List2(boolean z14) {
            super(null);
            this.useAlternateIconSizing = z14;
        }

        public /* synthetic */ List2(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    /* compiled from: EGDSListSize.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luc3/i$c;", "Luc3/i;", "", "useAlternateIconSizing", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: uc3.i$c, reason: from toString */
    public static final /* data */ class List3 extends AbstractC75457i {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean useAlternateIconSizing;

        public List3() {
            this(false, 1, null);
        }

        @Override // uc3.AbstractC75457i
        /* renamed from: b, reason: from getter */
        public boolean getUseAlternateIconSizing() {
            return this.useAlternateIconSizing;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof List3) && this.useAlternateIconSizing == ((List3) other).useAlternateIconSizing;
        }

        public int hashCode() {
            return Boolean.hashCode(this.useAlternateIconSizing);
        }

        @NotNull
        public String toString() {
            return "List3(useAlternateIconSizing=" + this.useAlternateIconSizing + ")";
        }

        public List3(boolean z14) {
            super(null);
            this.useAlternateIconSizing = z14;
        }

        public /* synthetic */ List3(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? false : z14);
        }
    }

    public /* synthetic */ AbstractC75457i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @JvmName
    @NotNull
    /* renamed from: a */
    public final TextStyle m236621a(InterfaceC3048a interfaceC3048a, int i14) {
        TextStyle textStyleM228499h0;
        interfaceC3048a.mo12271u(1081309698);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1081309698, i14, -1, "com.expediagroup.egds.components.core.model.list.EGDSListSize.<get-textStyle> (EGDSListSize.kt:17)");
        }
        if (this instanceof List1) {
            interfaceC3048a.mo12271u(-727821275);
            textStyleM228499h0 = C72522f.f292892a.m228495f0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else if (this instanceof List2) {
            interfaceC3048a.mo12271u(-727819579);
            textStyleM228499h0 = C72522f.f292892a.m228497g0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        } else {
            if (!(this instanceof List3)) {
                interfaceC3048a.mo12271u(-727841700);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-727817883);
            textStyleM228499h0 = C72522f.f292892a.m228499h0(interfaceC3048a, C72522f.f292893b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM228499h0;
    }

    /* renamed from: b */
    public abstract boolean getUseAlternateIconSizing();

    /* renamed from: c */
    public final float m236623c(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48149F2;
        interfaceC3048a.mo12271u(-1214638634);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1214638634, i14, -1, "com.expediagroup.egds.components.core.model.list.EGDSListSize.iconSizing (EGDSListSize.kt:44)");
        }
        if (this instanceof List1) {
            interfaceC3048a.mo12271u(1291895815);
            if (getUseAlternateIconSizing()) {
                interfaceC3048a.mo12271u(1291897568);
                fM48149F2 = C18518c.f60317a.m48490w2(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1291900031);
                fM48149F2 = C18518c.f60317a.m48498x2(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else if (this instanceof List2) {
            interfaceC3048a.mo12271u(1291902215);
            if (getUseAlternateIconSizing()) {
                interfaceC3048a.mo12271u(1291903968);
                fM48149F2 = C18518c.f60317a.m48109A2(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1291906431);
                fM48149F2 = C18518c.f60317a.m48117B2(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        } else {
            if (!(this instanceof List3)) {
                interfaceC3048a.mo12271u(1291848104);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1291908615);
            if (getUseAlternateIconSizing()) {
                interfaceC3048a.mo12271u(1291910368);
                fM48149F2 = C18518c.f60317a.m48141E2(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1291912831);
                fM48149F2 = C18518c.f60317a.m48149F2(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
        }
        float fM134762p = C42759h.m134762p(fM48149F2 * C57260b.m178530c(interfaceC3048a, 0));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: d */
    public final float m236624d(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48133D2;
        interfaceC3048a.mo12271u(1586293215);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1586293215, i14, -1, "com.expediagroup.egds.components.core.model.list.EGDSListSize.iconSpacing (EGDSListSize.kt:35)");
        }
        if (this instanceof List1) {
            interfaceC3048a.mo12271u(-181445419);
            fM48133D2 = C18518c.f60317a.m48482v2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (this instanceof List2) {
            interfaceC3048a.mo12271u(-181443371);
            fM48133D2 = C18518c.f60317a.m48514z2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (!(this instanceof List3)) {
                interfaceC3048a.mo12271u(-181483559);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(-181441323);
            fM48133D2 = C18518c.f60317a.m48133D2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48133D2;
    }

    /* renamed from: e */
    public final float m236625e(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48157G2;
        interfaceC3048a.mo12271u(624852769);
        if (C3049b.m12463J()) {
            C3049b.m12472S(624852769, i14, -1, "com.expediagroup.egds.components.core.model.list.EGDSListSize.indent (EGDSListSize.kt:26)");
        }
        if (this instanceof List1) {
            interfaceC3048a.mo12271u(1990147772);
            fM48157G2 = C18518c.f60317a.m48506y2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (this instanceof List2) {
            interfaceC3048a.mo12271u(1990149916);
            fM48157G2 = C18518c.f60317a.m48125C2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            if (!(this instanceof List3)) {
                interfaceC3048a.mo12271u(1990119229);
                interfaceC3048a.mo12262r();
                throw new NoWhenBranchMatchedException();
            }
            interfaceC3048a.mo12271u(1990152060);
            fM48157G2 = C18518c.f60317a.m48157G2(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48157G2;
    }

    public AbstractC75457i() {
    }
}
