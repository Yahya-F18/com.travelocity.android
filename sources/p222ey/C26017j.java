package p222ey;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p222ey.ProfileCompletenessButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tm.C73524re;
import tm.UniversalProfileUpdatePhoneAction;

/* compiled from: ProfileCompletenessButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ley/j;", "Lma/a;", "Ley/i$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ley/i$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ley/i$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.j */
/* loaded from: classes15.dex */
public final class C26017j implements InterfaceC46460a<ProfileCompletenessButton.Action> {

    /* renamed from: a */
    @NotNull
    public static final C26017j f94203a = new C26017j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analytics");

    /* renamed from: c */
    public static final int f94205c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProfileCompletenessButton.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UniversalProfileCompletenessModuleEmailEnableAction universalProfileCompletenessModuleEmailEnableActionM77247a;
        UniversalProfileCompletenessModuleEmailDismissAction universalProfileCompletenessModuleEmailDismissActionM77192a;
        UniversalProfileCompletenessModulePushDismissAction universalProfileCompletenessModulePushDismissActionM76981a;
        UniversalProfileCompletenessModulePushEnableAction universalProfileCompletenessModulePushEnableActionM77023a;
        UniversalProfileCompletenessModuleAddMobileDismissAction universalProfileCompletenessModuleAddMobileDismissActionM77063a;
        UniversalProfileCompletenessModuleConfirmMobileDismissAction universalProfileCompletenessModuleConfirmMobileDismissActionM77145a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileUpdatePhoneAction universalProfileUpdatePhoneActionM231815a = null;
        String strFromJson = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C26022k.f94218a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k(ProfileCompletenessDataTransformerKt.ACTION_TYPE), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileCompletenessModuleEmailEnableActionM77247a = C26060r2.f94392a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileCompletenessModuleEmailEnableActionM77247a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileCompletenessModuleEmailDismissAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileCompletenessModuleEmailDismissActionM77192a = C26040n2.f94321a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileCompletenessModuleEmailDismissActionM77192a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileCompletenessModulePushDismissAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileCompletenessModulePushDismissActionM76981a = C25983c3.f94067a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileCompletenessModulePushDismissActionM76981a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileCompletenessModulePushEnableAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileCompletenessModulePushEnableActionM77023a = C26001f3.f94123a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileCompletenessModulePushEnableActionM77023a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileCompletenessModuleAddMobileDismissAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileCompletenessModuleAddMobileDismissActionM77063a = C26010h2.f94169a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileCompletenessModuleAddMobileDismissActionM77063a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileCompletenessModuleConfirmMobileDismissAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileCompletenessModuleConfirmMobileDismissActionM77145a = C26025k2.f94263a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileCompletenessModuleConfirmMobileDismissActionM77145a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileUpdatePhoneAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileUpdatePhoneActionM231815a = C73524re.f297016a.fromJson(reader, customScalarAdapters);
        }
        UniversalProfileUpdatePhoneAction universalProfileUpdatePhoneAction = universalProfileUpdatePhoneActionM231815a;
        if (listFromJson != null) {
            return new ProfileCompletenessButton.Action(strFromJson, listFromJson, universalProfileCompletenessModuleEmailEnableActionM77247a, universalProfileCompletenessModuleEmailDismissActionM77192a, universalProfileCompletenessModulePushDismissActionM76981a, universalProfileCompletenessModulePushEnableActionM77023a, universalProfileCompletenessModuleAddMobileDismissActionM77063a, universalProfileCompletenessModuleConfirmMobileDismissActionM77145a, universalProfileUpdatePhoneAction);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProfileCompletenessButton.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146339c(C26022k.f94218a, true)).toJson(writer, customScalarAdapters, value.m77069a());
        if (value.getUniversalProfileCompletenessModuleEmailEnableAction() != null) {
            C26060r2.f94392a.toJson(writer, customScalarAdapters, value.getUniversalProfileCompletenessModuleEmailEnableAction());
        }
        if (value.getUniversalProfileCompletenessModuleEmailDismissAction() != null) {
            C26040n2.f94321a.toJson(writer, customScalarAdapters, value.getUniversalProfileCompletenessModuleEmailDismissAction());
        }
        if (value.getUniversalProfileCompletenessModulePushDismissAction() != null) {
            C25983c3.f94067a.toJson(writer, customScalarAdapters, value.getUniversalProfileCompletenessModulePushDismissAction());
        }
        if (value.getUniversalProfileCompletenessModulePushEnableAction() != null) {
            C26001f3.f94123a.toJson(writer, customScalarAdapters, value.getUniversalProfileCompletenessModulePushEnableAction());
        }
        if (value.getUniversalProfileCompletenessModuleAddMobileDismissAction() != null) {
            C26010h2.f94169a.toJson(writer, customScalarAdapters, value.getUniversalProfileCompletenessModuleAddMobileDismissAction());
        }
        if (value.getUniversalProfileCompletenessModuleConfirmMobileDismissAction() != null) {
            C26025k2.f94263a.toJson(writer, customScalarAdapters, value.getUniversalProfileCompletenessModuleConfirmMobileDismissAction());
        }
        if (value.getUniversalProfileUpdatePhoneAction() != null) {
            C73524re.f297016a.toJson(writer, customScalarAdapters, value.getUniversalProfileUpdatePhoneAction());
        }
    }
}
