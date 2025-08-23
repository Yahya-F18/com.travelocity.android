package lt;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import lt.HelpArticleClickStreamAnalytics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: HelpArticleClickStreamAnalyticsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llt/t1;", "Lma/a;", "Llt/p1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llt/p1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llt/p1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.t1 */
/* loaded from: classes14.dex */
public final class C45239t1 implements InterfaceC46460a<HelpArticleClickStreamAnalytics> {

    /* renamed from: a */
    @NotNull
    public static final C45239t1 f181829a = new C45239t1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("article", "event", "experience", "workFlowList");

    /* renamed from: c */
    public static final int f181831c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public HelpArticleClickStreamAnalytics fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        HelpArticleClickStreamAnalytics.Article article = null;
        HelpArticleClickStreamAnalytics.Event event = null;
        HelpArticleClickStreamAnalytics.Experience experience = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                article = (HelpArticleClickStreamAnalytics.Article) C46463b.m146338b(C46463b.m146339c(C45227q1.f181791a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                event = (HelpArticleClickStreamAnalytics.Event) C46463b.m146339c(C45231r1.f181804a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                experience = (HelpArticleClickStreamAnalytics.Experience) C46463b.m146339c(C45235s1.f181817a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C45259y1.f181916a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (event == null) {
            C46471f.m146418a(reader, "event");
            throw new KotlinNothingValueException();
        }
        if (experience == null) {
            C46471f.m146418a(reader, "experience");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new HelpArticleClickStreamAnalytics(article, event, experience, listFromJson);
        }
        C46471f.m146418a(reader, "workFlowList");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull HelpArticleClickStreamAnalytics value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("article");
        C46463b.m146338b(C46463b.m146339c(C45227q1.f181791a, true)).toJson(writer, customScalarAdapters, value.getArticle());
        writer.mo193593r0("event");
        C46463b.m146339c(C45231r1.f181804a, true).toJson(writer, customScalarAdapters, value.getEvent());
        writer.mo193593r0("experience");
        C46463b.m146339c(C45235s1.f181817a, true).toJson(writer, customScalarAdapters, value.getExperience());
        writer.mo193593r0("workFlowList");
        C46463b.m146337a(C46463b.m146339c(C45259y1.f181916a, true)).toJson(writer, customScalarAdapters, value.m142816d());
    }
}
