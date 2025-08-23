package com.expedia.hotels.data;

import androidx.collection.C1742b1;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.platformfeatures.pos.AssetSource;
import com.expedia.hotels.data.HotelValueAddMappingImpl;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: HotelValueAddMappingImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Lcom/expedia/hotels/data/HotelValueAddMappingImpl;", "Lcom/expedia/hotels/data/HotelValueAddMapping;", "Lcom/expedia/bookings/platformfeatures/pos/AssetSource;", "assetSource", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "<init>", "(Lcom/expedia/bookings/platformfeatures/pos/AssetSource;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "fileOpener", "Landroidx/collection/b1;", "Lcom/expedia/hotels/data/ValueAddsEnum;", "createValueAddsMap", "(Lcom/expedia/bookings/platformfeatures/pos/AssetSource;)Landroidx/collection/b1;", "enum", "Lorg/json/JSONObject;", "jsonData", "mapping", "", "createAmenityIdList", "(Lcom/expedia/hotels/data/ValueAddsEnum;Lorg/json/JSONObject;Landroidx/collection/b1;)V", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$ValueAdds;", "valueAdd", "Lcom/expedia/hotels/data/HotelValueAdd;", "getHotelValueAdd", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$ValueAdds;)Lcom/expedia/hotels/data/HotelValueAdd;", "Lcom/expedia/bookings/platformfeatures/pos/AssetSource;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "jsonMapping$delegate", "Lkotlin/Lazy;", "getJsonMapping", "()Landroidx/collection/b1;", "jsonMapping", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelValueAddMappingImpl implements HotelValueAddMapping {

    @NotNull
    private static final String AMENITY_MAP_PATH = "ExpediaSharedData/Sources/ExpediaSharedData/Resources/ExpediaHotelValueAddsMapping.json";

    @NotNull
    private final AssetSource assetSource;

    /* renamed from: jsonMapping$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy jsonMapping;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;
    public static final int $stable = 8;
    private static final int defaultIcon = C18515R.drawable.icon__done;

    public HotelValueAddMappingImpl(@NotNull AssetSource assetSource, @NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(assetSource, "assetSource");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        this.assetSource = assetSource;
        this.namedDrawableFinder = namedDrawableFinder;
        this.jsonMapping = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: v73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelValueAddMappingImpl.jsonMapping_delegate$lambda$0(this.f314288d);
            }
        });
    }

    private final void createAmenityIdList(ValueAddsEnum valueAddsEnum, JSONObject jsonData, C1742b1<ValueAddsEnum> mapping) {
        JSONArray jSONArrayOptJSONArray = jsonData.optJSONArray(valueAddsEnum.getJsonKey());
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i14 = 0; i14 < length; i14++) {
                mapping.m5999l(jSONArrayOptJSONArray.optInt(i14), valueAddsEnum);
            }
        }
    }

    private final C1742b1<ValueAddsEnum> createValueAddsMap(AssetSource fileOpener) {
        JSONObject jSONObject = new JSONObject(IoUtils.convertStreamToString(fileOpener.open(AMENITY_MAP_PATH)));
        C1742b1<ValueAddsEnum> c1742b1 = new C1742b1<>(0, 1, null);
        for (ValueAddsEnum valueAddsEnum : ValueAddsEnum.values()) {
            createAmenityIdList(valueAddsEnum, jSONObject, c1742b1);
        }
        return c1742b1;
    }

    private final C1742b1<ValueAddsEnum> getJsonMapping() {
        return (C1742b1) this.jsonMapping.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1742b1 jsonMapping_delegate$lambda$0(HotelValueAddMappingImpl hotelValueAddMappingImpl) {
        return hotelValueAddMappingImpl.createValueAddsMap(hotelValueAddMappingImpl.assetSource);
    }

    @Override // com.expedia.hotels.data.HotelValueAddMapping
    public HotelValueAdd getHotelValueAdd(@NotNull HotelOffersResponse.ValueAdds valueAdd) {
        Intrinsics.checkNotNullParameter(valueAdd, "valueAdd");
        if (valueAdd.f48289id == null) {
            String str = valueAdd.iconName;
            if (str == null) {
                int i14 = defaultIcon;
                String description = valueAdd.description;
                Intrinsics.checkNotNullExpressionValue(description, "description");
                return new HotelValueAdd(i14, description, valueAdd.additionalInformation);
            }
            Integer iconDrawableIdFromName = this.namedDrawableFinder.getIconDrawableIdFromName(str);
            int iIntValue = iconDrawableIdFromName != null ? iconDrawableIdFromName.intValue() : defaultIcon;
            String description2 = valueAdd.description;
            Intrinsics.checkNotNullExpressionValue(description2, "description");
            return new HotelValueAdd(iIntValue, description2, valueAdd.additionalInformation);
        }
        C1742b1<ValueAddsEnum> jsonMapping = getJsonMapping();
        String id4 = valueAdd.f48289id;
        Intrinsics.checkNotNullExpressionValue(id4, "id");
        ValueAddsEnum valueAddsEnumM5994g = jsonMapping.m5994g(Integer.parseInt(id4));
        if (valueAddsEnumM5994g != null) {
            int iconId = valueAddsEnumM5994g.getIconId();
            String description3 = valueAdd.description;
            Intrinsics.checkNotNullExpressionValue(description3, "description");
            return new HotelValueAdd(iconId, description3, valueAdd.additionalInformation);
        }
        int i15 = defaultIcon;
        String description4 = valueAdd.description;
        Intrinsics.checkNotNullExpressionValue(description4, "description");
        return new HotelValueAdd(i15, description4, valueAdd.additionalInformation);
    }
}
