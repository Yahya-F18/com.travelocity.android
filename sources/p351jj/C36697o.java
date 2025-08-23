package p351jj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.C29464h4;
import ge.C29575p7;
import ge.EgdsHeading;
import ge.EgdsSpannableText;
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
import p351jj.BannerDescriptionFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: BannerDescriptionFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljj/o;", "Lma/a;", "Ljj/m$a;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljj/m$a;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljj/m$a;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "managed-banners_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj.o */
/* loaded from: classes13.dex */
public final class C36697o implements InterfaceC46460a<BannerDescriptionFragment.Content> {

    /* renamed from: a */
    @NotNull
    public static final C36697o f140938a = new C36697o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f140940c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BannerDescriptionFragment.Content fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        EgdsHeading egdsHeadingFromJson;
        RichTextFragment richTextFragmentFromJson;
        EgdsSpannableText egdsSpannableTextFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        BannerEGDSUnorderedListFragment bannerEGDSUnorderedListFragmentFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsHeadingFromJson = C29464h4.f109950a.fromJson(reader, customScalarAdapters);
        } else {
            egdsHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("RichText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            richTextFragmentFromJson = C36704v.f140959a.fromJson(reader, customScalarAdapters);
        } else {
            richTextFragmentFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSSpannableText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            egdsSpannableTextFromJson = C29575p7.f110321a.fromJson(reader, customScalarAdapters);
        } else {
            egdsSpannableTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSUnorderedList"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            bannerEGDSUnorderedListFragmentFromJson = C36699q.f140944a.fromJson(reader, customScalarAdapters);
        }
        return new BannerDescriptionFragment.Content(strFromJson, egdsHeadingFromJson, richTextFragmentFromJson, egdsSpannableTextFromJson, bannerEGDSUnorderedListFragmentFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull BannerDescriptionFragment.Content value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getEgdsHeading() != null) {
            C29464h4.f109950a.toJson(writer, customScalarAdapters, value.getEgdsHeading());
        }
        if (value.getRichTextFragment() != null) {
            C36704v.f140959a.toJson(writer, customScalarAdapters, value.getRichTextFragment());
        }
        if (value.getEgdsSpannableText() != null) {
            C29575p7.f110321a.toJson(writer, customScalarAdapters, value.getEgdsSpannableText());
        }
        if (value.getBannerEGDSUnorderedListFragment() != null) {
            C36699q.f140944a.toJson(writer, customScalarAdapters, value.getBannerEGDSUnorderedListFragment());
        }
    }
}
