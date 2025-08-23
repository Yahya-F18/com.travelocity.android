package ub0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import ub0.TripsItemsGroup;

/* compiled from: TripsItemsGroupImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lub0/f;", "Lma/a;", "Lub0/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lub0/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lub0/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ub0.f */
/* loaded from: classes16.dex */
public final class C75386f implements InterfaceC46460a<TripsItemsGroup> {

    /* renamed from: a */
    @NotNull
    public static final C75386f f305246a = new C75386f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "button", "buttonAction", "heading", C20312i.f69494e, "sections");

    /* renamed from: c */
    public static final int f305248c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsItemsGroup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsItemsGroup.Analytics analytics = null;
        TripsItemsGroup.Button button = null;
        TripsItemsGroup.ButtonAction buttonAction = null;
        String strFromJson = null;
        List list = null;
        List list2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (TripsItemsGroup.Analytics) C46463b.m146338b(C46463b.m146339c(C75378b.f305219a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                button = (TripsItemsGroup.Button) C46463b.m146338b(C46463b.m146339c(C75380c.f305225a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                buttonAction = (TripsItemsGroup.ButtonAction) C46463b.m146338b(C46463b.m146339c(C75382d.f305234a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new TripsItemsGroup(analytics, button, buttonAction, strFromJson, list, list2);
                }
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C75384e.f305240a, true))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsItemsGroup value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C75378b.f305219a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C75380c.f305225a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("buttonAction");
        C46463b.m146338b(C46463b.m146339c(C75382d.f305234a, true)).toJson(writer, customScalarAdapters, value.getButtonAction());
        writer.mo193593r0("heading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(C20312i.f69494e);
        C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).toJson(writer, customScalarAdapters, value.m236399e());
        writer.mo193593r0("sections");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C75384e.f305240a, true))).toJson(writer, customScalarAdapters, value.m236400f());
    }
}
