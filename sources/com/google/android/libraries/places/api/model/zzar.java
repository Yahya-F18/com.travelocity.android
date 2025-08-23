package com.google.android.libraries.places.api.model;

import android.net.Uri;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzar extends Place {
    private final String zzA;
    private final String zzB;
    private final List zzC;
    private final List zzD;
    private final List zzE;
    private final PlusCode zzF;
    private final Integer zzG;
    private final String zzH;
    private final String zzI;
    private final String zzJ;
    private final Double zzK;
    private final Place.BooleanPlaceAttributeValue zzL;
    private final List zzM;
    private final List zzN;
    private final Place.BooleanPlaceAttributeValue zzO;
    private final Place.BooleanPlaceAttributeValue zzP;
    private final Place.BooleanPlaceAttributeValue zzQ;
    private final Place.BooleanPlaceAttributeValue zzR;
    private final Place.BooleanPlaceAttributeValue zzS;
    private final Place.BooleanPlaceAttributeValue zzT;
    private final Place.BooleanPlaceAttributeValue zzU;
    private final Place.BooleanPlaceAttributeValue zzV;
    private final List zzW;
    private final Integer zzX;
    private final Integer zzY;
    private final Integer zzZ;
    private final String zza;
    private final LatLngBounds zzaa;
    private final Uri zzab;
    private final Uri zzac;
    private final Place.BooleanPlaceAttributeValue zzad;
    private final AccessibilityOptions zzae;
    private final ParkingOptions zzaf;
    private final PaymentOptions zzag;
    private final EVChargeOptions zzah;
    private final Place.BooleanPlaceAttributeValue zzai;
    private final Place.BooleanPlaceAttributeValue zzaj;
    private final Place.BooleanPlaceAttributeValue zzak;
    private final Place.BooleanPlaceAttributeValue zzal;
    private final Place.BooleanPlaceAttributeValue zzam;
    private final Place.BooleanPlaceAttributeValue zzan;
    private final Place.BooleanPlaceAttributeValue zzao;
    private final Place.BooleanPlaceAttributeValue zzap;
    private final Place.BooleanPlaceAttributeValue zzaq;
    private final Place.BooleanPlaceAttributeValue zzar;
    private final Place.BooleanPlaceAttributeValue zzas;
    private final List zzat;
    private final FuelOptions zzau;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final AddressComponents zze;
    private final List zzf;
    private final Place.BusinessStatus zzg;
    private final Place.BooleanPlaceAttributeValue zzh;
    private final OpeningHours zzi;
    private final Place.BooleanPlaceAttributeValue zzj;
    private final Place.BooleanPlaceAttributeValue zzk;
    private final String zzl;
    private final String zzm;
    private final Integer zzn;
    private final String zzo;
    private final String zzp;
    private final String zzq;
    private final LatLng zzr;
    private final LatLng zzs;
    private final String zzt;
    private final String zzu;
    private final String zzv;
    private final String zzw;
    private final String zzx;
    private final OpeningHours zzy;
    private final String zzz;

    public zzar(String str, String str2, String str3, String str4, AddressComponents addressComponents, List list, Place.BusinessStatus businessStatus, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue, OpeningHours openingHours, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3, String str5, String str6, Integer num, String str7, String str8, String str9, LatLng latLng, LatLng latLng2, String str10, String str11, String str12, String str13, String str14, OpeningHours openingHours2, String str15, String str16, String str17, List list2, List list3, List list4, PlusCode plusCode, Integer num2, String str18, String str19, String str20, Double d14, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4, List list5, List list6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue5, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue7, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue8, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue9, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue10, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue11, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue12, List list7, Integer num3, Integer num4, Integer num5, LatLngBounds latLngBounds, Uri uri, Uri uri2, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue13, AccessibilityOptions accessibilityOptions, ParkingOptions parkingOptions, PaymentOptions paymentOptions, EVChargeOptions eVChargeOptions, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue14, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue15, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue16, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue17, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue18, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue19, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue20, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue21, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue22, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue23, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue24, List list8, FuelOptions fuelOptions) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = addressComponents;
        this.zzf = list;
        this.zzg = businessStatus;
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null curbsidePickup");
        }
        this.zzh = booleanPlaceAttributeValue;
        this.zzi = openingHours;
        if (booleanPlaceAttributeValue2 == null) {
            throw new NullPointerException("Null delivery");
        }
        this.zzj = booleanPlaceAttributeValue2;
        if (booleanPlaceAttributeValue3 == null) {
            throw new NullPointerException("Null dineIn");
        }
        this.zzk = booleanPlaceAttributeValue3;
        this.zzl = str5;
        this.zzm = str6;
        this.zzn = num;
        this.zzo = str7;
        this.zzp = str8;
        this.zzq = str9;
        this.zzr = latLng;
        this.zzs = latLng2;
        this.zzt = str10;
        this.zzu = str11;
        this.zzv = str12;
        this.zzw = str13;
        this.zzx = str14;
        this.zzy = openingHours2;
        this.zzz = str15;
        this.zzA = str16;
        this.zzB = str17;
        this.zzC = list2;
        this.zzD = list3;
        this.zzE = list4;
        this.zzF = plusCode;
        this.zzG = num2;
        this.zzH = str18;
        this.zzI = str19;
        this.zzJ = str20;
        this.zzK = d14;
        if (booleanPlaceAttributeValue4 == null) {
            throw new NullPointerException("Null reservable");
        }
        this.zzL = booleanPlaceAttributeValue4;
        this.zzM = list5;
        this.zzN = list6;
        if (booleanPlaceAttributeValue5 == null) {
            throw new NullPointerException("Null servesBeer");
        }
        this.zzO = booleanPlaceAttributeValue5;
        if (booleanPlaceAttributeValue6 == null) {
            throw new NullPointerException("Null servesBreakfast");
        }
        this.zzP = booleanPlaceAttributeValue6;
        if (booleanPlaceAttributeValue7 == null) {
            throw new NullPointerException("Null servesBrunch");
        }
        this.zzQ = booleanPlaceAttributeValue7;
        if (booleanPlaceAttributeValue8 == null) {
            throw new NullPointerException("Null servesDinner");
        }
        this.zzR = booleanPlaceAttributeValue8;
        if (booleanPlaceAttributeValue9 == null) {
            throw new NullPointerException("Null servesLunch");
        }
        this.zzS = booleanPlaceAttributeValue9;
        if (booleanPlaceAttributeValue10 == null) {
            throw new NullPointerException("Null servesVegetarianFood");
        }
        this.zzT = booleanPlaceAttributeValue10;
        if (booleanPlaceAttributeValue11 == null) {
            throw new NullPointerException("Null servesWine");
        }
        this.zzU = booleanPlaceAttributeValue11;
        if (booleanPlaceAttributeValue12 == null) {
            throw new NullPointerException("Null takeout");
        }
        this.zzV = booleanPlaceAttributeValue12;
        this.zzW = list7;
        this.zzX = num3;
        this.zzY = num4;
        this.zzZ = num5;
        this.zzaa = latLngBounds;
        this.zzab = uri;
        this.zzac = uri2;
        if (booleanPlaceAttributeValue13 == null) {
            throw new NullPointerException("Null wheelchairAccessibleEntrance");
        }
        this.zzad = booleanPlaceAttributeValue13;
        this.zzae = accessibilityOptions;
        this.zzaf = parkingOptions;
        this.zzag = paymentOptions;
        this.zzah = eVChargeOptions;
        if (booleanPlaceAttributeValue14 == null) {
            throw new NullPointerException("Null outdoorSeating");
        }
        this.zzai = booleanPlaceAttributeValue14;
        if (booleanPlaceAttributeValue15 == null) {
            throw new NullPointerException("Null liveMusic");
        }
        this.zzaj = booleanPlaceAttributeValue15;
        if (booleanPlaceAttributeValue16 == null) {
            throw new NullPointerException("Null menuForChildren");
        }
        this.zzak = booleanPlaceAttributeValue16;
        if (booleanPlaceAttributeValue17 == null) {
            throw new NullPointerException("Null servesCocktails");
        }
        this.zzal = booleanPlaceAttributeValue17;
        if (booleanPlaceAttributeValue18 == null) {
            throw new NullPointerException("Null servesDessert");
        }
        this.zzam = booleanPlaceAttributeValue18;
        if (booleanPlaceAttributeValue19 == null) {
            throw new NullPointerException("Null servesCoffee");
        }
        this.zzan = booleanPlaceAttributeValue19;
        if (booleanPlaceAttributeValue20 == null) {
            throw new NullPointerException("Null goodForChildren");
        }
        this.zzao = booleanPlaceAttributeValue20;
        if (booleanPlaceAttributeValue21 == null) {
            throw new NullPointerException("Null allowsDogs");
        }
        this.zzap = booleanPlaceAttributeValue21;
        if (booleanPlaceAttributeValue22 == null) {
            throw new NullPointerException("Null restroom");
        }
        this.zzaq = booleanPlaceAttributeValue22;
        if (booleanPlaceAttributeValue23 == null) {
            throw new NullPointerException("Null goodForGroups");
        }
        this.zzar = booleanPlaceAttributeValue23;
        if (booleanPlaceAttributeValue24 == null) {
            throw new NullPointerException("Null goodForWatchingSports");
        }
        this.zzas = booleanPlaceAttributeValue24;
        this.zzat = list8;
        this.zzau = fuelOptions;
    }

    public final boolean equals(Object obj) {
        OpeningHours openingHours;
        String str;
        String str2;
        Integer num;
        String str3;
        String str4;
        String str5;
        LatLng latLng;
        LatLng latLng2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        OpeningHours openingHours2;
        String str11;
        String str12;
        String str13;
        List list;
        List list2;
        List list3;
        PlusCode plusCode;
        Integer num2;
        String str14;
        String str15;
        String str16;
        Double d14;
        List list4;
        List list5;
        List list6;
        Integer num3;
        Integer num4;
        Integer num5;
        LatLngBounds latLngBounds;
        Uri uri;
        Uri uri2;
        AccessibilityOptions accessibilityOptions;
        ParkingOptions parkingOptions;
        PaymentOptions paymentOptions;
        EVChargeOptions eVChargeOptions;
        List list7;
        FuelOptions fuelOptions;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Place) {
            Place place = (Place) obj;
            String str17 = this.zza;
            if (str17 != null ? str17.equals(place.getAddress()) : place.getAddress() == null) {
                String str18 = this.zzb;
                if (str18 != null ? str18.equals(place.getFormattedAddress()) : place.getFormattedAddress() == null) {
                    String str19 = this.zzc;
                    if (str19 != null ? str19.equals(place.getShortFormattedAddress()) : place.getShortFormattedAddress() == null) {
                        String str20 = this.zzd;
                        if (str20 != null ? str20.equals(place.getAdrFormatAddress()) : place.getAdrFormatAddress() == null) {
                            AddressComponents addressComponents = this.zze;
                            if (addressComponents != null ? addressComponents.equals(place.getAddressComponents()) : place.getAddressComponents() == null) {
                                List list8 = this.zzf;
                                if (list8 != null ? list8.equals(place.getAttributions()) : place.getAttributions() == null) {
                                    Place.BusinessStatus businessStatus = this.zzg;
                                    if (businessStatus != null ? businessStatus.equals(place.getBusinessStatus()) : place.getBusinessStatus() == null) {
                                        if (this.zzh.equals(place.getCurbsidePickup()) && ((openingHours = this.zzi) != null ? openingHours.equals(place.getCurrentOpeningHours()) : place.getCurrentOpeningHours() == null) && this.zzj.equals(place.getDelivery()) && this.zzk.equals(place.getDineIn()) && ((str = this.zzl) != null ? str.equals(place.getEditorialSummary()) : place.getEditorialSummary() == null) && ((str2 = this.zzm) != null ? str2.equals(place.getEditorialSummaryLanguageCode()) : place.getEditorialSummaryLanguageCode() == null) && ((num = this.zzn) != null ? num.equals(place.getIconBackgroundColor()) : place.getIconBackgroundColor() == null) && ((str3 = this.zzo) != null ? str3.equals(place.getIconUrl()) : place.getIconUrl() == null) && ((str4 = this.zzp) != null ? str4.equals(place.getIconMaskUrl()) : place.getIconMaskUrl() == null) && ((str5 = this.zzq) != null ? str5.equals(place.getId()) : place.getId() == null) && ((latLng = this.zzr) != null ? latLng.equals(place.getLatLng()) : place.getLatLng() == null) && ((latLng2 = this.zzs) != null ? latLng2.equals(place.getLocation()) : place.getLocation() == null) && ((str6 = this.zzt) != null ? str6.equals(place.getName()) : place.getName() == null) && ((str7 = this.zzu) != null ? str7.equals(place.getDisplayName()) : place.getDisplayName() == null) && ((str8 = this.zzv) != null ? str8.equals(place.getNameLanguageCode()) : place.getNameLanguageCode() == null) && ((str9 = this.zzw) != null ? str9.equals(place.getDisplayNameLanguageCode()) : place.getDisplayNameLanguageCode() == null) && ((str10 = this.zzx) != null ? str10.equals(place.getResourceName()) : place.getResourceName() == null) && ((openingHours2 = this.zzy) != null ? openingHours2.equals(place.getOpeningHours()) : place.getOpeningHours() == null) && ((str11 = this.zzz) != null ? str11.equals(place.getPhoneNumber()) : place.getPhoneNumber() == null) && ((str12 = this.zzA) != null ? str12.equals(place.getInternationalPhoneNumber()) : place.getInternationalPhoneNumber() == null) && ((str13 = this.zzB) != null ? str13.equals(place.getNationalPhoneNumber()) : place.getNationalPhoneNumber() == null) && ((list = this.zzC) != null ? list.equals(place.getPhotoMetadatas()) : place.getPhotoMetadatas() == null) && ((list2 = this.zzD) != null ? list2.equals(place.getReviews()) : place.getReviews() == null) && ((list3 = this.zzE) != null ? list3.equals(place.getPlaceTypes()) : place.getPlaceTypes() == null) && ((plusCode = this.zzF) != null ? plusCode.equals(place.getPlusCode()) : place.getPlusCode() == null) && ((num2 = this.zzG) != null ? num2.equals(place.getPriceLevel()) : place.getPriceLevel() == null) && ((str14 = this.zzH) != null ? str14.equals(place.getPrimaryType()) : place.getPrimaryType() == null) && ((str15 = this.zzI) != null ? str15.equals(place.getPrimaryTypeDisplayName()) : place.getPrimaryTypeDisplayName() == null) && ((str16 = this.zzJ) != null ? str16.equals(place.getPrimaryTypeDisplayNameLanguageCode()) : place.getPrimaryTypeDisplayNameLanguageCode() == null) && ((d14 = this.zzK) != null ? d14.equals(place.getRating()) : place.getRating() == null) && this.zzL.equals(place.getReservable()) && ((list4 = this.zzM) != null ? list4.equals(place.getSecondaryOpeningHours()) : place.getSecondaryOpeningHours() == null) && ((list5 = this.zzN) != null ? list5.equals(place.getCurrentSecondaryOpeningHours()) : place.getCurrentSecondaryOpeningHours() == null) && this.zzO.equals(place.getServesBeer()) && this.zzP.equals(place.getServesBreakfast()) && this.zzQ.equals(place.getServesBrunch()) && this.zzR.equals(place.getServesDinner()) && this.zzS.equals(place.getServesLunch()) && this.zzT.equals(place.getServesVegetarianFood()) && this.zzU.equals(place.getServesWine()) && this.zzV.equals(place.getTakeout()) && ((list6 = this.zzW) != null ? list6.equals(place.getTypes()) : place.getTypes() == null) && ((num3 = this.zzX) != null ? num3.equals(place.getUserRatingsTotal()) : place.getUserRatingsTotal() == null) && ((num4 = this.zzY) != null ? num4.equals(place.getUserRatingCount()) : place.getUserRatingCount() == null) && ((num5 = this.zzZ) != null ? num5.equals(place.getUtcOffsetMinutes()) : place.getUtcOffsetMinutes() == null) && ((latLngBounds = this.zzaa) != null ? latLngBounds.equals(place.getViewport()) : place.getViewport() == null) && ((uri = this.zzab) != null ? uri.equals(place.getWebsiteUri()) : place.getWebsiteUri() == null) && ((uri2 = this.zzac) != null ? uri2.equals(place.getGoogleMapsUri()) : place.getGoogleMapsUri() == null) && this.zzad.equals(place.getWheelchairAccessibleEntrance()) && ((accessibilityOptions = this.zzae) != null ? accessibilityOptions.equals(place.getAccessibilityOptions()) : place.getAccessibilityOptions() == null) && ((parkingOptions = this.zzaf) != null ? parkingOptions.equals(place.getParkingOptions()) : place.getParkingOptions() == null) && ((paymentOptions = this.zzag) != null ? paymentOptions.equals(place.getPaymentOptions()) : place.getPaymentOptions() == null) && ((eVChargeOptions = this.zzah) != null ? eVChargeOptions.equals(place.getEvChargeOptions()) : place.getEvChargeOptions() == null) && this.zzai.equals(place.getOutdoorSeating()) && this.zzaj.equals(place.getLiveMusic()) && this.zzak.equals(place.getMenuForChildren()) && this.zzal.equals(place.getServesCocktails()) && this.zzam.equals(place.getServesDessert()) && this.zzan.equals(place.getServesCoffee()) && this.zzao.equals(place.getGoodForChildren()) && this.zzap.equals(place.getAllowsDogs()) && this.zzaq.equals(place.getRestroom()) && this.zzar.equals(place.getGoodForGroups()) && this.zzas.equals(place.getGoodForWatchingSports()) && ((list7 = this.zzat) != null ? list7.equals(place.getSubDestinations()) : place.getSubDestinations() == null) && ((fuelOptions = this.zzau) != null ? fuelOptions.equals(place.getFuelOptions()) : place.getFuelOptions() == null)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public AccessibilityOptions getAccessibilityOptions() {
        return this.zzae;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public String getAddress() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public AddressComponents getAddressComponents() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getAdrFormatAddress() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getAllowsDogs() {
        return this.zzap;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<String> getAttributions() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BusinessStatus getBusinessStatus() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getCurbsidePickup() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public OpeningHours getCurrentOpeningHours() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<OpeningHours> getCurrentSecondaryOpeningHours() {
        return this.zzN;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getDelivery() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getDineIn() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getDisplayName() {
        return this.zzu;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getDisplayNameLanguageCode() {
        return this.zzw;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getEditorialSummary() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getEditorialSummaryLanguageCode() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public EVChargeOptions getEvChargeOptions() {
        return this.zzah;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getFormattedAddress() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public FuelOptions getFuelOptions() {
        return this.zzau;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getGoodForChildren() {
        return this.zzao;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getGoodForGroups() {
        return this.zzar;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getGoodForWatchingSports() {
        return this.zzas;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Uri getGoogleMapsUri() {
        return this.zzac;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Integer getIconBackgroundColor() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getIconMaskUrl() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public String getIconUrl() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getId() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getInternationalPhoneNumber() {
        return this.zzA;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public LatLng getLatLng() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getLiveMusic() {
        return this.zzaj;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public LatLng getLocation() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getMenuForChildren() {
        return this.zzak;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public String getName() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public String getNameLanguageCode() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getNationalPhoneNumber() {
        return this.zzB;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public OpeningHours getOpeningHours() {
        return this.zzy;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getOutdoorSeating() {
        return this.zzai;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public ParkingOptions getParkingOptions() {
        return this.zzaf;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public PaymentOptions getPaymentOptions() {
        return this.zzag;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public String getPhoneNumber() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<PhotoMetadata> getPhotoMetadatas() {
        return this.zzC;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<String> getPlaceTypes() {
        return this.zzE;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public PlusCode getPlusCode() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Integer getPriceLevel() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getPrimaryType() {
        return this.zzH;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getPrimaryTypeDisplayName() {
        return this.zzI;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getPrimaryTypeDisplayNameLanguageCode() {
        return this.zzJ;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Double getRating() {
        return this.zzK;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getReservable() {
        return this.zzL;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getResourceName() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getRestroom() {
        return this.zzaq;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<Review> getReviews() {
        return this.zzD;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<OpeningHours> getSecondaryOpeningHours() {
        return this.zzM;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBeer() {
        return this.zzO;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBreakfast() {
        return this.zzP;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBrunch() {
        return this.zzQ;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesCocktails() {
        return this.zzal;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesCoffee() {
        return this.zzan;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesDessert() {
        return this.zzam;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesDinner() {
        return this.zzR;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesLunch() {
        return this.zzS;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesVegetarianFood() {
        return this.zzT;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesWine() {
        return this.zzU;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public String getShortFormattedAddress() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public List<SubDestination> getSubDestinations() {
        return this.zzat;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getTakeout() {
        return this.zzV;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public List<Place.Type> getTypes() {
        return this.zzW;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Integer getUserRatingCount() {
        return this.zzY;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public Integer getUserRatingsTotal() {
        return this.zzX;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Integer getUtcOffsetMinutes() {
        return this.zzZ;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public LatLngBounds getViewport() {
        return this.zzaa;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Uri getWebsiteUri() {
        return this.zzab;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Deprecated
    public Place.BooleanPlaceAttributeValue getWheelchairAccessibleEntrance() {
        return this.zzad;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i14 = iHashCode ^ 1000003;
        String str3 = this.zzc;
        int iHashCode3 = ((((i14 * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        AddressComponents addressComponents = this.zze;
        int iHashCode5 = (iHashCode4 ^ (addressComponents == null ? 0 : addressComponents.hashCode())) * 1000003;
        List list = this.zzf;
        int iHashCode6 = (iHashCode5 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        Place.BusinessStatus businessStatus = this.zzg;
        int iHashCode7 = (((iHashCode6 ^ (businessStatus == null ? 0 : businessStatus.hashCode())) * 1000003) ^ this.zzh.hashCode()) * 1000003;
        OpeningHours openingHours = this.zzi;
        int iHashCode8 = (((((iHashCode7 ^ (openingHours == null ? 0 : openingHours.hashCode())) * 1000003) ^ this.zzj.hashCode()) * 1000003) ^ this.zzk.hashCode()) * 1000003;
        String str5 = this.zzl;
        int iHashCode9 = (iHashCode8 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.zzm;
        int iHashCode10 = (iHashCode9 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        Integer num = this.zzn;
        int iHashCode11 = (iHashCode10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str7 = this.zzo;
        int iHashCode12 = (iHashCode11 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.zzp;
        int iHashCode13 = (iHashCode12 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.zzq;
        int iHashCode14 = (iHashCode13 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        LatLng latLng = this.zzr;
        int iHashCode15 = (iHashCode14 ^ (latLng == null ? 0 : latLng.hashCode())) * 1000003;
        LatLng latLng2 = this.zzs;
        int iHashCode16 = (iHashCode15 ^ (latLng2 == null ? 0 : latLng2.hashCode())) * 1000003;
        String str10 = this.zzt;
        int iHashCode17 = (iHashCode16 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.zzu;
        int iHashCode18 = (iHashCode17 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
        String str12 = this.zzv;
        int iHashCode19 = (iHashCode18 ^ (str12 == null ? 0 : str12.hashCode())) * 1000003;
        String str13 = this.zzw;
        int iHashCode20 = (iHashCode19 ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
        String str14 = this.zzx;
        int iHashCode21 = (iHashCode20 ^ (str14 == null ? 0 : str14.hashCode())) * 1000003;
        OpeningHours openingHours2 = this.zzy;
        int iHashCode22 = (iHashCode21 ^ (openingHours2 == null ? 0 : openingHours2.hashCode())) * 1000003;
        String str15 = this.zzz;
        int iHashCode23 = (iHashCode22 ^ (str15 == null ? 0 : str15.hashCode())) * 1000003;
        String str16 = this.zzA;
        int iHashCode24 = (iHashCode23 ^ (str16 == null ? 0 : str16.hashCode())) * 1000003;
        String str17 = this.zzB;
        int iHashCode25 = (iHashCode24 ^ (str17 == null ? 0 : str17.hashCode())) * 1000003;
        List list2 = this.zzC;
        int iHashCode26 = (iHashCode25 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        List list3 = this.zzD;
        int iHashCode27 = (iHashCode26 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
        List list4 = this.zzE;
        int iHashCode28 = (iHashCode27 ^ (list4 == null ? 0 : list4.hashCode())) * 1000003;
        PlusCode plusCode = this.zzF;
        int iHashCode29 = (iHashCode28 ^ (plusCode == null ? 0 : plusCode.hashCode())) * 1000003;
        Integer num2 = this.zzG;
        int iHashCode30 = (iHashCode29 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str18 = this.zzH;
        int iHashCode31 = (iHashCode30 ^ (str18 == null ? 0 : str18.hashCode())) * 1000003;
        String str19 = this.zzI;
        int iHashCode32 = (iHashCode31 ^ (str19 == null ? 0 : str19.hashCode())) * 1000003;
        String str20 = this.zzJ;
        int iHashCode33 = (iHashCode32 ^ (str20 == null ? 0 : str20.hashCode())) * 1000003;
        Double d14 = this.zzK;
        int iHashCode34 = (((iHashCode33 ^ (d14 == null ? 0 : d14.hashCode())) * 1000003) ^ this.zzL.hashCode()) * 1000003;
        List list5 = this.zzM;
        int iHashCode35 = (iHashCode34 ^ (list5 == null ? 0 : list5.hashCode())) * 1000003;
        List list6 = this.zzN;
        int iHashCode36 = (((((((((((((((((iHashCode35 ^ (list6 == null ? 0 : list6.hashCode())) * 1000003) ^ this.zzO.hashCode()) * 1000003) ^ this.zzP.hashCode()) * 1000003) ^ this.zzQ.hashCode()) * 1000003) ^ this.zzR.hashCode()) * 1000003) ^ this.zzS.hashCode()) * 1000003) ^ this.zzT.hashCode()) * 1000003) ^ this.zzU.hashCode()) * 1000003) ^ this.zzV.hashCode()) * 1000003;
        List list7 = this.zzW;
        int iHashCode37 = (iHashCode36 ^ (list7 == null ? 0 : list7.hashCode())) * 1000003;
        Integer num3 = this.zzX;
        int iHashCode38 = (iHashCode37 ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Integer num4 = this.zzY;
        int iHashCode39 = (iHashCode38 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
        Integer num5 = this.zzZ;
        int iHashCode40 = (iHashCode39 ^ (num5 == null ? 0 : num5.hashCode())) * 1000003;
        LatLngBounds latLngBounds = this.zzaa;
        int iHashCode41 = (iHashCode40 ^ (latLngBounds == null ? 0 : latLngBounds.hashCode())) * 1000003;
        Uri uri = this.zzab;
        int iHashCode42 = (iHashCode41 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        Uri uri2 = this.zzac;
        int iHashCode43 = (((iHashCode42 ^ (uri2 == null ? 0 : uri2.hashCode())) * 1000003) ^ this.zzad.hashCode()) * 1000003;
        AccessibilityOptions accessibilityOptions = this.zzae;
        int iHashCode44 = (iHashCode43 ^ (accessibilityOptions == null ? 0 : accessibilityOptions.hashCode())) * 1000003;
        ParkingOptions parkingOptions = this.zzaf;
        int iHashCode45 = (iHashCode44 ^ (parkingOptions == null ? 0 : parkingOptions.hashCode())) * 1000003;
        PaymentOptions paymentOptions = this.zzag;
        int iHashCode46 = (iHashCode45 ^ (paymentOptions == null ? 0 : paymentOptions.hashCode())) * 1000003;
        EVChargeOptions eVChargeOptions = this.zzah;
        int iHashCode47 = (((((((((((((((((((((((iHashCode46 ^ (eVChargeOptions == null ? 0 : eVChargeOptions.hashCode())) * 1000003) ^ this.zzai.hashCode()) * 1000003) ^ this.zzaj.hashCode()) * 1000003) ^ this.zzak.hashCode()) * 1000003) ^ this.zzal.hashCode()) * 1000003) ^ this.zzam.hashCode()) * 1000003) ^ this.zzan.hashCode()) * 1000003) ^ this.zzao.hashCode()) * 1000003) ^ this.zzap.hashCode()) * 1000003) ^ this.zzaq.hashCode()) * 1000003) ^ this.zzar.hashCode()) * 1000003) ^ this.zzas.hashCode()) * 1000003;
        List list8 = this.zzat;
        int iHashCode48 = (iHashCode47 ^ (list8 == null ? 0 : list8.hashCode())) * 1000003;
        FuelOptions fuelOptions = this.zzau;
        return iHashCode48 ^ (fuelOptions != null ? fuelOptions.hashCode() : 0);
    }

    public final String toString() {
        PlusCode plusCode = this.zzF;
        List list = this.zzE;
        List list2 = this.zzD;
        List list3 = this.zzC;
        OpeningHours openingHours = this.zzy;
        LatLng latLng = this.zzs;
        LatLng latLng2 = this.zzr;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = this.zzk;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2 = this.zzj;
        OpeningHours openingHours2 = this.zzi;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3 = this.zzh;
        Place.BusinessStatus businessStatus = this.zzg;
        List list4 = this.zzf;
        String strValueOf = String.valueOf(this.zze);
        String strValueOf2 = String.valueOf(list4);
        String strValueOf3 = String.valueOf(businessStatus);
        String string = booleanPlaceAttributeValue3.toString();
        String strValueOf4 = String.valueOf(openingHours2);
        String string2 = booleanPlaceAttributeValue2.toString();
        String string3 = booleanPlaceAttributeValue.toString();
        String strValueOf5 = String.valueOf(latLng2);
        String strValueOf6 = String.valueOf(latLng);
        String strValueOf7 = String.valueOf(openingHours);
        String strValueOf8 = String.valueOf(list3);
        String strValueOf9 = String.valueOf(list2);
        String strValueOf10 = String.valueOf(list);
        String strValueOf11 = String.valueOf(plusCode);
        String string4 = this.zzL.toString();
        String strValueOf12 = String.valueOf(this.zzM);
        String strValueOf13 = String.valueOf(this.zzN);
        String string5 = this.zzO.toString();
        String string6 = this.zzP.toString();
        String string7 = this.zzQ.toString();
        FuelOptions fuelOptions = this.zzau;
        List list5 = this.zzat;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4 = this.zzas;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue5 = this.zzar;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue6 = this.zzaq;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue7 = this.zzap;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue8 = this.zzao;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue9 = this.zzan;
        String str = this.zza;
        String str2 = this.zzb;
        String str3 = this.zzc;
        String str4 = this.zzd;
        String str5 = this.zzl;
        String str6 = this.zzm;
        Integer num = this.zzn;
        String str7 = this.zzo;
        String str8 = this.zzp;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue10 = this.zzR;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue11 = this.zzS;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue12 = this.zzT;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue13 = this.zzU;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue14 = this.zzV;
        List list6 = this.zzW;
        LatLngBounds latLngBounds = this.zzaa;
        Uri uri = this.zzab;
        Uri uri2 = this.zzac;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue15 = this.zzad;
        AccessibilityOptions accessibilityOptions = this.zzae;
        ParkingOptions parkingOptions = this.zzaf;
        PaymentOptions paymentOptions = this.zzag;
        EVChargeOptions eVChargeOptions = this.zzah;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue16 = this.zzai;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue17 = this.zzaj;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue18 = this.zzak;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue19 = this.zzal;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue20 = this.zzam;
        String string8 = booleanPlaceAttributeValue10.toString();
        String string9 = booleanPlaceAttributeValue11.toString();
        String string10 = booleanPlaceAttributeValue12.toString();
        String string11 = booleanPlaceAttributeValue13.toString();
        String string12 = booleanPlaceAttributeValue14.toString();
        String strValueOf14 = String.valueOf(list6);
        String strValueOf15 = String.valueOf(latLngBounds);
        String strValueOf16 = String.valueOf(uri);
        String strValueOf17 = String.valueOf(uri2);
        String string13 = booleanPlaceAttributeValue15.toString();
        String strValueOf18 = String.valueOf(accessibilityOptions);
        String strValueOf19 = String.valueOf(parkingOptions);
        String strValueOf20 = String.valueOf(paymentOptions);
        String strValueOf21 = String.valueOf(eVChargeOptions);
        String string14 = booleanPlaceAttributeValue16.toString();
        String string15 = booleanPlaceAttributeValue17.toString();
        String string16 = booleanPlaceAttributeValue18.toString();
        String string17 = booleanPlaceAttributeValue19.toString();
        String string18 = booleanPlaceAttributeValue20.toString();
        String string19 = booleanPlaceAttributeValue9.toString();
        String string20 = booleanPlaceAttributeValue8.toString();
        String string21 = booleanPlaceAttributeValue7.toString();
        String string22 = booleanPlaceAttributeValue6.toString();
        String string23 = booleanPlaceAttributeValue5.toString();
        String string24 = booleanPlaceAttributeValue4.toString();
        String strValueOf22 = String.valueOf(list5);
        String strValueOf23 = String.valueOf(fuelOptions);
        int length = String.valueOf(str).length() + 33 + String.valueOf(str2).length() + 24 + String.valueOf(str3).length() + 19 + String.valueOf(str4).length() + 20 + strValueOf.length() + 15 + strValueOf2.length() + 17 + strValueOf3.length() + 17 + string.length() + 22 + strValueOf4.length() + 11 + string2.length() + 9 + string3.length() + 19 + String.valueOf(str5).length();
        int length2 = length + 31 + String.valueOf(str6).length() + 22 + String.valueOf(num).length() + 10 + String.valueOf(str7).length();
        int length3 = String.valueOf(str8).length();
        Double d14 = this.zzK;
        String str9 = this.zzJ;
        String str10 = this.zzI;
        String str11 = this.zzH;
        Integer num2 = this.zzG;
        String str12 = this.zzB;
        String str13 = this.zzA;
        String str14 = this.zzz;
        String str15 = this.zzx;
        String str16 = this.zzw;
        String str17 = this.zzv;
        String str18 = this.zzu;
        String str19 = this.zzt;
        String str20 = this.zzq;
        int length4 = length2 + 14 + length3 + 5 + String.valueOf(str20).length() + 9 + strValueOf5.length() + 11 + strValueOf6.length() + 7 + String.valueOf(str19).length() + 14 + String.valueOf(str18).length() + 19 + String.valueOf(str17).length() + 26 + String.valueOf(str16).length() + 15 + String.valueOf(str15).length() + 15 + strValueOf7.length() + 14 + String.valueOf(str14).length() + 27 + String.valueOf(str13).length() + 22 + String.valueOf(str12).length() + 17 + strValueOf8.length() + 10 + strValueOf9.length() + 13 + strValueOf10.length() + 11 + strValueOf11.length() + 13 + String.valueOf(num2).length() + 14 + String.valueOf(str11).length() + 25 + String.valueOf(str10).length() + 37 + String.valueOf(str9).length() + 9 + String.valueOf(d14).length() + 13 + string4.length() + 24 + strValueOf12.length() + 31 + strValueOf13.length() + 13 + string5.length() + 18 + string6.length() + 15;
        int length5 = string7.length();
        Integer num3 = this.zzZ;
        Integer num4 = this.zzY;
        Integer num5 = this.zzX;
        StringBuilder sb4 = new StringBuilder(length4 + length5 + 15 + string8.length() + 14 + string9.length() + 23 + string10.length() + 13 + string11.length() + 10 + string12.length() + 8 + strValueOf14.length() + 19 + String.valueOf(num5).length() + 18 + String.valueOf(num4).length() + 19 + String.valueOf(num3).length() + 11 + strValueOf15.length() + 13 + strValueOf16.length() + 16 + strValueOf17.length() + 31 + string13.length() + 23 + strValueOf18.length() + 17 + strValueOf19.length() + 17 + strValueOf20.length() + 18 + strValueOf21.length() + 17 + string14.length() + 12 + string15.length() + 18 + string16.length() + 18 + string17.length() + 16 + string18.length() + 15 + string19.length() + 18 + string20.length() + 13 + string21.length() + 11 + string22.length() + 16 + string23.length() + 24 + string24.length() + 18 + strValueOf22.length() + 14 + strValueOf23.length() + 1);
        sb4.append("Place{address=");
        sb4.append(str);
        sb4.append(", formattedAddress=");
        sb4.append(str2);
        sb4.append(", shortFormattedAddress=");
        sb4.append(str3);
        sb4.append(", adrFormatAddress=");
        sb4.append(str4);
        sb4.append(", addressComponents=");
        sb4.append(strValueOf);
        sb4.append(", attributions=");
        sb4.append(strValueOf2);
        sb4.append(", businessStatus=");
        sb4.append(strValueOf3);
        sb4.append(", curbsidePickup=");
        sb4.append(string);
        sb4.append(", currentOpeningHours=");
        sb4.append(strValueOf4);
        sb4.append(", delivery=");
        sb4.append(string2);
        sb4.append(", dineIn=");
        sb4.append(string3);
        sb4.append(", editorialSummary=");
        sb4.append(str5);
        sb4.append(", editorialSummaryLanguageCode=");
        sb4.append(str6);
        sb4.append(", iconBackgroundColor=");
        sb4.append(num);
        sb4.append(", iconUrl=");
        sb4.append(str7);
        sb4.append(", iconMaskUrl=");
        sb4.append(str8);
        sb4.append(", id=");
        sb4.append(str20);
        sb4.append(", latLng=");
        sb4.append(strValueOf5);
        sb4.append(", location=");
        sb4.append(strValueOf6);
        sb4.append(", name=");
        sb4.append(str19);
        sb4.append(", displayName=");
        sb4.append(str18);
        sb4.append(", nameLanguageCode=");
        sb4.append(str17);
        sb4.append(", displayNameLanguageCode=");
        sb4.append(str16);
        sb4.append(", resourceName=");
        sb4.append(str15);
        sb4.append(", openingHours=");
        sb4.append(strValueOf7);
        sb4.append(", phoneNumber=");
        sb4.append(str14);
        sb4.append(", internationalPhoneNumber=");
        sb4.append(str13);
        sb4.append(", nationalPhoneNumber=");
        sb4.append(str12);
        sb4.append(", photoMetadatas=");
        sb4.append(strValueOf8);
        sb4.append(", reviews=");
        sb4.append(strValueOf9);
        sb4.append(", placeTypes=");
        sb4.append(strValueOf10);
        sb4.append(", plusCode=");
        sb4.append(strValueOf11);
        sb4.append(", priceLevel=");
        sb4.append(num2);
        sb4.append(", primaryType=");
        sb4.append(str11);
        sb4.append(", primaryTypeDisplayName=");
        sb4.append(str10);
        sb4.append(", primaryTypeDisplayNameLanguageCode=");
        sb4.append(str9);
        sb4.append(", rating=");
        sb4.append(d14);
        sb4.append(", reservable=");
        sb4.append(string4);
        sb4.append(", secondaryOpeningHours=");
        sb4.append(strValueOf12);
        sb4.append(", currentSecondaryOpeningHours=");
        sb4.append(strValueOf13);
        sb4.append(", servesBeer=");
        sb4.append(string5);
        sb4.append(", servesBreakfast=");
        sb4.append(string6);
        sb4.append(", servesBrunch=");
        sb4.append(string7);
        sb4.append(", servesDinner=");
        sb4.append(string8);
        sb4.append(", servesLunch=");
        sb4.append(string9);
        sb4.append(", servesVegetarianFood=");
        sb4.append(string10);
        sb4.append(", servesWine=");
        sb4.append(string11);
        sb4.append(", takeout=");
        sb4.append(string12);
        sb4.append(", types=");
        sb4.append(strValueOf14);
        sb4.append(", userRatingsTotal=");
        sb4.append(num5);
        sb4.append(", userRatingCount=");
        sb4.append(num4);
        sb4.append(", utcOffsetMinutes=");
        sb4.append(num3);
        sb4.append(", viewport=");
        sb4.append(strValueOf15);
        sb4.append(", websiteUri=");
        sb4.append(strValueOf16);
        sb4.append(", googleMapsUri=");
        sb4.append(strValueOf17);
        sb4.append(", wheelchairAccessibleEntrance=");
        sb4.append(string13);
        sb4.append(", accessibilityOptions=");
        sb4.append(strValueOf18);
        sb4.append(", parkingOptions=");
        sb4.append(strValueOf19);
        sb4.append(", paymentOptions=");
        sb4.append(strValueOf20);
        sb4.append(", evChargeOptions=");
        sb4.append(strValueOf21);
        sb4.append(", outdoorSeating=");
        sb4.append(string14);
        sb4.append(", liveMusic=");
        sb4.append(string15);
        sb4.append(", menuForChildren=");
        sb4.append(string16);
        sb4.append(", servesCocktails=");
        sb4.append(string17);
        sb4.append(", servesDessert=");
        sb4.append(string18);
        sb4.append(", servesCoffee=");
        sb4.append(string19);
        sb4.append(", goodForChildren=");
        sb4.append(string20);
        sb4.append(", allowsDogs=");
        sb4.append(string21);
        sb4.append(", restroom=");
        sb4.append(string22);
        sb4.append(", goodForGroups=");
        sb4.append(string23);
        sb4.append(", goodForWatchingSports=");
        sb4.append(string24);
        sb4.append(", subDestinations=");
        sb4.append(strValueOf22);
        sb4.append(", fuelOptions=");
        sb4.append(strValueOf23);
        sb4.append("}");
        return sb4.toString();
    }
}
