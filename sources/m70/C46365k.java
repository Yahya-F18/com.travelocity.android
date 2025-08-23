package m70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import ke.C40253v3;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import m70.TripsUIBookingSummaryActionCardFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import t50.C71727k5;
import t50.C71768r3;
import t50.TripsUIOpenMenuFragment;
import t50.TripsUiLinkAction;
import y40.C84785c0;
import y40.C84813q0;
import y40.TripsUIMapDirectionsActionFragment;
import y40.TripsVAInitAction;

/* compiled from: TripsUIBookingSummaryActionCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lm70/k;", "Lma/a;", "Lm70/j$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lm70/j$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lm70/j$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m70.k */
/* loaded from: classes16.dex */
public final class C46365k implements InterfaceC46460a<TripsUIBookingSummaryActionCardFragment.Action> {

    /* renamed from: a */
    @NotNull
    public static final C46365k f185937a = new C46365k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f185939c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIBookingSummaryActionCardFragment.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsVAInitAction tripsVAInitActionFromJson;
        UiLinkAction uiLinkActionFromJson;
        TripsUIMapDirectionsActionFragment tripsUIMapDirectionsActionFragmentM266829a;
        TripsUIOpenMenuFragment tripsUIOpenMenuFragmentM223999a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUiLinkAction tripsUiLinkActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsVAInitAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsVAInitActionFromJson = C84813q0.f349286a.fromJson(reader, customScalarAdapters);
        } else {
            tripsVAInitActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UILinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            uiLinkActionFromJson = C40253v3.f156608a.fromJson(reader, customScalarAdapters);
        } else {
            uiLinkActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIMapDirectionsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIMapDirectionsActionFragmentM266829a = C84785c0.f349168a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIMapDirectionsActionFragmentM266829a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIOpenMenuAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIOpenMenuFragmentM223999a = C71768r3.f287672a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIOpenMenuFragmentM223999a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUILinkAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUiLinkActionFromJson = C71727k5.f287513a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUIBookingSummaryActionCardFragment.Action(strFromJson, tripsVAInitActionFromJson, uiLinkActionFromJson, tripsUIMapDirectionsActionFragmentM266829a, tripsUIOpenMenuFragmentM223999a, tripsUiLinkActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIBookingSummaryActionCardFragment.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsVAInitAction() != null) {
            C84813q0.f349286a.toJson(writer, customScalarAdapters, value.getTripsVAInitAction());
        }
        if (value.getUiLinkAction() != null) {
            C40253v3.f156608a.toJson(writer, customScalarAdapters, value.getUiLinkAction());
        }
        if (value.getTripsUIMapDirectionsActionFragment() != null) {
            C84785c0.f349168a.toJson(writer, customScalarAdapters, value.getTripsUIMapDirectionsActionFragment());
        }
        if (value.getTripsUIOpenMenuFragment() != null) {
            C71768r3.f287672a.toJson(writer, customScalarAdapters, value.getTripsUIOpenMenuFragment());
        }
        if (value.getTripsUiLinkAction() != null) {
            C71727k5.f287513a.toJson(writer, customScalarAdapters, value.getTripsUiLinkAction());
        }
    }
}
