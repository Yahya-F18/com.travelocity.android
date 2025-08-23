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
import org.jetbrains.annotations.NotNull;
import p431mf.AndroidActivityDetailsActivityReviewsSummaryQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AndroidActivityDetailsActivityReviewsSummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnf/c0;", "Lma/a;", "Lmf/c$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmf/c$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmf/c$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nf.c0 */
/* loaded from: classes13.dex */
public final class C54998c0 implements InterfaceC46460a<AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer> {

    /* renamed from: a */
    @NotNull
    public static final C54998c0 f217571a = new C54998c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("contents", "trigger", "dialog", "dialogActions");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List listFromJson = null;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Trigger1 trigger1 = null;
        AndroidActivityDetailsActivityReviewsSummaryQuery.Dialog dialog = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C55040y.f217651a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                trigger1 = (AndroidActivityDetailsActivityReviewsSummaryQuery.Trigger1) C46463b.m146339c(C55008h0.f217590a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                dialog = (AndroidActivityDetailsActivityReviewsSummaryQuery.Dialog) C46463b.m146339c(C54994a0.f217563a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C54996b0.f217567a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "contents");
            throw new KotlinNothingValueException();
        }
        if (trigger1 == null) {
            C46471f.m146418a(reader, "trigger");
            throw new KotlinNothingValueException();
        }
        if (dialog != null) {
            return new AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer(listFromJson, trigger1, dialog, list);
        }
        C46471f.m146418a(reader, "dialog");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AndroidActivityDetailsActivityReviewsSummaryQuery.Disclaimer value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("contents");
        C46463b.m146337a(C46463b.m146339c(C55040y.f217651a, true)).toJson(writer, customScalarAdapters, value.m164063a());
        writer.mo193593r0("trigger");
        C46463b.m146339c(C55008h0.f217590a, true).toJson(writer, customScalarAdapters, value.getTrigger());
        writer.mo193593r0("dialog");
        C46463b.m146339c(C54994a0.f217563a, true).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("dialogActions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C54996b0.f217567a, true))).toJson(writer, customScalarAdapters, value.m164065c());
    }
}
