package com.expedia.hotels.deeplink;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HotelLandingPage.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/hotels/deeplink/HotelLandingPage;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "SEARCH", "RESULTS", "INFO_SITE", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelLandingPage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HotelLandingPage[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private final String id;
    public static final HotelLandingPage SEARCH = new HotelLandingPage("SEARCH", 0, "page_search");
    public static final HotelLandingPage RESULTS = new HotelLandingPage("RESULTS", 1, "page_results");
    public static final HotelLandingPage INFO_SITE = new HotelLandingPage("INFO_SITE", 2, "page_info_site");

    /* compiled from: HotelLandingPage.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/hotels/deeplink/HotelLandingPage$Companion;", "", "<init>", "()V", "fromId", "Lcom/expedia/hotels/deeplink/HotelLandingPage;", "id", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HotelLandingPage fromId(String id4) {
            HotelLandingPage hotelLandingPage = HotelLandingPage.SEARCH;
            if (Intrinsics.m123810e(id4, hotelLandingPage.getId())) {
                return hotelLandingPage;
            }
            HotelLandingPage hotelLandingPage2 = HotelLandingPage.RESULTS;
            if (Intrinsics.m123810e(id4, hotelLandingPage2.getId())) {
                return hotelLandingPage2;
            }
            HotelLandingPage hotelLandingPage3 = HotelLandingPage.INFO_SITE;
            if (Intrinsics.m123810e(id4, hotelLandingPage3.getId())) {
                return hotelLandingPage3;
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ HotelLandingPage[] $values() {
        return new HotelLandingPage[]{SEARCH, RESULTS, INFO_SITE};
    }

    static {
        HotelLandingPage[] hotelLandingPageArr$values = $values();
        $VALUES = hotelLandingPageArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(hotelLandingPageArr$values);
        INSTANCE = new Companion(null);
    }

    private HotelLandingPage(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<HotelLandingPage> getEntries() {
        return $ENTRIES;
    }

    public static HotelLandingPage valueOf(String str) {
        return (HotelLandingPage) Enum.valueOf(HotelLandingPage.class, str);
    }

    public static HotelLandingPage[] values() {
        return (HotelLandingPage[]) $VALUES.clone();
    }

    @NotNull
    public final String getId() {
        return this.id;
    }
}
