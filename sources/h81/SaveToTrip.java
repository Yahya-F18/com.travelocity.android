package h81;

import com.expedia.bookings.engagement.google.telemetry.GoogleEngageTelemetry;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaveToTrip.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0010B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\t\"\u0004\b\u0013\u0010\u0014R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lh81/n;", "", "", "componentName", "", "toggleState", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentName", "setComponentName", "(Ljava/lang/String;)V", "b", "Ljava/lang/Boolean;", "getToggleState", "()Ljava/lang/Boolean;", "setToggleState", "(Ljava/lang/Boolean;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h81.n, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SaveToTrip {

    /* renamed from: d */
    public static final int f118490d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(GoogleEngageTelemetry.COMPONENT_NAME)
    public String componentName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("toggle_state")
    public Boolean toggleState;

    /* JADX WARN: Multi-variable type inference failed */
    public SaveToTrip() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveToTrip)) {
            return false;
        }
        SaveToTrip saveToTrip = (SaveToTrip) other;
        return Intrinsics.m123810e(this.componentName, saveToTrip.componentName) && Intrinsics.m123810e(this.toggleState, saveToTrip.toggleState);
    }

    public int hashCode() {
        String str = this.componentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.toggleState;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SaveToTrip(componentName=" + this.componentName + ", toggleState=" + this.toggleState + ")";
    }

    public SaveToTrip(String str, Boolean bool) {
        this.componentName = str;
        this.toggleState = bool;
    }

    public /* synthetic */ SaveToTrip(String str, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : bool);
    }
}
