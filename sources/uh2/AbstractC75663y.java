package uh2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomToolbarButton.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \u00182\u00020\u0001:\u0002\u0010\fB7\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017\u0082\u0001\u0001\u0019¨\u0006\u001a"}, m122960d2 = {"Luh2/y;", "", "Luh2/u;", "size", "Luh2/z;", "backgroundColors", "iconColors", "labelColors", "", "isOverlay", "<init>", "(Luh2/u;Luh2/z;Luh2/z;Luh2/z;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luh2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Luh2/u;", "b", "Luh2/z;", "()Luh2/z;", "getIconColors", "d", "e", "Z", "()Z", PhoneLaunchActivity.TAG, "Luh2/y$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uh2.y */
/* loaded from: classes19.dex */
public abstract class AbstractC75663y {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC75659u size;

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

    /* compiled from: CustomToolbarButton.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Luh2/y$a;", "Luh2/y;", "Luh2/u;", "customSize", "Luh2/z;", "customBackgroundColors", "customIconColors", "customLabelColors", "", "customIsOverlay", "<init>", "(Luh2/u;Luh2/z;Luh2/z;Luh2/z;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "g", "Luh2/u;", "getCustomSize", "()Luh2/u;", "h", "Luh2/z;", "getCustomBackgroundColors", "()Luh2/z;", "i", "getCustomIconColors", "j", "getCustomLabelColors", "k", "Z", "getCustomIsOverlay", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uh2.y$a, reason: from toString */
    public static final /* data */ class ButtonVariant extends AbstractC75663y {

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC75659u customSize;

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
        public ButtonVariant(@NotNull EnumC75659u customSize, @NotNull EGDSToolbarButtonColorScheme customBackgroundColors, @NotNull EGDSToolbarButtonColorScheme customIconColors, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme, boolean z14) {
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

    /* compiled from: CustomToolbarButton.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0006J=\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Luh2/y$b;", "", "<init>", "()V", "Luh2/y;", "d", "(Landroidx/compose/runtime/a;I)Luh2/y;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Luh2/u;", "size", "Luh2/z;", "backgroundColors", "iconColors", "labelColors", "", "isOverlay", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luh2/u;Luh2/z;Luh2/z;Luh2/z;Z)Luh2/y;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uh2.y$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ AbstractC75663y m237069b(Companion companion, EnumC75659u enumC75659u, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme2, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme3, boolean z14, int i14, Object obj) {
            if ((i14 & 8) != 0) {
                eGDSToolbarButtonColorScheme3 = null;
            }
            EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme4 = eGDSToolbarButtonColorScheme3;
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            return companion.m237070a(enumC75659u, eGDSToolbarButtonColorScheme, eGDSToolbarButtonColorScheme2, eGDSToolbarButtonColorScheme4, z14);
        }

        /* renamed from: a */
        public final AbstractC75663y m237070a(EnumC75659u size, EGDSToolbarButtonColorScheme backgroundColors, EGDSToolbarButtonColorScheme iconColors, EGDSToolbarButtonColorScheme labelColors, boolean isOverlay) {
            return new ButtonVariant(size, backgroundColors, iconColors, labelColors, isOverlay);
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC75663y m237071c(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-458983646);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-458983646, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.EGDSToolBarButtonVariant.Companion.toolbarActionButton (CustomToolbarButton.kt:50)");
            }
            EnumC75659u enumC75659u = EnumC75659u.f306475f;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            AbstractC75663y abstractC75663yM237069b = m237069b(this, enumC75659u, new EGDSToolbarButtonColorScheme(c18516a.m47149Po(interfaceC3048a, i15), c18516a.m47071Mo(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47097No(interfaceC3048a, i15), c18516a.m47097No(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47123Oo(interfaceC3048a, i15), c18516a.m47123Oo(interfaceC3048a, i15), null), false, 16, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC75663yM237069b;
        }

        @NotNull
        /* renamed from: d */
        public final AbstractC75663y m237072d(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1038186169);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1038186169, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.EGDSToolBarButtonVariant.Companion.toolbarActionButtonIconOnly (CustomToolbarButton.kt:19)");
            }
            EnumC75659u enumC75659u = EnumC75659u.f306474e;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            AbstractC75663y abstractC75663yM237069b = m237069b(this, enumC75659u, new EGDSToolbarButtonColorScheme(c18516a.m47149Po(interfaceC3048a, i15), c18516a.m47071Mo(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47097No(interfaceC3048a, i15), c18516a.m47097No(interfaceC3048a, i15), null), null, false, 24, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC75663yM237069b;
        }

        @NotNull
        /* renamed from: e */
        public final AbstractC75663y m237073e(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-202775613);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-202775613, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.EGDSToolBarButtonVariant.Companion.toolbarActionButtonIconOnlyOverlay (CustomToolbarButton.kt:34)");
            }
            EnumC75659u enumC75659u = EnumC75659u.f306474e;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            AbstractC75663y abstractC75663yM237069b = m237069b(this, enumC75659u, new EGDSToolbarButtonColorScheme(c18516a.m47227So(interfaceC3048a, i15), c18516a.m47201Ro(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47253To(interfaceC3048a, i15), c18516a.m47253To(interfaceC3048a, i15), null), null, true, 8, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC75663yM237069b;
        }

        @NotNull
        /* renamed from: f */
        public final AbstractC75663y m237074f(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(904968584);
            if (C3049b.m12463J()) {
                C3049b.m12472S(904968584, i14, -1, "com.eg.shareduicomponents.lodging.searchresultstoolbar.customtoolbar.EGDSToolBarButtonVariant.Companion.toolbarActionButtonOverlay (CustomToolbarButton.kt:69)");
            }
            EnumC75659u enumC75659u = EnumC75659u.f306475f;
            C18516a c18516a = C18516a.f60310a;
            int i15 = C18516a.f60311b;
            AbstractC75663y abstractC75663yM237070a = m237070a(enumC75659u, new EGDSToolbarButtonColorScheme(c18516a.m47227So(interfaceC3048a, i15), c18516a.m47201Ro(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47253To(interfaceC3048a, i15), c18516a.m47253To(interfaceC3048a, i15), null), new EGDSToolbarButtonColorScheme(c18516a.m47279Uo(interfaceC3048a, i15), c18516a.m47279Uo(interfaceC3048a, i15), null), true);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return abstractC75663yM237070a;
        }

        public Companion() {
        }
    }

    public /* synthetic */ AbstractC75663y(EnumC75659u enumC75659u, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme2, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme3, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC75659u, eGDSToolbarButtonColorScheme, eGDSToolbarButtonColorScheme2, eGDSToolbarButtonColorScheme3, z14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSToolbarButtonColorScheme getBackgroundColors() {
        return this.backgroundColors;
    }

    /* renamed from: b, reason: from getter */
    public final EGDSToolbarButtonColorScheme getLabelColors() {
        return this.labelColors;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC75659u getSize() {
        return this.size;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsOverlay() {
        return this.isOverlay;
    }

    public AbstractC75663y(EnumC75659u enumC75659u, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme2, EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme3, boolean z14) {
        this.size = enumC75659u;
        this.backgroundColors = eGDSToolbarButtonColorScheme;
        this.iconColors = eGDSToolbarButtonColorScheme2;
        this.labelColors = eGDSToolbarButtonColorScheme3;
        this.isOverlay = z14;
    }
}
