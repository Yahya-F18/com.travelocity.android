package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import re.VacChatHeaderFragment;

/* compiled from: VacChatHeaderFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/kg0;", "Lma/a;", "Lre/eg0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/eg0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/eg0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class kg0 implements InterfaceC46460a<VacChatHeaderFragment> {

    /* renamed from: a */
    @NotNull
    public static final kg0 f258005a = new kg0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("avatar", "minimize", "close", TextNodeElement.JSON_PROPERTY_TEXT, "visuallyHiddenHeaderAccessibilityLabel", "triggerSettingsMenu", "settingsMenuTrigger", "__typename");

    /* renamed from: c */
    public static final int f258007c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public VacChatHeaderFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        VacChatHeaderFragment.Avatar avatar = null;
        VacChatHeaderFragment.Minimize minimize = null;
        VacChatHeaderFragment.Close close = null;
        String strFromJson = null;
        String strFromJson2 = null;
        VacChatHeaderFragment.TriggerSettingsMenu triggerSettingsMenu = null;
        VacChatHeaderFragment.SettingsMenuTrigger settingsMenuTrigger = null;
        String strFromJson3 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    avatar = (VacChatHeaderFragment.Avatar) C46463b.m146339c(fg0.f256818a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    minimize = (VacChatHeaderFragment.Minimize) C46463b.m146338b(C46463b.m146339c(hg0.f257331a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    close = (VacChatHeaderFragment.Close) C46463b.m146338b(C46463b.m146339c(gg0.f257066a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    triggerSettingsMenu = (VacChatHeaderFragment.TriggerSettingsMenu) C46463b.m146338b(C46463b.m146339c(jg0.f257746a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    settingsMenuTrigger = (VacChatHeaderFragment.SettingsMenuTrigger) C46463b.m146338b(C46463b.m146339c(ig0.f257555a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (avatar == null) {
                        C46471f.m146418a(reader, "avatar");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, TextNodeElement.JSON_PROPERTY_TEXT);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "visuallyHiddenHeaderAccessibilityLabel");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 != null) {
                        return new VacChatHeaderFragment(avatar, minimize, close, strFromJson, strFromJson2, triggerSettingsMenu, settingsMenuTrigger, strFromJson3);
                    }
                    C46471f.m146418a(reader, "__typename");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull VacChatHeaderFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("avatar");
        C46463b.m146339c(fg0.f256818a, true).toJson(writer, customScalarAdapters, value.getAvatar());
        writer.mo193593r0("minimize");
        C46463b.m146338b(C46463b.m146339c(hg0.f257331a, true)).toJson(writer, customScalarAdapters, value.getMinimize());
        writer.mo193593r0("close");
        C46463b.m146338b(C46463b.m146339c(gg0.f257066a, true)).toJson(writer, customScalarAdapters, value.getClose());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("visuallyHiddenHeaderAccessibilityLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getVisuallyHiddenHeaderAccessibilityLabel());
        writer.mo193593r0("triggerSettingsMenu");
        C46463b.m146338b(C46463b.m146339c(jg0.f257746a, true)).toJson(writer, customScalarAdapters, value.getTriggerSettingsMenu());
        writer.mo193593r0("settingsMenuTrigger");
        C46463b.m146338b(C46463b.m146339c(ig0.f257555a, true)).toJson(writer, customScalarAdapters, value.getSettingsMenuTrigger());
        writer.mo193593r0("__typename");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
