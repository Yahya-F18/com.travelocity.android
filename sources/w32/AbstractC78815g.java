package w32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC46789an;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageSteppedAncillaryAction.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lw32/g;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lw32/g$a;", "Lw32/g$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w32.g */
/* loaded from: classes19.dex */
public abstract class AbstractC78815g {
    public /* synthetic */ AbstractC78815g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: BaggageSteppedAncillaryAction.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJX\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0014R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\u001f\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010#\u001a\u0004\b$\u0010\u0012R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b%\u0010\u0012¨\u0006&"}, m122960d2 = {"Lw32/g$b;", "Lw32/g;", "", "isSelected", "", "currentSelectedAncillaryIndex", "currentSelectedIndex", "", "Lw32/q;", "currentRadioButtonMap", "", "previousSelectedAncillaryToken", "newSelectedAncillaryToken", "<init>", "(ZIILjava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZIILjava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lw32/g$b;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "h", "()Z", "b", "I", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/Map;", "()Ljava/util/Map;", "Ljava/lang/String;", "g", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.g$b, reason: from toString */
    public static final /* data */ class OnBaggageWeightSelectionChanged extends AbstractC78815g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isSelected;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int currentSelectedAncillaryIndex;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int currentSelectedIndex;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<Integer, WeightSelectionData> currentRadioButtonMap;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String previousSelectedAncillaryToken;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String newSelectedAncillaryToken;

        public /* synthetic */ OnBaggageWeightSelectionChanged(boolean z14, int i14, int i15, Map map, String str, String str2, int i16, DefaultConstructorMarker defaultConstructorMarker) {
            this(z14, (i16 & 2) != 0 ? -1 : i14, (i16 & 4) != 0 ? 0 : i15, (i16 & 8) != 0 ? new LinkedHashMap() : map, str, str2);
        }

