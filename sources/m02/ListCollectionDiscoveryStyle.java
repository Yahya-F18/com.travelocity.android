package m02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p396l2.C42759h;
import vq1.ScreenBorderRatio;
import zz1.DiscoveryCardsProperties;

/* compiled from: ListCollectionDiscoveryModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Lm02/n2;", "", "Lzz1/w;", "cardsProperties", "Lp02/c;", "moduleProperties", "Ll2/h;", "cardsVerticalArrangement", "", "keepPriceOrder", "<init>", "(Lzz1/w;Lp02/c;Ll2/h;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzz1/w;", "()Lzz1/w;", "b", "Lp02/c;", "d", "()Lp02/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/h;", "()Ll2/h;", "Z", "()Z", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m02.n2, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ListCollectionDiscoveryStyle {

    /* renamed from: e */
    public static final int f183857e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DiscoveryCardsProperties cardsProperties;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DiscoveryModuleProperties moduleProperties;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final C42759h cardsVerticalArrangement;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean keepPriceOrder;

    static {
        int i14 = ScreenBorderRatio.f320522e;
        int i15 = AbstractC52073a.f208120e;
        f183857e = i14 | i15 | i14 | i15 | i15 | i15;
    }

    public /* synthetic */ ListCollectionDiscoveryStyle(DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties, C42759h c42759h, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(discoveryCardsProperties, discoveryModuleProperties, c42759h, z14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final DiscoveryCardsProperties getCardsProperties() {
        return this.cardsProperties;
    }

    /* renamed from: b, reason: from getter */
    public final C42759h getCardsVerticalArrangement() {
        return this.cardsVerticalArrangement;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getKeepPriceOrder() {
        return this.keepPriceOrder;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DiscoveryModuleProperties getModuleProperties() {
        return this.moduleProperties;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListCollectionDiscoveryStyle)) {
            return false;
        }
        ListCollectionDiscoveryStyle listCollectionDiscoveryStyle = (ListCollectionDiscoveryStyle) other;
        return Intrinsics.m123810e(this.cardsProperties, listCollectionDiscoveryStyle.cardsProperties) && Intrinsics.m123810e(this.moduleProperties, listCollectionDiscoveryStyle.moduleProperties) && Intrinsics.m123810e(this.cardsVerticalArrangement, listCollectionDiscoveryStyle.cardsVerticalArrangement) && this.keepPriceOrder == listCollectionDiscoveryStyle.keepPriceOrder;
    }

    public int hashCode() {
        int iHashCode = ((this.cardsProperties.hashCode() * 31) + this.moduleProperties.hashCode()) * 31;
        C42759h c42759h = this.cardsVerticalArrangement;
        return ((iHashCode + (c42759h == null ? 0 : C42759h.m134765t(c42759h.m134769v()))) * 31) + Boolean.hashCode(this.keepPriceOrder);
    }

    @NotNull
    public String toString() {
        return "ListCollectionDiscoveryStyle(cardsProperties=" + this.cardsProperties + ", moduleProperties=" + this.moduleProperties + ", cardsVerticalArrangement=" + this.cardsVerticalArrangement + ", keepPriceOrder=" + this.keepPriceOrder + ")";
    }

    public ListCollectionDiscoveryStyle(DiscoveryCardsProperties cardsProperties, DiscoveryModuleProperties moduleProperties, C42759h c42759h, boolean z14) {
        Intrinsics.checkNotNullParameter(cardsProperties, "cardsProperties");
        Intrinsics.checkNotNullParameter(moduleProperties, "moduleProperties");
        this.cardsProperties = cardsProperties;
        this.moduleProperties = moduleProperties;
        this.cardsVerticalArrangement = c42759h;
        this.keepPriceOrder = z14;
    }
}
