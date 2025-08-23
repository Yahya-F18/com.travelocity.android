package t50;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29408d4;
import ge.C29587q6;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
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

/* compiled from: TripsUIEnrichedSecondaryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lt50/s2;", "Lma/a;", "Lt50/r2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lt50/r2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lt50/r2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.s2 */
/* loaded from: classes16.dex */
public final class C71773s2 implements InterfaceC46460a<TripsUIEnrichedSecondary> {

    /* renamed from: a */
    @NotNull
    public static final C71773s2 f287696a = new C71773s2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f287698c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIEnrichedSecondary fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        EgdsGraphicText egdsGraphicTextFromJson;
        EgdsPlainText egdsPlainTextFromJson;
        TripsUIBadgeText tripsUIBadgeTextFromJson;
        TripsTruncatedText tripsTruncatedTextFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EnrichedSecondaryGroup enrichedSecondaryGroupFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSGraphicText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsGraphicTextFromJson = C29408d4.f109761a.fromJson(reader, customScalarAdapters);
        } else {
            egdsGraphicTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSPlainText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsPlainTextFromJson = C29587q6.f110370a.fromJson(reader, customScalarAdapters);
        } else {
            egdsPlainTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIBadgeText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIBadgeTextFromJson = C71660b1.f287257a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIBadgeTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUITruncatedText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsTruncatedTextFromJson = C71771s0.f287690a.fromJson(reader, customScalarAdapters);
        } else {
            tripsTruncatedTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIEnrichedSecondaryGroup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            enrichedSecondaryGroupFromJson = C71686f.f287342a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUIEnrichedSecondary(strFromJson, egdsGraphicTextFromJson, egdsPlainTextFromJson, tripsUIBadgeTextFromJson, tripsTruncatedTextFromJson, enrichedSecondaryGroupFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIEnrichedSecondary value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsGraphicText() != null) {
            C29408d4.f109761a.toJson(writer, customScalarAdapters, value.getEgdsGraphicText());
        }
        if (value.getEgdsPlainText() != null) {
            C29587q6.f110370a.toJson(writer, customScalarAdapters, value.getEgdsPlainText());
        }
        if (value.getTripsUIBadgeText() != null) {
            C71660b1.f287257a.toJson(writer, customScalarAdapters, value.getTripsUIBadgeText());
        }
        if (value.getTripsTruncatedText() != null) {
            C71771s0.f287690a.toJson(writer, customScalarAdapters, value.getTripsTruncatedText());
        }
        if (value.getEnrichedSecondaryGroup() != null) {
            C71686f.f287342a.toJson(writer, customScalarAdapters, value.getEnrichedSecondaryGroup());
        }
    }
}
