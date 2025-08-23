package nd3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolbarButtonV2.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00172\u00020\u0001:\u0002\f\u0010B7\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\u0082\u0001\u0001\u0018¨\u0006\u0019"}, m122960d2 = {"Lnd3/q;", "", "Lnd3/i;", "size", "Lnd3/z;", "backgroundColors", "iconColors", "labelColors", "", "isOverlay", "<init>", "(Lnd3/i;Lnd3/z;Lnd3/z;Lnd3/z;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnd3/i;", "d", "()Lnd3/i;", "b", "Lnd3/z;", "()Lnd3/z;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Z", "()Z", PhoneLaunchActivity.TAG, "Lnd3/q$a;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.q */
/* loaded from: classes7.dex */
public abstract class AbstractC54968q {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC54960i size;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EGDSToolbarButtonColorScheme backgroundColors;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EGDSToolbarButtonColorScheme iconColors;

    /* renamed from: d, reason: from kotlin metadata */
    public final EGDSToolbarButtonColorScheme labelColors;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean isOverlay;

    /* compiled from: EGDSToolbarButtonV2.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lnd3/q$a;", "Lnd3/q;", "Lnd3/i;", "customSize", "Lnd3/z;", "customBackgroundColors", "customIconColors", "customLabelColors", "", "customIsOverlay", "<init>", "(Lnd3/i;Lnd3/z;Lnd3/z;Lnd3/z;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "g", "Lnd3/i;", "getCustomSize", "()Lnd3/i;", "h", "Lnd3/z;", "getCustomBackgroundColors", "()Lnd3/z;", "i", "getCustomIconColors", "j", "getCustomLabelColors", "k", "Z", "getCustomIsOverlay", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nd3.q$a, reason: from toString */
    public static final /* data */ class ButtonVariant extends AbstractC54968q {

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC54960i customSize;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSToolbarButtonColorScheme customBackgroundColors;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSToolbarButtonColorScheme customIconColors;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final EGDSToolbarButtonColorScheme customLabelColors;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final boolean customIsOverlay;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ButtonVariant(@NotNull EnumC54960i customSize, @NotNull EGDSToolbarButtonColorScheme customBackgroundColors, @NotNull EGDSToolbarButtonColorScheme customIconColors, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme, boolean z14) {
            super(customSize, customBackgroundColors, customIconColors, eGDSToolbarButtonColorScheme, z14, null);
            Intrinsics.checkNotNullParameter(customSize, "customSize");
            Intrinsics.checkNotNullParameter(customBackgroundColors, "customBackgroundColors");
            Intrinsics.checkNotNullParameter(customIconColors, "customIconColors");
            this.customSize = customSize;
            this.customBackgroundColors = customBackgroundColors;
            this.customIconColors = customIconColors;
            this.customLabelColors = eGDSToolbarButtonColorScheme;
            this.customIsOverlay = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ButtonVariant)) {
                return false;
            }
            ButtonVariant buttonVariant = (ButtonVariant) other;
            return this.customSize == buttonVariant.customSize && Intrinsics.m123810e(this.customBackgroundColors, buttonVariant.customBackgroundColors) && Intrinsics.m123810e(this.customIconColors, buttonVariant.customIconColors) && Intrinsics.m123810e(this.customLabelColors, buttonVariant.customLabelColors) && this.customIsOverlay == buttonVariant.customIsOverlay;
        }

        public int hashCode() {
            int iHashCode = ((((this.customSize.hashCode() * 31) + this.customBackgroundColors.hashCode()) * 31) + this.customIconColors.hashCode()) * 31;
            EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme = this.customLabelColors;
            return ((iHashCode + (eGDSToolbarButtonColorScheme == null ? 0 : eGDSToolbarButtonColorScheme.hashCode())) * 31) + Boolean.hashCode(this.customIsOverlay);
        }

        @NotNull
        public String toString() {
            return "ButtonVariant(customSize=" + this.customSize + ", customBackgroundColors=" + this.customBackgroundColors + ", customIconColors=" + this.customIconColors + ", customLabelColors=" + this.customLabelColors + ", customIsOverlay=" + this.customIsOverlay + ")";
        }
    }

    /* compiled from: EGDSToolbarButtonV2.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0006J=\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lnd3/q$b;", "", "<init>", "()V", "Lnd3/q;", "d", "(Landroidx/compose/runtime/a;I)Lnd3/q;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lnd3/i;", "size", "Lnd3/z;", "backgroundColors", "iconColors", "labelColors", "", "isOverlay", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnd3/i;Lnd3/z;Lnd3/z;Lnd3/z;Z)Lnd3/q;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nd3.q$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ AbstractC54968q m171089b(Companion companion, EnumC54960i enumC54960i, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme2, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme3, boolean z14, int i14, Object obj) {
            if ((i14 & 8) != 0) {
                eGDSToolbarButtonColorScheme3 = null;
            }
            EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme4 = eGDSToolbarButtonColorScheme3;
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            return companion.m171090a(enumC54960i, eGDSToolbarButtonColorScheme, eGDSToolbarButtonColorScheme2, eGDSToolbarButtonColorScheme4, z14);
        }

        /* renamed from: a */
        public final AbstractC54968q m171090a(EnumC54960i size, EGDSToolbarButtonColorScheme backgroundColors, EGDSToolbarButtonColorScheme iconColors, EGDSToolbarButtonColorScheme labelColors, boolean isOverlay) {
            return new ButtonVariant(size, backgroundColors, iconColors, labelColors, isOverlay);
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC54968q m171091c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-187317041);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-187317041, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.EGDSToolBarButtonVariant.Companion.toolbarActionButton (EGDSToolbarButtonV2.kt:49)");
            }
            EnumC54960i enumC54960i = EnumC54960i.f217418f;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            AbstractC54968q abstractC54968qM171089b = m171089b(this, enumC54960i, new EGDSToolbarButtonColorScheme(c18516a.m47149Po(interfaceC3048a, i15), c18516a.m47071Mo(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47097No(interfaceC3048a, i15), c18516a.m47097No(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47123Oo(interfaceC3048a, i15), c18516a.m47123Oo(interfaceC3048a, i15), null), false, 16, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC54968qM171089b;
        }

        @NotNull
        /* renamed from: d */
        public final AbstractC54968q m171092d(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2088882166);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2088882166, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.EGDSToolBarButtonVariant.Companion.toolbarActionButtonIconOnly (EGDSToolbarButtonV2.kt:18)");
            }
            EnumC54960i enumC54960i = EnumC54960i.f217417e;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            AbstractC54968q abstractC54968qM171089b = m171089b(this, enumC54960i, new EGDSToolbarButtonColorScheme(c18516a.m47149Po(interfaceC3048a, i15), c18516a.m47071Mo(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47097No(interfaceC3048a, i15), c18516a.m47097No(interfaceC3048a, i15), null), null, false, 24, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC54968qM171089b;
        }

        @NotNull
        /* renamed from: e */
        public final AbstractC54968q m171093e(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1194058226);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1194058226, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.EGDSToolBarButtonVariant.Companion.toolbarActionButtonIconOnlyOverlay (EGDSToolbarButtonV2.kt:33)");
            }
            EnumC54960i enumC54960i = EnumC54960i.f217417e;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            AbstractC54968q abstractC54968qM171089b = m171089b(this, enumC54960i, new EGDSToolbarButtonColorScheme(c18516a.m47227So(interfaceC3048a, i15), c18516a.m47201Ro(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47253To(interfaceC3048a, i15), c18516a.m47253To(interfaceC3048a, i15), null), null, true, 8, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC54968qM171089b;
        }

        @NotNull
        /* renamed from: f */
        public final AbstractC54968q m171094f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2049601111);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2049601111, i14, -1, "com.expediagroup.egds.components.core.model.toolbar.EGDSToolBarButtonVariant.Companion.toolbarActionButtonOverlay (EGDSToolbarButtonV2.kt:68)");
            }
            EnumC54960i enumC54960i = EnumC54960i.f217418f;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            AbstractC54968q abstractC54968qM171090a = m171090a(enumC54960i, new EGDSToolbarButtonColorScheme(c18516a.m47227So(interfaceC3048a, i15), c18516a.m47201Ro(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47253To(interfaceC3048a, i15), c18516a.m47253To(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47279Uo(interfaceC3048a, i15), c18516a.m47279Uo(interfaceC3048a, i15), null), true);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC54968qM171090a;
        }

        public Companion() {
        }
    }

    public /* synthetic */ AbstractC54968q(EnumC54960i enumC54960i, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme2, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme3, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC54960i, eGDSToolbarButtonColorScheme, eGDSToolbarButtonColorScheme2, eGDSToolbarButtonColorScheme3, z14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSToolbarButtonColorScheme getBackgroundColors() {
        return this.backgroundColors;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSToolbarButtonColorScheme getIconColors() {
        return this.iconColors;
    }

    /* renamed from: c, reason: from getter */
    public final EGDSToolbarButtonColorScheme getLabelColors() {
        return this.labelColors;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC54960i getSize() {
        return this.size;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsOverlay() {
        return this.isOverlay;
    }

    public AbstractC54968q(EnumC54960i enumC54960i, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme2, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme3, boolean z14) {
        this.size = enumC54960i;
        this.backgroundColors = eGDSToolbarButtonColorScheme;
        this.iconColors = eGDSToolbarButtonColorScheme2;
        this.labelColors = eGDSToolbarButtonColorScheme3;
        this.isOverlay = z14;
    }
}
