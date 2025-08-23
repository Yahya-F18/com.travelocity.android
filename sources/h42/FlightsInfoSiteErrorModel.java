package h42;

import as.FlightsIconFragment;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightInfoSiteErrorModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\u0019\u0010#R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00078\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u001c\u0010#¨\u0006%"}, m122960d2 = {"Lh42/c;", "", "", GrowthMobileProviderImpl.MESSAGE, "title", "Las/d1;", IconElement.JSON_PROPERTY_ICON, "", "Lke/l;", "displayAnalytics", "Lmp/s4;", "actionAnalytics", "Lh42/a;", "errorButtonList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Las/d1;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las/d1;", "()Las/d1;", "Ljava/util/List;", "getDisplayAnalytics", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h42.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsInfoSiteErrorModel {

    /* renamed from: g */
    public static final int f117434g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsIconFragment icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ClientSideAnalytics> displayAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsClickStreamAnalyticsFragment> actionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ErrorButtonData> errorButtonList;

    public FlightsInfoSiteErrorModel(@NotNull String message, @NotNull String title, FlightsIconFragment c5187d1, @NotNull List<ClientSideAnalytics> displayAnalytics, @NotNull List<FlightsClickStreamAnalyticsFragment> actionAnalytics, @NotNull List<ErrorButtonData> errorButtonList) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        Intrinsics.checkNotNullParameter(actionAnalytics, "actionAnalytics");
        Intrinsics.checkNotNullParameter(errorButtonList, "errorButtonList");
        this.message = message;
        this.title = title;
        this.icon = c5187d1;
        this.displayAnalytics = displayAnalytics;
        this.actionAnalytics = actionAnalytics;
        this.errorButtonList = errorButtonList;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightsClickStreamAnalyticsFragment> m93413a() {
        return this.actionAnalytics;
    }

    @NotNull
    /* renamed from: b */
    public final List<ErrorButtonData> m93414b() {
        return this.errorButtonList;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsIconFragment getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsInfoSiteErrorModel)) {
            return false;
        }
        FlightsInfoSiteErrorModel flightsInfoSiteErrorModel = (FlightsInfoSiteErrorModel) other;
        return Intrinsics.m123810e(this.message, flightsInfoSiteErrorModel.message) && Intrinsics.m123810e(this.title, flightsInfoSiteErrorModel.title) && Intrinsics.m123810e(this.icon, flightsInfoSiteErrorModel.icon) && Intrinsics.m123810e(this.displayAnalytics, flightsInfoSiteErrorModel.displayAnalytics) && Intrinsics.m123810e(this.actionAnalytics, flightsInfoSiteErrorModel.actionAnalytics) && Intrinsics.m123810e(this.errorButtonList, flightsInfoSiteErrorModel.errorButtonList);
    }

    public int hashCode() {
        int iHashCode = ((this.message.hashCode() * 31) + this.title.hashCode()) * 31;
        FlightsIconFragment c5187d1 = this.icon;
        return ((((((iHashCode + (c5187d1 == null ? 0 : c5187d1.hashCode())) * 31) + this.displayAnalytics.hashCode()) * 31) + this.actionAnalytics.hashCode()) * 31) + this.errorButtonList.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsInfoSiteErrorModel(message=" + this.message + ", title=" + this.title + ", icon=" + this.icon + ", displayAnalytics=" + this.displayAnalytics + ", actionAnalytics=" + this.actionAnalytics + ", errorButtonList=" + this.errorButtonList + ")";
    }

    public /* synthetic */ FlightsInfoSiteErrorModel(String str, String str2, FlightsIconFragment c5187d1, List list, List list2, List list3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : c5187d1, (i14 & 8) != 0 ? C41063f.m123527n() : list, (i14 & 16) != 0 ? C41063f.m123527n() : list2, (i14 & 32) != 0 ? C41063f.m123527n() : list3);
    }
}
