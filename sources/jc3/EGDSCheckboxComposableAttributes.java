package jc3;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: EGDSCheckboxComposableAttributes.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014B{\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b!\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b+\u0010'R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b,\u0010\u0017R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b)\u0010-\u001a\u0004\b*\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b(\u00101¨\u00062"}, m122960d2 = {"Ljc3/b;", "", "", PillElement.JSON_PROPERTY_LABEL, "Ln0/i1;", "Lw1/a;", "state", "", "isEnabled", "suffix", "description", "required", "error", "Lkotlin/Function1;", "", "onCheckChanged", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "<init>", "(Ljava/lang/String;Ln0/i1;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/ui/Modifier;)V", "(Ljava/lang/String;Ln0/i1;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ln0/i1;", "g", "()Ln0/i1;", "Z", "i", "()Z", "d", "h", "e", PhoneLaunchActivity.TAG, "getError", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "j", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jc3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSCheckboxComposableAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<EnumC78664a> state;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String suffix;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String error;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<EnumC78664a, Unit> onCheckChanged;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier modifier;

    /* compiled from: EGDSCheckboxComposableAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jc3.b$a */
    public static final class a extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public static final a f139975d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m109048a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m109048a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCheckboxComposableAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: jc3.b$b */
    public static final class b extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public static final b f139976d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m109049a(@NotNull EnumC78664a it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m109049a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSCheckboxComposableAttributes(@NotNull String label, @NotNull InterfaceC53449i1<EnumC78664a> state, boolean z14, String str, String str2, boolean z15, String str3, @NotNull Function1<? super EnumC78664a, Unit> onCheckChanged, String str4, @NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCheckChanged, "onCheckChanged");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.label = label;
        this.state = state;
        this.isEnabled = z14;
        this.suffix = str;
        this.description = str2;
        this.required = z15;
        this.error = str3;
        this.onCheckChanged = onCheckChanged;
        this.contentDescription = str4;
        this.modifier = modifier;
    }

    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    @NotNull
    /* renamed from: e */
    public final Function1<EnumC78664a, Unit> m109043e() {
        return this.onCheckChanged;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCheckboxComposableAttributes)) {
            return false;
        }
        EGDSCheckboxComposableAttributes eGDSCheckboxComposableAttributes = (EGDSCheckboxComposableAttributes) other;
        return Intrinsics.m123810e(this.label, eGDSCheckboxComposableAttributes.label) && Intrinsics.m123810e(this.state, eGDSCheckboxComposableAttributes.state) && this.isEnabled == eGDSCheckboxComposableAttributes.isEnabled && Intrinsics.m123810e(this.suffix, eGDSCheckboxComposableAttributes.suffix) && Intrinsics.m123810e(this.description, eGDSCheckboxComposableAttributes.description) && this.required == eGDSCheckboxComposableAttributes.required && Intrinsics.m123810e(this.error, eGDSCheckboxComposableAttributes.error) && Intrinsics.m123810e(this.onCheckChanged, eGDSCheckboxComposableAttributes.onCheckChanged) && Intrinsics.m123810e(this.contentDescription, eGDSCheckboxComposableAttributes.contentDescription) && Intrinsics.m123810e(this.modifier, eGDSCheckboxComposableAttributes.modifier);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC53449i1<EnumC78664a> m109045g() {
        return this.state;
    }

    /* renamed from: h, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    public int hashCode() {
        int iHashCode = ((((this.label.hashCode() * 31) + this.state.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31;
        String str = this.suffix;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.required)) * 31;
        String str3 = this.error;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.onCheckChanged.hashCode()) * 31;
        String str4 = this.contentDescription;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.modifier.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        return "EGDSCheckboxComposableAttributes(label=" + this.label + ", state=" + this.state + ", isEnabled=" + this.isEnabled + ", suffix=" + this.suffix + ", description=" + this.description + ", required=" + this.required + ", error=" + this.error + ", onCheckChanged=" + this.onCheckChanged + ", contentDescription=" + this.contentDescription + ", modifier=" + this.modifier + ")";
    }

    public /* synthetic */ EGDSCheckboxComposableAttributes(String str, InterfaceC53449i1 interfaceC53449i1, boolean z14, String str2, String str3, boolean z15, String str4, Function1 function1, String str5, Modifier modifier, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? C36494c.m109051b() : interfaceC53449i1, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? false : z15, (i14 & 64) == 0 ? str4 : null, (i14 & 128) != 0 ? a.f139975d : function1, (i14 & 256) != 0 ? "" : str5, (i14 & 512) != 0 ? Modifier.INSTANCE : modifier);
    }

    public /* synthetic */ EGDSCheckboxComposableAttributes(String str, InterfaceC53449i1 interfaceC53449i1, boolean z14, String str2, String str3, boolean z15, String str4, Function1 function1, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? C36494c.m109051b() : interfaceC53449i1, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, (i14 & 32) != 0 ? false : z15, (i14 & 64) == 0 ? str4 : null, (i14 & 128) != 0 ? b.f139976d : function1, (i14 & 256) != 0 ? "" : str5);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EGDSCheckboxComposableAttributes(@NotNull String label, @NotNull InterfaceC53449i1<EnumC78664a> state, boolean z14, String str, String str2, boolean z15, String str3, @NotNull Function1<? super EnumC78664a, Unit> onCheckChanged, String str4) {
        this(label, state, z14, str, str2, z15, str3, onCheckChanged, str4, Modifier.INSTANCE);
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCheckChanged, "onCheckChanged");
    }
}
