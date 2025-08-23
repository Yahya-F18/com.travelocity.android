package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29449g3;
import ge.EgdsExpandoLinkFragment;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.BookingServicingPriceDetailsFragment;

/* compiled from: BookingServicingPriceDetailsFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/ga;", "Lma/a;", "Lre/z9$f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/z9$f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/z9$f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ga */
/* loaded from: classes13.dex */
public final class C64366ga implements InterfaceC46460a<BookingServicingPriceDetailsFragment.Expando1> {

    /* renamed from: a */
    @NotNull
    public static final C64366ga f256993a = new C64366ga();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "expanded", "expandAnalytics", "collapseAnalytics");

    /* renamed from: c */
    public static final int f256995c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BookingServicingPriceDetailsFragment.Expando1 fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgdsExpandoLinkFragment egdsExpandoLinkFragmentFromJson = null;
        Boolean boolFromJson = null;
        String strFromJson = null;
        BookingServicingPriceDetailsFragment.ExpandAnalytics expandAnalytics = null;
        BookingServicingPriceDetailsFragment.CollapseAnalytics collapseAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                bool = boolFromJson;
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                bool = boolFromJson;
                expandAnalytics = (BookingServicingPriceDetailsFragment.ExpandAnalytics) C46463b.m146338b(C46463b.m146339c(C64328fa.f256780a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                bool = boolFromJson;
                collapseAnalytics = (BookingServicingPriceDetailsFragment.CollapseAnalytics) C46463b.m146338b(C46463b.m146339c(C64135ba.f255817a, true)).fromJson(reader, customScalarAdapters);
            }
            boolFromJson = bool;
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSExpandoLink"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsExpandoLinkFragmentFromJson = C29449g3.f109916a.fromJson(reader, customScalarAdapters);
        }
        EgdsExpandoLinkFragment egdsExpandoLinkFragment = egdsExpandoLinkFragmentFromJson;
        Boolean bool2 = boolFromJson;
        if (bool2 != null) {
            return new BookingServicingPriceDetailsFragment.Expando1(strFromJson, bool2.booleanValue(), expandAnalytics, collapseAnalytics, egdsExpandoLinkFragment);
        }
        C46471f.m146418a(reader, "expanded");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BookingServicingPriceDetailsFragment.Expando1 value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("expanded");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getExpanded()));
        writer.mo193593r0("expandAnalytics");
        C46463b.m146338b(C46463b.m146339c(C64328fa.f256780a, true)).toJson(writer, customScalarAdapters, value.getExpandAnalytics());
        writer.mo193593r0("collapseAnalytics");
        C46463b.m146338b(C46463b.m146339c(C64135ba.f255817a, true)).toJson(writer, customScalarAdapters, value.getCollapseAnalytics());
        if (value.getEgdsExpandoLinkFragment() != null) {
            C29449g3.f109916a.toJson(writer, customScalarAdapters, value.getEgdsExpandoLinkFragment());
        }
    }
}
