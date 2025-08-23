package ds3;

import android.text.TextUtils;

/* compiled from: ProductCategory.java */
/* renamed from: ds3.f */
/* loaded from: classes11.dex */
public enum EnumC23113f {
    ANIMALS_AND_PET_SUPPLIES("Animals & Pet Supplies"),
    APPAREL_AND_ACCESSORIES("Apparel & Accessories"),
    ARTS_AND_ENTERTAINMENT("Arts & Entertainment"),
    BABY_AND_TODDLER("Baby & Toddler"),
    BUSINESS_AND_INDUSTRIAL("Business & Industrial"),
    CAMERAS_AND_OPTICS("Cameras & Optics"),
    ELECTRONICS("Electronics"),
    FOOD_BEVERAGES_AND_TOBACCO("Food, Beverages & Tobacco"),
    FURNITURE("Furniture"),
    HARDWARE("Hardware"),
    HEALTH_AND_BEAUTY("Health & Beauty"),
    HOME_AND_GARDEN("Home & Garden"),
    LUGGAGE_AND_BAGS("Luggage & Bags"),
    MATURE("Mature"),
    MEDIA("Media"),
    OFFICE_SUPPLIES("Office Supplies"),
    RELIGIOUS_AND_CEREMONIAL("Religious & Ceremonial"),
    SOFTWARE("Software"),
    SPORTING_GOODS("Sporting Goods"),
    TOYS_AND_GAMES("Toys & Games"),
    VEHICLES_AND_PARTS("Vehicles & Parts");


    /* renamed from: d */
    public String f80482d;

    EnumC23113f(String str) {
        this.f80482d = str;
    }

    /* renamed from: i */
    public static EnumC23113f m67673i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (EnumC23113f enumC23113f : values()) {
            if (enumC23113f.f80482d.equalsIgnoreCase(str)) {
                return enumC23113f;
            }
        }
        return null;
    }

    /* renamed from: b */
    public String m67674b() {
        return this.f80482d;
    }
}
