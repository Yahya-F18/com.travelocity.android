package androidx.view;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76896e1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84137w2;

/* compiled from: Lifecycle.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Landroidx/lifecycle/q;", "Landroidx/lifecycle/r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/q;)Landroidx/lifecycle/r;", "coroutineScope", "lifecycle-common"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.v */
/* loaded from: classes.dex */
public final class C4141v {
    @NotNull
    /* renamed from: a */
    public static final AbstractC4128r m18786a(@NotNull AbstractC4126q abstractC4126q) {
        C4134s c4134s;
        Intrinsics.checkNotNullParameter(abstractC4126q, "<this>");
        do {
            C4134s c4134s2 = (C4134s) abstractC4126q.m18745c().get();
            if (c4134s2 != null) {
                return c4134s2;
            }
            c4134s = new C4134s(abstractC4126q, C84137w2.m264752b(null, 1, null).plus(C84060e1.m264496c().mo264643E0()));
        } while (!C76896e1.m240924a(abstractC4126q.m18745c(), null, c4134s));
        c4134s.m18765b();
        return c4134s;
    }
}
