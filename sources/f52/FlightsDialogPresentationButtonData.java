package f52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;

/* compiled from: FlightsDialogPresentation.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lf52/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "Lxb3/k;", "type", "Lkotlin/Function0;", "", "onClick", "<init>", "(Ljava/lang/String;Lxb3/k;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxb3/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lxb3/k;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f52.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsDialogPresentationButtonData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC82441k type;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onClick;

    public FlightsDialogPresentationButtonData(@NotNull String label, @NotNull AbstractC82441k type, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.label = label;
        this.type = type;
        this.onClick = onClick;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m78588b() {
        return this.onClick;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC82441k getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsDialogPresentationButtonData)) {
            return false;
        }
        FlightsDialogPresentationButtonData flightsDialogPresentationButtonData = (FlightsDialogPresentationButtonData) other;
        return Intrinsics.m123810e(this.label, flightsDialogPresentationButtonData.label) && Intrinsics.m123810e(this.type, flightsDialogPresentationButtonData.type) && Intrinsics.m123810e(this.onClick, flightsDialogPresentationButtonData.onClick);
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + this.type.hashCode()) * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsDialogPresentationButtonData(label=" + this.label + ", type=" + this.type + ", onClick=" + this.onClick + ")";
    }
}