        /* renamed from: b */
        public static /* synthetic */ OnBaggageWeightSelectionChanged m247496b(OnBaggageWeightSelectionChanged onBaggageWeightSelectionChanged, boolean z14, int i14, int i15, Map map, String str, String str2, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                z14 = onBaggageWeightSelectionChanged.isSelected;
            }
            if ((i16 & 2) != 0) {
                i14 = onBaggageWeightSelectionChanged.currentSelectedAncillaryIndex;
            }
            if ((i16 & 4) != 0) {
                i15 = onBaggageWeightSelectionChanged.currentSelectedIndex;
            }
            if ((i16 & 8) != 0) {
                map = onBaggageWeightSelectionChanged.currentRadioButtonMap;
            }
            if ((i16 & 16) != 0) {
                str = onBaggageWeightSelectionChanged.previousSelectedAncillaryToken;
            }
            if ((i16 & 32) != 0) {
                str2 = onBaggageWeightSelectionChanged.newSelectedAncillaryToken;
            }
            String str3 = str;
            String str4 = str2;
            return onBaggageWeightSelectionChanged.m247497a(z14, i14, i15, map, str3, str4);
        }

        @NotNull
        /* renamed from: a */
        public final OnBaggageWeightSelectionChanged m247497a(boolean isSelected, int currentSelectedAncillaryIndex, int currentSelectedIndex, @NotNull Map<Integer, WeightSelectionData> currentRadioButtonMap, @NotNull String previousSelectedAncillaryToken, @NotNull String newSelectedAncillaryToken) {
            Intrinsics.checkNotNullParameter(currentRadioButtonMap, "currentRadioButtonMap");
            Intrinsics.checkNotNullParameter(previousSelectedAncillaryToken, "previousSelectedAncillaryToken");
            Intrinsics.checkNotNullParameter(newSelectedAncillaryToken, "newSelectedAncillaryToken");
            return new OnBaggageWeightSelectionChanged(isSelected, currentSelectedAncillaryIndex, currentSelectedIndex, currentRadioButtonMap, previousSelectedAncillaryToken, newSelectedAncillaryToken);
        }

        @NotNull
        /* renamed from: c */
        public final Map<Integer, WeightSelectionData> m247498c() {
            return this.currentRadioButtonMap;
        }

        /* renamed from: d, reason: from getter */
        public final int getCurrentSelectedAncillaryIndex() {
            return this.currentSelectedAncillaryIndex;
        }

        /* renamed from: e, reason: from getter */
        public final int getCurrentSelectedIndex() {
            return this.currentSelectedIndex;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnBaggageWeightSelectionChanged)) {
                return false;
            }
            OnBaggageWeightSelectionChanged onBaggageWeightSelectionChanged = (OnBaggageWeightSelectionChanged) other;
            return this.isSelected == onBaggageWeightSelectionChanged.isSelected && this.currentSelectedAncillaryIndex == onBaggageWeightSelectionChanged.currentSelectedAncillaryIndex && this.currentSelectedIndex == onBaggageWeightSelectionChanged.currentSelectedIndex && Intrinsics.m123810e(this.currentRadioButtonMap, onBaggageWeightSelectionChanged.currentRadioButtonMap) && Intrinsics.m123810e(this.previousSelectedAncillaryToken, onBaggageWeightSelectionChanged.previousSelectedAncillaryToken) && Intrinsics.m123810e(this.newSelectedAncillaryToken, onBaggageWeightSelectionChanged.newSelectedAncillaryToken);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getNewSelectedAncillaryToken() {
            return this.newSelectedAncillaryToken;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getPreviousSelectedAncillaryToken() {
            return this.previousSelectedAncillaryToken;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public int hashCode() {
            return (((((((((Boolean.hashCode(this.isSelected) * 31) + Integer.hashCode(this.currentSelectedAncillaryIndex)) * 31) + Integer.hashCode(this.currentSelectedIndex)) * 31) + this.currentRadioButtonMap.hashCode()) * 31) + this.previousSelectedAncillaryToken.hashCode()) * 31) + this.newSelectedAncillaryToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnBaggageWeightSelectionChanged(isSelected=" + this.isSelected + ", currentSelectedAncillaryIndex=" + this.currentSelectedAncillaryIndex + ", currentSelectedIndex=" + this.currentSelectedIndex + ", currentRadioButtonMap=" + this.currentRadioButtonMap + ", previousSelectedAncillaryToken=" + this.previousSelectedAncillaryToken + ", newSelectedAncillaryToken=" + this.newSelectedAncillaryToken + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnBaggageWeightSelectionChanged(boolean z14, int i14, int i15, @NotNull Map<Integer, WeightSelectionData> currentRadioButtonMap, @NotNull String previousSelectedAncillaryToken, @NotNull String newSelectedAncillaryToken) {
            super(null);
            Intrinsics.checkNotNullParameter(currentRadioButtonMap, "currentRadioButtonMap");
            Intrinsics.checkNotNullParameter(previousSelectedAncillaryToken, "previousSelectedAncillaryToken");
            Intrinsics.checkNotNullParameter(newSelectedAncillaryToken, "newSelectedAncillaryToken");
            this.isSelected = z14;
            this.currentSelectedAncillaryIndex = i14;
            this.currentSelectedIndex = i15;
            this.currentRadioButtonMap = currentRadioButtonMap;
            this.previousSelectedAncillaryToken = previousSelectedAncillaryToken;
            this.newSelectedAncillaryToken = newSelectedAncillaryToken;
        }
    }

    public AbstractC78815g() {
    }

    /* compiled from: BaggageSteppedAncillaryAction.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJN\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001f\u0010#R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lw32/g$a;", "Lw32/g;", "", "isSelected", "", "currentSelectedIndex", "", "token", "", "Lw32/k;", "currentCheckBoxMap", "Lmd0/an;", "bagggaeType", "<init>", "(ZILjava/lang/String;Ljava/util/Map;Lmd0/an;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZILjava/lang/String;Ljava/util/Map;Lmd0/an;)Lw32/g$a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", PhoneLaunchActivity.TAG, "()Z", "b", "I", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "Ljava/util/Map;", "()Ljava/util/Map;", "Lmd0/an;", "getBagggaeType", "()Lmd0/an;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w32.g$a, reason: from toString */
    public static final /* data */ class OnAncillaryCheckedChanged extends AbstractC78815g {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isSelected;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int currentSelectedIndex;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<Integer, EnumC78819k> currentCheckBoxMap;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC46789an bagggaeType;

        public /* synthetic */ OnAncillaryCheckedChanged(boolean z14, int i14, String str, Map map, EnumC46789an enumC46789an, int i15, DefaultConstructorMarker defaultConstructorMarker) {
            this(z14, (i15 & 2) != 0 ? -1 : i14, str, (i15 & 8) != 0 ? new LinkedHashMap() : map, (i15 & 16) != 0 ? EnumC46789an.f187955i : enumC46789an);
        }

        /* renamed from: b */
        public static /* synthetic */ OnAncillaryCheckedChanged m247490b(OnAncillaryCheckedChanged onAncillaryCheckedChanged, boolean z14, int i14, String str, Map map, EnumC46789an enumC46789an, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                z14 = onAncillaryCheckedChanged.isSelected;
            }
            if ((i15 & 2) != 0) {
                i14 = onAncillaryCheckedChanged.currentSelectedIndex;
            }
            if ((i15 & 4) != 0) {
                str = onAncillaryCheckedChanged.token;
            }
            if ((i15 & 8) != 0) {
                map = onAncillaryCheckedChanged.currentCheckBoxMap;
            }
            if ((i15 & 16) != 0) {
                enumC46789an = onAncillaryCheckedChanged.bagggaeType;
            }
            EnumC46789an enumC46789an2 = enumC46789an;
            String str2 = str;
            return onAncillaryCheckedChanged.m247491a(z14, i14, str2, map, enumC46789an2);
        }

        @NotNull
        /* renamed from: a */
        public final OnAncillaryCheckedChanged m247491a(boolean isSelected, int currentSelectedIndex, @NotNull String token, @NotNull Map<Integer, EnumC78819k> currentCheckBoxMap, @NotNull EnumC46789an bagggaeType) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(currentCheckBoxMap, "currentCheckBoxMap");
            Intrinsics.checkNotNullParameter(bagggaeType, "bagggaeType");
            return new OnAncillaryCheckedChanged(isSelected, currentSelectedIndex, token, currentCheckBoxMap, bagggaeType);
        }

        @NotNull
        /* renamed from: c */
        public final Map<Integer, EnumC78819k> m247492c() {
            return this.currentCheckBoxMap;
        }

        /* renamed from: d, reason: from getter */
        public final int getCurrentSelectedIndex() {
            return this.currentSelectedIndex;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAncillaryCheckedChanged)) {
                return false;
            }
            OnAncillaryCheckedChanged onAncillaryCheckedChanged = (OnAncillaryCheckedChanged) other;
            return this.isSelected == onAncillaryCheckedChanged.isSelected && this.currentSelectedIndex == onAncillaryCheckedChanged.currentSelectedIndex && Intrinsics.m123810e(this.token, onAncillaryCheckedChanged.token) && Intrinsics.m123810e(this.currentCheckBoxMap, onAncillaryCheckedChanged.currentCheckBoxMap) && this.bagggaeType == onAncillaryCheckedChanged.bagggaeType;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.isSelected) * 31) + Integer.hashCode(this.currentSelectedIndex)) * 31) + this.token.hashCode()) * 31) + this.currentCheckBoxMap.hashCode()) * 31) + this.bagggaeType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAncillaryCheckedChanged(isSelected=" + this.isSelected + ", currentSelectedIndex=" + this.currentSelectedIndex + ", token=" + this.token + ", currentCheckBoxMap=" + this.currentCheckBoxMap + ", bagggaeType=" + this.bagggaeType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnAncillaryCheckedChanged(boolean z14, int i14, @NotNull String token, @NotNull Map<Integer, EnumC78819k> currentCheckBoxMap, @NotNull EnumC46789an bagggaeType) {
            super(null);
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(currentCheckBoxMap, "currentCheckBoxMap");
            Intrinsics.checkNotNullParameter(bagggaeType, "bagggaeType");
            this.isSelected = z14;
            this.currentSelectedIndex = i14;
            this.token = token;
            this.currentCheckBoxMap = currentCheckBoxMap;
            this.bagggaeType = bagggaeType;
        }
    }
}
