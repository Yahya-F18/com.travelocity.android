package bo;

import bo.DirectFeedbackPageFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.tg0;
import nd0.C54577q8;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DirectFeedbackPageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbo/d;", "Lma/a;", "Lbo/a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lbo/a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lbo/a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bo.d */
/* loaded from: classes14.dex */
public final class C6759d implements InterfaceC46460a<DirectFeedbackPageFragment> {

    /* renamed from: a */
    @NotNull
    public static final C6759d f35392a = new C6759d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("id", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "elements", "footer", "commands", "commandOrientation", "displayConditions");

    /* renamed from: c */
    public static final int f35394c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DirectFeedbackPageFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        DirectFeedbackPageFragment.Subtitle subtitle = null;
        List listFromJson = null;
        List list = null;
        List list2 = null;
        tg0 tg0VarFromJson = null;
        List listFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    subtitle = (DirectFeedbackPageFragment.Subtitle) C46463b.m146338b(C46463b.m146339c(C6763h.f35404a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C6761f.f35398a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6762g.f35401a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6758c.f35389a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    tg0VarFromJson = C54577q8.f216977a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    listFromJson2 = C46463b.m146337a(C46463b.m146340d(C6760e.f35395a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "elements");
                        throw new KotlinNothingValueException();
                    }
                    if (tg0VarFromJson == null) {
                        C46471f.m146418a(reader, "commandOrientation");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 != null) {
                        return new DirectFeedbackPageFragment(strFromJson, strFromJson2, subtitle, listFromJson, list, list2, tg0VarFromJson, listFromJson2);
                    }
                    C46471f.m146418a(reader, "displayConditions");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DirectFeedbackPageFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("id");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("title");
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.m146338b(C46463b.m146339c(C6763h.f35404a, true)).toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("elements");
        C46463b.m146337a(C46463b.m146339c(C6761f.f35398a, true)).toJson(writer, customScalarAdapters, value.m29181f());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6762g.f35401a, true))).toJson(writer, customScalarAdapters, value.m29182g());
        writer.mo193593r0("commands");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C6758c.f35389a, true))).toJson(writer, customScalarAdapters, value.m29179d());
        writer.mo193593r0("commandOrientation");
        C54577q8.f216977a.toJson(writer, customScalarAdapters, value.getCommandOrientation());
        writer.mo193593r0("displayConditions");
        C46463b.m146337a(C46463b.m146340d(C6760e.f35395a, false, 1, null)).toJson(writer, customScalarAdapters, value.m29180e());
    }
}
