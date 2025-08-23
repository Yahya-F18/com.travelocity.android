package tk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54046bs;
import nd0.C54187fn;
import nd0.C54790w;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import sk.ActivityReviewsCommentQuery;

/* compiled from: ActivityReviewsCommentQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltk/c1;", "", "<init>", "()V", "Lqa/g;", "writer", "Lsk/h;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lsk/h;Lma/c0;Z)V", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk.c1 */
/* loaded from: classes13.dex */
public final class C72752c1 {

    /* renamed from: a */
    @NotNull
    public static final C72752c1 f293693a = new C72752c1();

    /* renamed from: a */
    public final void m229149a(@NotNull InterfaceC62145g writer, @NotNull ActivityReviewsCommentQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("activityId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getActivityId());
        if (value.m215459e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54187fn.f216579a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215459e());
        }
        if (value.m215460f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("selections");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54790w.f217190a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215460f());
        }
        if (value.m215461g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shoppingPath");
            C46463b.m146341e(C46463b.m146338b(C54046bs.f216434a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m215461g());
        }
    }
}
