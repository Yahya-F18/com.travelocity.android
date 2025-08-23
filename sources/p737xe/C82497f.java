package p737xe;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.h92;
import nd0.C54404lk;
import org.jetbrains.annotations.NotNull;
import p737xe.MessageContent;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: MessageContentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxe/f;", "Lma/a;", "Lxe/c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxe/c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxe/c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xe.f */
/* loaded from: classes13.dex */
public final class C82497f implements InterfaceC46460a<MessageContent> {

    /* renamed from: a */
    @NotNull
    public static final C82497f f340540a = new C82497f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("theme", "heading", GrowthMobileProviderImpl.MESSAGE, "actions", "graphic", "analyticsKeyword");

    /* renamed from: c */
    public static final int f340542c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MessageContent fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        h92 h92VarFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        MessageContent.Graphic graphic = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                h92VarFromJson = C54404lk.f216802a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82489d.f340508a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                graphic = (MessageContent.Graphic) C46463b.m146338b(C46463b.m146339c(C82493e.f340520a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (h92VarFromJson == null) {
            C46471f.m146418a(reader, "theme");
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 != null) {
            return new MessageContent(h92VarFromJson, strFromJson, strFromJson2, list, graphic, strFromJson3);
        }
        C46471f.m146418a(reader, "analyticsKeyword");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MessageContent value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("theme");
        C54404lk.f216802a.toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        c46496r0.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C82489d.f340508a, true))).toJson(writer, customScalarAdapters, value.m260534a());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C82493e.f340520a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0("analyticsKeyword");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getAnalyticsKeyword());
    }
}
