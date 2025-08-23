package c32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSButtonFragment;

/* compiled from: FlightsToastData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lc32/d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "egdsElementId", "Llq/f0;", "button", "toastId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Llq/f0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getEgdsElementId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llq/f0;", "getButton", "()Llq/f0;", "d", "getToastId", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c32.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsToastData {

    /* renamed from: e */
    public static final int f38601e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSButtonFragment button;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String toastId;

    public FlightsToastData(@NotNull String text, String str, EGDSButtonFragment eGDSButtonFragment, @NotNull String toastId) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(toastId, "toastId");
        this.text = text;
        this.egdsElementId = str;
        this.button = eGDSButtonFragment;
        this.toastId = toastId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsToastData)) {
            return false;
        }
        FlightsToastData flightsToastData = (FlightsToastData) other;
        return Intrinsics.m123810e(this.text, flightsToastData.text) && Intrinsics.m123810e(this.egdsElementId, flightsToastData.egdsElementId) && Intrinsics.m123810e(this.button, flightsToastData.button) && Intrinsics.m123810e(this.toastId, flightsToastData.toastId);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.egdsElementId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EGDSButtonFragment eGDSButtonFragment = this.button;
        return ((iHashCode2 + (eGDSButtonFragment != null ? eGDSButtonFragment.hashCode() : 0)) * 31) + this.toastId.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsToastData(text=" + this.text + ", egdsElementId=" + this.egdsElementId + ", button=" + this.button + ", toastId=" + this.toastId + ")";
    }
}
