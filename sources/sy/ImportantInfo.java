package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImportantInfo.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lsy/r3;", "Lma/m0;", "Lsy/r3$b;", "propertyContentSectionGroups", "<init>", "(Lsy/r3$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lsy/r3$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/r3$b;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.r3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class ImportantInfo implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertyContentSectionGroups propertyContentSectionGroups;

    /* compiled from: ImportantInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/r3$a;", "", "", "__typename", "Lsy/hh;", "propertyContentSectionGroup", "<init>", "(Ljava/lang/String;Lsy/hh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/hh;", "()Lsy/hh;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.r3$a, reason: from toString */
    public static final /* data */ class ImportantInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyContentSectionGroup propertyContentSectionGroup;

        public ImportantInfo(@NotNull String __typename, @NotNull PropertyContentSectionGroup propertyContentSectionGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyContentSectionGroup, "propertyContentSectionGroup");
            this.__typename = __typename;
            this.propertyContentSectionGroup = propertyContentSectionGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyContentSectionGroup getPropertyContentSectionGroup() {
            return this.propertyContentSectionGroup;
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
            if (!(other instanceof ImportantInfo)) {
                return false;
            }
            ImportantInfo importantInfo = (ImportantInfo) other;
            return Intrinsics.m123810e(this.__typename, importantInfo.__typename) && Intrinsics.m123810e(this.propertyContentSectionGroup, importantInfo.propertyContentSectionGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyContentSectionGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImportantInfo(__typename=" + this.__typename + ", propertyContentSectionGroup=" + this.propertyContentSectionGroup + ")";
        }
    }

    /* compiled from: ImportantInfo.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/r3$b;", "", "Lsy/r3$a;", "importantInfo", "<init>", "(Lsy/r3$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/r3$a;", "()Lsy/r3$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.r3$b, reason: from toString */
    public static final /* data */ class PropertyContentSectionGroups {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ImportantInfo importantInfo;

        public PropertyContentSectionGroups(ImportantInfo importantInfo) {
            this.importantInfo = importantInfo;
        }

        /* renamed from: a, reason: from getter */
        public final ImportantInfo getImportantInfo() {
            return this.importantInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyContentSectionGroups) && Intrinsics.m123810e(this.importantInfo, ((PropertyContentSectionGroups) other).importantInfo);
        }

        public int hashCode() {
            ImportantInfo importantInfo = this.importantInfo;
            if (importantInfo == null) {
                return 0;
            }
            return importantInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyContentSectionGroups(importantInfo=" + this.importantInfo + ")";
        }
    }

    public ImportantInfo(@NotNull PropertyContentSectionGroups propertyContentSectionGroups) {
        Intrinsics.checkNotNullParameter(propertyContentSectionGroups, "propertyContentSectionGroups");
        this.propertyContentSectionGroups = propertyContentSectionGroups;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PropertyContentSectionGroups getPropertyContentSectionGroups() {
        return this.propertyContentSectionGroups;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ImportantInfo) && Intrinsics.m123810e(this.propertyContentSectionGroups, ((ImportantInfo) other).propertyContentSectionGroups);
    }

    public int hashCode() {
        return this.propertyContentSectionGroups.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImportantInfo(propertyContentSectionGroups=" + this.propertyContentSectionGroups + ")";
    }
}
