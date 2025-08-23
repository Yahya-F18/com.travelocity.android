package m02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryHeroCarouselProperties;
import p02.DiscoveryModuleProperties;
import vq1.ScreenBorderRatio;
import zz1.DiscoveryCardsProperties;

/* compiled from: CollectionDiscoveryModule.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lm02/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lm02/k$a;", "Lm02/k$b;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m02.k */
/* loaded from: classes19.dex */
public interface InterfaceC45772k {

    /* compiled from: CollectionDiscoveryModule.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lm02/k$a;", "Lm02/k;", "Lzz1/w;", "cardsProperties", "Lp02/c;", "moduleProperties", "<init>", "(Lzz1/w;Lp02/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzz1/w;", "()Lzz1/w;", "b", "Lp02/c;", "()Lp02/c;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.k$a, reason: from toString */
    public static final /* data */ class DISCOVERY implements InterfaceC45772k {

        /* renamed from: c */
        public static final int f183811c;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryCardsProperties cardsProperties;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryModuleProperties moduleProperties;

        static {
            int i14 = ScreenBorderRatio.f320522e;
            int i15 = AbstractC52073a.f208120e;
            f183811c = i14 | i15 | i14 | i15 | i15 | i15;
        }

        public DISCOVERY(@NotNull DiscoveryCardsProperties cardsProperties, @NotNull DiscoveryModuleProperties moduleProperties) {
            Intrinsics.checkNotNullParameter(cardsProperties, "cardsProperties");
            Intrinsics.checkNotNullParameter(moduleProperties, "moduleProperties");
            this.cardsProperties = cardsProperties;
            this.moduleProperties = moduleProperties;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryCardsProperties getCardsProperties() {
            return this.cardsProperties;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DiscoveryModuleProperties getModuleProperties() {
            return this.moduleProperties;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DISCOVERY)) {
                return false;
            }
            DISCOVERY discovery = (DISCOVERY) other;
            return Intrinsics.m123810e(this.cardsProperties, discovery.cardsProperties) && Intrinsics.m123810e(this.moduleProperties, discovery.moduleProperties);
        }

        public int hashCode() {
            return (this.cardsProperties.hashCode() * 31) + this.moduleProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "DISCOVERY(cardsProperties=" + this.cardsProperties + ", moduleProperties=" + this.moduleProperties + ")";
        }
    }

    /* compiled from: CollectionDiscoveryModule.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lm02/k$b;", "Lm02/k;", "Lp02/b;", "heroCarouselProperties", "<init>", "(Lp02/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp02/b;", "()Lp02/b;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.k$b, reason: from toString */
    public static final /* data */ class HERO implements InterfaceC45772k {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryHeroCarouselProperties heroCarouselProperties;

        /* JADX WARN: Multi-variable type inference failed */
        public HERO() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryHeroCarouselProperties getHeroCarouselProperties() {
            return this.heroCarouselProperties;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HERO) && Intrinsics.m123810e(this.heroCarouselProperties, ((HERO) other).heroCarouselProperties);
        }

        public int hashCode() {
            return this.heroCarouselProperties.hashCode();
        }

        @NotNull
        public String toString() {
            return "HERO(heroCarouselProperties=" + this.heroCarouselProperties + ")";
        }

        public HERO(@NotNull DiscoveryHeroCarouselProperties heroCarouselProperties) {
            Intrinsics.checkNotNullParameter(heroCarouselProperties, "heroCarouselProperties");
            this.heroCarouselProperties = heroCarouselProperties;
        }

        public /* synthetic */ HERO(DiscoveryHeroCarouselProperties discoveryHeroCarouselProperties, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? new DiscoveryHeroCarouselProperties(null, 0.0f, 3, null) : discoveryHeroCarouselProperties);
        }
    }
}
