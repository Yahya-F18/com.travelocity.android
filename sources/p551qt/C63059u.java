package p551qt;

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
import p551qt.UniversalProfileHelpAndFeedbackMessagingCardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import tm.C73585vb;
import tm.UniversalProfileRedirectAction;

/* compiled from: UniversalProfileHelpAndFeedbackMessagingCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lqt/u;", "Lma/a;", "Lqt/t$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqt/t$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqt/t$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qt.u */
/* loaded from: classes14.dex */
public final class C63059u implements InterfaceC46460a<UniversalProfileHelpAndFeedbackMessagingCardFragment.Action> {

    /* renamed from: a */
    @NotNull
    public static final C63059u f251607a = new C63059u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f251609c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileHelpAndFeedbackMessagingCardFragment.Action fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        UniversalProfileRedirectAction universalProfileRedirectActionM232014a;
        UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragmentM196230a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragmentM196214a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileRedirectAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileRedirectActionM232014a = C73585vb.f297259a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileRedirectActionM232014a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileShowSheetAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileShowSheetActionFragmentM196230a = C63042j0.f251543a.fromJson(reader, customScalarAdapters);
        } else {
            universalProfileShowSheetActionFragmentM196230a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("UniversalProfileCallPhoneNumberAction"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            universalProfileCallPhoneNumberActionFragmentM196214a = C63039i.f251525a.fromJson(reader, customScalarAdapters);
        }
        return new UniversalProfileHelpAndFeedbackMessagingCardFragment.Action(strFromJson, universalProfileRedirectActionM232014a, universalProfileShowSheetActionFragmentM196230a, universalProfileCallPhoneNumberActionFragmentM196214a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileHelpAndFeedbackMessagingCardFragment.Action value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getUniversalProfileRedirectAction() != null) {
            C73585vb.f297259a.toJson(writer, customScalarAdapters, value.getUniversalProfileRedirectAction());
        }
        if (value.getUniversalProfileShowSheetActionFragment() != null) {
            C63042j0.f251543a.toJson(writer, customScalarAdapters, value.getUniversalProfileShowSheetActionFragment());
        }
        if (value.getUniversalProfileCallPhoneNumberActionFragment() != null) {
            C63039i.f251525a.toJson(writer, customScalarAdapters, value.getUniversalProfileCallPhoneNumberActionFragment());
        }
    }
}
