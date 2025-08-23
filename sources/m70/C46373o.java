package m70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import ke.C40253v3;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import m70.TripsUIBookingSummaryCTAFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import t50.C71768r3;
import t50.TripsUIOpenMenuFragment;

/* compiled from: TripsUIBookingSummaryCTAFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lm70/o;", "Lma/a;", "Lm70/n$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lm70/n$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lm70/n$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m70.o */
/* loaded from: classes16.dex */
public final class C46373o implements InterfaceC46460a<TripsUIBookingSummaryCTAFragment.Action> {

    /* renamed from: a */
    @NotNull
    public static final C46373o f185969a = new C46373o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f185971c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIBookingSummaryCTAFragment.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UiLinkAction uiLinkActionFromJson;
        TripsUIOpenSheetActionFragment tripsUIOpenSheetActionFragmentM146154a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIOpenMenuFragment tripsUIOpenMenuFragmentM223999a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("UILinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            uiLinkActionFromJson = C40253v3.f156608a.fromJson(reader, customScalarAdapters);
        } else {
            uiLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIOpenSheetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIOpenSheetActionFragmentM146154a = C46384t0.f186027a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIOpenSheetActionFragmentM146154a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIOpenMenuAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIOpenMenuFragmentM223999a = C71768r3.f287672a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUIBookingSummaryCTAFragment.Action(strFromJson, uiLinkActionFromJson, tripsUIOpenSheetActionFragmentM146154a, tripsUIOpenMenuFragmentM223999a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIBookingSummaryCTAFragment.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getUiLinkAction() != null) {
            C40253v3.f156608a.toJson(writer, customScalarAdapters, value.getUiLinkAction());
        }
        if (value.getTripsUIOpenSheetActionFragment() != null) {
            C46384t0.f186027a.toJson(writer, customScalarAdapters, value.getTripsUIOpenSheetActionFragment());
        }
        if (value.getTripsUIOpenMenuFragment() != null) {
            C71768r3.f287672a.toJson(writer, customScalarAdapters, value.getTripsUIOpenMenuFragment());
        }
    }
}
