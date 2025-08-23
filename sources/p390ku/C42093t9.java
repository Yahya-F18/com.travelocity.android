package p390ku;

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
import p390ku.InsurtechStandardMessagingCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechStandardMessagingCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/t9;", "Lma/a;", "Lku/r9$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/r9$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/r9$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.t9 */
/* loaded from: classes15.dex */
public final class C42093t9 implements InterfaceC46460a<InsurtechStandardMessagingCard.Graphic> {

    /* renamed from: a */
    @NotNull
    public static final C42093t9 f167066a = new C42093t9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechStandardMessagingCard.Graphic fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        InsurtechStandardMessagingCard.OnIcon onIconFromJson;
        InsurtechStandardMessagingCard.OnMark onMarkFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechStandardMessagingCard.OnIllustration onIllustrationFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("Icon"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onIconFromJson = C42145x9.f167205a.fromJson(reader, customScalarAdapters);
        } else {
            onIconFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("Mark"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onMarkFromJson = C42171z9.f167276a.fromJson(reader, customScalarAdapters);
        } else {
            onMarkFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("Illustration"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onIllustrationFromJson = C42158y9.f167240a.fromJson(reader, customScalarAdapters);
        }
        return new InsurtechStandardMessagingCard.Graphic(strFromJson, onIconFromJson, onMarkFromJson, onIllustrationFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechStandardMessagingCard.Graphic value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnIcon() != null) {
            C42145x9.f167205a.toJson(writer, customScalarAdapters, value.getOnIcon());
        }
        if (value.getOnMark() != null) {
            C42171z9.f167276a.toJson(writer, customScalarAdapters, value.getOnMark());
        }
        if (value.getOnIllustration() != null) {
            C42158y9.f167240a.toJson(writer, customScalarAdapters, value.getOnIllustration());
        }
    }
}
