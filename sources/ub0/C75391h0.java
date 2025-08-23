package ub0;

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
import ub0.TripsUIItemsSectionActionArea;

/* compiled from: TripsUIItemsSectionActionAreaImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lub0/h0;", "Lma/a;", "Lub0/g0$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lub0/g0$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lub0/g0$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ub0.h0 */
/* loaded from: classes16.dex */
public final class C75391h0 implements InterfaceC46460a<TripsUIItemsSectionActionArea.Content> {

    /* renamed from: a */
    @NotNull
    public static final C75391h0 f305270a = new C75391h0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f305272c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemsSectionActionArea.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsUIBulkChangeDatesButton tripsUIBulkChangeDatesButtonM236492a;
        TripsUIBulkFlexibleChangeDatesButton tripsUIBulkFlexibleChangeDatesButtonM236514a;
        TripsUICompareItemsButton tripsUICompareItemsButtonM236531a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUINavigateToTabButton tripsUINavigateToTabButtonM236490a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIBulkChangeDatesButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIBulkChangeDatesButtonM236492a = C75404o.f305321a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIBulkChangeDatesButtonM236492a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIBulkFlexibleChangeDatesButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIBulkFlexibleChangeDatesButtonM236514a = C75410u.f305348a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIBulkFlexibleChangeDatesButtonM236514a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUICompareItemsButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUICompareItemsButtonM236531a = C75415z.f305369a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUICompareItemsButtonM236531a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUINavigateToTabButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUINavigateToTabButtonM236490a = C75403n0.f305318a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUIItemsSectionActionArea.Content(strFromJson, tripsUIBulkChangeDatesButtonM236492a, tripsUIBulkFlexibleChangeDatesButtonM236514a, tripsUICompareItemsButtonM236531a, tripsUINavigateToTabButtonM236490a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemsSectionActionArea.Content value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsUIBulkChangeDatesButton() != null) {
            C75404o.f305321a.toJson(writer, customScalarAdapters, value.getTripsUIBulkChangeDatesButton());
        }
        if (value.getTripsUIBulkFlexibleChangeDatesButton() != null) {
            C75410u.f305348a.toJson(writer, customScalarAdapters, value.getTripsUIBulkFlexibleChangeDatesButton());
        }
        if (value.getTripsUICompareItemsButton() != null) {
            C75415z.f305369a.toJson(writer, customScalarAdapters, value.getTripsUICompareItemsButton());
        }
        if (value.getTripsUINavigateToTabButton() != null) {
            C75403n0.f305318a.toJson(writer, customScalarAdapters, value.getTripsUINavigateToTabButton());
        }
    }
}
