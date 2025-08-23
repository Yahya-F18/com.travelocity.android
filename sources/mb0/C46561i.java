package mb0;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIItemCardContextualContentResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmb0/i;", "Lma/a;", "Lmb0/h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmb0/h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmb0/h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mb0.i */
/* loaded from: classes16.dex */
public final class C46561i implements InterfaceC46460a<TripsUIItemCardContextualContentResponse> {

    /* renamed from: a */
    @NotNull
    public static final C46561i f187097a = new C46561i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f187099c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIItemCardContextualContentResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsUIItemCardCopyContextualContent tripsUIItemCardCopyContextualContentM146768a;
        TripsUIItemCardNavigationContextualContent tripsUIItemCardNavigationContextualContentM146684a;
        TripsUIItemCardCommentContextualContent tripsUIItemCardCommentContextualContentM146701a;
        TripsUIItemCardLinkContextualContent tripsUIItemCardLinkContextualContentM146791a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIItemCardThirdPartyConsentContextualContent tripsUIItemCardThirdPartyConsentContextualContentM146739a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardCopyContextualContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardCopyContextualContentM146768a = C46578s.f187166a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardCopyContextualContentM146768a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardNavigationContextualContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardNavigationContextualContentM146684a = C46554e0.f187063a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardNavigationContextualContentM146684a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardCommentContextualContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardCommentContextualContentM146701a = C46557g.f187082a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardCommentContextualContentM146701a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardLinkContextualContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardLinkContextualContentM146791a = C46584y.f187194a.fromJson(reader, customScalarAdapters);
        } else {
            tripsUIItemCardLinkContextualContentM146791a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsUIItemCardThirdPartyConsentContextualContent"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsUIItemCardThirdPartyConsentContextualContentM146739a = C46566k0.f187126a.fromJson(reader, customScalarAdapters);
        }
        return new TripsUIItemCardContextualContentResponse(strFromJson, tripsUIItemCardCopyContextualContentM146768a, tripsUIItemCardNavigationContextualContentM146684a, tripsUIItemCardCommentContextualContentM146701a, tripsUIItemCardLinkContextualContentM146791a, tripsUIItemCardThirdPartyConsentContextualContentM146739a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIItemCardContextualContentResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getTripsUIItemCardCopyContextualContent() != null) {
            C46578s.f187166a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardCopyContextualContent());
        }
        if (value.getTripsUIItemCardNavigationContextualContent() != null) {
            C46554e0.f187063a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardNavigationContextualContent());
        }
        if (value.getTripsUIItemCardCommentContextualContent() != null) {
            C46557g.f187082a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardCommentContextualContent());
        }
        if (value.getTripsUIItemCardLinkContextualContent() != null) {
            C46584y.f187194a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardLinkContextualContent());
        }
        if (value.getTripsUIItemCardThirdPartyConsentContextualContent() != null) {
            C46566k0.f187126a.toJson(writer, customScalarAdapters, value.getTripsUIItemCardThirdPartyConsentContextualContent());
        }
    }
}
