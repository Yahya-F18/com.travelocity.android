package com.expedia.bookings.data.sdui;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUIPageInfoFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007H\u0016J\u001c\u0010\n\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0002¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactoryImpl;", "Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactory;", "<init>", "()V", "getSDUIPageInfo", "Lcom/expedia/bookings/data/sdui/SDUIPageInfo;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "parsePageInfo", ModuleResponse.JSON_PROPERTY_ELEMENT, "PageName", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUIPageInfoFactoryImpl implements SDUIPageInfoFactory {

    @NotNull
    public static final SDUIPageInfoFactoryImpl INSTANCE = new SDUIPageInfoFactoryImpl();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SDUIPageInfoFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactoryImpl$PageName;", "", "analyticsPageName", "", "qualtricsPageName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "getQualtricsPageName", "TRIP_ITEM_DETAILS", "TRIP_OVERVIEW", "UNKNOWN", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PageName {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PageName[] $VALUES;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final PageName TRIP_ITEM_DETAILS = new PageName("TRIP_ITEM_DETAILS", 0, "app.Trip.ItemDetail", Constants.SURVEY_TID_PAGE_NAME);
        public static final PageName TRIP_OVERVIEW = new PageName("TRIP_OVERVIEW", 1, "app.Trip.Overview", "overview");
        public static final PageName UNKNOWN = new PageName("UNKNOWN", 2, "unknown", "");

        @NotNull
        private final String analyticsPageName;

        @NotNull
        private final String qualtricsPageName;

        /* compiled from: SDUIPageInfoFactory.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIPageInfoFactoryImpl$PageName$Companion;", "", "<init>", "()V", "getQualtricsPageName", "", "value", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final String getQualtricsPageName(String value) {
                PageName pageName;
                String qualtricsPageName;
                PageName[] pageNameArrValues = PageName.values();
                int length = pageNameArrValues.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        pageName = null;
                        break;
                    }
                    pageName = pageNameArrValues[i14];
                    if (Intrinsics.m123810e(pageName.getAnalyticsPageName(), value)) {
                        break;
                    }
                    i14++;
                }
                return (pageName == null || (qualtricsPageName = pageName.getQualtricsPageName()) == null) ? PageName.UNKNOWN.getQualtricsPageName() : qualtricsPageName;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ PageName[] $values() {
            return new PageName[]{TRIP_ITEM_DETAILS, TRIP_OVERVIEW, UNKNOWN};
        }

        static {
            PageName[] pageNameArr$values = $values();
            $VALUES = pageNameArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(pageNameArr$values);
            INSTANCE = new Companion(null);
        }

        private PageName(String str, int i14, String str2, String str3) {
            this.analyticsPageName = str2;
            this.qualtricsPageName = str3;
        }

        @NotNull
        public static EnumEntries<PageName> getEntries() {
            return $ENTRIES;
        }

        public static PageName valueOf(String str) {
            return (PageName) Enum.valueOf(PageName.class, str);
        }

        public static PageName[] values() {
            return (PageName[]) $VALUES.clone();
        }

        @NotNull
        public final String getAnalyticsPageName() {
            return this.analyticsPageName;
        }

        @NotNull
        public final String getQualtricsPageName() {
            return this.qualtricsPageName;
        }
    }

    private SDUIPageInfoFactoryImpl() {
    }

    private final SDUIPageInfo parsePageInfo(Map<String, ? extends Object> element) {
        String str;
        Object obj = element.get("brand");
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj;
        String str3 = (String) element.get("siteCountryCode");
        String str4 = (String) element.get("lobDomain");
        Map map = (Map) element.get("pageInfo");
        String lowerCase = null;
        if ((map != null ? map.get("pageName") : null) != null) {
            Object obj2 = map.get("pageName");
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.String");
            str = (String) obj2;
        } else {
            str = "unknown";
        }
        if (str3 != null) {
            lowerCase = str3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return new SDUIPageInfo(str2, lowerCase, str4, PageName.INSTANCE.getQualtricsPageName(str));
    }

    @Override // com.expedia.bookings.data.sdui.SDUIPageInfoFactory
    public SDUIPageInfo getSDUIPageInfo(Map<String, ? extends Object> extensions) {
        Object obj;
        Object next;
        if (extensions == null || (obj = extensions.get("analytics")) == null) {
            return null;
        }
        Iterator it = ((List) obj).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Map) next).containsKey("tealiumUtagData")) {
                break;
            }
        }
        Map map = (Map) next;
        Map<String, ? extends Object> map2 = (Map) (map != null ? map.get("tealiumUtagData") : null);
        if (map2 != null) {
            return INSTANCE.parsePageInfo(map2);
        }
        return null;
    }
}
