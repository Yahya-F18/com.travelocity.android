package mh;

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
import p408lh.LocationScoutOverlayQuery;
import p447nh.C55099c;
import p447nh.C55102d0;
import p447nh.C55109i;
import p447nh.C55117q;
import p447nh.C55120t;
import p447nh.LikeSocialInteractionElement;
import p447nh.PhotosSocialInteractionElement;
import p447nh.ReviewsSocialInteractionElement;
import p447nh.SaveSocialInteractionElement;
import p447nh.ShareSocialInteractionElement;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LocationScoutOverlayQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lmh/f;", "Lma/a;", "Llh/b$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llh/b$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llh/b$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "one-graph-experience_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mh.f */
/* loaded from: classes13.dex */
public final class C52246f implements InterfaceC46460a<LocationScoutOverlayQuery.SocialInteractionElement> {

    /* renamed from: a */
    @NotNull
    public static final C52246f f209183a = new C52246f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f209185c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LocationScoutOverlayQuery.SocialInteractionElement fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        LikeSocialInteractionElement likeSocialInteractionElementM171416a;
        ShareSocialInteractionElement shareSocialInteractionElementM171422a;
        SaveSocialInteractionElement saveSocialInteractionElementFromJson;
        ReviewsSocialInteractionElement reviewsSocialInteractionElementM171479a;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PhotosSocialInteractionElement photosSocialInteractionElementM171448a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("LikeSocialInteractionElement"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            likeSocialInteractionElementM171416a = C55099c.f218065a.fromJson(reader, customScalarAdapters);
        } else {
            likeSocialInteractionElementM171416a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShareSocialInteractionElement"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            shareSocialInteractionElementM171422a = C55102d0.f218074a.fromJson(reader, customScalarAdapters);
        } else {
            shareSocialInteractionElementM171422a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SaveSocialInteractionElement"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            saveSocialInteractionElementFromJson = C55120t.f218164a.fromJson(reader, customScalarAdapters);
        } else {
            saveSocialInteractionElementFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ReviewsSocialInteractionElement"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            reviewsSocialInteractionElementM171479a = C55117q.f218143a.fromJson(reader, customScalarAdapters);
        } else {
            reviewsSocialInteractionElementM171479a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PhotosSocialInteractionElement"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            photosSocialInteractionElementM171448a = C55109i.f218105a.fromJson(reader, customScalarAdapters);
        }
        return new LocationScoutOverlayQuery.SocialInteractionElement(strFromJson, likeSocialInteractionElementM171416a, shareSocialInteractionElementM171422a, saveSocialInteractionElementFromJson, reviewsSocialInteractionElementM171479a, photosSocialInteractionElementM171448a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LocationScoutOverlayQuery.SocialInteractionElement value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getLikeSocialInteractionElement() != null) {
            C55099c.f218065a.toJson(writer, customScalarAdapters, value.getLikeSocialInteractionElement());
        }
        if (value.getShareSocialInteractionElement() != null) {
            C55102d0.f218074a.toJson(writer, customScalarAdapters, value.getShareSocialInteractionElement());
        }
        if (value.getSaveSocialInteractionElement() != null) {
            C55120t.f218164a.toJson(writer, customScalarAdapters, value.getSaveSocialInteractionElement());
        }
        if (value.getReviewsSocialInteractionElement() != null) {
            C55117q.f218143a.toJson(writer, customScalarAdapters, value.getReviewsSocialInteractionElement());
        }
        if (value.getPhotosSocialInteractionElement() != null) {
            C55109i.f218105a.toJson(writer, customScalarAdapters, value.getPhotosSocialInteractionElement());
        }
    }
}
