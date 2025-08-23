package p60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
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
import p60.TripsUIExternalRecommendationItemAddToItineraryButtonDialog;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIExternalRecommendationItemAddToItineraryButtonDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp60/j1;", "Lma/a;", "Lp60/d1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lp60/d1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lp60/d1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.j1 */
/* loaded from: classes16.dex */
public final class C59555j1 implements InterfaceC46460a<TripsUIExternalRecommendationItemAddToItineraryButtonDialog> {

    /* renamed from: a */
    @NotNull
    public static final C59555j1 f236612a = new C59555j1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", "dateOptions", "timeOptions", "disclaimer", "dialog", "footerButtons");

    /* renamed from: c */
    public static final int f236614c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIExternalRecommendationItemAddToItineraryButtonDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsUIExternalRecommendationItemAddToItineraryButtonDialog.DateOptions dateOptions = null;
        TripsUIExternalRecommendationItemAddToItineraryButtonDialog.TimeOptions timeOptions = null;
        TripsUIExternalRecommendationItemAddToItineraryButtonDialog.Disclaimer disclaimer = null;
        TripsUIExternalRecommendationItemAddToItineraryButtonDialog.Dialog dialog = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dateOptions = (TripsUIExternalRecommendationItemAddToItineraryButtonDialog.DateOptions) C46463b.m146339c(C59525e1.f236481a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                timeOptions = (TripsUIExternalRecommendationItemAddToItineraryButtonDialog.TimeOptions) C46463b.m146339c(C59549i1.f236594a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                disclaimer = (TripsUIExternalRecommendationItemAddToItineraryButtonDialog.Disclaimer) C46463b.m146338b(C46463b.m146339c(C59537g1.f236528a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                dialog = (TripsUIExternalRecommendationItemAddToItineraryButtonDialog.Dialog) C46463b.m146339c(C59531f1.f236500a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C59543h1.f236573a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (dateOptions == null) {
            C46471f.m146418a(reader, "dateOptions");
            throw new KotlinNothingValueException();
        }
        if (timeOptions == null) {
            C46471f.m146418a(reader, "timeOptions");
            throw new KotlinNothingValueException();
        }
        if (dialog == null) {
            C46471f.m146418a(reader, "dialog");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new TripsUIExternalRecommendationItemAddToItineraryButtonDialog(strFromJson, dateOptions, timeOptions, disclaimer, dialog, listFromJson);
        }
        C46471f.m146418a(reader, "footerButtons");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIExternalRecommendationItemAddToItineraryButtonDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("dateOptions");
        C46463b.m146339c(C59525e1.f236481a, true).toJson(writer, customScalarAdapters, value.getDateOptions());
        writer.mo193593r0("timeOptions");
        C46463b.m146339c(C59549i1.f236594a, true).toJson(writer, customScalarAdapters, value.getTimeOptions());
        writer.mo193593r0("disclaimer");
        C46463b.m146338b(C46463b.m146339c(C59537g1.f236528a, true)).toJson(writer, customScalarAdapters, value.getDisclaimer());
        writer.mo193593r0("dialog");
        C46463b.m146339c(C59531f1.f236500a, true).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("footerButtons");
        C46463b.m146337a(C46463b.m146339c(C59543h1.f236573a, true)).toJson(writer, customScalarAdapters, value.m186142d());
    }
}
