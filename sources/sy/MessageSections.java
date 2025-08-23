package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageSections.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0014\u0016\u0017B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lsy/q9;", "Lma/m0;", "", "Lsy/q9$a;", "messageSections", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.q9, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class MessageSections implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<MessageSection> messageSections;

    /* compiled from: MessageSections.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsy/q9$a;", "", "Lsy/q9$b;", "primaryInfo", "Lsy/q9$c;", "secondaryInfo", "<init>", "(Lsy/q9$b;Lsy/q9$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/q9$b;", "()Lsy/q9$b;", "b", "Lsy/q9$c;", "()Lsy/q9$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.q9$a, reason: from toString */
    public static final /* data */ class MessageSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrimaryInfo primaryInfo;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SecondaryInfo secondaryInfo;

        public MessageSection(@NotNull PrimaryInfo primaryInfo, @NotNull SecondaryInfo secondaryInfo) {
            Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
            Intrinsics.checkNotNullParameter(secondaryInfo, "secondaryInfo");
            this.primaryInfo = primaryInfo;
            this.secondaryInfo = secondaryInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrimaryInfo getPrimaryInfo() {
            return this.primaryInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final SecondaryInfo getSecondaryInfo() {
            return this.secondaryInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageSection)) {
                return false;
            }
            MessageSection messageSection = (MessageSection) other;
            return Intrinsics.m123810e(this.primaryInfo, messageSection.primaryInfo) && Intrinsics.m123810e(this.secondaryInfo, messageSection.secondaryInfo);
        }

        public int hashCode() {
            return (this.primaryInfo.hashCode() * 31) + this.secondaryInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "MessageSection(primaryInfo=" + this.primaryInfo + ", secondaryInfo=" + this.secondaryInfo + ")";
        }
    }

    /* compiled from: MessageSections.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/q9$b;", "", "", "__typename", "Lsy/ie;", "primaryInfo", "<init>", "(Ljava/lang/String;Lsy/ie;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/ie;", "()Lsy/ie;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.q9$b, reason: from toString */
    public static final /* data */ class PrimaryInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.PrimaryInfo primaryInfo;

        public PrimaryInfo(@NotNull String __typename, @NotNull sy.PrimaryInfo primaryInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
            this.__typename = __typename;
            this.primaryInfo = primaryInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.PrimaryInfo getPrimaryInfo() {
            return this.primaryInfo;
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
            if (!(other instanceof PrimaryInfo)) {
                return false;
            }
            PrimaryInfo primaryInfo = (PrimaryInfo) other;
            return Intrinsics.m123810e(this.__typename, primaryInfo.__typename) && Intrinsics.m123810e(this.primaryInfo, primaryInfo.primaryInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.primaryInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryInfo(__typename=" + this.__typename + ", primaryInfo=" + this.primaryInfo + ")";
        }
    }

    /* compiled from: MessageSections.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/q9$c;", "", "", "__typename", "Lsy/qw;", "secondaryInfo", "<init>", "(Ljava/lang/String;Lsy/qw;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/qw;", "()Lsy/qw;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.q9$c, reason: from toString */
    public static final /* data */ class SecondaryInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.SecondaryInfo secondaryInfo;

        public SecondaryInfo(@NotNull String __typename, @NotNull sy.SecondaryInfo secondaryInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(secondaryInfo, "secondaryInfo");
            this.__typename = __typename;
            this.secondaryInfo = secondaryInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.SecondaryInfo getSecondaryInfo() {
            return this.secondaryInfo;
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
            if (!(other instanceof SecondaryInfo)) {
                return false;
            }
            SecondaryInfo secondaryInfo = (SecondaryInfo) other;
            return Intrinsics.m123810e(this.__typename, secondaryInfo.__typename) && Intrinsics.m123810e(this.secondaryInfo, secondaryInfo.secondaryInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.secondaryInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryInfo(__typename=" + this.__typename + ", secondaryInfo=" + this.secondaryInfo + ")";
        }
    }

    public MessageSections(@NotNull List<MessageSection> messageSections) {
        Intrinsics.checkNotNullParameter(messageSections, "messageSections");
        this.messageSections = messageSections;
    }

    @NotNull
    /* renamed from: a */
    public final List<MessageSection> m221587a() {
        return this.messageSections;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MessageSections) && Intrinsics.m123810e(this.messageSections, ((MessageSections) other).messageSections);
    }

    public int hashCode() {
        return this.messageSections.hashCode();
    }

    @NotNull
    public String toString() {
        return "MessageSections(messageSections=" + this.messageSections + ")";
    }
}
