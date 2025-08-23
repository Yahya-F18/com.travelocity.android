package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliateVideoUploadButton;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AffiliateVideoUploadButtonImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/p0;", "Lma/a;", "Lkc/o0$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/o0$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/o0$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.p0 */
/* loaded from: classes12.dex */
public final class C39686p0 implements InterfaceC46460a<AffiliateVideoUploadButton.Action> {

    /* renamed from: a */
    @NotNull
    public static final C39686p0 f154143a = new C39686p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f154145c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AffiliateVideoUploadButton.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        AffiliatesCloseAction affiliatesCloseActionFromJson;
        AffiliatesBackAction affiliatesBackActionM119925a;
        AffiliatesOpenNativeSettingsAction affiliatesOpenNativeSettingsActionM117363a;
        AffiliatesSubmitAction affiliatesSubmitActionM120201a;
        AffiliatesSelectVideoAction affiliatesSelectVideoActionM117857a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AffiliatesShowDialogAction affiliatesShowDialogActionM119550a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesCloseAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesCloseActionFromJson = C39249d4.f152237a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesCloseActionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesBackAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesBackActionM119925a = C39984x2.f155428a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesBackActionM119925a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesOpenNativeSettingsAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesOpenNativeSettingsActionM117363a = C39265dk.f152296a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesOpenNativeSettingsActionM117363a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesSubmitAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesSubmitActionM120201a = C40045yq.f155751a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesSubmitActionM120201a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesSelectVideoAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesSelectVideoActionM117857a = C39414hm.f152913a.fromJson(reader, customScalarAdapters);
        } else {
            affiliatesSelectVideoActionM117857a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("AffiliatesShowDialogAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            affiliatesShowDialogActionM119550a = C39894un.f154986a.fromJson(reader, customScalarAdapters);
        }
        return new AffiliateVideoUploadButton.Action(strFromJson, affiliatesCloseActionFromJson, affiliatesBackActionM119925a, affiliatesOpenNativeSettingsActionM117363a, affiliatesSubmitActionM120201a, affiliatesSelectVideoActionM117857a, affiliatesShowDialogActionM119550a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AffiliateVideoUploadButton.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getAffiliatesCloseAction() != null) {
            C39249d4.f152237a.toJson(writer, customScalarAdapters, value.getAffiliatesCloseAction());
        }
        if (value.getAffiliatesBackAction() != null) {
            C39984x2.f155428a.toJson(writer, customScalarAdapters, value.getAffiliatesBackAction());
        }
        if (value.getAffiliatesOpenNativeSettingsAction() != null) {
            C39265dk.f152296a.toJson(writer, customScalarAdapters, value.getAffiliatesOpenNativeSettingsAction());
        }
        if (value.getAffiliatesSubmitAction() != null) {
            C40045yq.f155751a.toJson(writer, customScalarAdapters, value.getAffiliatesSubmitAction());
        }
        if (value.getAffiliatesSelectVideoAction() != null) {
            C39414hm.f152913a.toJson(writer, customScalarAdapters, value.getAffiliatesSelectVideoAction());
        }
        if (value.getAffiliatesShowDialogAction() != null) {
            C39894un.f154986a.toJson(writer, customScalarAdapters, value.getAffiliatesShowDialogAction());
        }
    }
}
