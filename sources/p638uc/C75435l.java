package p638uc;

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
import p638uc.AiAgentEntryPointFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AiAgentEntryPointFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Luc/l;", "Lma/a;", "Luc/j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Luc/j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Luc/j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uc.l */
/* loaded from: classes12.dex */
public final class C75435l implements InterfaceC46460a<AiAgentEntryPointFragment> {

    /* renamed from: a */
    @NotNull
    public static final C75435l f305456a = new C75435l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "agentName", "promptCarousel", "titleSection");

    /* renamed from: c */
    public static final int f305458c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AiAgentEntryPointFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        AiAgentEntryPointFragment.AgentName agentName = null;
        AiAgentEntryPointFragment.PromptCarousel promptCarousel = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                agentName = (AiAgentEntryPointFragment.AgentName) C46463b.m146339c(C75434k.f305453a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                promptCarousel = (AiAgentEntryPointFragment.PromptCarousel) C46463b.m146339c(C75436m.f305459a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C75437n.f305462a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (agentName == null) {
            C46471f.m146418a(reader, "agentName");
            throw new KotlinNothingValueException();
        }
        if (promptCarousel == null) {
            C46471f.m146418a(reader, "promptCarousel");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new AiAgentEntryPointFragment(strFromJson, agentName, promptCarousel, listFromJson);
        }
        C46471f.m146418a(reader, "titleSection");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AiAgentEntryPointFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("agentName");
        C46463b.m146339c(C75434k.f305453a, true).toJson(writer, customScalarAdapters, value.getAgentName());
        writer.mo193593r0("promptCarousel");
        C46463b.m146339c(C75436m.f305459a, true).toJson(writer, customScalarAdapters, value.getPromptCarousel());
        writer.mo193593r0("titleSection");
        C46463b.m146337a(C46463b.m146339c(C75437n.f305462a, true)).toJson(writer, customScalarAdapters, value.m236579c());
    }
}
