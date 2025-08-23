package xh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ec3.InterfaceC24583d;
import ec3.Selection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lc3.EnumC43619c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AvailabilityCalendar.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lxh2/a;", "", "<init>", "()V", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxh2/a$a;", "Lxh2/a$b;", "Lxh2/a$c;", "Lxh2/a$d;", "Lxh2/a$e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xh2.a */
/* loaded from: classes19.dex */
public abstract class AbstractC82992a {

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lxh2/a$a;", "Lxh2/a;", "Lec3/d;", "selectionState", "<init>", "(Lec3/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lec3/d;", "()Lec3/d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.a$a, reason: from toString */
    public static final /* data */ class OnDatesSubmitted extends AbstractC82992a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC24583d selectionState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnDatesSubmitted(@NotNull InterfaceC24583d selectionState) {
            super(null);
            Intrinsics.checkNotNullParameter(selectionState, "selectionState");
            this.selectionState = selectionState;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC24583d getSelectionState() {
            return this.selectionState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnDatesSubmitted) && Intrinsics.m123810e(this.selectionState, ((OnDatesSubmitted) other).selectionState);
        }

        public int hashCode() {
            return this.selectionState.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDatesSubmitted(selectionState=" + this.selectionState + ")";
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxh2/a$b;", "Lxh2/a;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.a$b */
    public static final class b extends AbstractC82992a {

        /* renamed from: a */
        @NotNull
        public static final b f342473a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lxh2/a$c;", "Lxh2/a;", "Llc3/c;", "playbackSectionContent", "<init>", "(Llc3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llc3/c;", "()Llc3/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.a$c, reason: from toString */
    public static final /* data */ class OnPlaybackClick extends AbstractC82992a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC43619c playbackSectionContent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnPlaybackClick(@NotNull EnumC43619c playbackSectionContent) {
            super(null);
            Intrinsics.checkNotNullParameter(playbackSectionContent, "playbackSectionContent");
            this.playbackSectionContent = playbackSectionContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC43619c getPlaybackSectionContent() {
            return this.playbackSectionContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnPlaybackClick) && this.playbackSectionContent == ((OnPlaybackClick) other).playbackSectionContent;
        }

        public int hashCode() {
            return this.playbackSectionContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPlaybackClick(playbackSectionContent=" + this.playbackSectionContent + ")";
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lxh2/a$d;", "Lxh2/a;", "Lec3/c;", "oldSelection", "newSelection", "<init>", "(Lec3/c;Lec3/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lec3/c;", "b", "()Lec3/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.a$d, reason: from toString */
    public static final /* data */ class OnSelectedDates extends AbstractC82992a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Selection oldSelection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Selection newSelection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnSelectedDates(@NotNull Selection oldSelection, @NotNull Selection newSelection) {
            super(null);
            Intrinsics.checkNotNullParameter(oldSelection, "oldSelection");
            Intrinsics.checkNotNullParameter(newSelection, "newSelection");
            this.oldSelection = oldSelection;
            this.newSelection = newSelection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Selection getNewSelection() {
            return this.newSelection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Selection getOldSelection() {
            return this.oldSelection;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnSelectedDates)) {
                return false;
            }
            OnSelectedDates onSelectedDates = (OnSelectedDates) other;
            return Intrinsics.m123810e(this.oldSelection, onSelectedDates.oldSelection) && Intrinsics.m123810e(this.newSelection, onSelectedDates.newSelection);
        }

        public int hashCode() {
            return (this.oldSelection.hashCode() * 31) + this.newSelection.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnSelectedDates(oldSelection=" + this.oldSelection + ", newSelection=" + this.newSelection + ")";
        }
    }

    /* compiled from: AvailabilityCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxh2/a$e;", "Lxh2/a;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xh2.a$e */
    public static final class e extends AbstractC82992a {

        /* renamed from: a */
        @NotNull
        public static final e f342477a = new e();

        public e() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC82992a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC82992a() {
    }
}
