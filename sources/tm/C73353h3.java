package tm;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tm.UniversalProfileButton;

/* compiled from: UniversalProfileButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltm/h3;", "Lma/a;", "Ltm/g3$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltm/g3$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltm/g3$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.h3 */
/* loaded from: classes14.dex */
public final class C73353h3 implements InterfaceC46460a<UniversalProfileButton.Action> {

    /* renamed from: a */
    @NotNull
    public static final C73353h3 f296330a = new C73353h3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analytics");

    /* renamed from: c */
    public static final int f296332c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileButton.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UniversalProfileBasicInformationSaveAction universalProfileBasicInformationSaveActionM231777a;
        UniversalProfileAdditionalTravelerCreateAction universalProfileAdditionalTravelerCreateActionM232150a;
        UniversalProfileBasicInformationFormAction universalProfileBasicInformationFormActionM231381a;
        UniversalProfileContactInformationFormAction universalProfileContactInformationFormActionM231165a;
        UniversalProfileSignOutAction universalProfileSignOutActionM231579a;
        UniversalProfileSignInAction universalProfileSignInActionM231085a;
        UniversalProfileRedirectAction universalProfileRedirectActionM232014a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileSignOutDialogLaunchAction universalProfileSignOutDialogLaunchActionM232016a = null;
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
                listFromJson = C46463b.m146337a(C46463b.m146339c(C73369i3.f296413a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileBasicInformationSaveAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileBasicInformationSaveActionM231777a = C73512r2.f296968a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileBasicInformationSaveActionM231777a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileAdditionalTravelerCreateAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileAdditionalTravelerCreateActionM232150a = C73637z0.f297436a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileAdditionalTravelerCreateActionM232150a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileBasicInformationFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileBasicInformationFormActionM231381a = C73384j2.f296477a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileBasicInformationFormActionM231381a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileContactInformationFormAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileContactInformationFormActionM231165a = C73322f4.f296211a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileContactInformationFormActionM231165a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileSignOutAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileSignOutActionM231579a = C73458nc.f296733a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileSignOutActionM231579a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileSignInAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileSignInActionM231085a = C73298dc.f296112a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileSignInActionM231085a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileRedirectAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileRedirectActionM232014a = C73585vb.f297259a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileRedirectActionM232014a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileSignOutDialogLaunchAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileSignOutDialogLaunchActionM232016a = C73586vc.f297262a.fromJson(reader, customScalarAdapters);
        }
        UniversalProfileSignOutDialogLaunchAction universalProfileSignOutDialogLaunchAction = universalProfileSignOutDialogLaunchActionM232016a;
        if (listFromJson != null) {
            return new UniversalProfileButton.Action(strFromJson, listFromJson, universalProfileBasicInformationSaveActionM231777a, universalProfileAdditionalTravelerCreateActionM232150a, universalProfileBasicInformationFormActionM231381a, universalProfileContactInformationFormActionM231165a, universalProfileSignOutActionM231579a, universalProfileSignInActionM231085a, universalProfileRedirectActionM232014a, universalProfileSignOutDialogLaunchAction);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileButton.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analytics");
        C46463b.m146337a(C46463b.m146339c(C73369i3.f296413a, true)).toJson(writer, customScalarAdapters, value.m231203a());
        if (value.getUniversalProfileBasicInformationSaveAction() != null) {
            C73512r2.f296968a.toJson(writer, customScalarAdapters, value.getUniversalProfileBasicInformationSaveAction());
        }
        if (value.getUniversalProfileAdditionalTravelerCreateAction() != null) {
            C73637z0.f297436a.toJson(writer, customScalarAdapters, value.getUniversalProfileAdditionalTravelerCreateAction());
        }
        if (value.getUniversalProfileBasicInformationFormAction() != null) {
            C73384j2.f296477a.toJson(writer, customScalarAdapters, value.getUniversalProfileBasicInformationFormAction());
        }
        if (value.getUniversalProfileContactInformationFormAction() != null) {
            C73322f4.f296211a.toJson(writer, customScalarAdapters, value.getUniversalProfileContactInformationFormAction());
        }
        if (value.getUniversalProfileSignOutAction() != null) {
            C73458nc.f296733a.toJson(writer, customScalarAdapters, value.getUniversalProfileSignOutAction());
        }
        if (value.getUniversalProfileSignInAction() != null) {
            C73298dc.f296112a.toJson(writer, customScalarAdapters, value.getUniversalProfileSignInAction());
        }
        if (value.getUniversalProfileRedirectAction() != null) {
            C73585vb.f297259a.toJson(writer, customScalarAdapters, value.getUniversalProfileRedirectAction());
        }
        if (value.getUniversalProfileSignOutDialogLaunchAction() != null) {
            C73586vc.f297262a.toJson(writer, customScalarAdapters, value.getUniversalProfileSignOutDialogLaunchAction());
        }
    }
}
