package p737xe;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalPayloadSharedType.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0018\u001cB7\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u0016\u0010\r¨\u0006 "}, m122960d2 = {"Lxe/n2;", "Lma/m0;", "", "Lxe/n2$a;", Key.METADATA, "", "publisherModule", "Lxe/n2$b;", "signalDetails", "signalUrn", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe.n2, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class UISignalPayloadSharedType implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Metadatum> metadata;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String publisherModule;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<SignalDetail> signalDetails;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String signalUrn;

    /* compiled from: UISignalPayloadSharedType.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxe/n2$a;", "", "", "__typename", "Lxe/a;", "graphQLPair", "<init>", "(Ljava/lang/String;Lxe/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/a;", "()Lxe/a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.n2$a, reason: from toString */
    public static final /* data */ class Metadatum {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final GraphQLPair graphQLPair;

        public Metadatum(@NotNull String __typename, @NotNull GraphQLPair graphQLPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(graphQLPair, "graphQLPair");
            this.__typename = __typename;
            this.graphQLPair = graphQLPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GraphQLPair getGraphQLPair() {
            return this.graphQLPair;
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
            if (!(other instanceof Metadatum)) {
                return false;
            }
            Metadatum metadatum = (Metadatum) other;
            return Intrinsics.m123810e(this.__typename, metadatum.__typename) && Intrinsics.m123810e(this.graphQLPair, metadatum.graphQLPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.graphQLPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "Metadatum(__typename=" + this.__typename + ", graphQLPair=" + this.graphQLPair + ")";
        }
    }

    /* compiled from: UISignalPayloadSharedType.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxe/n2$b;", "", "", "__typename", "Lxe/u2;", "uISignalSummary", "<init>", "(Ljava/lang/String;Lxe/u2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/u2;", "()Lxe/u2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe.n2$b, reason: from toString */
    public static final /* data */ class SignalDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UISignalSummary uISignalSummary;

        public SignalDetail(@NotNull String __typename, @NotNull UISignalSummary uISignalSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSummary, "uISignalSummary");
            this.__typename = __typename;
            this.uISignalSummary = uISignalSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UISignalSummary getUISignalSummary() {
            return this.uISignalSummary;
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
            if (!(other instanceof SignalDetail)) {
                return false;
            }
            SignalDetail signalDetail = (SignalDetail) other;
            return Intrinsics.m123810e(this.__typename, signalDetail.__typename) && Intrinsics.m123810e(this.uISignalSummary, signalDetail.uISignalSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISignalSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignalDetail(__typename=" + this.__typename + ", uISignalSummary=" + this.uISignalSummary + ")";
        }
    }

    public UISignalPayloadSharedType(List<Metadatum> list, @NotNull String publisherModule, List<SignalDetail> list2, @NotNull String signalUrn) {
        Intrinsics.checkNotNullParameter(publisherModule, "publisherModule");
        Intrinsics.checkNotNullParameter(signalUrn, "signalUrn");
        this.metadata = list;
        this.publisherModule = publisherModule;
        this.signalDetails = list2;
        this.signalUrn = signalUrn;
    }

    /* renamed from: a */
    public final List<Metadatum> m260700a() {
        return this.metadata;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPublisherModule() {
        return this.publisherModule;
    }

    /* renamed from: c */
    public final List<SignalDetail> m260702c() {
        return this.signalDetails;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSignalUrn() {
        return this.signalUrn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISignalPayloadSharedType)) {
            return false;
        }
        UISignalPayloadSharedType uISignalPayloadSharedType = (UISignalPayloadSharedType) other;
        return Intrinsics.m123810e(this.metadata, uISignalPayloadSharedType.metadata) && Intrinsics.m123810e(this.publisherModule, uISignalPayloadSharedType.publisherModule) && Intrinsics.m123810e(this.signalDetails, uISignalPayloadSharedType.signalDetails) && Intrinsics.m123810e(this.signalUrn, uISignalPayloadSharedType.signalUrn);
    }

    public int hashCode() {
        List<Metadatum> list = this.metadata;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.publisherModule.hashCode()) * 31;
        List<SignalDetail> list2 = this.signalDetails;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.signalUrn.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISignalPayloadSharedType(metadata=" + this.metadata + ", publisherModule=" + this.publisherModule + ", signalDetails=" + this.signalDetails + ", signalUrn=" + this.signalUrn + ")";
    }
}
