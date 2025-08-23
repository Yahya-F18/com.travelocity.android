package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.LocalDate;
import com.google.android.libraries.places.api.model.LocalTime;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.Period;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.android.libraries.places.api.model.SpecialDay;
import com.google.android.libraries.places.api.model.TimeOfWeek;
import com.google.android.libraries.places.internal.zzjn;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import mm3.C52609q;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzjk {
    private static final AbstractC55510m0 zza = AbstractC55510m0.m172914a().m172937f("OPERATIONAL", Place.BusinessStatus.OPERATIONAL).m172937f("CLOSED_TEMPORARILY", Place.BusinessStatus.CLOSED_TEMPORARILY).m172937f("CLOSED_PERMANENTLY", Place.BusinessStatus.CLOSED_PERMANENTLY).m172934c();
    private static final AbstractC55510m0 zzb = AbstractC55510m0.m172914a().m172937f(PlaceTypes.ACCOUNTING, Place.Type.ACCOUNTING).m172937f(PlaceTypes.ADMINISTRATIVE_AREA_LEVEL_1, Place.Type.ADMINISTRATIVE_AREA_LEVEL_1).m172937f(PlaceTypes.ADMINISTRATIVE_AREA_LEVEL_2, Place.Type.ADMINISTRATIVE_AREA_LEVEL_2).m172937f(PlaceTypes.ADMINISTRATIVE_AREA_LEVEL_3, Place.Type.ADMINISTRATIVE_AREA_LEVEL_3).m172937f(PlaceTypes.ADMINISTRATIVE_AREA_LEVEL_4, Place.Type.ADMINISTRATIVE_AREA_LEVEL_4).m172937f(PlaceTypes.ADMINISTRATIVE_AREA_LEVEL_5, Place.Type.ADMINISTRATIVE_AREA_LEVEL_5).m172937f(PlaceTypes.AIRPORT, Place.Type.AIRPORT).m172937f(PlaceTypes.AMUSEMENT_PARK, Place.Type.AMUSEMENT_PARK).m172937f(PlaceTypes.AQUARIUM, Place.Type.AQUARIUM).m172937f(PlaceTypes.ARCHIPELAGO, Place.Type.ARCHIPELAGO).m172937f(PlaceTypes.ART_GALLERY, Place.Type.ART_GALLERY).m172937f(PlaceTypes.ATM, Place.Type.ATM).m172937f(PlaceTypes.BAKERY, Place.Type.BAKERY).m172937f(PlaceTypes.BANK, Place.Type.BANK).m172937f(PlaceTypes.BAR, Place.Type.BAR).m172937f(PlaceTypes.BEAUTY_SALON, Place.Type.BEAUTY_SALON).m172937f(PlaceTypes.BICYCLE_STORE, Place.Type.BICYCLE_STORE).m172937f(PlaceTypes.BOOK_STORE, Place.Type.BOOK_STORE).m172937f(PlaceTypes.BOWLING_ALLEY, Place.Type.BOWLING_ALLEY).m172937f(PlaceTypes.BUS_STATION, Place.Type.BUS_STATION).m172937f(PlaceTypes.CAFE, Place.Type.CAFE).m172937f(PlaceTypes.CAMPGROUND, Place.Type.CAMPGROUND).m172937f(PlaceTypes.CAR_DEALER, Place.Type.CAR_DEALER).m172937f(PlaceTypes.CAR_RENTAL, Place.Type.CAR_RENTAL).m172937f(PlaceTypes.CAR_REPAIR, Place.Type.CAR_REPAIR).m172937f(PlaceTypes.CAR_WASH, Place.Type.CAR_WASH).m172937f(PlaceTypes.CASINO, Place.Type.CASINO).m172937f(PlaceTypes.CEMETERY, Place.Type.CEMETERY).m172937f(PlaceTypes.CHURCH, Place.Type.CHURCH).m172937f(PlaceTypes.CITY_HALL, Place.Type.CITY_HALL).m172937f(PlaceTypes.CLOTHING_STORE, Place.Type.CLOTHING_STORE).m172937f(PlaceTypes.COLLOQUIAL_AREA, Place.Type.COLLOQUIAL_AREA).m172937f(PlaceTypes.CONTINENT, Place.Type.CONTINENT).m172937f(PlaceTypes.CONVENIENCE_STORE, Place.Type.CONVENIENCE_STORE).m172937f("country", Place.Type.COUNTRY).m172937f(PlaceTypes.COURTHOUSE, Place.Type.COURTHOUSE).m172937f(PlaceTypes.DENTIST, Place.Type.DENTIST).m172937f(PlaceTypes.DEPARTMENT_STORE, Place.Type.DEPARTMENT_STORE).m172937f(PlaceTypes.DOCTOR, Place.Type.DOCTOR).m172937f(PlaceTypes.DRUGSTORE, Place.Type.DRUGSTORE).m172937f(PlaceTypes.ELECTRICIAN, Place.Type.ELECTRICIAN).m172937f(PlaceTypes.ELECTRONICS_STORE, Place.Type.ELECTRONICS_STORE).m172937f(PlaceTypes.EMBASSY, Place.Type.EMBASSY).m172937f(PlaceTypes.ESTABLISHMENT, Place.Type.ESTABLISHMENT).m172937f(PlaceTypes.FINANCE, Place.Type.FINANCE).m172937f(PlaceTypes.FIRE_STATION, Place.Type.FIRE_STATION).m172937f(PlaceTypes.FLOOR, Place.Type.FLOOR).m172937f(PlaceTypes.FLORIST, Place.Type.FLORIST).m172937f(PlaceTypes.FOOD, Place.Type.FOOD).m172937f(PlaceTypes.FUNERAL_HOME, Place.Type.FUNERAL_HOME).m172937f(PlaceTypes.FURNITURE_STORE, Place.Type.FURNITURE_STORE).m172937f(PlaceTypes.GAS_STATION, Place.Type.GAS_STATION).m172937f(PlaceTypes.GENERAL_CONTRACTOR, Place.Type.GENERAL_CONTRACTOR).m172937f(PlaceTypes.GEOCODE, Place.Type.GEOCODE).m172937f("grocery_or_supermarket", Place.Type.GROCERY_OR_SUPERMARKET).m172937f(PlaceTypes.GYM, Place.Type.GYM).m172937f(PlaceTypes.HAIR_CARE, Place.Type.HAIR_CARE).m172937f(PlaceTypes.HARDWARE_STORE, Place.Type.HARDWARE_STORE).m172937f(PlaceTypes.HEALTH, Place.Type.HEALTH).m172937f(PlaceTypes.HINDU_TEMPLE, Place.Type.HINDU_TEMPLE).m172937f(PlaceTypes.HOME_GOODS_STORE, Place.Type.HOME_GOODS_STORE).m172937f(PlaceTypes.HOSPITAL, Place.Type.HOSPITAL).m172937f(PlaceTypes.INSURANCE_AGENCY, Place.Type.INSURANCE_AGENCY).m172937f(PlaceTypes.INTERSECTION, Place.Type.INTERSECTION).m172937f(PlaceTypes.JEWELRY_STORE, Place.Type.JEWELRY_STORE).m172937f(PlaceTypes.LAUNDRY, Place.Type.LAUNDRY).m172937f(PlaceTypes.LAWYER, Place.Type.LAWYER).m172937f(PlaceTypes.LIBRARY, Place.Type.LIBRARY).m172937f(PlaceTypes.LIGHT_RAIL_STATION, Place.Type.LIGHT_RAIL_STATION).m172937f(PlaceTypes.LIQUOR_STORE, Place.Type.LIQUOR_STORE).m172937f(PlaceTypes.LOCAL_GOVERNMENT_OFFICE, Place.Type.LOCAL_GOVERNMENT_OFFICE).m172937f(PlaceTypes.LOCALITY, Place.Type.LOCALITY).m172937f(PlaceTypes.LOCKSMITH, Place.Type.LOCKSMITH).m172937f("lodging", Place.Type.LODGING).m172937f(PlaceTypes.MEAL_DELIVERY, Place.Type.MEAL_DELIVERY).m172937f(PlaceTypes.MEAL_TAKEAWAY, Place.Type.MEAL_TAKEAWAY).m172937f(PlaceTypes.MOSQUE, Place.Type.MOSQUE).m172937f(PlaceTypes.MOVIE_RENTAL, Place.Type.MOVIE_RENTAL).m172937f(PlaceTypes.MOVIE_THEATER, Place.Type.MOVIE_THEATER).m172937f(PlaceTypes.MOVING_COMPANY, Place.Type.MOVING_COMPANY).m172937f(PlaceTypes.MUSEUM, Place.Type.MUSEUM).m172937f(PlaceTypes.NATURAL_FEATURE, Place.Type.NATURAL_FEATURE).m172937f(PlaceTypes.NEIGHBORHOOD, Place.Type.NEIGHBORHOOD).m172937f(PlaceTypes.NIGHT_CLUB, Place.Type.NIGHT_CLUB).m172937f(PlaceTypes.PAINTER, Place.Type.PAINTER).m172937f(PlaceTypes.PARK, Place.Type.PARK).m172937f(PlaceTypes.PARKING, Place.Type.PARKING).m172937f(PlaceTypes.PET_STORE, Place.Type.PET_STORE).m172937f(PlaceTypes.PHARMACY, Place.Type.PHARMACY).m172937f(PlaceTypes.PHYSIOTHERAPIST, Place.Type.PHYSIOTHERAPIST).m172937f(PlaceTypes.PLACE_OF_WORSHIP, Place.Type.PLACE_OF_WORSHIP).m172937f(PlaceTypes.PLUMBER, Place.Type.PLUMBER).m172937f(PlaceTypes.PLUS_CODE, Place.Type.PLUS_CODE).m172937f(PlaceTypes.POINT_OF_INTEREST, Place.Type.POINT_OF_INTEREST).m172937f(PlaceTypes.POLICE, Place.Type.POLICE).m172937f(PlaceTypes.POLITICAL, Place.Type.POLITICAL).m172937f(PlaceTypes.POST_BOX, Place.Type.POST_BOX).m172937f(PlaceTypes.POST_OFFICE, Place.Type.POST_OFFICE).m172937f(PlaceTypes.POSTAL_CODE_PREFIX, Place.Type.POSTAL_CODE_PREFIX).m172937f(PlaceTypes.POSTAL_CODE_SUFFIX, Place.Type.POSTAL_CODE_SUFFIX).m172937f(PlaceTypes.POSTAL_CODE, Place.Type.POSTAL_CODE).m172937f(PlaceTypes.POSTAL_TOWN, Place.Type.POSTAL_TOWN).m172937f(PlaceTypes.PREMISE, Place.Type.PREMISE).m172937f(PlaceTypes.PRIMARY_SCHOOL, Place.Type.PRIMARY_SCHOOL).m172937f(PlaceTypes.REAL_ESTATE_AGENCY, Place.Type.REAL_ESTATE_AGENCY).m172937f(PlaceTypes.RESTAURANT, Place.Type.RESTAURANT).m172937f(PlaceTypes.ROOFING_CONTRACTOR, Place.Type.ROOFING_CONTRACTOR).m172937f(PlaceTypes.ROOM, Place.Type.ROOM).m172937f(PlaceTypes.ROUTE, Place.Type.ROUTE).m172937f(PlaceTypes.RV_PARK, Place.Type.RV_PARK).m172937f(PlaceTypes.SCHOOL, Place.Type.SCHOOL).m172937f(PlaceTypes.SECONDARY_SCHOOL, Place.Type.SECONDARY_SCHOOL).m172937f(PlaceTypes.SHOE_STORE, Place.Type.SHOE_STORE).m172937f(PlaceTypes.SHOPPING_MALL, Place.Type.SHOPPING_MALL).m172937f(PlaceTypes.SPA, Place.Type.SPA).m172937f(PlaceTypes.STADIUM, Place.Type.STADIUM).m172937f(PlaceTypes.STORAGE, Place.Type.STORAGE).m172937f(PlaceTypes.STORE, Place.Type.STORE).m172937f(PlaceTypes.STREET_ADDRESS, Place.Type.STREET_ADDRESS).m172937f(PlaceTypes.STREET_NUMBER, Place.Type.STREET_NUMBER).m172937f(PlaceTypes.SUBLOCALITY_LEVEL_1, Place.Type.SUBLOCALITY_LEVEL_1).m172937f(PlaceTypes.SUBLOCALITY_LEVEL_2, Place.Type.SUBLOCALITY_LEVEL_2).m172937f(PlaceTypes.SUBLOCALITY_LEVEL_3, Place.Type.SUBLOCALITY_LEVEL_3).m172937f(PlaceTypes.SUBLOCALITY_LEVEL_4, Place.Type.SUBLOCALITY_LEVEL_4).m172937f(PlaceTypes.SUBLOCALITY_LEVEL_5, Place.Type.SUBLOCALITY_LEVEL_5).m172937f(PlaceTypes.SUBLOCALITY, Place.Type.SUBLOCALITY).m172937f(PlaceTypes.SUBPREMISE, Place.Type.SUBPREMISE).m172937f(PlaceTypes.SUBWAY_STATION, Place.Type.SUBWAY_STATION).m172937f(PlaceTypes.SUPERMARKET, Place.Type.SUPERMARKET).m172937f(PlaceTypes.SYNAGOGUE, Place.Type.SYNAGOGUE).m172937f(PlaceTypes.TAXI_STAND, Place.Type.TAXI_STAND).m172937f(PlaceTypes.TOURIST_ATTRACTION, Place.Type.TOURIST_ATTRACTION).m172937f(PlaceTypes.TOWN_SQUARE, Place.Type.TOWN_SQUARE).m172937f(PlaceTypes.TRAIN_STATION, Place.Type.TRAIN_STATION).m172937f(PlaceTypes.TRANSIT_STATION, Place.Type.TRANSIT_STATION).m172937f(PlaceTypes.TRAVEL_AGENCY, Place.Type.TRAVEL_AGENCY).m172937f(PlaceTypes.UNIVERSITY, Place.Type.UNIVERSITY).m172937f(PlaceTypes.VETERINARY_CARE, Place.Type.VETERINARY_CARE).m172937f(PlaceTypes.ZOO, Place.Type.ZOO).m172934c();
    private static final AbstractC55510m0 zzc = AbstractC55510m0.m172914a().m172937f("ACCESS", OpeningHours.HoursType.ACCESS).m172937f("BREAKFAST", OpeningHours.HoursType.BREAKFAST).m172937f("BRUNCH", OpeningHours.HoursType.BRUNCH).m172937f("DELIVERY", OpeningHours.HoursType.DELIVERY).m172937f("DINNER", OpeningHours.HoursType.DINNER).m172937f("DRIVE_THROUGH", OpeningHours.HoursType.DRIVE_THROUGH).m172937f("HAPPY_HOUR", OpeningHours.HoursType.HAPPY_HOUR).m172937f("KITCHEN", OpeningHours.HoursType.KITCHEN).m172937f("LUNCH", OpeningHours.HoursType.LUNCH).m172937f("ONLINE_SERVICE_HOURS", OpeningHours.HoursType.ONLINE_SERVICE_HOURS).m172937f("PICKUP", OpeningHours.HoursType.PICKUP).m172937f("SENIOR_HOURS", OpeningHours.HoursType.SENIOR_HOURS).m172937f("TAKEOUT", OpeningHours.HoursType.TAKEOUT).m172934c();

    public static TimeOfWeek zza(zzjn.zzd.zzc zzcVar) {
        LocalTime localTimeNewInstance;
        DayOfWeek dayOfWeek;
        LocalDate localDateZzb = null;
        if (zzcVar == null) {
            return null;
        }
        try {
            Integer num = (Integer) C52609q.m165297r(zzcVar.zza(), "Unable to convert Pablo response to TimeOfWeek: The \"day\" field is missing.");
            String str = (String) C52609q.m165297r(zzcVar.zzb(), "Unable to convert Pablo response to TimeOfWeek: The \"time\" field is missing.");
            if (str != null) {
                String str2 = String.format("Unable to convert %s to LocalTime, must be of format \"hhmm\".", str);
                C52609q.m165284e(str.length() == 4, str2);
                try {
                    localTimeNewInstance = LocalTime.newInstance(Integer.parseInt(str.substring(0, 2)), Integer.parseInt(str.substring(2, 4)));
                } catch (NumberFormatException e14) {
                    throw new IllegalArgumentException(str2, e14);
                }
            } else {
                localTimeNewInstance = null;
            }
            LocalTime localTime = (LocalTime) C52609q.m165296q(localTimeNewInstance);
            try {
                localDateZzb = zzb(zzcVar.zzc());
            } catch (IllegalArgumentException unused) {
            }
            switch (num.intValue()) {
                case 0:
                    dayOfWeek = DayOfWeek.SUNDAY;
                    break;
                case 1:
                    dayOfWeek = DayOfWeek.MONDAY;
                    break;
                case 2:
                    dayOfWeek = DayOfWeek.TUESDAY;
                    break;
                case 3:
                    dayOfWeek = DayOfWeek.WEDNESDAY;
                    break;
                case 4:
                    dayOfWeek = DayOfWeek.THURSDAY;
                    break;
                case 5:
                    dayOfWeek = DayOfWeek.FRIDAY;
                    break;
                case 6:
                    dayOfWeek = DayOfWeek.SATURDAY;
                    break;
                default:
                    throw new IllegalArgumentException("pabloDayOfWeek can only be an integer between 0 and 6");
            }
            TimeOfWeek.Builder builder = TimeOfWeek.builder(dayOfWeek, localTime);
            builder.setDate(localDateZzb);
            builder.setTruncated(Boolean.TRUE.equals(zzcVar.zzd()));
            return builder.build();
        } catch (NullPointerException e15) {
            throw new IllegalArgumentException(e15.getMessage(), e15);
        }
    }

    public static LocalDate zzb(String str) {
        if (str == null) {
            return null;
        }
        try {
            return LocalDate.newInstance(Integer.parseInt(str.substring(0, 4)), Integer.parseInt(str.substring(5, 7)), Integer.parseInt(str.substring(8, 10)));
        } catch (IllegalArgumentException e14) {
            throw new IllegalArgumentException(String.format("Unable to convert %s to LocalDate; date should be in format YYYY-MM-DD.", str), e14);
        }
    }

    public static List zzc(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    @Deprecated
    public static List zzd(List list) {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z14 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            AbstractC55510m0 abstractC55510m0 = zzb;
            if (abstractC55510m0.containsKey(str)) {
                arrayList.add((Place.Type) abstractC55510m0.get(str));
            } else {
                z14 = true;
            }
        }
        if (z14) {
            arrayList.add(Place.Type.OTHER);
        }
        return arrayList;
    }

    public static Place.BooleanPlaceAttributeValue zze(Boolean bool) {
        return bool == null ? Place.BooleanPlaceAttributeValue.UNKNOWN : bool.booleanValue() ? Place.BooleanPlaceAttributeValue.TRUE : Place.BooleanPlaceAttributeValue.FALSE;
    }

    public static List zzf(List list) {
        return list != null ? list : new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.google.android.libraries.places.api.model.Place zzg(com.google.android.libraries.places.internal.zzjn r10, java.util.List r11) throws com.google.android.gms.common.api.ApiException {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzjk.zzg(com.google.android.libraries.places.internal.zzjn, java.util.List):com.google.android.libraries.places.api.model.Place");
    }

    private static OpeningHours zzh(zzjn.zzd zzdVar) {
        ArrayList arrayList;
        SpecialDay specialDayBuild;
        Period periodBuild;
        if (zzdVar == null) {
            return null;
        }
        OpeningHours.Builder builder = OpeningHours.builder();
        AbstractC55507l0<zzjn.zzd.zza> abstractC55507l0Zza = zzdVar.zza();
        if (abstractC55507l0Zza.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (zzjn.zzd.zza zzaVar : abstractC55507l0Zza) {
                if (zzaVar != null) {
                    Period.Builder builder2 = Period.builder();
                    builder2.setOpen(zza(zzaVar.zzb()));
                    builder2.setClose(zza(zzaVar.zza()));
                    periodBuild = builder2.build();
                } else {
                    periodBuild = null;
                }
                zzk(arrayList, periodBuild);
            }
        }
        builder.setPeriods(zzf(arrayList));
        builder.setWeekdayText(zzdVar.zzb());
        builder.setHoursType((OpeningHours.HoursType) zzc.getOrDefault(zzdVar.zzc(), null));
        AbstractC55507l0<zzjn.zzd.zzb> abstractC55507l0Zzd = zzdVar.zzd();
        ArrayList arrayList2 = new ArrayList();
        if (!abstractC55507l0Zzd.isEmpty()) {
            for (zzjn.zzd.zzb zzbVar : abstractC55507l0Zzd) {
                if (zzbVar == null) {
                    specialDayBuild = null;
                } else {
                    try {
                        SpecialDay.Builder builder3 = SpecialDay.builder((LocalDate) C52609q.m165296q(zzb(zzbVar.zza())));
                        builder3.setExceptional(Boolean.TRUE.equals(zzbVar.zzb()));
                        specialDayBuild = builder3.build();
                    } catch (IllegalArgumentException | NullPointerException unused) {
                    }
                }
                zzk(arrayList2, specialDayBuild);
            }
        }
        builder.setSpecialDays(arrayList2);
        return builder.build();
    }

    private static LatLng zzi(zzjn.zzc.zza zzaVar) {
        if (zzaVar == null) {
            return null;
        }
        Double dZza = zzaVar.zza();
        Double dZzb = zzaVar.zzb();
        if (dZza == null || dZzb == null) {
            return null;
        }
        return new LatLng(dZza.doubleValue(), dZzb.doubleValue());
    }

    private static ApiException zzj(String str) {
        return new ApiException(new Status(8, "Unexpected server error: ".concat(String.valueOf(str))));
    }

    private static boolean zzk(Collection collection, Object obj) {
        if (obj != null) {
            return collection.add(obj);
        }
        return false;
    }
}
