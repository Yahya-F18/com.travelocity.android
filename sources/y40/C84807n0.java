package y40;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import y40.TripsVAInitAction;

/* compiled from: TripsVAInitActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ly40/n0;", "Lma/a;", "Ly40/k0$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ly40/k0$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ly40/k0$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y40.n0 */
/* loaded from: classes16.dex */
public final class C84807n0 implements InterfaceC46460a<TripsVAInitAction.ClientOverrides> {

    /* renamed from: a */
    @NotNull
    public static final C84807n0 f349268a = new C84807n0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "conversationProperties", "enableAutoOpenChatWidget", "enableProactiveConversation", "intentArguments", "subscribedEvents");

    /* renamed from: c */
    public static final int f349270c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsVAInitAction.ClientOverrides fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsVAInitAction.ConversationProperties conversationProperties = null;
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        List list = null;
        List list2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                conversationProperties = (TripsVAInitAction.ConversationProperties) C46463b.m146338b(C46463b.m146340d(C84809o0.f349274a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C84811p0.f349280a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new TripsVAInitAction.ClientOverrides(strFromJson, conversationProperties, boolFromJson, boolFromJson2, list, list2);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsVAInitAction.ClientOverrides value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("conversationProperties");
        C46463b.m146338b(C46463b.m146340d(C84809o0.f349274a, false, 1, null)).toJson(writer, customScalarAdapters, value.getConversationProperties());
        writer.mo193593r0("enableAutoOpenChatWidget");
        C46496r0<Boolean> c46496r0 = C46463b.f186418l;
        c46496r0.toJson(writer, customScalarAdapters, value.getEnableAutoOpenChatWidget());
        writer.mo193593r0("enableProactiveConversation");
        c46496r0.toJson(writer, customScalarAdapters, value.getEnableProactiveConversation());
        writer.mo193593r0("intentArguments");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C84811p0.f349280a, false, 1, null))).toJson(writer, customScalarAdapters, value.m266887d());
        writer.mo193593r0("subscribedEvents");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m266888e());
    }
}
