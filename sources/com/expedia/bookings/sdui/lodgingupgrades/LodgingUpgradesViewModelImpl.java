package com.expedia.bookings.sdui.lodgingupgrades;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o33.InterfaceC56960g;
import org.jetbrains.annotations.NotNull;
import p789yv.LodgingTripUpgradeCallToAction;
import u33.InterfaceC74755f;

/* compiled from: LodgingUpgradesViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÂ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJB\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b\u0005\u0010\u001d\"\u0004\b+\u0010,R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0014\u0010\u0017\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010/¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesViewModelImpl;", "Lu33/f;", "", "itineraryNumber", "", "isImpressionTracked", "Lo33/g;", "lodgingTripUpgradesCache", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionProducer;", "actionProducer", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lo33/g;Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionProducer;)V", "component3", "()Lo33/g;", "component4", "()Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionProducer;", "Landroid/view/View;", "view", "Lyv/b$a;", "prepareChangeCheckout", "", "onClick", "(Landroid/view/View;Lyv/b$a;)V", "isCached", "setCached", "(Z)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lo33/g;Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionProducer;)Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesViewModelImpl;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItineraryNumber", "Ljava/lang/Boolean;", "setImpressionTracked", "(Ljava/lang/Boolean;)V", "Lo33/g;", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesActionProducer;", "()Z", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final /* data */ class LodgingUpgradesViewModelImpl implements InterfaceC74755f {
    public static final int $stable = 8;

    @NotNull
    private final LodgingUpgradesActionProducer actionProducer;
    private Boolean isImpressionTracked;
    private final String itineraryNumber;

    @NotNull
    private final InterfaceC56960g<String> lodgingTripUpgradesCache;

    public LodgingUpgradesViewModelImpl(String str, Boolean bool, @NotNull InterfaceC56960g<String> lodgingTripUpgradesCache, @NotNull LodgingUpgradesActionProducer actionProducer) {
        Intrinsics.checkNotNullParameter(lodgingTripUpgradesCache, "lodgingTripUpgradesCache");
        Intrinsics.checkNotNullParameter(actionProducer, "actionProducer");
        this.itineraryNumber = str;
        this.isImpressionTracked = bool;
        this.lodgingTripUpgradesCache = lodgingTripUpgradesCache;
        this.actionProducer = actionProducer;
    }

    private final InterfaceC56960g<String> component3() {
        return this.lodgingTripUpgradesCache;
    }

    /* renamed from: component4, reason: from getter */
    private final LodgingUpgradesActionProducer getActionProducer() {
        return this.actionProducer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LodgingUpgradesViewModelImpl copy$default(LodgingUpgradesViewModelImpl lodgingUpgradesViewModelImpl, String str, Boolean bool, InterfaceC56960g interfaceC56960g, LodgingUpgradesActionProducer lodgingUpgradesActionProducer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = lodgingUpgradesViewModelImpl.itineraryNumber;
        }
        if ((i14 & 2) != 0) {
            bool = lodgingUpgradesViewModelImpl.isImpressionTracked;
        }
        if ((i14 & 4) != 0) {
            interfaceC56960g = lodgingUpgradesViewModelImpl.lodgingTripUpgradesCache;
        }
        if ((i14 & 8) != 0) {
            lodgingUpgradesActionProducer = lodgingUpgradesViewModelImpl.actionProducer;
        }
        return lodgingUpgradesViewModelImpl.copy(str, bool, interfaceC56960g, lodgingUpgradesActionProducer);
    }

    /* renamed from: component1, reason: from getter */
    public final String getItineraryNumber() {
        return this.itineraryNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIsImpressionTracked() {
        return this.isImpressionTracked;
    }

    @NotNull
    public final LodgingUpgradesViewModelImpl copy(String itineraryNumber, Boolean isImpressionTracked, @NotNull InterfaceC56960g<String> lodgingTripUpgradesCache, @NotNull LodgingUpgradesActionProducer actionProducer) {
        Intrinsics.checkNotNullParameter(lodgingTripUpgradesCache, "lodgingTripUpgradesCache");
        Intrinsics.checkNotNullParameter(actionProducer, "actionProducer");
        return new LodgingUpgradesViewModelImpl(itineraryNumber, isImpressionTracked, lodgingTripUpgradesCache, actionProducer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingUpgradesViewModelImpl)) {
            return false;
        }
        LodgingUpgradesViewModelImpl lodgingUpgradesViewModelImpl = (LodgingUpgradesViewModelImpl) other;
        return Intrinsics.m123810e(this.itineraryNumber, lodgingUpgradesViewModelImpl.itineraryNumber) && Intrinsics.m123810e(this.isImpressionTracked, lodgingUpgradesViewModelImpl.isImpressionTracked) && Intrinsics.m123810e(this.lodgingTripUpgradesCache, lodgingUpgradesViewModelImpl.lodgingTripUpgradesCache) && Intrinsics.m123810e(this.actionProducer, lodgingUpgradesViewModelImpl.actionProducer);
    }

    @Override // u33.InterfaceC74755f
    public String getItineraryNumber() {
        return this.itineraryNumber;
    }

    public int hashCode() {
        String str = this.itineraryNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isImpressionTracked;
        return ((((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.lodgingTripUpgradesCache.hashCode()) * 31) + this.actionProducer.hashCode();
    }

    @Override // u33.InterfaceC74755f
    public boolean isCached() {
        String itineraryNumber = getItineraryNumber();
        return itineraryNumber != null && this.lodgingTripUpgradesCache.isCached(itineraryNumber);
    }

    @Override // u33.InterfaceC74755f
    public Boolean isImpressionTracked() {
        return this.isImpressionTracked;
    }

    @Override // u33.InterfaceC74755f
    public void onClick(@NotNull View view, LodgingTripUpgradeCallToAction.Action prepareChangeCheckout) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (prepareChangeCheckout != null) {
            this.actionProducer.onAction(LodgingUpgradesViewModelImplKt.toLodgingUpgradesAction(prepareChangeCheckout, view));
        }
    }

    @Override // u33.InterfaceC74755f
    public void setCached(boolean isCached) {
        if (!isCached) {
            InterfaceC56960g<String> interfaceC56960g = this.lodgingTripUpgradesCache;
            String itineraryNumber = getItineraryNumber();
            interfaceC56960g.remove(itineraryNumber != null ? itineraryNumber : "");
        } else {
            InterfaceC56960g<String> interfaceC56960g2 = this.lodgingTripUpgradesCache;
            LodgingTripUpgradesCacheImpl lodgingTripUpgradesCacheImpl = interfaceC56960g2 instanceof LodgingTripUpgradesCacheImpl ? (LodgingTripUpgradesCacheImpl) interfaceC56960g2 : null;
            if (lodgingTripUpgradesCacheImpl != null) {
                String itineraryNumber2 = getItineraryNumber();
                lodgingTripUpgradesCacheImpl.setCache(itineraryNumber2 != null ? itineraryNumber2 : "");
            }
        }
    }

    @Override // u33.InterfaceC74755f
    public void setImpressionTracked(Boolean bool) {
        this.isImpressionTracked = bool;
    }

    @NotNull
    public String toString() {
        return "LodgingUpgradesViewModelImpl(itineraryNumber=" + this.itineraryNumber + ", isImpressionTracked=" + this.isImpressionTracked + ", lodgingTripUpgradesCache=" + this.lodgingTripUpgradesCache + ", actionProducer=" + this.actionProducer + ")";
    }

    public /* synthetic */ LodgingUpgradesViewModelImpl(String str, Boolean bool, InterfaceC56960g interfaceC56960g, LodgingUpgradesActionProducer lodgingUpgradesActionProducer, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? Boolean.FALSE : bool, interfaceC56960g, lodgingUpgradesActionProducer);
    }
}
