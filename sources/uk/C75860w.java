package uk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import uk.ActivityCardSectionContentFragment;

/* compiled from: ActivityCardSectionContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luk/w;", "Lma/a;", "Luk/s$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luk/s$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luk/s$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uk.w */
/* loaded from: classes13.dex */
public final class C75860w implements InterfaceC46460a<ActivityCardSectionContentFragment.Row> {

    /* renamed from: a */
    @NotNull
    public static final C75860w f307259a = new C75860w();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f307261c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityCardSectionContentFragment.Row fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        ActivityCardHtmlContentFragment activityCardHtmlContentFragmentFromJson;
        ActivityCardTextListContentFragment activityCardTextListContentFragmentFromJson;
        ActivityCardTextContentFragment activityCardTextContentFragmentFromJson;
        ActivityCardHeadingContentFragment activityCardHeadingContentFragmentFromJson;
        ActivityCardReviewsRatingContentFragment activityCardReviewsRatingContentFragmentFromJson;
        ActivityPriceDisplayFragment activityPriceDisplayFragmentFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityCardLinkListContentFragment activityCardLinkListContentFragmentFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityCardHtmlContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityCardHtmlContentFragmentFromJson = C75828e.f307125a.fromJson(reader, customScalarAdapters);
        } else {
            activityCardHtmlContentFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityCardTextListContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityCardTextListContentFragmentFromJson = C75827d0.f307122a.fromJson(reader, customScalarAdapters);
        } else {
            activityCardTextListContentFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityCardTextContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityCardTextContentFragmentFromJson = C75862y.f307271a.fromJson(reader, customScalarAdapters);
        } else {
            activityCardTextContentFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityCardHeadingContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityCardHeadingContentFragmentFromJson = C75822b.f307094a.fromJson(reader, customScalarAdapters);
        } else {
            activityCardHeadingContentFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityCardReviewsRatingContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityCardReviewsRatingContentFragmentFromJson = C75844m.f307194a.fromJson(reader, customScalarAdapters);
        } else {
            activityCardReviewsRatingContentFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityPriceDisplay"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityPriceDisplayFragmentFromJson = C75839j0.f307167a.fromJson(reader, customScalarAdapters);
        } else {
            activityPriceDisplayFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityCardLinkListContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityCardLinkListContentFragmentFromJson = C75836i.f307152a.fromJson(reader, customScalarAdapters);
        }
        return new ActivityCardSectionContentFragment.Row(strFromJson, activityCardHtmlContentFragmentFromJson, activityCardTextListContentFragmentFromJson, activityCardTextContentFragmentFromJson, activityCardHeadingContentFragmentFromJson, activityCardReviewsRatingContentFragmentFromJson, activityPriceDisplayFragmentFromJson, activityCardLinkListContentFragmentFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityCardSectionContentFragment.Row value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getActivityCardHtmlContentFragment() != null) {
            C75828e.f307125a.toJson(writer, customScalarAdapters, value.getActivityCardHtmlContentFragment());
        }
        if (value.getActivityCardTextListContentFragment() != null) {
            C75827d0.f307122a.toJson(writer, customScalarAdapters, value.getActivityCardTextListContentFragment());
        }
        if (value.getActivityCardTextContentFragment() != null) {
            C75862y.f307271a.toJson(writer, customScalarAdapters, value.getActivityCardTextContentFragment());
        }
        if (value.getActivityCardHeadingContentFragment() != null) {
            C75822b.f307094a.toJson(writer, customScalarAdapters, value.getActivityCardHeadingContentFragment());
        }
        if (value.getActivityCardReviewsRatingContentFragment() != null) {
            C75844m.f307194a.toJson(writer, customScalarAdapters, value.getActivityCardReviewsRatingContentFragment());
        }
        if (value.getActivityPriceDisplayFragment() != null) {
            C75839j0.f307167a.toJson(writer, customScalarAdapters, value.getActivityPriceDisplayFragment());
        }
        if (value.getActivityCardLinkListContentFragment() != null) {
            C75836i.f307152a.toJson(writer, customScalarAdapters, value.getActivityCardLinkListContentFragment());
        }
    }
}
