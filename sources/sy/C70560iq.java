package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.p92;
import nd0.C54441mk;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import sy.PropertyUnitCategorization;

/* compiled from: PropertyUnitCategorizationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/iq;", "Lma/a;", "Lsy/np$u;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/np$u;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/np$u;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.iq */
/* loaded from: classes15.dex */
public final class C70560iq implements InterfaceC46460a<PropertyUnitCategorization.LegalBanner> {

    /* renamed from: a */
    @NotNull
    public static final C70560iq f282689a = new C70560iq();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "type");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyUnitCategorization.LegalBanner fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyUnitCategorization.Title title = null;
        PropertyUnitCategorization.Subtitle subtitle = null;
        p92 p92Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                title = (PropertyUnitCategorization.Title) C46463b.m146338b(C46463b.m146340d(C70671lr.f283147a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                subtitle = (PropertyUnitCategorization.Subtitle) C46463b.m146338b(C46463b.m146340d(C70525hr.f282505a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    return new PropertyUnitCategorization.LegalBanner(title, subtitle, p92Var);
                }
                p92Var = (p92) C46463b.m146338b(C54441mk.f216840a).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyUnitCategorization.LegalBanner value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146340d(C70671lr.f283147a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.m146338b(C46463b.m146340d(C70525hr.f282505a, false, 1, null)).toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("type");
        C46463b.m146338b(C54441mk.f216840a).toJson(writer, customScalarAdapters, value.getType());
    }
}
