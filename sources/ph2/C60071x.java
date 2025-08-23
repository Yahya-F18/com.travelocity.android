package ph2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingSimilarProperties.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u0006\u0010\t¨\u0006\r"}, m122960d2 = {"Lph2/x;", "", "<init>", "()V", "Lkotlin/Pair;", "", "b", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/Pair;", "appeared", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "viewEvent", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ph2.x */
/* loaded from: classes19.dex */
public final class C60071x {

    /* renamed from: a */
    @NotNull
    public static final C60071x f238847a = new C60071x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Pair<String, String> appeared = TuplesKt.m122991a("HOT.HIS.SIMILAR.PROPERTIES.DATED", "Property Similar");

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Pair<String, String> viewEvent = TuplesKt.m122991a(ProductTemplateFailureEventKeys.EVENT_TYPE, "VIEW");

    @NotNull
    /* renamed from: a */
    public final Pair<String, String> m187602a() {
        return appeared;
    }

    @NotNull
    /* renamed from: b */
    public final Pair<String, String> m187603b() {
        return viewEvent;
    }
}
