package a62;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import uz2.EGError;

/* compiled from: FlightListingsDomainModels.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BI\b\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u001e\u0010\u0005\u001a\u00060\u0003j\u0002`\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\u0082\u0001\u0001\u001d¨\u0006\u001e"}, m122960d2 = {"La62/l;", "T", "", "", "Lcom/eg/shareduicomponents/flights/listing/search/shared/LegNumber;", FlightsConstants.LEG_NUMBER, "data", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "Luz2/b;", "egErrors", "<init>", "(ILjava/lang/Object;Ljava/util/Map;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getLegNumber", "()I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "()Ljava/util/Map;", "d", "Ljava/util/List;", "getEgErrors", "()Ljava/util/List;", "La62/g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a62.l */
/* loaded from: classes19.dex */
public abstract class AbstractC0307l<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int legNumber;

    /* renamed from: b, reason: from kotlin metadata */
    public final T data;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> extensions;

    /* renamed from: d, reason: from kotlin metadata */
    public final List<EGError> egErrors;

    public /* synthetic */ AbstractC0307l(int i14, Object obj, Map map, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, obj, map, list);
    }

    /* renamed from: a */
    public T mo865a() {
        return this.data;
    }

    @NotNull
    /* renamed from: b */
    public Map<String, Object> mo866b() {
        return this.extensions;
    }

    public AbstractC0307l(int i14, T t14, Map<String, ? extends Object> map, List<EGError> list) {
        this.legNumber = i14;
        this.data = t14;
        this.extensions = map;
        this.egErrors = list;
    }

    public /* synthetic */ AbstractC0307l(int i14, Object obj, Map map, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, obj, (i15 & 4) != 0 ? C41077t.m123590j() : map, (i15 & 8) != 0 ? null : list, null);
    }
}
