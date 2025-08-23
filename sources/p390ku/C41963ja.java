package p390ku;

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
import ma.InterfaceC46460a;
import md0.hw1;
import nd0.C54809wi;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechTestimonialBasicSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechTestimonialBasicSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lku/ja;", "Lma/a;", "Lku/ea;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lku/ea;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lku/ea;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ku.ja */
/* loaded from: classes15.dex */
public final class C41963ja implements InterfaceC46460a<InsurtechTestimonialBasicSection> {

    /* renamed from: a */
    @NotNull
    public static final C41963ja f166618a = new C41963ja();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("author", "content", "header", "socialProof", "type", "id");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechTestimonialBasicSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        InsurtechTestimonialBasicSection.Author author = null;
        InsurtechTestimonialBasicSection.Content content = null;
        InsurtechTestimonialBasicSection.Header header = null;
        InsurtechTestimonialBasicSection.SocialProof socialProof = null;
        hw1 hw1Var = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                author = (InsurtechTestimonialBasicSection.Author) C46463b.m146338b(C46463b.m146339c(C41907fa.f166386a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                content = (InsurtechTestimonialBasicSection.Content) C46463b.m146340d(C41921ga.f166438a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                header = (InsurtechTestimonialBasicSection.Header) C46463b.m146338b(C46463b.m146340d(C41949ia.f166571a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                socialProof = (InsurtechTestimonialBasicSection.SocialProof) C46463b.m146338b(C46463b.m146339c(C41990la.f166700a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                hw1Var = (hw1) C46463b.m146338b(C54809wi.f217209a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (content != null) {
            return new InsurtechTestimonialBasicSection(author, content, header, socialProof, hw1Var, strFromJson);
        }
        C46471f.m146418a(reader, "content");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechTestimonialBasicSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("author");
        C46463b.m146338b(C46463b.m146339c(C41907fa.f166386a, true)).toJson(writer, customScalarAdapters, value.getAuthor());
        writer.mo193593r0("content");
        C46463b.m146340d(C41921ga.f166438a, false, 1, null).toJson(writer, customScalarAdapters, value.getContent());
        writer.mo193593r0("header");
        C46463b.m146338b(C46463b.m146340d(C41949ia.f166571a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("socialProof");
        C46463b.m146338b(C46463b.m146339c(C41990la.f166700a, true)).toJson(writer, customScalarAdapters, value.getSocialProof());
        writer.mo193593r0("type");
        C46463b.m146338b(C54809wi.f217209a).toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("id");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getId());
    }
}
