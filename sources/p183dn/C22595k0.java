package p183dn;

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
import org.jetbrains.annotations.NotNull;
import p183dn.CardFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldn/k0;", "Lma/a;", "Ldn/g0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldn/g0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldn/g0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.k0 */
/* loaded from: classes14.dex */
public final class C22595k0 implements InterfaceC46460a<CardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C22595k0 f78112a = new C22595k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "heading", "media", "action", "userAction");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        CardFragment.Analytics analytics = null;
        CardFragment.Heading heading = null;
        CardFragment.Media media = null;
        CardFragment.Action action = null;
        CardFragment.UserAction userAction = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                analytics = (CardFragment.Analytics) C46463b.m146339c(C22584j0.f78082a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                heading = (CardFragment.Heading) C46463b.m146338b(C46463b.m146340d(C22606l0.f78150a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                media = (CardFragment.Media) C46463b.m146339c(C22617m0.f78181a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                action = (CardFragment.Action) C46463b.m146340d(C22562h0.f77989a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                userAction = (CardFragment.UserAction) C46463b.m146338b(C46463b.m146339c(C22639o0.f78266a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (media == null) {
            C46471f.m146418a(reader, "media");
            throw new KotlinNothingValueException();
        }
        if (action != null) {
            return new CardFragment(analytics, heading, media, action, userAction);
        }
        C46471f.m146418a(reader, "action");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CardFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C22584j0.f78082a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146340d(C22606l0.f78150a, false, 1, null)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("media");
        C46463b.m146339c(C22617m0.f78181a, true).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("action");
        C46463b.m146340d(C22562h0.f77989a, false, 1, null).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("userAction");
        C46463b.m146338b(C46463b.m146339c(C22639o0.f78266a, true)).toJson(writer, customScalarAdapters, value.getUserAction());
    }
}
