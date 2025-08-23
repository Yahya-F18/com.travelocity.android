package m50;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import m50.TripCarousel;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripCarouselImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lm50/e;", "Lma/a;", "Lm50/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lm50/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lm50/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m50.e */
/* loaded from: classes16.dex */
public final class C46309e implements InterfaceC46460a<TripCarousel> {

    /* renamed from: a */
    @NotNull
    public static final C46309e f185672a = new C46309e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", "accessibilityHeader", CarouselElement.JSON_PROPERTY_PEEK, "analytics", "nextButton", "prevButton");

    /* renamed from: c */
    public static final int f185674c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripCarousel fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        Boolean boolFromJson = null;
        TripCarousel.Analytics analytics = null;
        TripCarousel.NextButton nextButton = null;
        TripCarousel.PrevButton prevButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                analytics = (TripCarousel.Analytics) C46463b.m146339c(C46306b.f185663a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                nextButton = (TripCarousel.NextButton) C46463b.m146340d(C46307c.f185666a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                prevButton = (TripCarousel.PrevButton) C46463b.m146340d(C46308d.f185669a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (nextButton == null) {
            C46471f.m146418a(reader, "nextButton");
            throw new KotlinNothingValueException();
        }
        if (prevButton != null) {
            return new TripCarousel(strFromJson, strFromJson2, boolFromJson, analytics, nextButton, prevButton);
        }
        C46471f.m146418a(reader, "prevButton");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripCarousel value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("accessibilityHeader");
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibilityHeader());
        writer.mo193593r0(CarouselElement.JSON_PROPERTY_PEEK);
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getPeek());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C46306b.f185663a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("nextButton");
        C46463b.m146340d(C46307c.f185666a, false, 1, null).toJson(writer, customScalarAdapters, value.getNextButton());
        writer.mo193593r0("prevButton");
        C46463b.m146340d(C46308d.f185669a, false, 1, null).toJson(writer, customScalarAdapters, value.getPrevButton());
    }
}
