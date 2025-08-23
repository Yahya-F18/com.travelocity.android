package my2;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.g50;
import org.jetbrains.annotations.NotNull;
import ox2.C58506a;
import ox2.C58507b;
import p618te.VacChatConfigFragment;

/* compiled from: BexAICoachMarkUtil.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0006\u001a\u001d\u0010\u0012\u001a\u00020\u00022\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroid/content/Context;", "appContext", "", "conversationType", "", "d", "(Landroid/content/Context;Ljava/lang/String;)V", "Lte/y1;", "chatConfig", "", "e", "(Landroid/content/Context;Ljava/lang/String;Lte/y1;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)I", "b", "Lma/w0;", "Lmd0/g50;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/w0;)Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: my2.a */
/* loaded from: classes2.dex */
public final class C53369a {
    @NotNull
    /* renamed from: a */
    public static final String m167249a(@NotNull AbstractC46506w0<? extends g50> conversationType) {
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        g50 g50VarM146515a = conversationType.m146515a();
        String rawValue = g50VarM146515a != null ? g50VarM146515a.getRawValue() : null;
        return rawValue == null ? "" : rawValue;
    }

    /* renamed from: b */
    public static final void m167250b(@NotNull Context appContext, @NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        C58507b.INSTANCE.m182876d(appContext, C58506a.f232682a.m182870a(conversationType), 4);
    }

    /* renamed from: c */
    public static final int m167251c(@NotNull Context appContext, @NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        return C58507b.INSTANCE.m182873a(appContext, C58506a.f232682a.m182870a(conversationType), 0);
    }

    /* renamed from: d */
    public static final void m167252d(@NotNull Context appContext, @NotNull String conversationType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        C53370b.INSTANCE.m167258c(false);
        C58507b.Companion companion = C58507b.INSTANCE;
        C58506a c58506a = C58506a.f232682a;
        companion.m182876d(appContext, c58506a.m182870a(conversationType), companion.m182873a(appContext, c58506a.m182870a(conversationType), 0) + 1);
    }

    /* renamed from: e */
    public static final boolean m167253e(@NotNull Context appContext, @NotNull String conversationType, VacChatConfigFragment vacChatConfigFragment) {
        VacChatConfigFragment.ChatCapabilities chatCapabilities;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        return Intrinsics.m123810e((vacChatConfigFragment == null || (chatCapabilities = vacChatConfigFragment.getChatCapabilities()) == null) ? null : chatCapabilities.getEnableCoachmark(), Boolean.TRUE) && C53370b.INSTANCE.m167256a() && m167251c(appContext, conversationType) < 4;
    }
}
