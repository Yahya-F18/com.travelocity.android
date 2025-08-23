package ss2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.media3.datasource.C4224b;
import androidx.media3.datasource.C4225c;
import androidx.media3.datasource.InterfaceC4223a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultDataSourceFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lss2/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/media3/datasource/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Landroidx/media3/datasource/a$a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
/* renamed from: ss2.c */
/* loaded from: classes2.dex */
public final class C69658c {
    @NotNull
    /* renamed from: a */
    public InterfaceC4223a.a m217524a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C4225c.b bVarM19473c = new C4225c.b().m19473c(true);
        Intrinsics.checkNotNullExpressionValue(bVarM19473c, "setAllowCrossProtocolRedirects(...)");
        return new C4224b.a(context, bVarM19473c);
    }
}
