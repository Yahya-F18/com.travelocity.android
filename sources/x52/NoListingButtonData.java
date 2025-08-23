package x52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;

/* compiled from: NoListingMessaging.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx52/j;", "", "", PillElement.JSON_PROPERTY_LABEL, "Lxb3/k;", "type", "<init>", "(Ljava/lang/String;Lxb3/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxb3/k;", "()Lxb3/k;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x52.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class NoListingButtonData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC82441k type;

    public NoListingButtonData(@NotNull String label, @NotNull AbstractC82441k type) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        this.label = label;
        this.type = type;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC82441k getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoListingButtonData)) {
            return false;
        }
        NoListingButtonData noListingButtonData = (NoListingButtonData) other;
        return Intrinsics.m123810e(this.label, noListingButtonData.label) && Intrinsics.m123810e(this.type, noListingButtonData.type);
    }

    public int hashCode() {
        return (this.label.hashCode() * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "NoListingButtonData(label=" + this.label + ", type=" + this.type + ")";
    }
}
