package u90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import u90.TripsUIItineraryBuilderPreferencesSheet;

/* compiled from: TripsUIItineraryBuilderPreferencesSheetImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lu90/k2;", "Lma/a;", "Lu90/d2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lu90/d2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lu90/d2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.k2 */
/* loaded from: classes16.dex */
public final class C75172k2 implements InterfaceC46460a<TripsUIItineraryBuilderPreferencesSheet> {

    /* renamed from: a */
    @NotNull
    public static final C75172k2 f303520a = new C75172k2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("graphic", "impressionAnalytics", "preferences", "primary", "secondaries", "submitButton", "textArea", "toolbar");

    /* renamed from: c */
    public static final int f303522c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItineraryBuilderPreferencesSheet fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItineraryBuilderPreferencesSheet.Graphic graphic = null;
        TripsUIItineraryBuilderPreferencesSheet.ImpressionAnalytics impressionAnalytics = null;
        List listFromJson = null;
        String strFromJson = null;
        List listFromJson2 = null;
        TripsUIItineraryBuilderPreferencesSheet.SubmitButton submitButton = null;
        TripsUIItineraryBuilderPreferencesSheet.TextArea textArea = null;
        TripsUIItineraryBuilderPreferencesSheet.Toolbar toolbar = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    graphic = (TripsUIItineraryBuilderPreferencesSheet.Graphic) C46463b.m146338b(C46463b.m146339c(C75124e2.f303337a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    impressionAnalytics = (TripsUIItineraryBuilderPreferencesSheet.ImpressionAnalytics) C46463b.m146339c(C75132f2.f303368a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C75140g2.f303399a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson2 = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    submitButton = (TripsUIItineraryBuilderPreferencesSheet.SubmitButton) C46463b.m146338b(C46463b.m146339c(C75148h2.f303433a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    textArea = (TripsUIItineraryBuilderPreferencesSheet.TextArea) C46463b.m146339c(C75156i2.f303461a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    toolbar = (TripsUIItineraryBuilderPreferencesSheet.Toolbar) C46463b.m146339c(C75164j2.f303496a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (impressionAnalytics == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "preferences");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "secondaries");
                        throw new KotlinNothingValueException();
                    }
                    if (textArea == null) {
                        C46471f.m146418a(reader, "textArea");
                        throw new KotlinNothingValueException();
                    }
                    if (toolbar != null) {
                        return new TripsUIItineraryBuilderPreferencesSheet(graphic, impressionAnalytics, listFromJson, strFromJson, listFromJson2, submitButton, textArea, toolbar);
                    }
                    C46471f.m146418a(reader, "toolbar");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItineraryBuilderPreferencesSheet value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C75124e2.f303337a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C75132f2.f303368a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("preferences");
        C46463b.m146337a(C46463b.m146339c(C75140g2.f303399a, true)).toJson(writer, customScalarAdapters, value.m235469c());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m235471e());
        writer.mo193593r0("submitButton");
        C46463b.m146338b(C46463b.m146339c(C75148h2.f303433a, true)).toJson(writer, customScalarAdapters, value.getSubmitButton());
        writer.mo193593r0("textArea");
        C46463b.m146339c(C75156i2.f303461a, true).toJson(writer, customScalarAdapters, value.getTextArea());
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C75164j2.f303496a, true).toJson(writer, customScalarAdapters, value.getToolbar());
    }
}
