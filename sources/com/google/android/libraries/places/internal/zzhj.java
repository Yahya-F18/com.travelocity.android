package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.AccessibilityOptions;
import com.google.android.libraries.places.api.model.AddressComponent;
import com.google.android.libraries.places.api.model.AddressComponents;
import com.google.android.libraries.places.api.model.AuthorAttribution;
import com.google.android.libraries.places.api.model.AuthorAttributions;
import com.google.android.libraries.places.api.model.ConnectorAggregation;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.EVChargeOptions;
import com.google.android.libraries.places.api.model.EVConnectorType;
import com.google.android.libraries.places.api.model.FuelOptions;
import com.google.android.libraries.places.api.model.FuelPrice;
import com.google.android.libraries.places.api.model.LocalDate;
import com.google.android.libraries.places.api.model.LocalTime;
import com.google.android.libraries.places.api.model.Money;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.ParkingOptions;
import com.google.android.libraries.places.api.model.PaymentOptions;
import com.google.android.libraries.places.api.model.Period;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlusCode;
import com.google.android.libraries.places.api.model.Review;
import com.google.android.libraries.places.api.model.SpecialDay;
import com.google.android.libraries.places.api.model.SubDestination;
import com.google.android.libraries.places.api.model.TimeOfWeek;
import io.ably.lib.util.AgentHeaderCreator;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import mm3.C52613u;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;
import nm3.C55528s0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzhj {
    private final zzhq zza;
    private final AbstractC55510m0 zzb = AbstractC55510m0.m172914a().m172937f(zzalj.OPERATIONAL, Place.BusinessStatus.OPERATIONAL).m172937f(zzalj.CLOSED_TEMPORARILY, Place.BusinessStatus.CLOSED_TEMPORARILY).m172937f(zzalj.CLOSED_PERMANENTLY, Place.BusinessStatus.CLOSED_PERMANENTLY).m172934c();
    private final AbstractC55510m0 zzc = AbstractC55510m0.m172914a().m172937f(zzalv.ACCESS, OpeningHours.HoursType.ACCESS).m172937f(zzalv.BREAKFAST, OpeningHours.HoursType.BREAKFAST).m172937f(zzalv.BRUNCH, OpeningHours.HoursType.BRUNCH).m172937f(zzalv.DELIVERY, OpeningHours.HoursType.DELIVERY).m172937f(zzalv.DINNER, OpeningHours.HoursType.DINNER).m172937f(zzalv.DRIVE_THROUGH, OpeningHours.HoursType.DRIVE_THROUGH).m172937f(zzalv.HAPPY_HOUR, OpeningHours.HoursType.HAPPY_HOUR).m172937f(zzalv.KITCHEN, OpeningHours.HoursType.KITCHEN).m172937f(zzalv.LUNCH, OpeningHours.HoursType.LUNCH).m172937f(zzalv.ONLINE_SERVICE_HOURS, OpeningHours.HoursType.ONLINE_SERVICE_HOURS).m172937f(zzalv.PICKUP, OpeningHours.HoursType.PICKUP).m172937f(zzalv.SENIOR_HOURS, OpeningHours.HoursType.SENIOR_HOURS).m172937f(zzalv.TAKEOUT, OpeningHours.HoursType.TAKEOUT).m172934c();
    private final AbstractC55510m0 zzd = AbstractC55510m0.m172914a().m172937f(zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED, EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED).m172937f(zzakk.EV_CONNECTOR_TYPE_OTHER, EVConnectorType.EV_CONNECTOR_TYPE_OTHER).m172937f(zzakk.EV_CONNECTOR_TYPE_J1772, EVConnectorType.EV_CONNECTOR_TYPE_J1772).m172937f(zzakk.EV_CONNECTOR_TYPE_TYPE_2, EVConnectorType.EV_CONNECTOR_TYPE_TYPE_2).m172937f(zzakk.EV_CONNECTOR_TYPE_CHADEMO, EVConnectorType.EV_CONNECTOR_TYPE_CHADEMO).m172937f(zzakk.EV_CONNECTOR_TYPE_CCS_COMBO_1, EVConnectorType.EV_CONNECTOR_TYPE_CCS_COMBO_1).m172937f(zzakk.EV_CONNECTOR_TYPE_CCS_COMBO_2, EVConnectorType.EV_CONNECTOR_TYPE_CCS_COMBO_2).m172937f(zzakk.EV_CONNECTOR_TYPE_TESLA, EVConnectorType.EV_CONNECTOR_TYPE_TESLA).m172937f(zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T, EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T).m172937f(zzakk.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET, EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET).m172934c();
    private final AbstractC55510m0 zze = AbstractC55510m0.m172914a().m172937f(zzakn.FUEL_TYPE_UNSPECIFIED, FuelPrice.FuelType.FUEL_TYPE_UNSPECIFIED).m172937f(zzakn.DIESEL, FuelPrice.FuelType.DIESEL).m172937f(zzakn.REGULAR_UNLEADED, FuelPrice.FuelType.REGULAR_UNLEADED).m172937f(zzakn.MIDGRADE, FuelPrice.FuelType.MIDGRADE).m172937f(zzakn.PREMIUM, FuelPrice.FuelType.PREMIUM).m172937f(zzakn.SP91, FuelPrice.FuelType.SP91).m172937f(zzakn.SP91_E10, FuelPrice.FuelType.SP91_E10).m172937f(zzakn.SP92, FuelPrice.FuelType.SP92).m172937f(zzakn.SP95, FuelPrice.FuelType.SP95).m172937f(zzakn.SP95_E10, FuelPrice.FuelType.SP95_E10).m172937f(zzakn.SP98, FuelPrice.FuelType.SP98).m172937f(zzakn.SP99, FuelPrice.FuelType.SP99).m172937f(zzakn.SP100, FuelPrice.FuelType.SP100).m172937f(zzakn.LPG, FuelPrice.FuelType.LPG).m172937f(zzakn.E80, FuelPrice.FuelType.E80).m172937f(zzakn.E85, FuelPrice.FuelType.E85).m172937f(zzakn.METHANE, FuelPrice.FuelType.METHANE).m172937f(zzakn.BIO_DIESEL, FuelPrice.FuelType.BIO_DIESEL).m172937f(zzakn.TRUCK_DIESEL, FuelPrice.FuelType.TRUCK_DIESEL).m172934c();

    public zzhj(zzhq zzhqVar) {
        this.zza = zzhqVar;
    }

    private final List zzf(List list) throws ApiException {
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zzg((zzaly) it.next()));
        }
        return arrayList;
    }

    private final OpeningHours zzg(zzaly zzalyVar) throws ApiException {
        OpeningHours.Builder builder = OpeningHours.builder();
        List listZza = zzalyVar.zza();
        ArrayList arrayList = new ArrayList();
        Iterator it = listZza.iterator();
        while (true) {
            TimeOfWeek timeOfWeekZzs = null;
            if (!it.hasNext()) {
                break;
            }
            zzalu zzaluVar = (zzalu) it.next();
            Period.Builder builder2 = Period.builder();
            builder2.setOpen(zzaluVar.zza() ? zzs(zzaluVar.zzc()) : null);
            if (zzaluVar.zzd()) {
                timeOfWeekZzs = zzs(zzaluVar.zze());
            }
            builder2.setClose(timeOfWeekZzs);
            arrayList.add(builder2.build());
        }
        builder.setPeriods(arrayList);
        builder.setWeekdayText(zzalyVar.zzc());
        builder.setHoursType((OpeningHours.HoursType) this.zzc.getOrDefault(zzalyVar.zzd(), null));
        List listZze = zzalyVar.zze();
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = listZze.iterator();
        while (it4.hasNext()) {
            try {
                SpecialDay.Builder builder3 = SpecialDay.builder(zzo(((zzalx) it4.next()).zza()));
                builder3.setExceptional(true);
                arrayList2.add(builder3.build());
            } catch (IllegalArgumentException e14) {
                throw zzh(String.format("Special day is not properly defined: %s", e14.getMessage()));
            }
        }
        builder.setSpecialDays(arrayList2);
        return builder.build();
    }

    private static final ApiException zzh(String str) {
        return new ApiException(new Status(8, "Unexpected server error: ".concat(String.valueOf(str))));
    }

    private static final String zzi(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private static final Place.BooleanPlaceAttributeValue zzj(boolean z14, boolean z15) {
        return !z14 ? Place.BooleanPlaceAttributeValue.UNKNOWN : z15 ? Place.BooleanPlaceAttributeValue.TRUE : Place.BooleanPlaceAttributeValue.FALSE;
    }

    private static final String zzk(String str) {
        return str.startsWith("//") ? "https:".concat(str) : str;
    }

    private static final String zzl(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return str.concat(".png");
    }

    private static final Instant zzm(zzars zzarsVar) {
        return Instant.ofEpochSecond(zzarsVar.zzc(), zzarsVar.zzd());
    }

    private static final LatLng zzn(zzasr zzasrVar) {
        return new LatLng(zzasrVar.zzc(), zzasrVar.zzd());
    }

    private static final LocalDate zzo(zzasp zzaspVar) {
        return LocalDate.newInstance(zzaspVar.zzc(), zzaspVar.zzd(), zzaspVar.zze());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzp(String str, String str2) {
        zzoi zzoiVar = new zzoi(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);
        int i14 = zzol.zza;
        zzoiVar.zza(zzol.zza(str, zzok.zza));
        zzoiVar.zzb(str2);
        return zzoiVar.zzc().zza();
    }

    private static final Uri zzq(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return Uri.parse(str);
    }

    private static final AuthorAttribution zzr(zzair zzairVar) throws ApiException {
        String strZza = zzairVar.zza();
        if (strZza.isEmpty()) {
            throw zzh("Author name not provided for an AuthorAttribution result.");
        }
        AuthorAttribution.Builder builder = AuthorAttribution.builder(strZza);
        builder.setUri(zzi(zzairVar.zzc()));
        builder.setPhotoUri(zzi(zzairVar.zzd()));
        return builder.build();
    }

    private static final TimeOfWeek zzs(zzalt zzaltVar) throws ApiException {
        DayOfWeek dayOfWeek;
        int iZza = zzaltVar.zza();
        LocalTime localTimeNewInstance = LocalTime.newInstance(zzaltVar.zzc(), zzaltVar.zzd());
        LocalDate localDateZzo = zzaltVar.zze() ? zzo(zzaltVar.zzf()) : null;
        switch (iZza) {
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
                throw zzh("Day of week must an integer between 0 and 6");
        }
        TimeOfWeek.Builder builder = TimeOfWeek.builder(dayOfWeek, localTimeNewInstance);
        builder.setDate(localDateZzo);
        builder.setTruncated(zzaltVar.zzg());
        return builder.build();
    }

    public final Place zza(zzamh zzamhVar) throws ApiException {
        AddressComponents addressComponentsNewInstance;
        EVChargeOptions eVChargeOptionsNewInstance;
        Integer numValueOf;
        ArrayList arrayList;
        AuthorAttributions authorAttributionsNewInstance;
        PlusCode plusCodeBuild;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Place.Builder builder = Place.builder();
        zzalb zzalbVarZzaO = zzamhVar.zzaO();
        AccessibilityOptions.Builder builder2 = AccessibilityOptions.builder();
        builder2.setWheelchairAccessibleParking(zzj(zzalbVarZzaO.zza(), zzalbVarZzaO.zzc()));
        builder2.setWheelchairAccessibleEntrance(zzj(zzalbVarZzaO.zzd(), zzalbVarZzaO.zze()));
        builder2.setWheelchairAccessibleRestroom(zzj(zzalbVarZzaO.zzf(), zzalbVarZzaO.zzg()));
        builder2.setWheelchairAccessibleSeating(zzj(zzalbVarZzaO.zzh(), zzalbVarZzaO.zzi()));
        builder.setAccessibilityOptions(builder2.build());
        builder.setAddress(zzi(zzamhVar.zzl()));
        List<zzald> listZzn = zzamhVar.zzn();
        LatLngBounds latLngBounds = null;
        if (listZzn.isEmpty()) {
            addressComponentsNewInstance = null;
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (zzald zzaldVar : listZzn) {
                try {
                    AddressComponent.Builder builder3 = AddressComponent.builder(zzaldVar.zza(), zzaldVar.zzd());
                    builder3.setShortName(zzi(zzaldVar.zzc()));
                    arrayList4.add(builder3.build());
                } catch (IllegalArgumentException e14) {
                    throw zzh(String.format("AddressComponent is not properly defined: %s.", e14.getMessage()));
                }
            }
            addressComponentsNewInstance = AddressComponents.newInstance(arrayList4);
        }
        builder.setAddressComponents(addressComponentsNewInstance);
        String strZzD = zzamhVar.zzD();
        builder.setAdrFormatAddress(strZzD.isEmpty() ? null : zzoj.zza(strZzD).zza());
        builder.setAllowsDogs(zzj(zzamhVar.zzaD(), zzamhVar.zzaE()));
        List listZzG = zzamhVar.zzG();
        builder.setAttributions(listZzG.isEmpty() ? null : (List) listZzG.stream().map(new Function(this) { // from class: com.google.android.libraries.places.internal.zzhk
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                zzalh zzalhVar = (zzalh) obj;
                return zzhj.zzp(zzhj.zzk(zzalhVar.zzc()), zzalhVar.zza());
            }
        }).collect(AbstractC55507l0.m172895L()));
        builder.setBusinessStatus((Place.BusinessStatus) this.zzb.getOrDefault(zzamhVar.zzE(), null));
        builder.setCurbsidePickup(zzj(zzamhVar.zzR(), zzamhVar.zzS()));
        builder.setCurrentOpeningHours(zzamhVar.zzaj() ? zzg(zzamhVar.zzak()) : null);
        builder.setCurrentSecondaryOpeningHours(zzf(zzamhVar.zzal()));
        builder.setDelivery(zzj(zzamhVar.zzN(), zzamhVar.zzO()));
        builder.setDineIn(zzj(zzamhVar.zzP(), zzamhVar.zzQ()));
        builder.setDisplayName(zzamhVar.zzd() ? zzi(zzamhVar.zze().zzc()) : null);
        builder.setDisplayNameLanguageCode(zzamhVar.zzd() ? zzi(zzamhVar.zze().zzd()) : null);
        builder.setEditorialSummary(zzamhVar.zzan() ? zzi(zzamhVar.zzao().zzc()) : null);
        builder.setEditorialSummaryLanguageCode(zzamhVar.zzan() ? zzi(zzamhVar.zzao().zzd()) : null);
        if (zzamhVar.zzaR()) {
            zzakj zzakjVarZzaS = zzamhVar.zzaS();
            eVChargeOptionsNewInstance = EVChargeOptions.newInstance(Integer.valueOf(zzakjVarZzaS.zza()), (List) zzakjVarZzaS.zzc().stream().map(new Function() { // from class: com.google.android.libraries.places.internal.zzhm
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzc((zzakg) obj);
                }
            }).collect(AbstractC55507l0.m172895L()));
        } else {
            eVChargeOptionsNewInstance = null;
        }
        builder.setEvChargeOptions(eVChargeOptionsNewInstance);
        builder.setFormattedAddress(zzi(zzamhVar.zzl()));
        builder.setFuelOptions(zzamhVar.zzaP() ? FuelOptions.newInstance((List) zzamhVar.zzaQ().zza().stream().map(new Function() { // from class: com.google.android.libraries.places.internal.zzhl
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzb((zzako) obj);
            }
        }).collect(AbstractC55507l0.m172895L())) : null);
        builder.setGoodForChildren(zzj(zzamhVar.zzaB(), zzamhVar.zzaC()));
        builder.setGoodForGroups(zzj(zzamhVar.zzaH(), zzamhVar.zzaI()));
        builder.setGoodForWatchingSports(zzj(zzamhVar.zzaJ(), zzamhVar.zzaK()));
        builder.setGoogleMapsUri(zzq(zzamhVar.zzv()));
        String strZzK = zzamhVar.zzK();
        if (strZzK.isEmpty()) {
            numValueOf = null;
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strZzK));
            } catch (IllegalArgumentException unused) {
            }
        }
        builder.setIconBackgroundColor(numValueOf);
        builder.setIconMaskUrl(zzl(zzamhVar.zzJ()));
        builder.setIconUrl(zzl(zzamhVar.zzJ()));
        builder.setId(zzi(zzamhVar.zzc()));
        builder.setInternationalPhoneNumber(zzi(zzamhVar.zzk()));
        builder.setLatLng(zzamhVar.zzq() ? zzn(zzamhVar.zzr()) : null);
        builder.setLiveMusic(zzj(zzamhVar.zzar(), zzamhVar.zzas()));
        builder.setLocation(zzamhVar.zzq() ? zzn(zzamhVar.zzr()) : null);
        builder.setMenuForChildren(zzj(zzamhVar.zzat(), zzamhVar.zzau()));
        builder.setName(zzamhVar.zzd() ? zzi(zzamhVar.zze().zzc()) : null);
        builder.setNameLanguageCode(zzamhVar.zzd() ? zzi(zzamhVar.zze().zzd()) : null);
        builder.setNationalPhoneNumber(zzi(zzamhVar.zzj()));
        builder.setOpeningHours(zzamhVar.zzy() ? zzg(zzamhVar.zzz()) : null);
        builder.setOutdoorSeating(zzj(zzamhVar.zzap(), zzamhVar.zzaq()));
        zzama zzamaVarZzaM = zzamhVar.zzaM();
        ParkingOptions.Builder builder4 = ParkingOptions.builder();
        builder4.setFreeParkingLot(zzj(zzamaVarZzaM.zza(), zzamaVarZzaM.zzc()));
        builder4.setPaidParkingLot(zzj(zzamaVarZzaM.zzd(), zzamaVarZzaM.zze()));
        builder4.setFreeStreetParking(zzj(zzamaVarZzaM.zzf(), zzamaVarZzaM.zzg()));
        builder4.setPaidStreetParking(zzj(zzamaVarZzaM.zzh(), zzamaVarZzaM.zzi()));
        builder4.setValetParking(zzj(zzamaVarZzaM.zzj(), zzamaVarZzaM.zzk()));
        builder4.setFreeGarageParking(zzj(zzamaVarZzaM.zzl(), zzamaVarZzaM.zzm()));
        builder4.setPaidGarageParking(zzj(zzamaVarZzaM.zzn(), zzamaVarZzaM.zzo()));
        builder.setParkingOptions(builder4.build());
        zzamc zzamcVarZzaL = zzamhVar.zzaL();
        PaymentOptions.Builder builder5 = PaymentOptions.builder();
        builder5.setAcceptsCreditCards(zzj(zzamcVarZzaL.zza(), zzamcVarZzaL.zzc()));
        builder5.setAcceptsDebitCards(zzj(zzamcVarZzaL.zzd(), zzamcVarZzaL.zze()));
        builder5.setAcceptsCashOnly(zzj(zzamcVarZzaL.zzf(), zzamcVarZzaL.zzg()));
        builder5.setAcceptsNfc(zzj(zzamcVarZzaL.zzh(), zzamcVarZzaL.zzi()));
        builder.setPaymentOptions(builder5.build());
        builder.setPhoneNumber(zzi(zzamhVar.zzk()));
        List<zzakx> listZzC = zzamhVar.zzC();
        if (listZzC.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (zzakx zzakxVar : listZzC) {
                String strZza = zzakxVar.zza();
                if (strZza.isEmpty() || strZza.split(AgentHeaderCreator.AGENT_DIVIDER).length != 4) {
                    throw zzh("Photo reference not provided for a PhotoMetadata result.");
                }
                PhotoMetadata.Builder builder6 = PhotoMetadata.builder((String) C55528s0.m173032c(C52613u.m165314e('/').m165316g(strZza), 3));
                builder6.zzb(zzakxVar.zza());
                builder6.setAttributions((String) zzakxVar.zze().stream().map(new Function(this) { // from class: com.google.android.libraries.places.internal.zzhn
                    @Override // java.util.function.Function
                    public final /* synthetic */ Object apply(Object obj) {
                        zzair zzairVar = (zzair) obj;
                        return zzhj.zzp(zzhj.zzk(zzairVar.zzc()), zzairVar.zza());
                    }
                }).collect(Collectors.joining(", ")));
                builder6.setHeight(zzakxVar.zzd());
                builder6.setWidth(zzakxVar.zzc());
                List listZze = zzakxVar.zze();
                if (listZze.isEmpty()) {
                    authorAttributionsNewInstance = null;
                } else {
                    AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
                    Iterator it = listZze.iterator();
                    while (it.hasNext()) {
                        aVarM172898s.mo172869a(zzr((zzair) it.next()));
                    }
                    authorAttributionsNewInstance = AuthorAttributions.newInstance(aVarM172898s.m172910k());
                }
                builder6.setAuthorAttributions(authorAttributionsNewInstance);
                arrayList.add(builder6.build());
            }
        }
        builder.setPhotoMetadatas(arrayList);
        builder.setPlaceTypes(zzamhVar.zzf().isEmpty() ? null : zzamhVar.zzf());
        if (zzamhVar.zzo()) {
            zzame zzameVarZzp = zzamhVar.zzp();
            PlusCode.Builder builder7 = PlusCode.builder();
            builder7.setCompoundCode(zzi(zzameVarZzp.zzc()));
            builder7.setGlobalCode(zzi(zzameVarZzp.zza()));
            plusCodeBuild = builder7.build();
        } else {
            plusCodeBuild = null;
        }
        builder.setPlusCode(plusCodeBuild);
        int iOrdinal = zzamhVar.zzF().ordinal();
        builder.setPriceLevel(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? null : 4 : 3 : 2 : 1 : 0);
        builder.setPrimaryType(zzi(zzamhVar.zzg()));
        builder.setPrimaryTypeDisplayName(zzamhVar.zzh() ? zzi(zzamhVar.zzi().zzc()) : null);
        builder.setPrimaryTypeDisplayNameLanguageCode(zzamhVar.zzh() ? zzi(zzamhVar.zzi().zzd()) : null);
        double dZzu = zzamhVar.zzu();
        builder.setRating(dZzu < 1.0d ? null : Double.valueOf(dZzu));
        builder.setReservable(zzj(zzamhVar.zzT(), zzamhVar.zzU()));
        builder.setResourceName(zzi(zzamhVar.zza()));
        builder.setRestroom(zzj(zzamhVar.zzaF(), zzamhVar.zzaG()));
        List<zzamt> listZzx = zzamhVar.zzx();
        if (listZzx.isEmpty()) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (zzamt zzamtVar : listZzx) {
                double dZzg = zzamtVar.zzg();
                if (dZzg == MapConstants.DEFAULT_COORDINATE) {
                    throw zzh("Review rating not provided for a Review result.");
                }
                if (!zzamtVar.zzh()) {
                    throw zzh("Author attribution not provided for a Review result.");
                }
                String strZza2 = zzamtVar.zzj() ? zzasj.zza(zzamtVar.zzk()) : null;
                String strZzi = zzamtVar.zzc() ? zzi(zzamtVar.zzd().zzc()) : null;
                String strZzi2 = zzamtVar.zzc() ? zzi(zzamtVar.zzd().zzd()) : null;
                String strZzi3 = zzamtVar.zze() ? zzi(zzamtVar.zzf().zzc()) : null;
                String strZzi4 = zzamtVar.zze() ? zzi(zzamtVar.zzf().zzd()) : null;
                String strZzi5 = zzi(zzamtVar.zza());
                Review.Builder builder8 = Review.builder(Double.valueOf(dZzg), zzr(zzamtVar.zzi()));
                builder8.setPublishTime(strZza2);
                builder8.setText(strZzi);
                builder8.setTextLanguageCode(strZzi2);
                builder8.setOriginalText(strZzi3);
                builder8.setOriginalTextLanguageCode(strZzi4);
                builder8.setRelativePublishTimeDescription(strZzi5);
                arrayList2.add(builder8.build());
            }
        }
        builder.setReviews(arrayList2);
        builder.setSecondaryOpeningHours(zzf(zzamhVar.zzam()));
        builder.setServesBeer(zzj(zzamhVar.zzab(), zzamhVar.zzac()));
        builder.setServesBreakfast(zzj(zzamhVar.zzV(), zzamhVar.zzW()));
        builder.setServesBrunch(zzj(zzamhVar.zzaf(), zzamhVar.zzag()));
        builder.setServesCocktails(zzj(zzamhVar.zzav(), zzamhVar.zzaw()));
        builder.setServesCoffee(zzj(zzamhVar.zzaz(), zzamhVar.zzaA()));
        builder.setServesDessert(zzj(zzamhVar.zzax(), zzamhVar.zzay()));
        builder.setServesDinner(zzj(zzamhVar.zzZ(), zzamhVar.zzaa()));
        builder.setServesLunch(zzj(zzamhVar.zzX(), zzamhVar.zzY()));
        builder.setServesVegetarianFood(zzj(zzamhVar.zzah(), zzamhVar.zzai()));
        builder.setServesWine(zzj(zzamhVar.zzad(), zzamhVar.zzae()));
        builder.setShortFormattedAddress(zzi(zzamhVar.zzm()));
        List<zzamg> listZzaN = zzamhVar.zzaN();
        if (listZzaN.isEmpty()) {
            arrayList3 = null;
        } else {
            arrayList3 = new ArrayList();
            for (zzamg zzamgVar : listZzaN) {
                arrayList3.add(SubDestination.newInstance(zzamgVar.zzc(), zzamgVar.zza()));
            }
        }
        builder.setSubDestinations(arrayList3);
        builder.setTakeout(zzj(zzamhVar.zzL(), zzamhVar.zzM()));
        builder.setTypes(this.zza.zza(zzamhVar.zzf()));
        builder.setUserRatingCount(zzamhVar.zzH() ? Integer.valueOf(zzamhVar.zzI()) : null);
        builder.setUserRatingsTotal(zzamhVar.zzH() ? Integer.valueOf(zzamhVar.zzI()) : null);
        builder.setUtcOffsetMinutes(zzamhVar.zzA() ? Integer.valueOf(zzamhVar.zzB()) : null);
        if (zzamhVar.zzs()) {
            zzahe zzaheVarZzt = zzamhVar.zzt();
            latLngBounds = new LatLngBounds(zzn(zzaheVarZzt.zza()), zzn(zzaheVarZzt.zzc()));
        }
        builder.setViewport(latLngBounds);
        builder.setWebsiteUri(zzq(zzamhVar.zzw()));
        builder.setWheelchairAccessibleEntrance(zzj(zzamhVar.zzaO().zzd(), zzamhVar.zzaO().zze()));
        return builder.build();
    }

    public final /* synthetic */ FuelPrice zzb(zzako zzakoVar) {
        FuelPrice.FuelType fuelType = (FuelPrice.FuelType) this.zze.getOrDefault(zzakoVar.zza(), FuelPrice.FuelType.FUEL_TYPE_UNSPECIFIED);
        zzasv zzasvVarZzc = zzakoVar.zzc();
        return FuelPrice.newInstance(fuelType, Money.newInstance(zzasvVarZzc.zzc(), Long.valueOf(zzasvVarZzc.zzd()), Integer.valueOf(zzasvVarZzc.zze())), zzm(zzakoVar.zzd()));
    }

    public final /* synthetic */ ConnectorAggregation zzc(zzakg zzakgVar) {
        ConnectorAggregation.Builder builder = ConnectorAggregation.builder((EVConnectorType) this.zzd.getOrDefault(zzakgVar.zza(), EVConnectorType.EV_CONNECTOR_TYPE_UNSPECIFIED), Double.valueOf(zzakgVar.zzc()), Integer.valueOf(zzakgVar.zzd()));
        builder.setAvailableCount(zzakgVar.zze() ? Integer.valueOf(zzakgVar.zzf()) : null);
        builder.setOutOfServiceCount(zzakgVar.zzg() ? Integer.valueOf(zzakgVar.zzh()) : null);
        builder.setAvailabilityLastUpdateTime(zzakgVar.zzi() ? zzm(zzakgVar.zzj()) : null);
        return builder.build();
    }
}
