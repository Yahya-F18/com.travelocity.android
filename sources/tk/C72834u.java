package tk;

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
import p707wk.ActivityAssortedTile;
import p707wk.ActivityMessageTile;
import p707wk.ActivityTile;
import p707wk.C79784n9;
import p707wk.C79816q;
import p707wk.C79873u4;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sk.ActivityNewSearchResultsQuery;

/* compiled from: ActivityNewSearchResultsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltk/u;", "Lma/a;", "Lsk/d$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsk/d$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsk/d$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk.u */
/* loaded from: classes13.dex */
public final class C72834u implements InterfaceC46460a<ActivityNewSearchResultsQuery.ActivityTile> {

    /* renamed from: a */
    @NotNull
    public static final C72834u f293880a = new C72834u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f293882c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityNewSearchResultsQuery.ActivityTile fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        ActivityMessageTile activityMessageTileFromJson;
        ActivityTile activityTileFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivityAssortedTile activityAssortedTileFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityMessageTile"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityMessageTileFromJson = C79873u4.f329683a.fromJson(reader, customScalarAdapters);
        } else {
            activityMessageTileFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("Activity"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityTileFromJson = C79784n9.f329216a.fromJson(reader, customScalarAdapters);
        } else {
            activityTileFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146444b(C46487n.m146453k("ActivityAssortedComponentsTile"), C46487n.m146454l("isPaginationQuery")), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityAssortedTileFromJson = C79816q.f329411a.fromJson(reader, customScalarAdapters);
        }
        return new ActivityNewSearchResultsQuery.ActivityTile(strFromJson, activityMessageTileFromJson, activityTileFromJson, activityAssortedTileFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityNewSearchResultsQuery.ActivityTile value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getActivityMessageTile() != null) {
            C79873u4.f329683a.toJson(writer, customScalarAdapters, value.getActivityMessageTile());
        }
        if (value.getActivityTile() != null) {
            C79784n9.f329216a.toJson(writer, customScalarAdapters, value.getActivityTile());
        }
        if (value.getActivityAssortedTile() != null) {
            C79816q.f329411a.toJson(writer, customScalarAdapters, value.getActivityAssortedTile());
        }
    }
}
