package mc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSDialogButtonAttributes.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u0015\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lmc3/b;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "isPrimary", "Lkotlin/Function0;", "", "onClick", "<init>", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "setPrimary", "(Z)V", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "setOnClick", "(Lkotlin/jvm/functions/Function0;)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: mc3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSDialogButtonAttributes {

    /* renamed from: d */
    public static final int f187439d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean isPrimary;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public Function0<Unit> onClick;

    public EGDSDialogButtonAttributes(@NotNull String label, boolean z14, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.isPrimary = z14;
        this.onClick = onClick;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m146903b() {
        return this.onClick;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSDialogButtonAttributes)) {
            return false;
        }
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes = (EGDSDialogButtonAttributes) other;
        return Intrinsics.m123810e(this.label, eGDSDialogButtonAttributes.label) && this.isPrimary == eGDSDialogButtonAttributes.isPrimary && Intrinsics.m123810e(this.onClick, eGDSDialogButtonAttributes.onClick);
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + Boolean.hashCode(this.isPrimary)) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSDialogButtonAttributes(label=" + this.label + ", isPrimary=" + this.isPrimary + ", onClick=" + this.onClick + ")";
    }

    public /* synthetic */ EGDSDialogButtonAttributes(String str, boolean z14, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, function0);
    }
}
