package p775yg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p775yg.TripsActionListItem;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.C67245cg;
import s30.TripsNavigateToViewAction;

/* compiled from: TripsActionListItemImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lyg/f;", "Lma/a;", "Lyg/e$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lyg/e$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lyg/e$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yg.f */
/* loaded from: classes13.dex */
public final class C85351f implements InterfaceC46460a<TripsActionListItem.Action> {

    /* renamed from: a */
    @NotNull
    public static final C85351f f352255a = new C85351f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "enabledForOfflineView", "analytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsActionListItem.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        Boolean boolFromJson = null;
        TripsActionListItem.Analytics analytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                analytics = (TripsActionListItem.Analytics) C46463b.m146339c(C85353g.f352259a, true).fromJson(reader, customScalarAdapters);
            }
        }
        reader.rewind();
        TripsNavigateToViewAction tripsNavigateToViewActionM210777a = C67245cg.f269067a.fromJson(reader, customScalarAdapters);
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (boolFromJson == null) {
            C46471f.m146418a(reader, "enabledForOfflineView");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = boolFromJson.booleanValue();
        if (analytics != null) {
            return new TripsActionListItem.Action(strFromJson, zBooleanValue, analytics, tripsNavigateToViewActionM210777a);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsActionListItem.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("enabledForOfflineView");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEnabledForOfflineView()));
        writer.mo193593r0("analytics");
        C46463b.m146339c(C85353g.f352259a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        C67245cg.f269067a.toJson(writer, customScalarAdapters, value.getTripsNavigateToViewAction());
    }
}
