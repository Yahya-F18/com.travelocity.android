package p43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StepIndicatorData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u001f\u0010#¨\u0006$"}, m122960d2 = {"Lp43/c;", "", "", "Lp43/d;", "stepIndicatorItemData", "Lp43/a;", "priceLockUp", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "shouldSupportNativePDPDeeplink", "<init>", "(Ljava/util/List;Lp43/a;Ljava/util/Map;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Lp43/a;", "()Lp43/a;", "Ljava/util/Map;", "()Ljava/util/Map;", "d", "Ljava/lang/Boolean;", "getShouldSupportNativePDPDeeplink", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p43.c, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class StepIndicatorData {

    /* renamed from: e */
    public static final int f236294e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InterfaceViewOnClickListenerC59475d> stepIndicatorItemData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PriceLockUp priceLockUp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Object> extensions;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public Boolean shouldSupportNativePDPDeeplink;

    /* JADX WARN: Multi-variable type inference failed */
    public StepIndicatorData(@NotNull List<? extends InterfaceViewOnClickListenerC59475d> stepIndicatorItemData, PriceLockUp priceLockUp, @NotNull Map<String, ? extends Object> extensions, Boolean bool) {
        Intrinsics.checkNotNullParameter(stepIndicatorItemData, "stepIndicatorItemData");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.stepIndicatorItemData = stepIndicatorItemData;
        this.priceLockUp = priceLockUp;
        this.extensions = extensions;
        this.shouldSupportNativePDPDeeplink = bool;
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, Object> m186021a() {
        return this.extensions;
    }

    /* renamed from: b, reason: from getter */
    public final PriceLockUp getPriceLockUp() {
        return this.priceLockUp;
    }

    @NotNull
    /* renamed from: c */
    public final List<InterfaceViewOnClickListenerC59475d> m186023c() {
        return this.stepIndicatorItemData;
    }

    /* renamed from: d */
    public final void m186024d(Boolean bool) {
        this.shouldSupportNativePDPDeeplink = bool;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepIndicatorData)) {
            return false;
        }
        StepIndicatorData stepIndicatorData = (StepIndicatorData) other;
        return Intrinsics.m123810e(this.stepIndicatorItemData, stepIndicatorData.stepIndicatorItemData) && Intrinsics.m123810e(this.priceLockUp, stepIndicatorData.priceLockUp) && Intrinsics.m123810e(this.extensions, stepIndicatorData.extensions) && Intrinsics.m123810e(this.shouldSupportNativePDPDeeplink, stepIndicatorData.shouldSupportNativePDPDeeplink);
    }

    public int hashCode() {
        int iHashCode = this.stepIndicatorItemData.hashCode() * 31;
        PriceLockUp priceLockUp = this.priceLockUp;
        int iHashCode2 = (((iHashCode + (priceLockUp == null ? 0 : priceLockUp.hashCode())) * 31) + this.extensions.hashCode()) * 31;
        Boolean bool = this.shouldSupportNativePDPDeeplink;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "StepIndicatorData(stepIndicatorItemData=" + this.stepIndicatorItemData + ", priceLockUp=" + this.priceLockUp + ", extensions=" + this.extensions + ", shouldSupportNativePDPDeeplink=" + this.shouldSupportNativePDPDeeplink + ")";
    }

    public /* synthetic */ StepIndicatorData(List list, PriceLockUp priceLockUp, Map map, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, priceLockUp, map, (i14 & 8) != 0 ? Boolean.FALSE : bool);
    }
}
