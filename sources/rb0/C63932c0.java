package rb0;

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

/* compiled from: ManageExternalItemsEntryPointActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrb0/c0;", "Lma/a;", "Lrb0/b0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrb0/b0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrb0/b0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.c0 */
/* loaded from: classes16.dex */
public final class C63932c0 implements InterfaceC46460a<ManageExternalItemsEntryPointAction> {

    /* renamed from: a */
    @NotNull
    public static final C63932c0 f254944a = new C63932c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f254946c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ManageExternalItemsEntryPointAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailActionFromJson;
        ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsActionFromJson;
        ManageExternalItemsEntryPointOnboardingAction manageExternalItemsEntryPointOnboardingActionFromJson;
        ManageExternalItemsEntryPointEmptyStateAction manageExternalItemsEntryPointEmptyStateActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailActionFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIManageExternalItemsEntryPointLinkEmailAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            manageExternalItemsEntryPointLinkEmailActionFromJson = C64000t0.f255228a.fromJson(reader, customScalarAdapters);
        } else {
            manageExternalItemsEntryPointLinkEmailActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIManageExternalItemsEntryPointManageItemsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            manageExternalItemsEntryPointManageItemsActionFromJson = C64016x0.f255308a.fromJson(reader, customScalarAdapters);
        } else {
            manageExternalItemsEntryPointManageItemsActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIManageExternalItemsEntryPointOnboardingAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            manageExternalItemsEntryPointOnboardingActionFromJson = C63953h1.f255042a.fromJson(reader, customScalarAdapters);
        } else {
            manageExternalItemsEntryPointOnboardingActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIManageExternalItemsEntryPointEmptyStateAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            manageExternalItemsEntryPointEmptyStateActionFromJson = C63972m0.f255128a.fromJson(reader, customScalarAdapters);
        } else {
            manageExternalItemsEntryPointEmptyStateActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIManageExternalItemsForwardEmailAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            manageExternalItemsForwardEmailActionFromJson = C63989q1.f255189a.fromJson(reader, customScalarAdapters);
        }
        return new ManageExternalItemsEntryPointAction(strFromJson, manageExternalItemsEntryPointLinkEmailActionFromJson, manageExternalItemsEntryPointManageItemsActionFromJson, manageExternalItemsEntryPointOnboardingActionFromJson, manageExternalItemsEntryPointEmptyStateActionFromJson, manageExternalItemsForwardEmailActionFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ManageExternalItemsEntryPointAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getManageExternalItemsEntryPointLinkEmailAction() != null) {
            C64000t0.f255228a.toJson(writer, customScalarAdapters, value.getManageExternalItemsEntryPointLinkEmailAction());
        }
        if (value.getManageExternalItemsEntryPointManageItemsAction() != null) {
            C64016x0.f255308a.toJson(writer, customScalarAdapters, value.getManageExternalItemsEntryPointManageItemsAction());
        }
        if (value.getManageExternalItemsEntryPointOnboardingAction() != null) {
            C63953h1.f255042a.toJson(writer, customScalarAdapters, value.getManageExternalItemsEntryPointOnboardingAction());
        }
        if (value.getManageExternalItemsEntryPointEmptyStateAction() != null) {
            C63972m0.f255128a.toJson(writer, customScalarAdapters, value.getManageExternalItemsEntryPointEmptyStateAction());
        }
        if (value.getManageExternalItemsForwardEmailAction() != null) {
            C63989q1.f255189a.toJson(writer, customScalarAdapters, value.getManageExternalItemsForwardEmailAction());
        }
    }
}
