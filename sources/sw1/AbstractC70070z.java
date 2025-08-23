package sw1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileDeletePhoneNumberSheet;

/* compiled from: SettingsBottomSheetState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0005\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lsw1/z;", "", "<init>", "()V", "Lsw1/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsw1/s;", "action", "", "b", "()Z", "skipHalfExpanded", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isInteractionBlocked", "Lsw1/z$a;", "Lsw1/z$b;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sw1.z */
/* loaded from: classes18.dex */
public abstract class AbstractC70070z {

    /* compiled from: SettingsBottomSheetState.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u001a\u0010%\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\u001a\u0010\u001d¨\u0006&"}, m122960d2 = {"Lsw1/z$a;", "Lsw1/z;", "Lsw1/s;", "action", "", "isInteractionBlocked", "Ltm/m6;", "sheet", "Lke/h3;", "uiBanner", "shouldShowErrorContent", "<init>", "(Lsw1/s;ZLtm/m6;Lke/h3;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsw1/s;", "()Lsw1/s;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ltm/m6;", "d", "()Ltm/m6;", "Lke/h3;", PhoneLaunchActivity.TAG, "()Lke/h3;", "e", "skipHalfExpanded", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw1.z$a, reason: from toString */
    public static final /* data */ class DeleteMobileNumberBottomSheetState extends AbstractC70070z {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC70063s action;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isInteractionBlocked;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileDeletePhoneNumberSheet sheet;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final UiBanner uiBanner;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean shouldShowErrorContent;

        /* renamed from: f, reason: from kotlin metadata */
        public final boolean skipHalfExpanded;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteMobileNumberBottomSheetState(@NotNull EnumC70063s action, boolean z14, @NotNull UniversalProfileDeletePhoneNumberSheet sheet, UiBanner uiBanner, boolean z15) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(sheet, "sheet");
            this.action = action;
            this.isInteractionBlocked = z14;
            this.sheet = sheet;
            this.uiBanner = uiBanner;
            this.shouldShowErrorContent = z15;
            this.skipHalfExpanded = true;
        }

        @Override // sw1.AbstractC70070z
        @NotNull
        /* renamed from: a, reason: from getter */
        public EnumC70063s getAction() {
            return this.action;
        }

        @Override // sw1.AbstractC70070z
        /* renamed from: b, reason: from getter */
        public boolean getSkipHalfExpanded() {
            return this.skipHalfExpanded;
        }

        @Override // sw1.AbstractC70070z
        /* renamed from: c, reason: from getter */
        public boolean getIsInteractionBlocked() {
            return this.isInteractionBlocked;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final UniversalProfileDeletePhoneNumberSheet getSheet() {
            return this.sheet;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getShouldShowErrorContent() {
            return this.shouldShowErrorContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeleteMobileNumberBottomSheetState)) {
                return false;
            }
            DeleteMobileNumberBottomSheetState deleteMobileNumberBottomSheetState = (DeleteMobileNumberBottomSheetState) other;
            return this.action == deleteMobileNumberBottomSheetState.action && this.isInteractionBlocked == deleteMobileNumberBottomSheetState.isInteractionBlocked && Intrinsics.m123810e(this.sheet, deleteMobileNumberBottomSheetState.sheet) && Intrinsics.m123810e(this.uiBanner, deleteMobileNumberBottomSheetState.uiBanner) && this.shouldShowErrorContent == deleteMobileNumberBottomSheetState.shouldShowErrorContent;
        }

        /* renamed from: f, reason: from getter */
        public final UiBanner getUiBanner() {
            return this.uiBanner;
        }

        public int hashCode() {
            int iHashCode = ((((this.action.hashCode() * 31) + Boolean.hashCode(this.isInteractionBlocked)) * 31) + this.sheet.hashCode()) * 31;
            UiBanner uiBanner = this.uiBanner;
            return ((iHashCode + (uiBanner == null ? 0 : uiBanner.hashCode())) * 31) + Boolean.hashCode(this.shouldShowErrorContent);
        }

        @NotNull
        public String toString() {
            return "DeleteMobileNumberBottomSheetState(action=" + this.action + ", isInteractionBlocked=" + this.isInteractionBlocked + ", sheet=" + this.sheet + ", uiBanner=" + this.uiBanner + ", shouldShowErrorContent=" + this.shouldShowErrorContent + ")";
        }
    }

    /* compiled from: SettingsBottomSheetState.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017¨\u0006\u001b"}, m122960d2 = {"Lsw1/z$b;", "Lsw1/z;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lsw1/s;", "b", "Lsw1/s;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsw1/s;", "action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "isInteractionBlocked", "d", "skipHalfExpanded", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sw1.z$b */
    public static final /* data */ class b extends AbstractC70070z {

        /* renamed from: a */
        @NotNull
        public static final b f280579a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final EnumC70063s action = EnumC70063s.f280534d;

        /* renamed from: c, reason: from kotlin metadata */
        public static final boolean isInteractionBlocked = true;

        /* renamed from: d, reason: from kotlin metadata */
        public static final boolean skipHalfExpanded = false;

        public b() {
            super(null);
        }

        @Override // sw1.AbstractC70070z
        @NotNull
        /* renamed from: a */
        public EnumC70063s getAction() {
            return action;
        }

        @Override // sw1.AbstractC70070z
        /* renamed from: b */
        public boolean getSkipHalfExpanded() {
            return skipHalfExpanded;
        }

        @Override // sw1.AbstractC70070z
        /* renamed from: c */
        public boolean getIsInteractionBlocked() {
            return isInteractionBlocked;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof b);
        }

        public int hashCode() {
            return -793229372;
        }

        @NotNull
        public String toString() {
            return "None";
        }
    }

    public /* synthetic */ AbstractC70070z(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract EnumC70063s getAction();

    /* renamed from: b */
    public abstract boolean getSkipHalfExpanded();

    /* renamed from: c */
    public abstract boolean getIsInteractionBlocked();

    public AbstractC70070z() {
    }
}
