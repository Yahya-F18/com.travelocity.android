package p813zj;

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
import md0.dl3;
import nd0.C54119dt;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSortAndFilterButtonTrigger;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingSortAndFilterButtonTriggerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/u8;", "Lma/a;", "Lzj/m8$h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/m8$h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/m8$h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.u8 */
/* loaded from: classes13.dex */
public final class C87805u8 implements InterfaceC46460a<ShoppingSortAndFilterButtonTrigger.OnShoppingSortAndFilterCenteredSheetAIContainer> {

    /* renamed from: a */
    @NotNull
    public static final C87805u8 f363482a = new C87805u8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("toolbar", "applyAction", "revealAction", "view", "suggestions", "textInput", "suggestionTitle");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingSortAndFilterButtonTrigger.OnShoppingSortAndFilterCenteredSheetAIContainer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ShoppingSortAndFilterButtonTrigger.Toolbar toolbar = null;
        ShoppingSortAndFilterButtonTrigger.ApplyAction applyAction = null;
        ShoppingSortAndFilterButtonTrigger.RevealAction1 revealAction1 = null;
        dl3 dl3VarFromJson = null;
        List list = null;
        ShoppingSortAndFilterButtonTrigger.TextInput textInput = null;
        ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    toolbar = (ShoppingSortAndFilterButtonTrigger.Toolbar) C46463b.m146338b(C46463b.m146339c(C87536c9.f362441a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    applyAction = (ShoppingSortAndFilterButtonTrigger.ApplyAction) C46463b.m146338b(C46463b.m146339c(C87715o8.f363208a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    revealAction1 = (ShoppingSortAndFilterButtonTrigger.RevealAction1) C46463b.m146338b(C46463b.m146339c(C87835w8.f363625a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dl3VarFromJson = C54119dt.f216509a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87877z8.f363771a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    textInput = (ShoppingSortAndFilterButtonTrigger.TextInput) C46463b.m146338b(C46463b.m146340d(C87521b9.f362373a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    suggestionTitle = (ShoppingSortAndFilterButtonTrigger.SuggestionTitle) C46463b.m146338b(C46463b.m146339c(C87506a9.f362314a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (dl3VarFromJson != null) {
                        return new ShoppingSortAndFilterButtonTrigger.OnShoppingSortAndFilterCenteredSheetAIContainer(toolbar, applyAction, revealAction1, dl3VarFromJson, list, textInput, suggestionTitle);
                    }
                    C46471f.m146418a(reader, "view");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingSortAndFilterButtonTrigger.OnShoppingSortAndFilterCenteredSheetAIContainer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C87536c9.f362441a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("applyAction");
        C46463b.m146338b(C46463b.m146339c(C87715o8.f363208a, true)).toJson(writer, customScalarAdapters, value.getApplyAction());
        writer.mo193593r0("revealAction");
        C46463b.m146338b(C46463b.m146339c(C87835w8.f363625a, true)).toJson(writer, customScalarAdapters, value.getRevealAction());
        writer.mo193593r0("view");
        C54119dt.f216509a.toJson(writer, customScalarAdapters, value.getView());
        writer.mo193593r0("suggestions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C87877z8.f363771a, false, 1, null))).toJson(writer, customScalarAdapters, value.m275694d());
        writer.mo193593r0("textInput");
        C46463b.m146338b(C46463b.m146340d(C87521b9.f362373a, false, 1, null)).toJson(writer, customScalarAdapters, value.getTextInput());
        writer.mo193593r0("suggestionTitle");
        C46463b.m146338b(C46463b.m146339c(C87506a9.f362314a, true)).toJson(writer, customScalarAdapters, value.getSuggestionTitle());
    }
}
