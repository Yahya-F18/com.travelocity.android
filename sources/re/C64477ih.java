package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import nd0.C54207g6;
import nd0.C54426m5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.CommunicationCenterMessageFragment;

/* compiled from: CommunicationCenterMessageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/ih;", "Lma/a;", "Lre/dh;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/dh;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/dh;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ih */
/* loaded from: classes13.dex */
public final class C64477ih implements InterfaceC46460a<CommunicationCenterMessageFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64477ih f257558a = new C64477ih();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("alignment", "attachments", "attachmentList", "bookingUpdates", "callToActionButtons", "description", "messageType", "senderName", "timeStamp", "title", IconElement.JSON_PROPERTY_ICON);

    /* renamed from: c */
    public static final int f257560c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterMessageFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        md0.w20 w20VarFromJson = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        CommunicationCenterMessageFragment.Description description = null;
        md0.b50 b50VarFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        CommunicationCenterMessageFragment.Title title = null;
        CommunicationCenterMessageFragment.Icon icon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    w20VarFromJson = C54426m5.f216825a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64288eh.f256620a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64335fh.f256821a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64379gh.f257069a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64432hh.f257334a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    description = (CommunicationCenterMessageFragment.Description) C46463b.m146338b(C46463b.m146339c(C64515jh.f257749a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    b50VarFromJson = C54207g6.f216600a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    title = (CommunicationCenterMessageFragment.Title) C46463b.m146338b(C46463b.m146339c(C64619lh.f258243a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    icon = (CommunicationCenterMessageFragment.Icon) C46463b.m146338b(C46463b.m146339c(C64577kh.f258008a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (w20VarFromJson == null) {
                        C46471f.m146418a(reader, "alignment");
                        throw new KotlinNothingValueException();
                    }
                    if (b50VarFromJson == null) {
                        C46471f.m146418a(reader, "messageType");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new CommunicationCenterMessageFragment(w20VarFromJson, list, list2, list3, list4, description, b50VarFromJson, strFromJson, strFromJson2, title, icon);
                    }
                    C46471f.m146418a(reader, "timeStamp");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterMessageFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("alignment");
        C54426m5.f216825a.toJson(writer, customScalarAdapters, value.getAlignment());
        writer.mo193593r0("attachments");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64288eh.f256620a, true))).toJson(writer, customScalarAdapters, value.m199921c());
        writer.mo193593r0("attachmentList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64335fh.f256821a, true))).toJson(writer, customScalarAdapters, value.m199920b());
        writer.mo193593r0("bookingUpdates");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64379gh.f257069a, true))).toJson(writer, customScalarAdapters, value.m199922d());
        writer.mo193593r0("callToActionButtons");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64432hh.f257334a, true))).toJson(writer, customScalarAdapters, value.m199923e());
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146339c(C64515jh.f257749a, true)).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("messageType");
        C54207g6.f216600a.toJson(writer, customScalarAdapters, value.getMessageType());
        writer.mo193593r0("senderName");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSenderName());
        writer.mo193593r0("timeStamp");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getTimeStamp());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C64619lh.f258243a, true)).toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C64577kh.f258008a, true)).toJson(writer, customScalarAdapters, value.getIcon());
    }
}
