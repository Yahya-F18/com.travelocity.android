package q50;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import q50.ERTripsCarouselFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ERTripsCarouselFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lq50/o;", "Lma/a;", "Lq50/k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lq50/k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lq50/k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q50.o */
/* loaded from: classes16.dex */
public final class C61974o implements InterfaceC46460a<ERTripsCarouselFragment> {

    /* renamed from: a */
    @NotNull
    public static final C61974o f246407a = new C61974o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityHeader", "header", "nextButton", "prevButton", "analytics", CarouselElement.JSON_PROPERTY_PEEK);

    /* renamed from: c */
    public static final int f246409c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ERTripsCarouselFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        ERTripsCarouselFragment.NextButton nextButton = null;
        ERTripsCarouselFragment.PrevButton prevButton = null;
        ERTripsCarouselFragment.Analytics2 analytics2 = null;
        Boolean boolFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                nextButton = (ERTripsCarouselFragment.NextButton) C46463b.m146340d(C61975p.f246410a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                prevButton = (ERTripsCarouselFragment.PrevButton) C46463b.m146340d(C61976q.f246413a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                analytics2 = (ERTripsCarouselFragment.Analytics2) C46463b.m146339c(C61972m.f246401a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
            }
        }
        if (nextButton == null) {
            C46471f.m146418a(reader, "nextButton");
            throw new KotlinNothingValueException();
        }
        if (prevButton == null) {
            C46471f.m146418a(reader, "prevButton");
            throw new KotlinNothingValueException();
        }
        if (analytics2 != null) {
            return new ERTripsCarouselFragment(strFromJson, strFromJson2, nextButton, prevButton, analytics2, boolFromJson);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ERTripsCarouselFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityHeader");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityHeader());
        writer.mo193593r0("header");
        c46496r0.toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("nextButton");
        C46463b.m146340d(C61975p.f246410a, false, 1, null).toJson(writer, customScalarAdapters, value.getNextButton());
        writer.mo193593r0("prevButton");
        C46463b.m146340d(C61976q.f246413a, false, 1, null).toJson(writer, customScalarAdapters, value.getPrevButton());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C61972m.f246401a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0(CarouselElement.JSON_PROPERTY_PEEK);
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getPeek());
    }
}
