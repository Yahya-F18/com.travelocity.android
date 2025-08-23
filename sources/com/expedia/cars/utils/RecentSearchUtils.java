package com.expedia.cars.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.cars.RecentSearchInfo;
import com.expedia.bookings.extensions.JodaExtensionsKt;
import com.expedia.bookings.utils.SuggestionV4Utils;
import com.expedia.cars.data.CarSearchParamsDataKt;
import com.expedia.cars.telemetry.CarsTelemetryLogger;
import com.expedia.cars.telemetry.RecentSearchLoadError;
import com.expedia.cars.telemetry.RecentSearchSaveError;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Hours;
import org.joda.time.LocalDate;
import org.joda.time.LocalTime;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
import tp3.C73923a;
import ut3.C76443a;
import ws3.AbstractC80833b;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: RecentSearchUtils.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aJ,\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0018\u0010\u0014\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006#"}, m122960d2 = {"Lcom/expedia/cars/utils/RecentSearchUtils;", "", "context", "Landroid/content/Context;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "carsTelemetryLogger", "Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/cars/telemetry/CarsTelemetryLogger;)V", "getContext", "()Landroid/content/Context;", "getPointOfSale", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getCarsTelemetryLogger", "()Lcom/expedia/cars/telemetry/CarsTelemetryLogger;", "timeFormat", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "saveRecentSearch", "", "recentSearchInfo", "Lcom/expedia/bookings/data/cars/RecentSearchInfo;", "loadRecentSearches", "", "hasValidDate", "", "pickUpTime", "dropOffTime", "pickUpDate", "Lorg/joda/time/LocalDate;", "dropOffDate", "Companion", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class RecentSearchUtils {

    @NotNull
    private final CarsTelemetryLogger carsTelemetryLogger;

    @NotNull
    private final Context context;
    private final String identifier;

    @NotNull
    private final PointOfSaleSource pointOfSale;
    private final String timeFormat;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int RECENT_SEARCHES_LIMIT = 3;

    /* compiled from: RecentSearchUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/utils/RecentSearchUtils$Companion;", "", "<init>", "()V", "RECENT_SEARCHES_LIMIT", "", "getRECENT_SEARCHES_LIMIT", "()I", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getRECENT_SEARCHES_LIMIT() {
            return RecentSearchUtils.RECENT_SEARCHES_LIMIT;
        }

        private Companion() {
        }
    }

    public RecentSearchUtils(@NotNull Context context, @NotNull PointOfSaleSource pointOfSale, @NotNull CarsTelemetryLogger carsTelemetryLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(carsTelemetryLogger, "carsTelemetryLogger");
        this.context = context;
        this.pointOfSale = pointOfSale;
        this.carsTelemetryLogger = carsTelemetryLogger;
        this.timeFormat = pointOfSale.getPointOfSale().getTimeFormat();
        this.identifier = pointOfSale.getPointOfSale().getLocaleIdentifier();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object saveRecentSearch$lambda$1(RecentSearchUtils recentSearchUtils, RecentSearchInfo recentSearchInfo) {
        RecentSearchInfo recentSearchInfoCopy$default;
        SuggestionV4.RegionNames regionNames;
        SuggestionV4.RegionNames regionNames2;
        List<RecentSearchInfo> listLoadRecentSearches = recentSearchUtils.loadRecentSearches();
        if (listLoadRecentSearches.isEmpty()) {
            recentSearchInfoCopy$default = recentSearchInfo;
        } else {
            RecentSearchInfo recentSearchInfo2 = listLoadRecentSearches.get(0);
            RecentSearchInfo recentSearchInfoCopy$default2 = recentSearchInfo.getPickUpLocation().regionNames == null ? RecentSearchInfo.copy$default(recentSearchInfo, recentSearchInfo2.getPickUpLocation(), null, null, null, null, null, false, WebSocketProtocol.PAYLOAD_SHORT, null) : recentSearchInfo;
            if (!recentSearchInfo.isDropOffSame()) {
                SuggestionV4 dropOffLocation = recentSearchInfo.getDropOffLocation();
                if ((dropOffLocation != null ? dropOffLocation.regionNames : null) == null) {
                    recentSearchInfoCopy$default2 = RecentSearchInfo.copy$default(recentSearchInfoCopy$default2, null, recentSearchInfo2.getDropOffLocation(), null, null, null, null, false, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, null);
                }
            }
            recentSearchInfoCopy$default = recentSearchInfoCopy$default2;
        }
        recentSearchInfo.getPickUpLocation().iconType = SuggestionV4.IconType.HISTORY_ICON;
        SuggestionV4 dropOffLocation2 = recentSearchInfoCopy$default.getDropOffLocation();
        String str = (dropOffLocation2 == null || (regionNames2 = dropOffLocation2.regionNames) == null) ? null : regionNames2.shortName;
        if (str == null || str.length() == 0) {
            recentSearchInfoCopy$default = RecentSearchInfo.copy$default(recentSearchInfoCopy$default, null, null, null, null, null, null, true, 63, null);
        }
        List<RecentSearchInfo> listV0 = recentSearchInfoCopy$default.getPickUpLocation().regionNames != null ? CollectionsKt.m123319V0(C41062e.m123518e(recentSearchInfoCopy$default), recentSearchUtils.loadRecentSearches()) : recentSearchUtils.loadRecentSearches();
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV0) {
            RecentSearchInfo recentSearchInfo3 = (RecentSearchInfo) obj;
            String str2 = recentSearchInfo3.getPickUpLocation().regionNames.displayName;
            SuggestionV4 dropOffLocation3 = recentSearchInfo3.getDropOffLocation();
            if (hashSet.add(new Triple(str2 + FlightsConstants.MINUS_OPERATOR + ((dropOffLocation3 == null || (regionNames = dropOffLocation3.regionNames) == null) ? null : regionNames.displayName), recentSearchInfo3.getPickupDate(), recentSearchInfo3.getDropOffDate()))) {
                arrayList.add(obj);
            }
        }
        try {
            IoUtils.writeStringToFile(SuggestionV4Utils.RECENT_CAR_SEARCH_OFFLINE_FILE, GsonExtensionsKt.toJsonString(CollectionsKt.m123336i1(arrayList, RECENT_SEARCHES_LIMIT)), recentSearchUtils.context);
            return Unit.f159932a;
        } catch (IOException e14) {
            recentSearchUtils.carsTelemetryLogger.log(new RecentSearchSaveError(), C41076s.m123584f(new Pair("error", String.valueOf(e14.getMessage()))));
            return Unit.f159932a;
        }
    }

    @NotNull
    public final CarsTelemetryLogger getCarsTelemetryLogger() {
        return this.carsTelemetryLogger;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSale() {
        return this.pointOfSale;
    }

    public final boolean hasValidDate(@NotNull String pickUpTime, @NotNull String dropOffTime, LocalDate pickUpDate, LocalDate dropOffDate) {
        DateTimeFormatter dateTimeFormatterWithLocale;
        Intrinsics.checkNotNullParameter(pickUpTime, "pickUpTime");
        Intrinsics.checkNotNullParameter(dropOffTime, "dropOffTime");
        try {
            DateTimeFormatter dateTimeFormatterForPattern = DateTimeFormat.forPattern(this.timeFormat);
            String identifier = this.identifier;
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier");
            dateTimeFormatterWithLocale = dateTimeFormatterForPattern.withLocale(TimeFormattersKt.getLocaleFormat(identifier));
        } catch (Exception unused) {
        }
        return Hours.hoursBetween(DateTime.parse(pickUpTime, dateTimeFormatterWithLocale).withDate(pickUpDate), DateTime.parse(dropOffTime, dateTimeFormatterWithLocale).withDate(dropOffDate)).getHours() >= 2;
    }

    @NotNull
    public final List<RecentSearchInfo> loadRecentSearches() {
        List listM123527n;
        try {
            String stringFromFile = IoUtils.readStringFromFile(SuggestionV4Utils.RECENT_CAR_SEARCH_OFFLINE_FILE, this.context);
            if (stringFromFile != null) {
                C19428f c19428fM53937e = new C19428f().m53937e(LocalDate.class, new LocalDateSerializer()).m53937e(Uri.class, new UriSerializer());
                Intrinsics.checkNotNullExpressionValue(c19428fM53937e, "registerTypeAdapter(...)");
                C19427e c19427eM53935c = c19428fM53937e.m53935c();
                Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
                listM123527n = (List) c19427eM53935c.m53907m(stringFromFile, new C73923a<List<? extends RecentSearchInfo>>() { // from class: com.expedia.cars.utils.RecentSearchUtils$loadRecentSearches$$inlined$toDataClass$1
                }.getType());
                if (listM123527n == null) {
                    listM123527n = C41063f.m123527n();
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM123527n) {
                RecentSearchInfo recentSearchInfo = (RecentSearchInfo) obj;
                if (hasValidDate(recentSearchInfo.getPickUpTime(), recentSearchInfo.getDropOffTime(), recentSearchInfo.getPickupDate(), recentSearchInfo.getDropOffDate())) {
                    if (!recentSearchInfo.getPickupDate().isAfter(LocalDate.now())) {
                        if (recentSearchInfo.getPickupDate().isEqual(LocalDate.now())) {
                            String pickUpTime = recentSearchInfo.getPickUpTime();
                            String timeFormat = this.timeFormat;
                            Intrinsics.checkNotNullExpressionValue(timeFormat, "timeFormat");
                            String identifier = this.identifier;
                            Intrinsics.checkNotNullExpressionValue(identifier, "identifier");
                            LocalTime localTime = CarSearchParamsDataKt.toLocalTime(pickUpTime, timeFormat, identifier);
                            LocalTime localTimeNow = LocalTime.now();
                            Intrinsics.checkNotNullExpressionValue(localTimeNow, "now(...)");
                            if (JodaExtensionsKt.isAfterOrEqual(localTime, localTimeNow)) {
                            }
                        }
                    }
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (IOException e14) {
            this.carsTelemetryLogger.log(new RecentSearchLoadError(), C41076s.m123584f(new Pair("error", String.valueOf(e14.getMessage()))));
            return C41063f.m123527n();
        } catch (Exception e15) {
            this.carsTelemetryLogger.log(new RecentSearchLoadError(), C41076s.m123584f(new Pair("error", String.valueOf(e15.getMessage()))));
            return C41063f.m123527n();
        }
    }

    @SuppressLint({"CheckResult"})
    public final void saveRecentSearch(@NotNull final RecentSearchInfo recentSearchInfo) {
        Intrinsics.checkNotNullParameter(recentSearchInfo, "recentSearchInfo");
        AbstractC80833b.m255779d(new Callable() { // from class: com.expedia.cars.utils.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return RecentSearchUtils.saveRecentSearch$lambda$1(this.f51414d, recentSearchInfo);
            }
        }).m255789j(C76443a.m239500d()).m255788h(new InterfaceC88511a() { // from class: com.expedia.cars.utils.b
            @Override // zs3.InterfaceC88511a
            public final void run() {
                RecentSearchUtils.saveRecentSearch$lambda$2();
            }
        }, new InterfaceC88517g() { // from class: com.expedia.cars.utils.RecentSearchUtils.saveRecentSearch.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                RecentSearchUtils.this.getCarsTelemetryLogger().log(new RecentSearchSaveError(), C41076s.m123584f(new Pair("error", String.valueOf(it.getMessage()))));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveRecentSearch$lambda$2() {
    }
}
