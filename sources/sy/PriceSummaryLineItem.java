package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;

/* compiled from: PriceSummaryLineItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u0015\u001b\u001c\u0017\u0019\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lsy/ae;", "Lma/m0;", "Lsy/ae$a;", "name", "Lsy/ae$f;", "value", "<init>", "(Lsy/ae$a;Lsy/ae$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/ae$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/ae$a;", "e", "Lsy/ae$f;", "b", "()Lsy/ae$f;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.ae, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PriceSummaryLineItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Name name;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Value value;

    /* compiled from: PriceSummaryLineItem.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\rR(\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u001c¨\u0006!"}, m122960d2 = {"Lsy/ae$a;", "", "", "primary", "", "secondary", "Lsy/ae$c;", "primaryMessage", "Lsy/ae$e;", "secondaryMessages", "<init>", "(Ljava/lang/String;Ljava/util/List;Lsy/ae$c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPrimary$annotations", "()V", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "getSecondary$annotations", "Lsy/ae$c;", "()Lsy/ae$c;", "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ae$a, reason: from toString */
    public static final /* data */ class Name {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> secondary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrimaryMessage primaryMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<SecondaryMessage> secondaryMessages;

        public Name(@NotNull String primary, List<String> list, @NotNull PrimaryMessage primaryMessage, List<SecondaryMessage> list2) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(primaryMessage, "primaryMessage");
            this.primary = primary;
            this.secondary = list;
            this.primaryMessage = primaryMessage;
            this.secondaryMessages = list2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PrimaryMessage getPrimaryMessage() {
            return this.primaryMessage;
        }

        /* renamed from: c */
        public final List<String> m219191c() {
            return this.secondary;
        }

        /* renamed from: d */
        public final List<SecondaryMessage> m219192d() {
            return this.secondaryMessages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Name)) {
                return false;
            }
            Name name = (Name) other;
            return Intrinsics.m123810e(this.primary, name.primary) && Intrinsics.m123810e(this.secondary, name.secondary) && Intrinsics.m123810e(this.primaryMessage, name.primaryMessage) && Intrinsics.m123810e(this.secondaryMessages, name.secondaryMessages);
        }

        public int hashCode() {
            int iHashCode = this.primary.hashCode() * 31;
            List<String> list = this.secondary;
            int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.primaryMessage.hashCode()) * 31;
            List<SecondaryMessage> list2 = this.secondaryMessages;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Name(primary=" + this.primary + ", secondary=" + this.secondary + ", primaryMessage=" + this.primaryMessage + ", secondaryMessages=" + this.secondaryMessages + ")";
        }
    }

    /* compiled from: PriceSummaryLineItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ae$b;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ae$b, reason: from toString */
    public static final /* data */ class PrimaryMessage1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public PrimaryMessage1(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof PrimaryMessage1)) {
                return false;
            }
            PrimaryMessage1 primaryMessage1 = (PrimaryMessage1) other;
            return Intrinsics.m123810e(this.__typename, primaryMessage1.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, primaryMessage1.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryMessage1(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: PriceSummaryLineItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ae$c;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ae$c, reason: from toString */
    public static final /* data */ class PrimaryMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public PrimaryMessage(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof PrimaryMessage)) {
                return false;
            }
            PrimaryMessage primaryMessage = (PrimaryMessage) other;
            return Intrinsics.m123810e(this.__typename, primaryMessage.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, primaryMessage.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryMessage(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: PriceSummaryLineItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ae$d;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ae$d, reason: from toString */
    public static final /* data */ class SecondaryMessage1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public SecondaryMessage1(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof SecondaryMessage1)) {
                return false;
            }
            SecondaryMessage1 secondaryMessage1 = (SecondaryMessage1) other;
            return Intrinsics.m123810e(this.__typename, secondaryMessage1.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, secondaryMessage1.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryMessage1(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: PriceSummaryLineItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/ae$e;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ae$e, reason: from toString */
    public static final /* data */ class SecondaryMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public SecondaryMessage(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof SecondaryMessage)) {
                return false;
            }
            SecondaryMessage secondaryMessage = (SecondaryMessage) other;
            return Intrinsics.m123810e(this.__typename, secondaryMessage.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, secondaryMessage.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryMessage(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: PriceSummaryLineItem.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\rR(\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u001c¨\u0006!"}, m122960d2 = {"Lsy/ae$f;", "", "", "primary", "", "secondary", "Lsy/ae$b;", "primaryMessage", "Lsy/ae$d;", "secondaryMessages", "<init>", "(Ljava/lang/String;Ljava/util/List;Lsy/ae$b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPrimary$annotations", "()V", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "getSecondary$annotations", "Lsy/ae$b;", "()Lsy/ae$b;", "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.ae$f, reason: from toString */
    public static final /* data */ class Value {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> secondary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrimaryMessage1 primaryMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<SecondaryMessage1> secondaryMessages;

        public Value(@NotNull String primary, List<String> list, @NotNull PrimaryMessage1 primaryMessage, List<SecondaryMessage1> list2) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(primaryMessage, "primaryMessage");
            this.primary = primary;
            this.secondary = list;
            this.primaryMessage = primaryMessage;
            this.secondaryMessages = list2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PrimaryMessage1 getPrimaryMessage() {
            return this.primaryMessage;
        }

        /* renamed from: c */
        public final List<String> m219203c() {
            return this.secondary;
        }

        /* renamed from: d */
        public final List<SecondaryMessage1> m219204d() {
            return this.secondaryMessages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Value)) {
                return false;
            }
            Value value = (Value) other;
            return Intrinsics.m123810e(this.primary, value.primary) && Intrinsics.m123810e(this.secondary, value.secondary) && Intrinsics.m123810e(this.primaryMessage, value.primaryMessage) && Intrinsics.m123810e(this.secondaryMessages, value.secondaryMessages);
        }

        public int hashCode() {
            int iHashCode = this.primary.hashCode() * 31;
            List<String> list = this.secondary;
            int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.primaryMessage.hashCode()) * 31;
            List<SecondaryMessage1> list2 = this.secondaryMessages;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Value(primary=" + this.primary + ", secondary=" + this.secondary + ", primaryMessage=" + this.primaryMessage + ", secondaryMessages=" + this.secondaryMessages + ")";
        }
    }

    public PriceSummaryLineItem(@NotNull Name name, @NotNull Value value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Name getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Value getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceSummaryLineItem)) {
            return false;
        }
        PriceSummaryLineItem priceSummaryLineItem = (PriceSummaryLineItem) other;
        return Intrinsics.m123810e(this.name, priceSummaryLineItem.name) && Intrinsics.m123810e(this.value, priceSummaryLineItem.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceSummaryLineItem(name=" + this.name + ", value=" + this.value + ")";
    }
}
