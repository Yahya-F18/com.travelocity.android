package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.pe2;
import md0.sf2;
import nd0.C54259hl;
import nd0.C54812wl;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.SduiInlineNotification;

/* compiled from: SduiInlineNotificationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/ad0;", "Lma/a;", "Lre/kc0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/kc0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/kc0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class ad0 implements InterfaceC46460a<SduiInlineNotification> {

    /* renamed from: a */
    @NotNull
    public static final ad0 f255621a = new ad0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "title", "body", "subBody", "containerLink", OTUXParamsKeys.OT_UX_LINKS, "revealActions", IconElement.JSON_PROPERTY_ICON, "legalText", "logo", "dismiss", "animationType");

    /* renamed from: c */
    public static final int f255623c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SduiInlineNotification fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        sf2 sf2Var;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        sf2 sf2VarFromJson = null;
        SduiInlineNotification.Title title = null;
        List list = null;
        List list2 = null;
        SduiInlineNotification.ContainerLink containerLink = null;
        List list3 = null;
        List list4 = null;
        SduiInlineNotification.Icon1 icon1 = null;
        SduiInlineNotification.LegalText legalText = null;
        SduiInlineNotification.Logo logo = null;
        SduiInlineNotification.Dismiss dismiss = null;
        pe2 pe2VarFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    sf2VarFromJson = C54812wl.f217212a.fromJson(reader, customScalarAdapters);
                    continue;
                case 1:
                    sf2Var = sf2VarFromJson;
                    title = (SduiInlineNotification.Title) C46463b.m146338b(C46463b.m146339c(dd0.f256323a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    sf2Var = sf2VarFromJson;
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(pc0.f259189a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    sf2Var = sf2VarFromJson;
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(bd0.f255845a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    sf2Var = sf2VarFromJson;
                    containerLink = (SduiInlineNotification.ContainerLink) C46463b.m146338b(C46463b.m146340d(qc0.f259429a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    sf2Var = sf2VarFromJson;
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(wc0.f260815a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(zc0.f261526a, true))).fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    icon1 = (SduiInlineNotification.Icon1) C46463b.m146338b(C46463b.m146339c(sc0.f259834a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 8:
                    legalText = (SduiInlineNotification.LegalText) C46463b.m146338b(C46463b.m146339c(vc0.f260566a, true)).fromJson(reader, customScalarAdapters);
                    continue;
                case 9:
                    sf2Var = sf2VarFromJson;
                    logo = (SduiInlineNotification.Logo) C46463b.m146338b(C46463b.m146340d(xc0.f261029a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    sf2Var = sf2VarFromJson;
                    dismiss = (SduiInlineNotification.Dismiss) C46463b.m146338b(C46463b.m146340d(rc0.f259644a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    pe2VarFromJson = C54259hl.f216653a.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    if (sf2VarFromJson == null) {
                        C46471f.m146418a(reader, "type");
                        throw new KotlinNothingValueException();
                    }
                    if (pe2VarFromJson != null) {
                        return new SduiInlineNotification(sf2VarFromJson, title, list, list2, containerLink, list3, list4, icon1, legalText, logo, dismiss, pe2VarFromJson);
                    }
                    C46471f.m146418a(reader, "animationType");
                    throw new KotlinNothingValueException();
            }
            sf2VarFromJson = sf2Var;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SduiInlineNotification value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C54812wl.f217212a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(dd0.f256323a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("body");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(pc0.f259189a, true))).toJson(writer, customScalarAdapters, value.m201215b());
        writer.mo193593r0("subBody");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(bd0.f255845a, true))).toJson(writer, customScalarAdapters, value.m201223j());
        writer.mo193593r0("containerLink");
        C46463b.m146338b(C46463b.m146340d(qc0.f259429a, false, 1, null)).toJson(writer, customScalarAdapters, value.getContainerLink());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_LINKS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(wc0.f260815a, false, 1, null))).toJson(writer, customScalarAdapters, value.m201220g());
        writer.mo193593r0("revealActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(zc0.f261526a, true))).toJson(writer, customScalarAdapters, value.m201222i());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(sc0.f259834a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("legalText");
        C46463b.m146338b(C46463b.m146339c(vc0.f260566a, true)).toJson(writer, customScalarAdapters, value.getLegalText());
        writer.mo193593r0("logo");
        C46463b.m146338b(C46463b.m146340d(xc0.f261029a, false, 1, null)).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("dismiss");
        C46463b.m146338b(C46463b.m146340d(rc0.f259644a, false, 1, null)).toJson(writer, customScalarAdapters, value.getDismiss());
        writer.mo193593r0("animationType");
        C54259hl.f216653a.toJson(writer, customScalarAdapters, value.getAnimationType());
    }
}
