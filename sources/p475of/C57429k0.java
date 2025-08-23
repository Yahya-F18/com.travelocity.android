package p475of;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p475of.ActivityMessagingCard;
import p707wk.ActivityPopupClickAction;
import p707wk.ActivitySelectionClickAction;
import p707wk.C79629c8;
import p707wk.C79669f6;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ActivityMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lof/k0;", "Lma/a;", "Lof/f0$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lof/f0$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lof/f0$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: of.k0 */
/* loaded from: classes13.dex */
public final class C57429k0 implements InterfaceC46460a<ActivityMessagingCard.ClickAction> {

    /* renamed from: a */
    @NotNull
    public static final C57429k0 f228239a = new C57429k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ActivityMessagingCard.ClickAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        ActivityPopupClickAction activityPopupClickActionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ActivitySelectionClickAction activitySelectionClickActionM251032a = null;
        String strFromJson = null;
        ActivityMessagingCard.Analytics analytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                analytics = (ActivityMessagingCard.Analytics) C46463b.m146338b(C46463b.m146339c(C57427j0.f228235a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivityPopupClickAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activityPopupClickActionFromJson = C79669f6.f328821a.fromJson(reader, customScalarAdapters);
        } else {
            activityPopupClickActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ActivitySelectionClickAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            activitySelectionClickActionM251032a = C79629c8.f328586a.fromJson(reader, customScalarAdapters);
        }
        return new ActivityMessagingCard.ClickAction(strFromJson, analytics, activityPopupClickActionFromJson, activitySelectionClickActionM251032a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ActivityMessagingCard.ClickAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C57427j0.f228235a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        if (value.getActivityPopupClickAction() != null) {
            C79669f6.f328821a.toJson(writer, customScalarAdapters, value.getActivityPopupClickAction());
        }
        if (value.getActivitySelectionClickAction() != null) {
            C79629c8.f328586a.toJson(writer, customScalarAdapters, value.getActivitySelectionClickAction());
        }
    }
}
