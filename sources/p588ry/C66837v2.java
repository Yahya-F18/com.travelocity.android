package p588ry;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertySummaryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.C70293bl;
import sy.C70297bp;
import sy.C70481gp;
import sy.C70517hj;
import sy.C70595jp;
import sy.C70631ko;
import sy.C70816po;
import sy.C70880re;
import sy.C71075wo;
import sy.C71111xn;
import sy.C71143yi;
import sy.PropertyCleanliness;
import sy.PropertyDetailsReviewSummary;
import sy.PropertyExperimental;
import sy.PropertyInfo;
import sy.PropertySaveTripItem;
import sy.PropertySummaryAmenities;
import sy.PropertySummaryBanner;
import sy.PropertySummaryChatbot;
import sy.PropertySummaryHeader;
import sy.PropertySummaryMapTrigger;
import sy.PropertySummarySpaceOverview;

/* compiled from: PropertySummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lry/v2;", "Lma/a;", "Lqy/s$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqy/s$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqy/s$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.v2 */
/* loaded from: classes15.dex */
public final class C66837v2 implements InterfaceC46460a<PropertySummaryQuery.PropertyInfo> {

    /* renamed from: a */
    @NotNull
    public static final C66837v2 f267667a = new C66837v2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f267669c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySummaryQuery.PropertyInfo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        reader.rewind();
        PropertyInfo propertyInfoFromJson = C70293bl.f281594a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertySummaryBanner propertySummaryBannerFromJson = C70816po.f283907a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertySummaryHeader propertySummaryHeaderFromJson = C70297bp.f281605a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertyDetailsReviewSummary propertyDetailsReviewSummaryFromJson = C71143yi.f285091a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertySummarySpaceOverview propertySummarySpaceOverviewFromJson = C70595jp.f282789a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertySummaryAmenities propertySummaryAmenitiesFromJson = C70631ko.f283036a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertyCleanliness propertyCleanlinessFromJson = C70880re.f284199a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertySummaryMapTrigger propertySummaryMapTriggerFromJson = C70481gp.f282312a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertySummaryChatbot propertySummaryChatbotFromJson = C71075wo.f284888a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertySaveTripItem propertySaveTripItemFromJson = C71111xn.f284997a.fromJson(reader, customScalarAdapters);
        reader.rewind();
        PropertyExperimental propertyExperimentalFromJson = C70517hj.f282483a.fromJson(reader, customScalarAdapters);
        if (strFromJson != null) {
            return new PropertySummaryQuery.PropertyInfo(strFromJson, propertyInfoFromJson, propertySummaryBannerFromJson, propertySummaryHeaderFromJson, propertyDetailsReviewSummaryFromJson, propertySummarySpaceOverviewFromJson, propertySummaryAmenitiesFromJson, propertyCleanlinessFromJson, propertySummaryMapTriggerFromJson, propertySummaryChatbotFromJson, propertySaveTripItemFromJson, propertyExperimentalFromJson);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySummaryQuery.PropertyInfo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        C70293bl.f281594a.toJson(writer, customScalarAdapters, value.getPropertyInfo());
        C70816po.f283907a.toJson(writer, customScalarAdapters, value.getPropertySummaryBanner());
        C70297bp.f281605a.toJson(writer, customScalarAdapters, value.getPropertySummaryHeader());
        C71143yi.f285091a.toJson(writer, customScalarAdapters, value.getPropertyDetailsReviewSummary());
        C70595jp.f282789a.toJson(writer, customScalarAdapters, value.getPropertySummarySpaceOverview());
        C70631ko.f283036a.toJson(writer, customScalarAdapters, value.getPropertySummaryAmenities());
        C70880re.f284199a.toJson(writer, customScalarAdapters, value.getPropertyCleanliness());
        C70481gp.f282312a.toJson(writer, customScalarAdapters, value.getPropertySummaryMapTrigger());
        C71075wo.f284888a.toJson(writer, customScalarAdapters, value.getPropertySummaryChatbot());
        C71111xn.f284997a.toJson(writer, customScalarAdapters, value.getPropertySaveTripItem());
        C70517hj.f282483a.toJson(writer, customScalarAdapters, value.getPropertyExperimental());
    }
}
