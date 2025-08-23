package nl2;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ToggleRetryDialogOption.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lnl2/f;", "", "Lnl2/a;", "toggleActionType", "Lnl2/f$a;", "dialogUiModel", "<init>", "(Lnl2/a;Lnl2/f$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lnl2/a;", "b", "()Lnl2/a;", "Lnl2/f$a;", "()Lnl2/f$a;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nl2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ToggleRetryDialogOption {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC55408a toggleActionType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PriceInsightsDialogUiModel dialogUiModel;

    /* compiled from: ToggleRetryDialogOption.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lnl2/f$a;", "", "", "title", "desc", "", "Lnl2/f$a$a;", OTUXParamsKeys.OT_UX_BUTTONS, "Lke/l;", "displayAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Lke/l;", "()Lke/l;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nl2.f$a, reason: from toString */
    public static final /* data */ class PriceInsightsDialogUiModel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String desc;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PriceInsightsButtonUiModel> buttons;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ClientSideAnalytics displayAnalytics;

        /* compiled from: ToggleRetryDialogOption.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u0016\u0010\u0019¨\u0006!"}, m122960d2 = {"Lnl2/f$a$a;", "", "", "primary", "", "disabled", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "analytics", "isPrimary", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lke/l;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", "getDisabled", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getAccessibility", "d", "Lke/l;", "getAnalytics", "()Lke/l;", "e", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: nl2.f$a$a, reason: collision with other inner class name and from toString */
        public static final /* data */ class PriceInsightsButtonUiModel {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final String primary;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            public final boolean disabled;

            /* renamed from: c, reason: from kotlin metadata and from toString */
            public final String accessibility;

            /* renamed from: d, reason: from kotlin metadata and from toString */
            public final ClientSideAnalytics analytics;

            /* renamed from: e, reason: from kotlin metadata and from toString */
            public final boolean isPrimary;

            public PriceInsightsButtonUiModel(String str, boolean z14, String str2, ClientSideAnalytics clientSideAnalytics, boolean z15) {
                this.primary = str;
                this.disabled = z14;
                this.accessibility = str2;
                this.analytics = clientSideAnalytics;
                this.isPrimary = z15;
            }

            /* renamed from: a, reason: from getter */
            public final String getPrimary() {
                return this.primary;
            }

            /* renamed from: b, reason: from getter */
            public final boolean getIsPrimary() {
                return this.isPrimary;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PriceInsightsButtonUiModel)) {
                    return false;
                }
                PriceInsightsButtonUiModel priceInsightsButtonUiModel = (PriceInsightsButtonUiModel) other;
                return Intrinsics.m123810e(this.primary, priceInsightsButtonUiModel.primary) && this.disabled == priceInsightsButtonUiModel.disabled && Intrinsics.m123810e(this.accessibility, priceInsightsButtonUiModel.accessibility) && Intrinsics.m123810e(this.analytics, priceInsightsButtonUiModel.analytics) && this.isPrimary == priceInsightsButtonUiModel.isPrimary;
            }

            public int hashCode() {
                String str = this.primary;
                int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
                String str2 = this.accessibility;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                ClientSideAnalytics clientSideAnalytics = this.analytics;
                return ((iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0)) * 31) + Boolean.hashCode(this.isPrimary);
            }

            @NotNull
            public String toString() {
                return "PriceInsightsButtonUiModel(primary=" + this.primary + ", disabled=" + this.disabled + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", isPrimary=" + this.isPrimary + ")";
            }
        }

        public PriceInsightsDialogUiModel(@NotNull String title, @NotNull String desc, @NotNull List<PriceInsightsButtonUiModel> buttons, ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(desc, "desc");
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            this.title = title;
            this.desc = desc;
            this.buttons = buttons;
            this.displayAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<PriceInsightsButtonUiModel> m172592a() {
            return this.buttons;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDesc() {
            return this.desc;
        }

        /* renamed from: c, reason: from getter */
        public final ClientSideAnalytics getDisplayAnalytics() {
            return this.displayAnalytics;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceInsightsDialogUiModel)) {
                return false;
            }
            PriceInsightsDialogUiModel priceInsightsDialogUiModel = (PriceInsightsDialogUiModel) other;
            return Intrinsics.m123810e(this.title, priceInsightsDialogUiModel.title) && Intrinsics.m123810e(this.desc, priceInsightsDialogUiModel.desc) && Intrinsics.m123810e(this.buttons, priceInsightsDialogUiModel.buttons) && Intrinsics.m123810e(this.displayAnalytics, priceInsightsDialogUiModel.displayAnalytics);
        }

        public int hashCode() {
            int iHashCode = ((((this.title.hashCode() * 31) + this.desc.hashCode()) * 31) + this.buttons.hashCode()) * 31;
            ClientSideAnalytics clientSideAnalytics = this.displayAnalytics;
            return iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode());
        }

        @NotNull
        public String toString() {
            return "PriceInsightsDialogUiModel(title=" + this.title + ", desc=" + this.desc + ", buttons=" + this.buttons + ", displayAnalytics=" + this.displayAnalytics + ")";
        }
    }

    public ToggleRetryDialogOption(@NotNull EnumC55408a toggleActionType, PriceInsightsDialogUiModel priceInsightsDialogUiModel) {
        Intrinsics.checkNotNullParameter(toggleActionType, "toggleActionType");
        this.toggleActionType = toggleActionType;
        this.dialogUiModel = priceInsightsDialogUiModel;
    }

    /* renamed from: a, reason: from getter */
    public final PriceInsightsDialogUiModel getDialogUiModel() {
        return this.dialogUiModel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC55408a getToggleActionType() {
        return this.toggleActionType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToggleRetryDialogOption)) {
            return false;
        }
        ToggleRetryDialogOption toggleRetryDialogOption = (ToggleRetryDialogOption) other;
        return this.toggleActionType == toggleRetryDialogOption.toggleActionType && Intrinsics.m123810e(this.dialogUiModel, toggleRetryDialogOption.dialogUiModel);
    }

    public int hashCode() {
        int iHashCode = this.toggleActionType.hashCode() * 31;
        PriceInsightsDialogUiModel priceInsightsDialogUiModel = this.dialogUiModel;
        return iHashCode + (priceInsightsDialogUiModel == null ? 0 : priceInsightsDialogUiModel.hashCode());
    }

    @NotNull
    public String toString() {
        return "ToggleRetryDialogOption(toggleActionType=" + this.toggleActionType + ", dialogUiModel=" + this.dialogUiModel + ")";
    }
}
