package ds3;

import android.text.TextUtils;

/* compiled from: BranchContentSchema.java */
/* renamed from: ds3.b */
/* loaded from: classes11.dex */
public enum EnumC23109b {
    COMMERCE_AUCTION,
    COMMERCE_BUSINESS,
    COMMERCE_OTHER,
    COMMERCE_PRODUCT,
    COMMERCE_RESTAURANT,
    COMMERCE_SERVICE,
    COMMERCE_TRAVEL_FLIGHT,
    COMMERCE_TRAVEL_HOTEL,
    COMMERCE_TRAVEL_OTHER,
    GAME_STATE,
    MEDIA_IMAGE,
    MEDIA_MIXED,
    MEDIA_MUSIC,
    MEDIA_OTHER,
    MEDIA_VIDEO,
    OTHER,
    TEXT_ARTICLE,
    TEXT_BLOG,
    TEXT_OTHER,
    TEXT_RECIPE,
    TEXT_REVIEW,
    TEXT_SEARCH_RESULTS,
    TEXT_STORY,
    TEXT_TECHNICAL_DOC;

    /* renamed from: b */
    public static EnumC23109b m67655b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (EnumC23109b enumC23109b : values()) {
            if (enumC23109b.name().equalsIgnoreCase(str)) {
                return enumC23109b;
            }
        }
        return null;
    }
}
