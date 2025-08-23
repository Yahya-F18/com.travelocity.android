package sy;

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
import sy.PropertyContent;

/* compiled from: PropertyContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/ef;", "Lma/a;", "Lsy/te$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/te$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/te$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.ef */
/* loaded from: classes15.dex */
public final class C70397ef implements InterfaceC46460a<PropertyContent.Item> {

    /* renamed from: a */
    @NotNull
    public static final C70397ef f281997a = new C70397ef();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyContent.Item fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PropertyContentLodgingLinkMessage propertyContentLodgingLinkMessageM220863a;
        PropertyContentItemImages propertyContentItemImagesFromJson;
        PropertyContentItemMarkup propertyContentItemMarkupFromJson;
        PropertyContentItemText propertyContentItemTextFromJson;
        PropertyContentItemTexts propertyContentItemTextsFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertyContentItemGraphics propertyContentItemGraphicsFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingLinkMessage"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            propertyContentLodgingLinkMessageM220863a = C70697mg.f283229a.fromJson(reader, customScalarAdapters);
        } else {
            propertyContentLodgingLinkMessageM220863a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertyContentItemImages"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            propertyContentItemImagesFromJson = C70881rf.f284202a.fromJson(reader, customScalarAdapters);
        } else {
            propertyContentItemImagesFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertyContentItemMarkup"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            propertyContentItemMarkupFromJson = C70992uf.f284590a.fromJson(reader, customScalarAdapters);
        } else {
            propertyContentItemMarkupFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertyContentItemText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            propertyContentItemTextFromJson = C71103xf.f284966a.fromJson(reader, customScalarAdapters);
        } else {
            propertyContentItemTextFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertyContentItemTexts"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            propertyContentItemTextsFromJson = C70250ag.f281431a.fromJson(reader, customScalarAdapters);
        } else {
            propertyContentItemTextsFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertyContentItemGraphics"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            propertyContentItemGraphicsFromJson = C70733nf.f283420a.fromJson(reader, customScalarAdapters);
        }
        return new PropertyContent.Item(strFromJson, propertyContentLodgingLinkMessageM220863a, propertyContentItemImagesFromJson, propertyContentItemMarkupFromJson, propertyContentItemTextFromJson, propertyContentItemTextsFromJson, propertyContentItemGraphicsFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyContent.Item value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getPropertyContentLodgingLinkMessage() != null) {
            C70697mg.f283229a.toJson(writer, customScalarAdapters, value.getPropertyContentLodgingLinkMessage());
        }
        if (value.getPropertyContentItemImages() != null) {
            C70881rf.f284202a.toJson(writer, customScalarAdapters, value.getPropertyContentItemImages());
        }
        if (value.getPropertyContentItemMarkup() != null) {
            C70992uf.f284590a.toJson(writer, customScalarAdapters, value.getPropertyContentItemMarkup());
        }
        if (value.getPropertyContentItemText() != null) {
            C71103xf.f284966a.toJson(writer, customScalarAdapters, value.getPropertyContentItemText());
        }
        if (value.getPropertyContentItemTexts() != null) {
            C70250ag.f281431a.toJson(writer, customScalarAdapters, value.getPropertyContentItemTexts());
        }
        if (value.getPropertyContentItemGraphics() != null) {
            C70733nf.f283420a.toJson(writer, customScalarAdapters, value.getPropertyContentItemGraphics());
        }
    }
}
