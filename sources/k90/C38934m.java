package k90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import k90.TripsUICommentMenuItem;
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

/* compiled from: TripsUICommentMenuItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lk90/m;", "Lma/a;", "Lk90/i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lk90/i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lk90/i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k90.m */
/* loaded from: classes16.dex */
public final class C38934m implements InterfaceC46460a<TripsUICommentMenuItem> {

    /* renamed from: a */
    @NotNull
    public static final C38934m f150877a = new C38934m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f150879c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUICommentMenuItem fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        TripsUICommentMenuItem.OnTripsUIDeleteCommentDialog onTripsUIDeleteCommentDialogFromJson;
        TripsUICommentMenuItem.OnTripsUIDeleteCommentMenuItem onTripsUIDeleteCommentMenuItemFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUICommentMenuItem.OnTripsUIEditCommentMenuItem onTripsUIEditCommentMenuItemFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIDeleteCommentDialog"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onTripsUIDeleteCommentDialogFromJson = C38922j.f150834a.fromJson(reader, customScalarAdapters);
        } else {
            onTripsUIDeleteCommentDialogFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIDeleteCommentMenuItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onTripsUIDeleteCommentMenuItemFromJson = C38926k.f150850a.fromJson(reader, customScalarAdapters);
        } else {
            onTripsUIDeleteCommentMenuItemFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIEditCommentMenuItem"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onTripsUIEditCommentMenuItemFromJson = C38930l.f150865a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUICommentMenuItem(strFromJson, onTripsUIDeleteCommentDialogFromJson, onTripsUIDeleteCommentMenuItemFromJson, onTripsUIEditCommentMenuItemFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUICommentMenuItem value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnTripsUIDeleteCommentDialog() != null) {
            C38922j.f150834a.toJson(writer, customScalarAdapters, value.getOnTripsUIDeleteCommentDialog());
        }
        if (value.getOnTripsUIDeleteCommentMenuItem() != null) {
            C38926k.f150850a.toJson(writer, customScalarAdapters, value.getOnTripsUIDeleteCommentMenuItem());
        }
        if (value.getOnTripsUIEditCommentMenuItem() != null) {
            C38930l.f150865a.toJson(writer, customScalarAdapters, value.getOnTripsUIEditCommentMenuItem());
        }
    }
}
