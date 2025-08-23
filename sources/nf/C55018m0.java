package nf;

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
import md0.EnumC50810u1;
import nd0.C54346k;
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityResultsActivitySearchQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidActivityResultsActivitySearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnf/m0;", "Lma/a;", "Lmf/d$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmf/d$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmf/d$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nf.m0 */
/* loaded from: classes13.dex */
public final class C55018m0 implements InterfaceC46460a<AndroidActivityResultsActivitySearchQuery.ActivityGroup> {

    /* renamed from: a */
    @NotNull
    public static final C55018m0 f217609a = new C55018m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "viewType", "activityTiles", "action");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidActivityResultsActivitySearchQuery.ActivityGroup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        AndroidActivityResultsActivitySearchQuery.Heading heading = null;
        EnumC50810u1 enumC50810u1FromJson = null;
        List listFromJson = null;
        AndroidActivityResultsActivitySearchQuery.Action action = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                heading = (AndroidActivityResultsActivitySearchQuery.Heading) C46463b.m146338b(C46463b.m146339c(C55028r0.f217629a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                enumC50810u1FromJson = C54346k.f216742a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C55022o0.f217617a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                action = (AndroidActivityResultsActivitySearchQuery.Action) C46463b.m146338b(C46463b.m146340d(C55016l0.f217605a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (enumC50810u1FromJson == null) {
            C46471f.m146418a(reader, "viewType");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new AndroidActivityResultsActivitySearchQuery.ActivityGroup(heading, enumC50810u1FromJson, listFromJson, action);
        }
        C46471f.m146418a(reader, "activityTiles");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidActivityResultsActivitySearchQuery.ActivityGroup value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C55028r0.f217629a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("viewType");
        C54346k.f216742a.toJson(writer, customScalarAdapters, value.getViewType());
        writer.mo193593r0("activityTiles");
        C46463b.m146337a(C46463b.m146339c(C55022o0.f217617a, true)).toJson(writer, customScalarAdapters, value.m164094b());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146340d(C55016l0.f217605a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAction());
    }
}
