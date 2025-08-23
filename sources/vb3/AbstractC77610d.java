package vb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSBadgeType.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0006\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lvb3/d;", "", "Lvb3/c;", "theme", "<init>", "(Lvb3/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lvb3/c;", "()Lvb3/c;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lvb3/d$a;", "Lvb3/d$b;", "Lvb3/d$c;", "Lvb3/d$d;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vb3.d */
/* loaded from: classes7.dex */
public abstract class AbstractC77610d {

    /* renamed from: b */
    public static final int f316499b = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC77609c theme;

    /* compiled from: EGDSBadgeType.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lvb3/d$a;", "Lvb3/d;", "Lvb3/e;", "loyaltyTheme", "Lvb3/b;", "size", "<init>", "(Lvb3/e;Lvb3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvb3/e;", "getLoyaltyTheme", "()Lvb3/e;", "d", "Lvb3/b;", "b", "()Lvb3/b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.d$a, reason: from toString */
    public static final /* data */ class Loyalty extends AbstractC77610d {

        /* renamed from: e */
        public static final int f316501e = 0;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC77611e loyaltyTheme;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC77608b size;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loyalty(@NotNull EnumC77611e loyaltyTheme, @NotNull EnumC77608b size) {
            super(loyaltyTheme.getTheme(), null);
            Intrinsics.checkNotNullParameter(loyaltyTheme, "loyaltyTheme");
            Intrinsics.checkNotNullParameter(size, "size");
            this.loyaltyTheme = loyaltyTheme;
            this.size = size;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC77608b getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loyalty)) {
                return false;
            }
            Loyalty loyalty = (Loyalty) other;
            return this.loyaltyTheme == loyalty.loyaltyTheme && this.size == loyalty.size;
        }

        public int hashCode() {
            return (this.loyaltyTheme.hashCode() * 31) + this.size.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loyalty(loyaltyTheme=" + this.loyaltyTheme + ", size=" + this.size + ")";
        }
    }

    /* compiled from: EGDSBadgeType.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lvb3/d$b;", "Lvb3/d;", "Lvb3/f;", "notificationTheme", "Lvb3/a;", "notificationType", "<init>", "(Lvb3/f;Lvb3/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvb3/f;", "b", "()Lvb3/f;", "d", "Lvb3/a;", "()Lvb3/a;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.d$b, reason: from toString */
    public static final /* data */ class Notification extends AbstractC77610d {

        /* renamed from: e */
        public static final int f316504e = 0;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC77612f notificationTheme;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC77607a notificationType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Notification(@NotNull AbstractC77612f notificationTheme, @NotNull AbstractC77607a notificationType) {
            super(notificationTheme.getTheme(), null);
            Intrinsics.checkNotNullParameter(notificationTheme, "notificationTheme");
            Intrinsics.checkNotNullParameter(notificationType, "notificationType");
            this.notificationTheme = notificationTheme;
            this.notificationType = notificationType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final AbstractC77612f getNotificationTheme() {
            return this.notificationTheme;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final AbstractC77607a getNotificationType() {
            return this.notificationType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Notification)) {
                return false;
            }
            Notification notification = (Notification) other;
            return Intrinsics.m123810e(this.notificationTheme, notification.notificationTheme) && Intrinsics.m123810e(this.notificationType, notification.notificationType);
        }

        public int hashCode() {
            return (this.notificationTheme.hashCode() * 31) + this.notificationType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Notification(notificationTheme=" + this.notificationTheme + ", notificationType=" + this.notificationType + ")";
        }
    }

    /* compiled from: EGDSBadgeType.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lvb3/d$c;", "Lvb3/d;", "Lvb3/h;", "programTheme", "<init>", "(Lvb3/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvb3/h;", "getProgramTheme", "()Lvb3/h;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.d$c, reason: from toString */
    public static final /* data */ class Program extends AbstractC77610d {

        /* renamed from: d */
        public static final int f316507d = 0;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC77614h programTheme;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Program(@NotNull EnumC77614h programTheme) {
            super(programTheme.getTheme(), null);
            Intrinsics.checkNotNullParameter(programTheme, "programTheme");
            this.programTheme = programTheme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Program) && this.programTheme == ((Program) other).programTheme;
        }

        public int hashCode() {
            return this.programTheme.hashCode();
        }

        @NotNull
        public String toString() {
            return "Program(programTheme=" + this.programTheme + ")";
        }
    }

    /* compiled from: EGDSBadgeType.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lvb3/d$d;", "Lvb3/d;", "Lvb3/i;", "standardTheme", "Lvb3/b;", "size", "<init>", "(Lvb3/i;Lvb3/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvb3/i;", "getStandardTheme", "()Lvb3/i;", "d", "Lvb3/b;", "b", "()Lvb3/b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: vb3.d$d, reason: from toString */
    public static final /* data */ class Standard extends AbstractC77610d {

        /* renamed from: e */
        public static final int f316509e = 0;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC77615i standardTheme;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC77608b size;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Standard(@NotNull EnumC77615i standardTheme, @NotNull EnumC77608b size) {
            super(standardTheme.getTheme(), null);
            Intrinsics.checkNotNullParameter(standardTheme, "standardTheme");
            Intrinsics.checkNotNullParameter(size, "size");
            this.standardTheme = standardTheme;
            this.size = size;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC77608b getSize() {
            return this.size;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Standard)) {
                return false;
            }
            Standard standard = (Standard) other;
            return this.standardTheme == standard.standardTheme && this.size == standard.size;
        }

        public int hashCode() {
            return (this.standardTheme.hashCode() * 31) + this.size.hashCode();
        }

        @NotNull
        public String toString() {
            return "Standard(standardTheme=" + this.standardTheme + ", size=" + this.size + ")";
        }
    }

    public /* synthetic */ AbstractC77610d(EnumC77609c enumC77609c, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC77609c);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC77609c getTheme() {
        return this.theme;
    }

    public AbstractC77610d(EnumC77609c enumC77609c) {
        this.theme = enumC77609c;
    }
}
