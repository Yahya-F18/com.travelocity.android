package re;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.VacChatFooterFragment;

/* compiled from: VacChatFooterFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/dg0;", "Lma/a;", "Lre/vf0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/vf0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/vf0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class dg0 implements InterfaceC46460a<VacChatFooterFragment> {

    /* renamed from: a */
    @NotNull
    public static final dg0 f256353a = new dg0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("send", "input", "attach", "attachment", "microphone", "disabledInputPlaceholder", "__typename");

    /* renamed from: c */
    public static final int f256355c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VacChatFooterFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VacChatFooterFragment.Send send = null;
        VacChatFooterFragment.Input input = null;
        VacChatFooterFragment.Attach attach = null;
        VacChatFooterFragment.Attachment attachment = null;
        VacChatFooterFragment.Microphone microphone = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    send = (VacChatFooterFragment.Send) C46463b.m146339c(cg0.f256132a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    input = (VacChatFooterFragment.Input) C46463b.m146339c(yf0.f261240a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    attach = (VacChatFooterFragment.Attach) C46463b.m146338b(C46463b.m146339c(wf0.f260847a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    attachment = (VacChatFooterFragment.Attachment) C46463b.m146338b(C46463b.m146339c(xf0.f261046a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    microphone = (VacChatFooterFragment.Microphone) C46463b.m146338b(C46463b.m146339c(zf0.f261543a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (send == null) {
                        C46471f.m146418a(reader, "send");
                        throw new KotlinNothingValueException();
                    }
                    if (input == null) {
                        C46471f.m146418a(reader, "input");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "disabledInputPlaceholder");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 != null) {
                        return new VacChatFooterFragment(send, input, attach, attachment, microphone, strFromJson, strFromJson2);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VacChatFooterFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("send");
        C46463b.m146339c(cg0.f256132a, true).toJson(writer, customScalarAdapters, value.getSend());
        writer.mo193593r0("input");
        C46463b.m146339c(yf0.f261240a, true).toJson(writer, customScalarAdapters, value.getInput());
        writer.mo193593r0("attach");
        C46463b.m146338b(C46463b.m146339c(wf0.f260847a, true)).toJson(writer, customScalarAdapters, value.getAttach());
        writer.mo193593r0("attachment");
        C46463b.m146338b(C46463b.m146339c(xf0.f261046a, true)).toJson(writer, customScalarAdapters, value.getAttachment());
        writer.mo193593r0("microphone");
        C46463b.m146338b(C46463b.m146339c(zf0.f261543a, true)).toJson(writer, customScalarAdapters, value.getMicrophone());
        writer.mo193593r0("disabledInputPlaceholder");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getDisabledInputPlaceholder());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
