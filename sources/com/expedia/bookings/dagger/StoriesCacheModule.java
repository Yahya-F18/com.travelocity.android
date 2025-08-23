package com.expedia.bookings.dagger;

import android.content.Context;
import androidx.media3.datasource.C4224b;
import androidx.media3.datasource.C4225c;
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.datasource.cache.C4228a;
import androidx.media3.datasource.cache.C4230c;
import com.expedia.bookings.androidcommon.stories.StoriesConstants;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p310i5.C33655b;
import p371k5.C38703l;

/* compiled from: StoriesCacheModule.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/StoriesCacheModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/media3/datasource/a$a;", "provideCacheFactory", "(Landroid/content/Context;)Landroidx/media3/datasource/a$a;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "", "provideAnimationShown", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class StoriesCacheModule {
    public static final int $stable = 0;

    public final boolean provideAnimationShown(@NotNull PersistenceProvider persistenceProvider) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        return persistenceProvider.getBoolean(StoriesConstants.STORIES_SWIPE_SHOWN, false);
    }

    @NotNull
    public final InterfaceC4223a.a provideCacheFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C33655b c33655b = new C33655b(context);
        C4230c c4230c = new C4230c(new File(context.getFilesDir(), "stories"), new C38703l(209715200L), c33655b);
        C4225c.b bVarM19473c = new C4225c.b().m19473c(true);
        Intrinsics.checkNotNullExpressionValue(bVarM19473c, "setAllowCrossProtocolRedirects(...)");
        C4228a.c cVarM19511e = new C4228a.c().m19510d(c4230c).m19512f(new C4224b.a(context, bVarM19473c)).m19511e(2);
        Intrinsics.checkNotNullExpressionValue(cVarM19511e, "setFlags(...)");
        return cVarM19511e;
    }
}
