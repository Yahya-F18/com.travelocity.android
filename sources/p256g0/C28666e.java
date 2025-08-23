package p256g0;

import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3184i2;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.SolidColor;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p225f0.C26150a;
import p306i1.C33471b;
import p306i1.C33473d;
import p306i1.C33479j;
import p396l2.C42759h;

/* compiled from: Search.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0006\u001a\u00020\u0000*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"Li1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Li1/b;", "_search", "Lf0/a$a;", "(Lf0/a$a;)Li1/b;", ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, "material-icons-core_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g0.e */
/* loaded from: classes.dex */
public final class C28666e {

    /* renamed from: a */
    public static C33471b f106342a;

    @NotNull
    /* renamed from: a */
    public static final C33471b m85410a(@NotNull C26150a.a aVar) {
        C33471b c33471b = f106342a;
        if (c33471b != null) {
            Intrinsics.m123812g(c33471b);
            return c33471b;
        }
        C33471b.a aVar2 = new C33471b.a("Filled.Search", C42759h.m134762p(24.0f), C42759h.m134762p(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int iM99340a = C33479j.m99340a();
        SolidColor solidColor = new SolidColor(Color.INSTANCE.m13131a(), null);
        int iM13359a = C3180h2.INSTANCE.m13359a();
        int iM13387a = C3184i2.INSTANCE.m13387a();
        C33473d c33473d = new C33473d();
        c33473d.m99256h(15.5f, 14.0f);
        c33473d.m99253e(-0.79f);
        c33473d.m99255g(-0.28f, -0.27f);
        c33473d.m99250b(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
        c33473d.m99250b(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
        c33473d.m99257i(3.0f, 5.91f, 3.0f, 9.5f);
        c33473d.m99257i(5.91f, 16.0f, 9.5f, 16.0f);
        c33473d.m99251c(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
        c33473d.m99255g(0.27f, 0.28f);
        c33473d.m99258j(0.79f);
        c33473d.m99255g(5.0f, 4.99f);
        c33473d.m99254f(20.49f, 19.0f);
        c33473d.m99255g(-4.99f, -5.0f);
        c33473d.m99249a();
        c33473d.m99256h(9.5f, 14.0f);
        c33473d.m99250b(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
        c33473d.m99257i(7.01f, 5.0f, 9.5f, 5.0f);
        c33473d.m99257i(14.0f, 7.01f, 14.0f, 9.5f);
        c33473d.m99257i(11.99f, 14.0f, 9.5f, 14.0f);
        c33473d.m99249a();
        C33471b c33471bM99228f = aVar2.m99226c(c33473d.m99252d(), (14336 & 2) != 0 ? C33479j.m99340a() : iM99340a, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? C33479j.m99341b() : iM13359a, (14336 & 512) != 0 ? C33479j.m99342c() : iM13387a, (14336 & 1024) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & 4096) == 0 ? 0.0f : 1.0f, (14336 & Segment.SIZE) != 0 ? 0.0f : 0.0f).m99228f();
        f106342a = c33471bM99228f;
        Intrinsics.m123812g(c33471bM99228f);
        return c33471bM99228f;
    }
}
