package qp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lqp2/c;", "", "<init>", "()V", "", "Lcom/google/android/libraries/places/api/model/AutocompletePrediction;", "predictions", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qp2.c */
/* loaded from: classes2.dex */
public final class C62889c {
    @NotNull
    /* renamed from: a */
    public final List<SuggestionV4> m195808a(@NotNull List<? extends AutocompletePrediction> predictions) {
        Intrinsics.checkNotNullParameter(predictions, "predictions");
        List<? extends AutocompletePrediction> list = predictions;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (AutocompletePrediction autocompletePrediction : list) {
            String string = autocompletePrediction.getFullText(null).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = autocompletePrediction.getPrimaryText(null).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            String string3 = autocompletePrediction.getSecondaryText(null).toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            RegionNames regionNames = new RegionNames(string, string, string2, null, string2, string3);
            Integer distanceMeters = autocompletePrediction.getDistanceMeters();
            int iIntValue = distanceMeters != null ? distanceMeters.intValue() : 0;
            String placeId = autocompletePrediction.getPlaceId();
            Intrinsics.checkNotNullExpressionValue(placeId, "getPlaceId(...)");
            String placeId2 = autocompletePrediction.getPlaceId();
            Intrinsics.checkNotNullExpressionValue(placeId2, "getPlaceId(...)");
            List<Place.Type> placeTypes = autocompletePrediction.getPlaceTypes();
            Intrinsics.checkNotNullExpressionValue(placeTypes, "getPlaceTypes(...)");
            List<Place.Type> list2 = placeTypes;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Place.Type) it.next()).name());
            }
            arrayList.add(new SuggestionV4(null, null, "", null, regionNames, null, null, null, Boolean.FALSE, null, null, null, null, null, new GooglePrediction(string2, iIntValue, placeId, placeId2, arrayList2), null, null, 106504, null));
        }
        return arrayList;
    }
}
