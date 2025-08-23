package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingStepInputField.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0005 \u001d,\u0011!BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010Jj\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b \u0010(R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b\u001d\u0010(R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+¨\u0006-"}, m122960d2 = {"Lzj/pb;", "Lma/m0;", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "stepInputId", "Lzj/pb$e;", "stepInput", "", "Lzj/pb$d;", "receivers", "Lzj/pb$b;", "emitters", "Lzj/d9;", "shoppingSortAndFilterCommonFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lzj/pb$e;Ljava/util/List;Ljava/util/List;Lzj/d9;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lzj/pb$e;Ljava/util/List;Ljava/util/List;Lzj/d9;)Lzj/pb;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "i", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "h", "g", "Lzj/pb$e;", "()Lzj/pb$e;", "Ljava/util/List;", "()Ljava/util/List;", "j", "Lzj/d9;", "()Lzj/d9;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.pb, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingStepInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String stepInputId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final StepInput stepInput;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Receiver> receivers;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Emitter> emitters;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields;

    /* compiled from: ShoppingStepInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/pb$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.pb$a, reason: from toString */
    public static final /* data */ class DecreaseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DecreaseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof DecreaseAnalytics)) {
                return false;
            }
            DecreaseAnalytics decreaseAnalytics = (DecreaseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, decreaseAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, decreaseAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DecreaseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ShoppingStepInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/pb$b;", "", "", "__typename", "Lzj/mc;", "sortAndFilterSignalEmitter", "<init>", "(Ljava/lang/String;Lzj/mc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/mc;", "()Lzj/mc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.pb$b, reason: from toString */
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

    /* compiled from: ShoppingStepInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/pb$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.pb$c, reason: from toString */
    public static final /* data */ class IncreaseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public IncreaseAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof IncreaseAnalytics)) {
                return false;
            }
            IncreaseAnalytics increaseAnalytics = (IncreaseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, increaseAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, increaseAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "IncreaseAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ShoppingStepInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/pb$d;", "", "", "__typename", "Lzj/vc;", "sortAndFilterSignalReceiver", "<init>", "(Ljava/lang/String;Lzj/vc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/vc;", "()Lzj/vc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.pb$d, reason: from toString */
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

    /* compiled from: ShoppingStepInputField.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010Jx\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b$\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b%\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b)\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b*\u0010\u0014R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010\u0016¨\u0006-"}, m122960d2 = {"Lzj/pb$e;", "", "Lzj/pb$a;", "decreaseAnalytics", "", "decreaseText", "Lzj/pb$c;", "increaseAnalytics", "increaseText", PillElement.JSON_PROPERTY_LABEL, "", "max", "min", "subLabel", "value", "<init>", "(Lzj/pb$a;Ljava/lang/String;Lzj/pb$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/pb$a;Ljava/lang/String;Lzj/pb$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)Lzj/pb$e;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lzj/pb$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/pb$a;", "b", "Ljava/lang/String;", "d", "Lzj/pb$c;", "e", "()Lzj/pb$c;", PhoneLaunchActivity.TAG, "g", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "i", "j", "I", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.pb$e, reason: from toString */
    public static final /* data */ class StepInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final DecreaseAnalytics decreaseAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String decreaseText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final IncreaseAnalytics increaseAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String increaseText;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Integer max;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Integer min;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String subLabel;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int value;

        public StepInput(DecreaseAnalytics decreaseAnalytics, String str, IncreaseAnalytics increaseAnalytics, String str2, @NotNull String label, Integer num, Integer num2, String str3, int i14) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.decreaseAnalytics = decreaseAnalytics;
            this.decreaseText = str;
            this.increaseAnalytics = increaseAnalytics;
            this.increaseText = str2;
            this.label = label;
            this.max = num;
            this.min = num2;
            this.subLabel = str3;
            this.value = i14;
        }

        /* renamed from: b */
        public static /* synthetic */ StepInput m275907b(StepInput stepInput, DecreaseAnalytics decreaseAnalytics, String str, IncreaseAnalytics increaseAnalytics, String str2, String str3, Integer num, Integer num2, String str4, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                decreaseAnalytics = stepInput.decreaseAnalytics;
            }
            if ((i15 & 2) != 0) {
                str = stepInput.decreaseText;
            }
            if ((i15 & 4) != 0) {
                increaseAnalytics = stepInput.increaseAnalytics;
            }
            if ((i15 & 8) != 0) {
                str2 = stepInput.increaseText;
            }
            if ((i15 & 16) != 0) {
                str3 = stepInput.label;
            }
            if ((i15 & 32) != 0) {
                num = stepInput.max;
            }
            if ((i15 & 64) != 0) {
                num2 = stepInput.min;
            }
            if ((i15 & 128) != 0) {
                str4 = stepInput.subLabel;
            }
            if ((i15 & 256) != 0) {
                i14 = stepInput.value;
            }
            String str5 = str4;
            int i16 = i14;
            Integer num3 = num;
            Integer num4 = num2;
            String str6 = str3;
            IncreaseAnalytics increaseAnalytics2 = increaseAnalytics;
            return stepInput.m275908a(decreaseAnalytics, str, increaseAnalytics2, str2, str6, num3, num4, str5, i16);
        }

        @NotNull
        /* renamed from: a */
        public final StepInput m275908a(DecreaseAnalytics decreaseAnalytics, String decreaseText, IncreaseAnalytics increaseAnalytics, String increaseText, @NotNull String label, Integer max, Integer min, String subLabel, int value) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new StepInput(decreaseAnalytics, decreaseText, increaseAnalytics, increaseText, label, max, min, subLabel, value);
        }

        /* renamed from: c, reason: from getter */
        public final DecreaseAnalytics getDecreaseAnalytics() {
            return this.decreaseAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final String getDecreaseText() {
            return this.decreaseText;
        }

        /* renamed from: e, reason: from getter */
        public final IncreaseAnalytics getIncreaseAnalytics() {
            return this.increaseAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepInput)) {
                return false;
            }
            StepInput stepInput = (StepInput) other;
            return Intrinsics.m123810e(this.decreaseAnalytics, stepInput.decreaseAnalytics) && Intrinsics.m123810e(this.decreaseText, stepInput.decreaseText) && Intrinsics.m123810e(this.increaseAnalytics, stepInput.increaseAnalytics) && Intrinsics.m123810e(this.increaseText, stepInput.increaseText) && Intrinsics.m123810e(this.label, stepInput.label) && Intrinsics.m123810e(this.max, stepInput.max) && Intrinsics.m123810e(this.min, stepInput.min) && Intrinsics.m123810e(this.subLabel, stepInput.subLabel) && this.value == stepInput.value;
        }

        /* renamed from: f, reason: from getter */
        public final String getIncreaseText() {
            return this.increaseText;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: h, reason: from getter */
        public final Integer getMax() {
            return this.max;
        }

        public int hashCode() {
            DecreaseAnalytics decreaseAnalytics = this.decreaseAnalytics;
            int iHashCode = (decreaseAnalytics == null ? 0 : decreaseAnalytics.hashCode()) * 31;
            String str = this.decreaseText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            IncreaseAnalytics increaseAnalytics = this.increaseAnalytics;
            int iHashCode3 = (iHashCode2 + (increaseAnalytics == null ? 0 : increaseAnalytics.hashCode())) * 31;
            String str2 = this.increaseText;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.label.hashCode()) * 31;
            Integer num = this.max;
            int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.min;
            int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str3 = this.subLabel;
            return ((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.value);
        }

        /* renamed from: i, reason: from getter */
        public final Integer getMin() {
            return this.min;
        }

        /* renamed from: j, reason: from getter */
        public final String getSubLabel() {
            return this.subLabel;
        }

        /* renamed from: k, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        @NotNull
        public String toString() {
            return "StepInput(decreaseAnalytics=" + this.decreaseAnalytics + ", decreaseText=" + this.decreaseText + ", increaseAnalytics=" + this.increaseAnalytics + ", increaseText=" + this.increaseText + ", label=" + this.label + ", max=" + this.max + ", min=" + this.min + ", subLabel=" + this.subLabel + ", value=" + this.value + ")";
        }
    }

    public ShoppingStepInputField(@NotNull String __typename, String str, String str2, @NotNull StepInput stepInput, List<Receiver> list, List<Emitter> list2, @NotNull ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(stepInput, "stepInput");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterCommonFields, "shoppingSortAndFilterCommonFields");
        this.__typename = __typename;
        this.accessibility = str;
        this.stepInputId = str2;
        this.stepInput = stepInput;
        this.receivers = list;
        this.emitters = list2;
        this.shoppingSortAndFilterCommonFields = shoppingSortAndFilterCommonFields;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingStepInputField m275890b(ShoppingStepInputField shoppingStepInputField, String str, String str2, String str3, StepInput stepInput, List list, List list2, ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingStepInputField.__typename;
        }
        if ((i14 & 2) != 0) {
            str2 = shoppingStepInputField.accessibility;
        }
        if ((i14 & 4) != 0) {
            str3 = shoppingStepInputField.stepInputId;
        }
        if ((i14 & 8) != 0) {
            stepInput = shoppingStepInputField.stepInput;
        }
        if ((i14 & 16) != 0) {
            list = shoppingStepInputField.receivers;
        }
        if ((i14 & 32) != 0) {
            list2 = shoppingStepInputField.emitters;
        }
        if ((i14 & 64) != 0) {
            shoppingSortAndFilterCommonFields = shoppingStepInputField.shoppingSortAndFilterCommonFields;
        }
        List list3 = list2;
        ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields2 = shoppingSortAndFilterCommonFields;
        List list4 = list;
        String str4 = str3;
        return shoppingStepInputField.m275891a(str, str2, str4, stepInput, list4, list3, shoppingSortAndFilterCommonFields2);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingStepInputField m275891a(@NotNull String __typename, String accessibility, String stepInputId, @NotNull StepInput stepInput, List<Receiver> receivers, List<Emitter> emitters, @NotNull ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(stepInput, "stepInput");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterCommonFields, "shoppingSortAndFilterCommonFields");
        return new ShoppingStepInputField(__typename, accessibility, stepInputId, stepInput, receivers, emitters, shoppingSortAndFilterCommonFields);
    }

    /* renamed from: c, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: d */
    public final List<Emitter> m275893d() {
        return this.emitters;
    }

    /* renamed from: e */
    public final List<Receiver> m275894e() {
        return this.receivers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingStepInputField)) {
            return false;
        }
        ShoppingStepInputField shoppingStepInputField = (ShoppingStepInputField) other;
        return Intrinsics.m123810e(this.__typename, shoppingStepInputField.__typename) && Intrinsics.m123810e(this.accessibility, shoppingStepInputField.accessibility) && Intrinsics.m123810e(this.stepInputId, shoppingStepInputField.stepInputId) && Intrinsics.m123810e(this.stepInput, shoppingStepInputField.stepInput) && Intrinsics.m123810e(this.receivers, shoppingStepInputField.receivers) && Intrinsics.m123810e(this.emitters, shoppingStepInputField.emitters) && Intrinsics.m123810e(this.shoppingSortAndFilterCommonFields, shoppingStepInputField.shoppingSortAndFilterCommonFields);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final ShoppingSortAndFilterCommonFields getShoppingSortAndFilterCommonFields() {
        return this.shoppingSortAndFilterCommonFields;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final StepInput getStepInput() {
        return this.stepInput;
    }

    /* renamed from: h, reason: from getter */
    public final String getStepInputId() {
        return this.stepInputId;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.stepInputId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.stepInput.hashCode()) * 31;
        List<Receiver> list = this.receivers;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Emitter> list2 = this.emitters;
        return ((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.shoppingSortAndFilterCommonFields.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "ShoppingStepInputField(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", stepInputId=" + this.stepInputId + ", stepInput=" + this.stepInput + ", receivers=" + this.receivers + ", emitters=" + this.emitters + ", shoppingSortAndFilterCommonFields=" + this.shoppingSortAndFilterCommonFields + ")";
    }
}
