package ta0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import t50.C71716j1;
import t50.TripsUICloseDialogButton;

/* compiled from: TripsUIManageParticipantConfirmationDialogFooterButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lta0/a0;", "Lma/a;", "Lta0/z;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lta0/z;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lta0/z;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ta0.a0 */
/* loaded from: classes16.dex */
public final class C71957a0 implements InterfaceC46460a<TripsUIManageParticipantConfirmationDialogFooterButton> {

    /* renamed from: a */
    @NotNull
    public static final C71957a0 f288475a = new C71957a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f288477c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIManageParticipantConfirmationDialogFooterButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        TripsUICloseDialogButton tripsUICloseDialogButtonFromJson;
        TripsUILeaveTripButton tripsUILeaveTripButtonFromJson;
        TripsUIRemoveParticipantButton tripsUIRemoveParticipantButtonFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIRemovePendingInviteButton tripsUIRemovePendingInviteButtonFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUICloseDialogButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUICloseDialogButtonFromJson = C71716j1.f287449a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUICloseDialogButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUILeaveTripButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUILeaveTripButtonFromJson = C72022s.f288702a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUILeaveTripButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIRemoveParticipantButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIRemoveParticipantButtonFromJson = C71979f2.f288552a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIRemoveParticipantButtonFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIRemovePendingInviteButton"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIRemovePendingInviteButtonFromJson = C71995j2.f288605a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUIManageParticipantConfirmationDialogFooterButton(strFromJson, tripsUICloseDialogButtonFromJson, tripsUILeaveTripButtonFromJson, tripsUIRemoveParticipantButtonFromJson, tripsUIRemovePendingInviteButtonFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIManageParticipantConfirmationDialogFooterButton value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsUICloseDialogButton() != null) {
            C71716j1.f287449a.toJson(writer, customScalarAdapters, value.getTripsUICloseDialogButton());
        }
        if (value.getTripsUILeaveTripButton() != null) {
            C72022s.f288702a.toJson(writer, customScalarAdapters, value.getTripsUILeaveTripButton());
        }
        if (value.getTripsUIRemoveParticipantButton() != null) {
            C71979f2.f288552a.toJson(writer, customScalarAdapters, value.getTripsUIRemoveParticipantButton());
        }
        if (value.getTripsUIRemovePendingInviteButton() != null) {
            C71995j2.f288605a.toJson(writer, customScalarAdapters, value.getTripsUIRemovePendingInviteButton());
        }
    }
}
