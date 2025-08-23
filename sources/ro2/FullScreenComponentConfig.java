package ro2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullScreenComponentConfig.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lro2/g;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lro2/l;", "locationDirection", "<init>", "(ILro2/l;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Lro2/l;", "()Lro2/l;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ro2.g, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FullScreenComponentConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC65778l locationDirection;

    /* JADX WARN: Multi-variable type inference failed */
    public FullScreenComponentConfig() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC65778l getLocationDirection() {
        return this.locationDirection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FullScreenComponentConfig)) {
            return false;
        }
        FullScreenComponentConfig fullScreenComponentConfig = (FullScreenComponentConfig) other;
        return this.index == fullScreenComponentConfig.index && this.locationDirection == fullScreenComponentConfig.locationDirection;
    }

    public int hashCode() {
        return (Integer.hashCode(this.index) * 31) + this.locationDirection.hashCode();
    }

    @NotNull
    public String toString() {
        return "FullScreenComponentConfig(index=" + this.index + ", locationDirection=" + this.locationDirection + ")";
    }

    public FullScreenComponentConfig(int i14, @NotNull EnumC65778l locationDirection) {
        Intrinsics.checkNotNullParameter(locationDirection, "locationDirection");
        this.index = i14;
        this.locationDirection = locationDirection;
    }

    public /* synthetic */ FullScreenComponentConfig(int i14, EnumC65778l enumC65778l, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? EnumC65778l.f264228f : enumC65778l);
    }
}
