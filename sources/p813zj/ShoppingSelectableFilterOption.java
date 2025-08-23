package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingSelectableFilterOption.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\u0004#\u0018*;B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u009c\u0001\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b&\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b)\u0010.R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b#\u0010.R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u00101\u001a\u0004\b0\u00102R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b(\u00105R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b'\u00106\u001a\u0004\b/\u00107R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b%\u00106\u001a\u0004\b+\u00107R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b3\u0010:¨\u0006<"}, m122960d2 = {"Lzj/g7;", "Lma/m0;", "", "__typename", "value", "description", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "selected", "disabled", "default", "Lzj/g7$d;", "selectAnalytics", "Lzj/g7$a;", "deselectAnalytics", "", "Lzj/g7$c;", "receivers", "Lzj/g7$b;", "emitters", "Lzj/ha;", "shoppingSortAndFilterOptionFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLzj/g7$d;Lzj/g7$a;Ljava/util/List;Ljava/util/List;Lzj/ha;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLzj/g7$d;Lzj/g7$a;Ljava/util/List;Ljava/util/List;Lzj/ha;)Lzj/g7;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "n", "e", "m", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "Z", "k", "()Z", "i", "j", "Lzj/g7$d;", "()Lzj/g7$d;", "l", "Lzj/g7$a;", "()Lzj/g7$a;", "Ljava/util/List;", "()Ljava/util/List;", "o", "Lzj/ha;", "()Lzj/ha;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.g7, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingSelectableFilterOption implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean selected;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean default;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final SelectAnalytics selectAnalytics;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final DeselectAnalytics deselectAnalytics;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final List<Receiver> receivers;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final List<Emitter> emitters;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields;

    /* compiled from: ShoppingSelectableFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/g7$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "Lzj/nd;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Lke/l;Lzj/nd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "Lzj/nd;", "()Lzj/nd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.g7$a, reason: from toString */
    public static final /* data */ class DeselectAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeMessages uisPrimeMessages;

        public DeselectAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics, @NotNull UisPrimeMessages uisPrimeMessages) {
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
            if (!(other instanceof DeselectAnalytics)) {
                return false;
            }
            DeselectAnalytics deselectAnalytics = (DeselectAnalytics) other;
            return Intrinsics.m123810e(this.__typename, deselectAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, deselectAnalytics.clientSideAnalytics) && Intrinsics.m123810e(this.uisPrimeMessages, deselectAnalytics.uisPrimeMessages);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "DeselectAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
        }
    }

    /* compiled from: ShoppingSelectableFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/g7$b;", "", "", "__typename", "Lzj/mc;", "sortAndFilterSignalEmitter", "<init>", "(Ljava/lang/String;Lzj/mc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/mc;", "()Lzj/mc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.g7$b, reason: from toString */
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

    /* compiled from: ShoppingSelectableFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/g7$c;", "", "", "__typename", "Lzj/vc;", "sortAndFilterSignalReceiver", "<init>", "(Ljava/lang/String;Lzj/vc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/vc;", "()Lzj/vc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.g7$c, reason: from toString */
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

    /* compiled from: ShoppingSelectableFilterOption.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/g7$d;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "Lzj/nd;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Lke/l;Lzj/nd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "Lzj/nd;", "()Lzj/nd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.g7$d, reason: from toString */
    public static final /* data */ class SelectAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeMessages uisPrimeMessages;

        public SelectAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics, @NotNull UisPrimeMessages uisPrimeMessages) {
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
            if (!(other instanceof SelectAnalytics)) {
                return false;
            }
            SelectAnalytics selectAnalytics = (SelectAnalytics) other;
            return Intrinsics.m123810e(this.__typename, selectAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, selectAnalytics.clientSideAnalytics) && Intrinsics.m123810e(this.uisPrimeMessages, selectAnalytics.uisPrimeMessages);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode()) * 31) + this.uisPrimeMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
        }
    }

    public ShoppingSelectableFilterOption(@NotNull String __typename, @NotNull String value, String str, String str2, boolean z14, boolean z15, boolean z16, @NotNull SelectAnalytics selectAnalytics, @NotNull DeselectAnalytics deselectAnalytics, List<Receiver> list, List<Emitter> list2, @NotNull ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(selectAnalytics, "selectAnalytics");
        Intrinsics.checkNotNullParameter(deselectAnalytics, "deselectAnalytics");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterOptionFields, "shoppingSortAndFilterOptionFields");
        this.__typename = __typename;
        this.value = value;
        this.description = str;
        this.accessibility = str2;
        this.selected = z14;
        this.disabled = z15;
        this.default = z16;
        this.selectAnalytics = selectAnalytics;
        this.deselectAnalytics = deselectAnalytics;
        this.receivers = list;
        this.emitters = list2;
        this.shoppingSortAndFilterOptionFields = shoppingSortAndFilterOptionFields;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingSelectableFilterOption m275361b(ShoppingSelectableFilterOption shoppingSelectableFilterOption, String str, String str2, String str3, String str4, boolean z14, boolean z15, boolean z16, SelectAnalytics selectAnalytics, DeselectAnalytics deselectAnalytics, List list, List list2, ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingSelectableFilterOption.__typename;
        }
        if ((i14 & 2) != 0) {
            str2 = shoppingSelectableFilterOption.value;
        }
        if ((i14 & 4) != 0) {
            str3 = shoppingSelectableFilterOption.description;
        }
        if ((i14 & 8) != 0) {
            str4 = shoppingSelectableFilterOption.accessibility;
        }
        if ((i14 & 16) != 0) {
            z14 = shoppingSelectableFilterOption.selected;
        }
        if ((i14 & 32) != 0) {
            z15 = shoppingSelectableFilterOption.disabled;
        }
        if ((i14 & 64) != 0) {
            z16 = shoppingSelectableFilterOption.default;
        }
        if ((i14 & 128) != 0) {
            selectAnalytics = shoppingSelectableFilterOption.selectAnalytics;
        }
        if ((i14 & 256) != 0) {
            deselectAnalytics = shoppingSelectableFilterOption.deselectAnalytics;
        }
        if ((i14 & 512) != 0) {
            list = shoppingSelectableFilterOption.receivers;
        }
        if ((i14 & 1024) != 0) {
            list2 = shoppingSelectableFilterOption.emitters;
        }
        if ((i14 & 2048) != 0) {
            shoppingSortAndFilterOptionFields = shoppingSelectableFilterOption.shoppingSortAndFilterOptionFields;
        }
        List list3 = list2;
        ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields2 = shoppingSortAndFilterOptionFields;
        DeselectAnalytics deselectAnalytics2 = deselectAnalytics;
        List list4 = list;
        boolean z17 = z16;
        SelectAnalytics selectAnalytics2 = selectAnalytics;
        boolean z18 = z14;
        boolean z19 = z15;
        return shoppingSelectableFilterOption.m275362a(str, str2, str3, str4, z18, z19, z17, selectAnalytics2, deselectAnalytics2, list4, list3, shoppingSortAndFilterOptionFields2);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingSelectableFilterOption m275362a(@NotNull String __typename, @NotNull String value, String description, String accessibility, boolean selected, boolean disabled, boolean z14, @NotNull SelectAnalytics selectAnalytics, @NotNull DeselectAnalytics deselectAnalytics, List<Receiver> receivers, List<Emitter> emitters, @NotNull ShoppingSortAndFilterOptionFields shoppingSortAndFilterOptionFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(selectAnalytics, "selectAnalytics");
        Intrinsics.checkNotNullParameter(deselectAnalytics, "deselectAnalytics");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterOptionFields, "shoppingSortAndFilterOptionFields");
        return new ShoppingSelectableFilterOption(__typename, value, description, accessibility, selected, disabled, z14, selectAnalytics, deselectAnalytics, receivers, emitters, shoppingSortAndFilterOptionFields);
    }

    /* renamed from: c, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getDefault() {
        return this.default;
    }

    /* renamed from: e, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingSelectableFilterOption)) {
            return false;
        }
        ShoppingSelectableFilterOption shoppingSelectableFilterOption = (ShoppingSelectableFilterOption) other;
        return Intrinsics.m123810e(this.__typename, shoppingSelectableFilterOption.__typename) && Intrinsics.m123810e(this.value, shoppingSelectableFilterOption.value) && Intrinsics.m123810e(this.description, shoppingSelectableFilterOption.description) && Intrinsics.m123810e(this.accessibility, shoppingSelectableFilterOption.accessibility) && this.selected == shoppingSelectableFilterOption.selected && this.disabled == shoppingSelectableFilterOption.disabled && this.default == shoppingSelectableFilterOption.default && Intrinsics.m123810e(this.selectAnalytics, shoppingSelectableFilterOption.selectAnalytics) && Intrinsics.m123810e(this.deselectAnalytics, shoppingSelectableFilterOption.deselectAnalytics) && Intrinsics.m123810e(this.receivers, shoppingSelectableFilterOption.receivers) && Intrinsics.m123810e(this.emitters, shoppingSelectableFilterOption.emitters) && Intrinsics.m123810e(this.shoppingSortAndFilterOptionFields, shoppingSelectableFilterOption.shoppingSortAndFilterOptionFields);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final DeselectAnalytics getDeselectAnalytics() {
        return this.deselectAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: h */
    public final List<Emitter> m275368h() {
        return this.emitters;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.value.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibility;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.disabled)) * 31) + Boolean.hashCode(this.default)) * 31) + this.selectAnalytics.hashCode()) * 31) + this.deselectAnalytics.hashCode()) * 31;
        List<Receiver> list = this.receivers;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Emitter> list2 = this.emitters;
        return ((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.shoppingSortAndFilterOptionFields.hashCode();
    }

    /* renamed from: i */
    public final List<Receiver> m275369i() {
        return this.receivers;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final SelectAnalytics getSelectAnalytics() {
        return this.selectAnalytics;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final ShoppingSortAndFilterOptionFields getShoppingSortAndFilterOptionFields() {
        return this.shoppingSortAndFilterOptionFields;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "ShoppingSelectableFilterOption(__typename=" + this.__typename + ", value=" + this.value + ", description=" + this.description + ", accessibility=" + this.accessibility + ", selected=" + this.selected + ", disabled=" + this.disabled + ", default=" + this.default + ", selectAnalytics=" + this.selectAnalytics + ", deselectAnalytics=" + this.deselectAnalytics + ", receivers=" + this.receivers + ", emitters=" + this.emitters + ", shoppingSortAndFilterOptionFields=" + this.shoppingSortAndFilterOptionFields + ")";
    }
}
