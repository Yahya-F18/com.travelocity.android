package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ie.RangeValue;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.xe3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingRangeFilterOption.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0017&;#(Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u008a\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b#\u00100R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b&\u00103R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b*\u0010\u001aR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b.\u0010\u001aR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b%\u00106\u001a\u0004\b5\u00107R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b4\u0010:¨\u0006<"}, m122960d2 = {"Lzj/e6;", "Lma/m0;", "", "__typename", "Lzj/e6$a;", "analytics", "Lzj/e6$e;", "selected", "Lzj/e6$b;", "characteristics", "", "Lzj/e6$d;", "receivers", "Lzj/e6$c;", "emitters", "maxAccessibility", "minAccessibility", "Lmd0/xe3;", "sliderType", "Lzj/ha;", "shoppingSortAndFilterOptionFields", "<init>", "(Ljava/lang/String;Lzj/e6$a;Lzj/e6$e;Lzj/e6$b;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lmd0/xe3;Lzj/ha;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/e6$a;Lzj/e6$e;Lzj/e6$b;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lmd0/xe3;Lzj/ha;)Lzj/e6;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "l", "e", "Lzj/e6$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/e6$a;", PhoneLaunchActivity.TAG, "Lzj/e6$e;", "i", "()Lzj/e6$e;", "g", "Lzj/e6$b;", "()Lzj/e6$b;", "h", "Ljava/util/List;", "()Ljava/util/List;", "j", "k", "Lmd0/xe3;", "()Lmd0/xe3;", "m", "Lzj/ha;", "()Lzj/ha;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.e6, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingRangeFilterOption implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Analytics analytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Selected selected;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Characteristics characteristics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Receiver> receivers;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Emitter> emitters;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String maxAccessibility;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String minAccessibility;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final xe3 sliderType;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields;

    /* compiled from: ShoppingRangeFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/e6$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "Lzj/nd;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Lke/l;Lzj/nd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "Lzj/nd;", "()Lzj/nd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.e6$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeMessages uisPrimeMessages;

        public Analytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics, @NotNull UisPrimeMessages uisPrimeMessages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
            this.uisPrimeMessages = uisPrimeMessages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UisPrimeMessages getUisPrimeMessages() {
            return this.uisPrimeMessages;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, analytics.clientSideAnalytics) && Intrinsics.m123810e(this.uisPrimeMessages, analytics.uisPrimeMessages);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
        }
    }

    /* compiled from: ShoppingRangeFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/e6$b;", "", "", "__typename", "Lzj/y5;", "shoppingRangeCharacteristics", "<init>", "(Ljava/lang/String;Lzj/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/y5;", "()Lzj/y5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.e6$b, reason: from toString */
    public static final /* data */ class Characteristics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingRangeCharacteristics shoppingRangeCharacteristics;

        public Characteristics(@NotNull String __typename, @NotNull ShoppingRangeCharacteristics shoppingRangeCharacteristics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingRangeCharacteristics, "shoppingRangeCharacteristics");
            this.__typename = __typename;
            this.shoppingRangeCharacteristics = shoppingRangeCharacteristics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingRangeCharacteristics getShoppingRangeCharacteristics() {
            return this.shoppingRangeCharacteristics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Characteristics)) {
                return false;
            }
            Characteristics characteristics = (Characteristics) other;
            return Intrinsics.m123810e(this.__typename, characteristics.__typename) && Intrinsics.m123810e(this.shoppingRangeCharacteristics, characteristics.shoppingRangeCharacteristics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingRangeCharacteristics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Characteristics(__typename=" + this.__typename + ", shoppingRangeCharacteristics=" + this.shoppingRangeCharacteristics + ")";
        }
    }

    /* compiled from: ShoppingRangeFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/e6$c;", "", "", "__typename", "Lzj/mc;", "sortAndFilterSignalEmitter", "<init>", "(Ljava/lang/String;Lzj/mc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/mc;", "()Lzj/mc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.e6$c, reason: from toString */
    public static final /* data */ class Emitter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SortAndFilterSignalEmitter sortAndFilterSignalEmitter;

        public Emitter(@NotNull String __typename, @NotNull SortAndFilterSignalEmitter sortAndFilterSignalEmitter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sortAndFilterSignalEmitter, "sortAndFilterSignalEmitter");
            this.__typename = __typename;
            this.sortAndFilterSignalEmitter = sortAndFilterSignalEmitter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SortAndFilterSignalEmitter getSortAndFilterSignalEmitter() {
            return this.sortAndFilterSignalEmitter;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Emitter)) {
                return false;
            }
            Emitter emitter = (Emitter) other;
            return Intrinsics.m123810e(this.__typename, emitter.__typename) && Intrinsics.m123810e(this.sortAndFilterSignalEmitter, emitter.sortAndFilterSignalEmitter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sortAndFilterSignalEmitter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Emitter(__typename=" + this.__typename + ", sortAndFilterSignalEmitter=" + this.sortAndFilterSignalEmitter + ")";
        }
    }

    /* compiled from: ShoppingRangeFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/e6$d;", "", "", "__typename", "Lzj/vc;", "sortAndFilterSignalReceiver", "<init>", "(Ljava/lang/String;Lzj/vc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/vc;", "()Lzj/vc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.e6$d, reason: from toString */
    public static final /* data */ class Receiver {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SortAndFilterSignalReceiver sortAndFilterSignalReceiver;

        public Receiver(@NotNull String __typename, @NotNull SortAndFilterSignalReceiver sortAndFilterSignalReceiver) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(sortAndFilterSignalReceiver, "sortAndFilterSignalReceiver");
            this.__typename = __typename;
            this.sortAndFilterSignalReceiver = sortAndFilterSignalReceiver;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SortAndFilterSignalReceiver getSortAndFilterSignalReceiver() {
            return this.sortAndFilterSignalReceiver;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Receiver)) {
                return false;
            }
            Receiver receiver = (Receiver) other;
            return Intrinsics.m123810e(this.__typename, receiver.__typename) && Intrinsics.m123810e(this.sortAndFilterSignalReceiver, receiver.sortAndFilterSignalReceiver);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.sortAndFilterSignalReceiver.hashCode();
        }

        @NotNull
        public String toString() {
            return "Receiver(__typename=" + this.__typename + ", sortAndFilterSignalReceiver=" + this.sortAndFilterSignalReceiver + ")";
        }
    }

    /* compiled from: ShoppingRangeFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lzj/e6$e;", "", "", "__typename", "Lie/t0;", "rangeValue", "<init>", "(Ljava/lang/String;Lie/t0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lie/t0;)Lzj/e6$e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lie/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lie/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.e6$e, reason: from toString */
    public static final /* data */ class Selected {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RangeValue rangeValue;

        public Selected(@NotNull String __typename, @NotNull RangeValue rangeValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(rangeValue, "rangeValue");
            this.__typename = __typename;
            this.rangeValue = rangeValue;
        }

        /* renamed from: b */
        public static /* synthetic */ Selected m275194b(Selected selected, String str, RangeValue rangeValue, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = selected.__typename;
            }
            if ((i14 & 2) != 0) {
                rangeValue = selected.rangeValue;
            }
            return selected.m275195a(str, rangeValue);
        }

        @NotNull
        /* renamed from: a */
        public final Selected m275195a(@NotNull String __typename, @NotNull RangeValue rangeValue) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(rangeValue, "rangeValue");
            return new Selected(__typename, rangeValue);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RangeValue getRangeValue() {
            return this.rangeValue;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Selected)) {
                return false;
            }
            Selected selected = (Selected) other;
            return Intrinsics.m123810e(this.__typename, selected.__typename) && Intrinsics.m123810e(this.rangeValue, selected.rangeValue);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.rangeValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "Selected(__typename=" + this.__typename + ", rangeValue=" + this.rangeValue + ")";
        }
    }

    public ShoppingRangeFilterOption(@NotNull String __typename, Analytics analytics, @NotNull Selected selected, @NotNull Characteristics characteristics, List<Receiver> list, List<Emitter> list2, String str, String str2, @NotNull xe3 sliderType, @NotNull ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(characteristics, "characteristics");
        Intrinsics.checkNotNullParameter(sliderType, "sliderType");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterOptionFields, "shoppingSortAndFilterOptionFields");
        this.__typename = __typename;
        this.analytics = analytics;
        this.selected = selected;
        this.characteristics = characteristics;
        this.receivers = list;
        this.emitters = list2;
        this.maxAccessibility = str;
        this.minAccessibility = str2;
        this.sliderType = sliderType;
        this.shoppingSortAndFilterOptionFields = shoppingSortAndFilterOptionFields;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingRangeFilterOption m275173b(ShoppingRangeFilterOption shoppingRangeFilterOption, String str, Analytics analytics, Selected selected, Characteristics characteristics, List list, List list2, String str2, String str3, xe3 xe3Var, ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingRangeFilterOption.__typename;
        }
        if ((i14 & 2) != 0) {
            analytics = shoppingRangeFilterOption.analytics;
        }
        if ((i14 & 4) != 0) {
            selected = shoppingRangeFilterOption.selected;
        }
        if ((i14 & 8) != 0) {
            characteristics = shoppingRangeFilterOption.characteristics;
        }
        if ((i14 & 16) != 0) {
            list = shoppingRangeFilterOption.receivers;
        }
        if ((i14 & 32) != 0) {
            list2 = shoppingRangeFilterOption.emitters;
        }
        if ((i14 & 64) != 0) {
            str2 = shoppingRangeFilterOption.maxAccessibility;
        }
        if ((i14 & 128) != 0) {
            str3 = shoppingRangeFilterOption.minAccessibility;
        }
        if ((i14 & 256) != 0) {
            xe3Var = shoppingRangeFilterOption.sliderType;
        }
        if ((i14 & 512) != 0) {
            shoppingSortAndFilterOptionFields = shoppingRangeFilterOption.shoppingSortAndFilterOptionFields;
        }
        xe3 xe3Var2 = xe3Var;
        ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields2 = shoppingSortAndFilterOptionFields;
        String str4 = str2;
        String str5 = str3;
        List list3 = list;
        List list4 = list2;
        return shoppingRangeFilterOption.m275174a(str, analytics, selected, characteristics, list3, list4, str4, str5, xe3Var2, shoppingSortAndFilterOptionFields2);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingRangeFilterOption m275174a(@NotNull String __typename, Analytics analytics, @NotNull Selected selected, @NotNull Characteristics characteristics, List<Receiver> receivers, List<Emitter> emitters, String maxAccessibility, String minAccessibility, @NotNull xe3 sliderType, @NotNull ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(characteristics, "characteristics");
        Intrinsics.checkNotNullParameter(sliderType, "sliderType");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterOptionFields, "shoppingSortAndFilterOptionFields");
        return new ShoppingRangeFilterOption(__typename, analytics, selected, characteristics, receivers, emitters, maxAccessibility, minAccessibility, sliderType, shoppingSortAndFilterOptionFields);
    }

    /* renamed from: c, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Characteristics getCharacteristics() {
        return this.characteristics;
    }

    /* renamed from: e */
    public final List<Emitter> m275177e() {
        return this.emitters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingRangeFilterOption)) {
            return false;
        }
        ShoppingRangeFilterOption shoppingRangeFilterOption = (ShoppingRangeFilterOption) other;
        return Intrinsics.m123810e(this.__typename, shoppingRangeFilterOption.__typename) && Intrinsics.m123810e(this.analytics, shoppingRangeFilterOption.analytics) && Intrinsics.m123810e(this.selected, shoppingRangeFilterOption.selected) && Intrinsics.m123810e(this.characteristics, shoppingRangeFilterOption.characteristics) && Intrinsics.m123810e(this.receivers, shoppingRangeFilterOption.receivers) && Intrinsics.m123810e(this.emitters, shoppingRangeFilterOption.emitters) && Intrinsics.m123810e(this.maxAccessibility, shoppingRangeFilterOption.maxAccessibility) && Intrinsics.m123810e(this.minAccessibility, shoppingRangeFilterOption.minAccessibility) && this.sliderType == shoppingRangeFilterOption.sliderType && Intrinsics.m123810e(this.shoppingSortAndFilterOptionFields, shoppingRangeFilterOption.shoppingSortAndFilterOptionFields);
    }

    /* renamed from: f, reason: from getter */
    public final String getMaxAccessibility() {
        return this.maxAccessibility;
    }

    /* renamed from: g, reason: from getter */
    public final String getMinAccessibility() {
        return this.minAccessibility;
    }

    /* renamed from: h */
    public final List<Receiver> m275180h() {
        return this.receivers;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Analytics analytics = this.analytics;
        int iHashCode2 = (((((iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31) + this.selected.hashCode()) * 31) + this.characteristics.hashCode()) * 31;
        List<Receiver> list = this.receivers;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Emitter> list2 = this.emitters;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.maxAccessibility;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.minAccessibility;
        return ((((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.sliderType.hashCode()) * 31) + this.shoppingSortAndFilterOptionFields.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final Selected getSelected() {
        return this.selected;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final ShoppingSortAndFilterOptionFields getShoppingSortAndFilterOptionFields() {
        return this.shoppingSortAndFilterOptionFields;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final xe3 getSliderType() {
        return this.sliderType;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "ShoppingRangeFilterOption(__typename=" + this.__typename + ", analytics=" + this.analytics + ", selected=" + this.selected + ", characteristics=" + this.characteristics + ", receivers=" + this.receivers + ", emitters=" + this.emitters + ", maxAccessibility=" + this.maxAccessibility + ", minAccessibility=" + this.minAccessibility + ", sliderType=" + this.sliderType + ", shoppingSortAndFilterOptionFields=" + this.shoppingSortAndFilterOptionFields + ")";
    }
}
